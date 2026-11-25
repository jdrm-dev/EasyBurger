<template>
  <div class="vista-productos">
    <div class="grid-principal">
      <FormularioProductos
        :producto-seleccionado="productoSeleccionado"
        @cambio-productos="refrescarTabla"
      />

      <TablaProductos
        ref="tablaRef"
        @seleccionar="seleccionarProducto"
      />
    </div>
  </div>
</template>

<script>
import FormularioProductos from "@/components/formularioProductos.vue";
import TablaProductos from "@/components/tablaProductos.vue";

export default {
  name: "ProductosView",
  components: {
    FormularioProductos,
    TablaProductos
  },
  data() {
    return {
      productoSeleccionado: null
    };
  },
  methods: {
    seleccionarProducto(item) {
      this.productoSeleccionado = { ...item };
    },
    refrescarTabla() {
      this.productoSeleccionado = null;
      if (this.$refs.tablaRef) {
        this.$refs.tablaRef.obtenerProductos();
      }
    }
  }
};
</script>

<style scoped>
.vista-productos {
  max-width: 1200px;
  margin: 0 auto;
  padding: 12px 16px;
}

.grid-principal {
  display: grid;
  grid-template-columns: 1fr 1.6fr;
  gap: 24px;
  align-items: start;
}

@media (max-width: 820px) {
  .grid-principal {
    grid-template-columns: 1fr;
  }
}
</style>