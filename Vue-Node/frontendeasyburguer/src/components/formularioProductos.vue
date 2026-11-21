<template>
  <div class="card">
    <h2>Formulario producto</h2>

    <form id="formulario-productos" @submit.prevent="guardar">
      <div class="campo">
        <label for="codigo">Código</label>
        <input id="codigo" v-model="codigo" type="text" placeholder="Ej: HAM002" required />
      </div>

      <div class="campo">
        <label for="nombre">Nombre</label>
        <input id="nombre" v-model="nombre" type="text" placeholder="Ej: Hamburguesa Doble Queso" required />
      </div>

      <div class="campo">
        <label for="descripcion">Descripción</label>
        <input id="descripcion" v-model="descripcion" type="text" placeholder="Ej: Queso extra, carne, pan" required />
      </div>

      <div class="campo">
        <label for="precio">Precio</label>
        <input id="precio" v-model.number="precio" type="number" step="0.01" placeholder="Ej: 17000" required />
      </div>

      <div class="campo">
        <label for="categoria">Categoría</label>
        <select id="categoria" v-model="categoria">
          <option value="Hamburguesas">Hamburguesas</option>
          <option value="Bebidas">Bebidas</option>
          <option value="Adiciones">Adiciones</option>
          <option value="Combos">Combos</option>
          <option value="Postres">Postres</option>
        </select>
      </div>

      <div class="acciones">
        <button type="submit" class="btn">Guardar</button>
        <button type="button" class="btn" @click="eliminar">Eliminar</button>
        <button type="button" class="btn" @click="actualizar">Actualizar</button>
        <button type="button" class="btn" @click="consultar">Consultar</button>
      </div>
    </form>
  </div>
</template>

<script>
import axios from "axios";

const API_URL = "http://localhost:3000/api/productos";

export default {
  name: "FormularioProductos",
  props: {
    productoSeleccionado: {
      type: Object,
      default: null
    }
  },
  emits: ["cambio-productos"],
  data() {
    return {
      codigo: "",
      nombre: "",
      descripcion: "",
      precio: null,
      categoria: "Hamburguesas"
    };
  },
  watch: {
    productoSeleccionado: {
      handler(item) {
        if (item) {
          this.codigo = item.codigo || "";
          this.nombre = item.nombre_producto || item.nombreProducto || "";
          this.descripcion = item.descripcion || "";
          this.precio = item.precio !== undefined ? item.precio : null;
          this.categoria = item.categoria || "Hamburguesas";
        }
      },
      immediate: true
    }
  },
  methods: {
    limpiarCampos() {
      this.codigo = "";
      this.nombre = "";
      this.descripcion = "";
      this.precio = null;
      this.categoria = "Hamburguesas";
    },
    guardar() {
      axios
        .post(API_URL, {
          codigo: this.codigo,
          nombre_producto: this.nombre,
          descripcion: this.descripcion,
          precio: this.precio,
          categoria: this.categoria
        })
        .then((response) => {
          console.log("Producto registrado con éxito:", response.data);
          alert("Éxito");
          this.limpiarCampos();
          this.$emit("cambio-productos");
        })
        .catch((error) => {
          console.error("Error al registrar producto:", error);
        });
    },
    consultar() {
      axios
        .get(`${API_URL}/${this.codigo}`)
        .then((response) => {
          this.nombre = response.data.nombre_producto || "";
          this.descripcion = response.data.descripcion || "";
          this.precio = response.data.precio ?? null;
          this.categoria = response.data.categoria || "Hamburguesas";
        })
        .catch((error) => {
          console.error("Error al consultar producto:", error);
        });
    },
    actualizar() {
      axios
        .put(`${API_URL}/actualizar/${this.codigo}`, {
          codigo: this.codigo,
          nombre_producto: this.nombre,
          descripcion: this.descripcion,
          precio: this.precio,
          categoria: this.categoria
        })
        .then((response) => {
          console.log("Producto actualizado con éxito:", response.data);
          alert("Producto actualizado con éxito");
          this.limpiarCampos();
          this.$emit("cambio-productos");
        })
        .catch((error) => {
          console.error("Error al actualizar producto:", error);
        });
    },
    eliminar() {
      axios
        .delete(`${API_URL}/${this.codigo}`)
        .then(() => {
          console.log("Producto eliminado con éxito");
          alert("Producto eliminado con éxito");
          this.limpiarCampos();
          this.$emit("cambio-productos");
        })
        .catch((error) => {
          console.error("Error al eliminar producto:", error);
        });
    }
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

.campo {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: 12px;
}

label {
  font-weight: 600;
  margin-bottom: 4px;
  font-size: 0.92rem;
}

input,
select {
  width: 100%;
  max-width: 340px;
  padding: 7px 10px;
  border: 1px solid #b8c2cc;
  border-radius: 4px;
  font-size: 0.92rem;
}

.acciones {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  margin-top: 16px;
}

.btn {
  width: 100%;
  max-width: 340px;
  padding: 8px 12px;
  background-color: #0d6efd;
  color: #ffffff;
  border: none;
  border-radius: 4px;
  font-weight: 600;
  cursor: pointer;
}

.btn:hover {
  background-color: #0b5ed7;
}
</style>