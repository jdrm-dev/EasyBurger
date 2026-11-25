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
        <button type="submit" class="btn btn-guardar">Guardar</button>
        <button type="button" class="btn btn-actualizar" @click="actualizar">Actualizar</button>
        <button type="button" class="btn btn-consultar" @click="consultar">Consultar</button>
        <button type="button" class="btn btn-eliminar" @click="eliminar">Eliminar</button>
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
  background-color: #ffffff;
  border: 1px solid #eddcc8;
  border-top: 5px solid #c62828;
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

.campo {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: 12px;
}

label {
  font-weight: 600;
  margin-bottom: 5px;
  font-size: 0.92rem;
  color: #3e2723;
}

input,
select {
  width: 100%;
  max-width: 340px;
  padding: 8px 10px;
  border: 1px solid #d6c3ad;
  border-radius: 6px;
  font-size: 0.92rem;
  color: #2b2118;
  background-color: #fffdfa;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
}

input:focus,
select:focus {
  outline: none;
  border-color: #c62828;
  box-shadow: 0 0 0 3px rgba(198, 40, 40, 0.14);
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
  padding: 9px 12px;
  border: none;
  border-radius: 6px;
  font-weight: 700;
  font-size: 0.92rem;
  cursor: pointer;
  transition: background-color 0.2s ease, transform 0.1s ease;
}

.btn-guardar {
  background-color: #c62828;
  color: #ffffff;
}

.btn-guardar:hover {
  background-color: #a31d1d;
}

.btn-actualizar {
  background-color: #f59e0b;
  color: #2b2118;
}

.btn-actualizar:hover {
  background-color: #d97706;
}

.btn-consultar {
  background-color: #fff8ee;
  color: #3e2723;
  border: 1px solid #d6c3ad;
}

.btn-consultar:hover {
  background-color: #fef3c7;
}

.btn-eliminar {
  background-color: #4a2c24;
  color: #ffffff;
}

.btn-eliminar:hover {
  background-color: #2b1813;
}
</style>