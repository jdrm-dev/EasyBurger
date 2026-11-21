import { createStore } from 'vuex'

export default createStore({
  state: {
    productos: []
  },
  getters: {},
  mutations: {
    setProductos(state, productos) {
      state.productos = productos
    }
  },
  actions: {},
  modules: {}
})