<template>
  <div id="app">
    <nav>
      <router-link to="/">Login</router-link> |
      <router-link to="/home">Home</router-link> |
      <router-link to="/about">About</router-link> |
      <router-link to="/productos">Productos</router-link>
      <template v-if="haySesion">
        | <button type="button" class="btn-salir" @click="cerrarSesion">Salir</button>
      </template>
    </nav>
    <router-view />
  </div>
</template>

<script>
export default {
  name: "App",
  data() {
    return {
      haySesion: Boolean(localStorage.getItem("sesionEasyBurger"))
    };
  },
  watch: {
    $route() {
      this.haySesion = Boolean(localStorage.getItem("sesionEasyBurger"));
    }
  },
  methods: {
    cerrarSesion() {
      localStorage.removeItem("sesionEasyBurger");
      this.haySesion = false;
      this.$router.push("/");
    }
  }
};
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
}

nav {
  padding: 30px;
}

nav a {
  font-weight: bold;
  color: #2c3e50;
}

nav a.router-link-exact-active {
  color: #42b983;
}

.btn-salir {
  background: none;
  border: 1px solid #2c3e50;
  border-radius: 4px;
  padding: 2px 8px;
  cursor: pointer;
  font-weight: 600;
  color: #2c3e50;
}
</style>