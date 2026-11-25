<template>
  <div class="card">
    <h2>Tabla de productos</h2>

    <div class="tabla-wrapper">
      <table>
        <thead>
          <tr>
            <th>Código</th>
            <th>Nombre</th>
            <th>Descripción</th>
            <th>Precio</th>
            <th>Categoría</th>
          </tr>
        </thead>
        <tbody>
          <tr
            v-for="producto in productos"
            :key="producto.codigo"
            @click="$emit('seleccionar', producto)"
          >
            <td>{{ producto.codigo }}</td>
            <td>{{ producto.nombre_producto }}</td>
            <td>{{ producto.descripcion }}</td>
            <td>{{ producto.precio }}</td>
            <td>{{ producto.categoria }}</td>
          </tr>
          <tr v-if="productos.length === 0">
            <td colspan="5" class="vacio">No hay productos registrados</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script>
import axios from "axios";

export default {
  name: "TablaProductos",
  emits: ["seleccionar"],
  data() {
    return {
      productos: []
    };
  },
  methods: {
    obtenerProductos() {
      axios
        .get("http://localhost:3000/api/productos/listar")
        .then((response) => {
          this.productos = response.data;
        })
        .catch((error) => {
          console.error("Error al obtener productos:", error);
        });
    }
  },
  mounted() {
    this.obtenerProductos();
  }
};
</script>

<style scoped>
.card {
  background-color: #ffffff;
  border: 1px solid #eddcc8;
  border-top: 5px solid #f59e0b;
  border-radius: 10px;
  padding: 22px;
  box-shadow: 0 6px 18px rgba(43, 33, 24, 0.08);
}

h2 {
  text-align: center;
  margin-top: 0;
  margin-bottom: 18px;
  font-size: 1.35rem;
  color: #2b2118;
}

.tabla-wrapper {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  border-radius: 6px;
  overflow: hidden;
}

th,
td {
  border: 1px solid #eddcc8;
  padding: 9px 11px;
  text-align: left;
  font-size: 0.9rem;
}

thead th {
  background-color: #c62828;
  color: #ffffff;
  font-weight: 700;
}

tbody tr {
  background-color: #ffffff;
  color: #2b2118;
  cursor: pointer;
  transition: background-color 0.2s ease;
}

tbody tr:nth-child(even) {
  background-color: #fffbf5;
}

tbody tr:hover {
  background-color: #fef3c7;
}

.vacio {
  background-color: #fffbf5;
  color: #5c493e;
  text-align: center;
  font-weight: 500;
}
</style>