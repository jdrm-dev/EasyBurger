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
  background: #ffffff;
  border: 1px solid #d9dee7;
  border-radius: 6px;
  padding: 20px;
}

h2 {
  text-align: center;
  margin-top: 0;
  margin-bottom: 18px;
  font-size: 1.35rem;
}

.tabla-wrapper {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th,
td {
  border: 1px solid #cfd6df;
  padding: 8px 10px;
  text-align: left;
  font-size: 0.9rem;
}

thead th {
  background-color: #0d6efd;
  color: #ffffff;
}

tbody tr {
  background-color: #0d6efd;
  color: #ffffff;
  cursor: pointer;
}

tbody tr:hover {
  background-color: #0b5ed7;
}

.vacio {
  background-color: #f8f9fa;
  color: #495057;
  text-align: center;
}
</style>