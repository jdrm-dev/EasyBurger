<template>
  <div class="login-wrapper">
    <div class="login-card">
      <h2>Iniciar sesión - EasyBurger</h2>

      <form @submit.prevent="iniciarSesion">
        <div class="campo">
          <label for="usuario">Usuario</label>
          <input
            id="usuario"
            v-model="usuario"
            type="text"
            placeholder="Ej: admin"
            required
          />
        </div>

        <div class="campo">
          <label for="password">Contraseña</label>
          <input
            id="password"
            v-model="password"
            type="password"
            placeholder="Ej: 1234"
            required
          />
        </div>

        <p v-if="mensajeError" class="error">{{ mensajeError }}</p>

        <button type="submit" class="btn-login">Ingresar</button>
      </form>
    </div>
  </div>
</template>

<script>
import axios from "axios";

export default {
  name: "LoginView",
  data() {
    return {
      usuario: "",
      password: "",
      mensajeError: ""
    };
  },
  methods: {
    iniciarSesion() {
      this.mensajeError = "";
      axios
        .post("http://localhost:3000/api/login", {
          usuario: this.usuario,
          password: this.password
        })
        .then((response) => {
          if (response.data && response.data.ok) {
            localStorage.setItem("sesionEasyBurger", JSON.stringify(response.data.usuario));
            this.$router.push("/home");
          }
        })
        .catch((error) => {
          this.mensajeError =
            error.response?.data?.mensaje || "No fue posible iniciar sesión";
        });
    }
  }
};
</script>

<style scoped>
.login-wrapper {
  display: flex;
  justify-content: center;
  padding: 30px 16px;
}

.login-card {
  width: 100%;
  max-width: 380px;
  background: #ffffff;
  border: 1px solid #d9dee7;
  border-radius: 6px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

h2 {
  margin-top: 0;
  margin-bottom: 20px;
  font-size: 1.35rem;
}

.campo {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  margin-bottom: 14px;
}

label {
  font-weight: 600;
  margin-bottom: 5px;
  font-size: 0.92rem;
}

input {
  width: 100%;
  box-sizing: border-box;
  padding: 8px 10px;
  border: 1px solid #b8c2cc;
  border-radius: 4px;
  font-size: 0.95rem;
}

.btn-login {
  width: 100%;
  padding: 9px 12px;
  background-color: #0d6efd;
  color: #ffffff;
  border: none;
  border-radius: 4px;
  font-weight: 600;
  cursor: pointer;
  margin-top: 6px;
}

.btn-login:hover {
  background-color: #0b5ed7;
}

.error {
  color: #dc3545;
  font-size: 0.88rem;
  margin: 6px 0 10px;
}
</style>