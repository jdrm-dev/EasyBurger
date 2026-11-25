const express = require('express');
const cors = require('cors');
const mysql = require('mysql2/promise');

const app = express();
const PORT = 3000;

// Políticas CORS para permitir peticiones desde Vue
app.use(cors({
  origin: '*',
  methods: ['GET', 'POST', 'PUT', 'DELETE', 'OPTIONS'],
  allowedHeaders: ['Content-Type']
}));
app.use(express.json());

// Configuración de MySQL (base de datos easyburger)
const dbConfig = {
  host: 'localhost',
  user: 'root',
  password: '123456',
  database: 'easyburger'
};

let pool = null;
let usaBD = false;

// Datos de respaldo en memoria si MySQL está apagado
let productosMemoria = [
  {
    id_producto: 1,
    codigo: 'HAM001',
    nombre_producto: 'Hamburguesa Clásica',
    descripcion: 'Carne res, lechuga, tomate, salsa',
    precio: 14000,
    categoria: 'Hamburguesas',
    disponible: true
  },
  {
    id_producto: 5,
    codigo: 'HAM002',
    nombre_producto: 'Hamburguesa Doble Queso',
    descripcion: 'Queso extra, carne, pan',
    precio: 170000,
    categoria: 'Hamburguesas',
    disponible: true
  }
];

async function inicializarConexion() {
  try {
    pool = mysql.createPool(dbConfig);
    await pool.query('SELECT 1');
    usaBD = true;
    console.log('Conectado a MySQL -> base de datos: easyburger');
  } catch (err) {
    usaBD = false;
    console.warn('MySQL no disponible, usando datos en memoria:', err.message);
  }
}

// Listar todos los productos
app.get('/api/productos/listar', async (req, res) => {
  try {
    if (usaBD) {
      const [rows] = await pool.query('SELECT * FROM producto ORDER BY id_producto ASC');
      return res.json(rows);
    }
    res.json(productosMemoria);
  } catch (err) {
    res.status(500).json({ error: 'Error al listar productos', detalle: err.message });
  }
});

// Consultar un producto por código
app.get('/api/productos/:codigo', async (req, res) => {
  const { codigo } = req.params;
  try {
    if (usaBD) {
      const [rows] = await pool.query(
        'SELECT * FROM producto WHERE LOWER(codigo) = LOWER(?) LIMIT 1',
        [codigo]
      );
      if (rows.length === 0) return res.status(404).json({ mensaje: 'Producto no encontrado' });
      return res.json(rows[0]);
    }
    const found = productosMemoria.find(
      (p) => p.codigo.toLowerCase() === codigo.toLowerCase()
    );
    if (!found) return res.status(404).json({ mensaje: 'Producto no encontrado' });
    res.json(found);
  } catch (err) {
    res.status(500).json({ error: 'Error al consultar producto', detalle: err.message });
  }
});

// Guardar nuevo producto
app.post('/api/productos', async (req, res) => {
  const { codigo, nombre_producto, descripcion, precio, categoria } = req.body;
  try {
    if (usaBD) {
      const [result] = await pool.query(
        `INSERT INTO producto (codigo, nombre_producto, descripcion, precio, categoria, disponible)
         VALUES (?, ?, ?, ?, ?, ?)`,
        [codigo, nombre_producto, descripcion, Number(precio) || 0, categoria || 'Hamburguesas', true]
      );
      return res.status(201).json({
        id_producto: result.insertId,
        codigo,
        nombre_producto,
        descripcion,
        precio: Number(precio) || 0,
        categoria: categoria || 'Hamburguesas',
        disponible: true
      });
    }
    const nuevo = {
      id_producto: Date.now(),
      codigo,
      nombre_producto,
      descripcion,
      precio: Number(precio) || 0,
      categoria: categoria || 'Hamburguesas',
      disponible: true
    };
    productosMemoria.push(nuevo);
    res.status(201).json(nuevo);
  } catch (err) {
    res.status(500).json({ error: 'Error al guardar producto', detalle: err.message });
  }
});

// Actualizar producto por código
app.put('/api/productos/actualizar/:codigo', async (req, res) => {
  const { codigo } = req.params;
  const { nombre_producto, descripcion, precio, categoria } = req.body;
  try {
    if (usaBD) {
      await pool.query(
        `UPDATE producto
         SET nombre_producto = ?, descripcion = ?, precio = ?, categoria = ?
         WHERE LOWER(codigo) = LOWER(?)`,
        [nombre_producto, descripcion, Number(precio) || 0, categoria || 'Hamburguesas', codigo]
      );
      const [rows] = await pool.query(
        'SELECT * FROM producto WHERE LOWER(codigo) = LOWER(?) LIMIT 1',
        [codigo]
      );
      return res.json(rows[0] || { codigo, nombre_producto, descripcion, precio, categoria });
    }
    const idx = productosMemoria.findIndex(
      (p) => p.codigo.toLowerCase() === codigo.toLowerCase()
    );
    if (idx === -1) return res.status(404).json({ mensaje: 'Producto no encontrado' });
    productosMemoria[idx] = {
      ...productosMemoria[idx],
      nombre_producto,
      descripcion,
      precio: Number(precio) || 0,
      categoria: categoria || productosMemoria[idx].categoria
    };
    res.json(productosMemoria[idx]);
  } catch (err) {
    res.status(500).json({ error: 'Error al actualizar producto', detalle: err.message });
  }
});

// Eliminar producto por código
app.delete('/api/productos/:codigo', async (req, res) => {
  const { codigo } = req.params;
  try {
    if (usaBD) {
      await pool.query('DELETE FROM producto WHERE LOWER(codigo) = LOWER(?)', [codigo]);
      return res.json({ mensaje: 'Producto eliminado con éxito' });
    }
    productosMemoria = productosMemoria.filter(
      (p) => p.codigo.toLowerCase() !== codigo.toLowerCase()
    );
    res.json({ mensaje: 'Producto eliminado con éxito' });
  } catch (err) {
    res.status(500).json({ error: 'Error al eliminar producto', detalle: err.message });
  }
});

// Login de usuario
app.post('/api/login', async (req, res) => {
  const { usuario, password } = req.body;

  if (!usuario || !password) {
    return res.status(400).json({ ok: false, mensaje: 'Ingrese usuario y contraseña' });
  }

  if (usuario.trim() === 'admin' && password === '1234') {
    return res.json({
      ok: true,
      mensaje: 'Inicio de sesión exitoso',
      usuario: { usuario: 'admin', nombre: 'Administrador EasyBurger', rol: 'ADMIN' }
    });
  }

  return res.status(401).json({ ok: false, mensaje: 'Credenciales incorrectas' });
});
inicializarConexion().then(() => {
  app.listen(PORT, () => {
    console.log(`Servidor Node.js corriendo en http://localhost:${PORT}`);
  });
});