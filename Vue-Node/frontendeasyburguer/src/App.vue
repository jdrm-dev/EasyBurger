<template>
  <div id="app">
    <header class="topbar">
      <div class="brand">EasyBurger</div>
      <nav>
        <router-link to="/">Login</router-link>
        <router-link to="/home">Home</router-link>
        <router-link to="/about">About</router-link>
        <router-link to="/productos">Productos</router-link>
        <button
          v-if="haySesion"
          type="button"
          class="btn-salir"
          @click="cerrarSesion"
        >
          Salir
        </button>
      </nav>
    </header>
    <main class="main-content">
      <router-view />
    </main>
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
* {
  box-sizing: border-box;
}

body {
  margin: 0;
  background-color: #fffbf5;
  color: #2b2118;
  font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
}

#app {
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  min-height: 100vh;
}

.topbar {
  background-color: #121212;
  color: #ffffff;
  padding: 14px 28px;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  border-bottom: 4px solid #f59e0b;
  box-shadow: 0 3px 10px rgba(43, 33, 24, 0.12);
}

.brand {
  font-size: 1.35rem;
  font-weight: 800;
  letter-spacing: 0.5px;
  color: #ffecb3;
}

nav {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 10px;
}

nav a {
  text-decoration: none;
  font-weight: 600;
  color: #ffffff;
  padding: 6px 12px;
  border-radius: 6px;
  transition: background-color 0.2s ease, color 0.2s ease;
}

nav a:hover {
  background-color: rgba(255, 255, 255, 0.14);
  color: #ffecb3;
}

nav a.router-link-exact-active {
  background-color: #f59e0b;
  color: #2b2118;
}

.btn-salir {
  background-color: #3e2723;
  border: 1px solid #ffecb3;
  border-radius: 6px;
  padding: 6px 12px;
  cursor: pointer;
  font-weight: 600;
  color: #ffffff;
  transition: background-color 0.2s ease;
}

.btn-salir:hover {
  background-color: #1b0000;
}

.main-content {
  padding: 16px 20px 36px;
}
</style>