<template>
  <div class="login-wrapper">
    <div class="login-card">
      <span class="badge">Acceso al sistema</span>
      <h2>Iniciar sesión · EasyBurger</h2>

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
  padding: 36px 16px;
}

.login-card {
  width: 100%;
  max-width: 390px;
  background: #ffffff;
  border: 1px solid #eddcc8;
  border-top: 5px solid #c62828;
  border-radius: 10px;
  padding: 26px 24px;
  box-shadow: 0 6px 18px rgba(43, 33, 24, 0.08);
}

.badge {
  display: inline-block;
  background-color: #fef3c7;
  color: #92400e;
  font-size: 0.78rem;
  font-weight: 700;
  padding: 3px 10px;
  border-radius: 999px;
  margin-bottom: 10px;
}

h2 {
  margin: 0 0 20px;
  font-size: 1.35rem;
  color: #2b2118;
  text-align: left;
}

.campo {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  margin-bottom: 15px;
}

label {
  font-weight: 600;
  margin-bottom: 6px;
  font-size: 0.92rem;
  color: #3e2723;
}

input {
  width: 100%;
  box-sizing: border-box;
  padding: 9px 11px;
  border: 1px solid #d6c3ad;
  border-radius: 6px;
  font-size: 0.95rem;
  color: #2b2118;
  background-color: #fffdfa;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
}

input:focus {
  outline: none;
  border-color: #c62828;
  box-shadow: 0 0 0 3px rgba(198, 40, 40, 0.14);
}

.btn-login {
  width: 100%;
  padding: 10px 12px;
  background-color: #c62828;
  color: #ffffff;
  border: none;
  border-radius: 6px;
  font-weight: 700;
  font-size: 0.98rem;
  cursor: pointer;
  margin-top: 8px;
  transition: background-color 0.2s ease;
}

.btn-login:hover {
  background-color: #a31d1d;
}

.error {
  color: #b91c1c;
  background-color: #fef2f2;
  border: 1px solid #fecaca;
  border-radius: 6px;
  padding: 8px 10px;
  font-size: 0.88rem;
  margin: 6px 0 12px;
  text-align: left;
}
</style>