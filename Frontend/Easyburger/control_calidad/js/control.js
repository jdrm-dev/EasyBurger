
// CALIFICACION CON ESTRELLAS

const gruposEstrellas = document.querySelectorAll(".estrellas");

gruposEstrellas.forEach((grupo) => {

    const estrellas = grupo.querySelectorAll("span");

    estrellas.forEach((estrella, indice) => {

        estrella.addEventListener("click", () => {

            estrellas.forEach((item) => {

                item.classList.remove("activa");

            });

            for (let i = 0; i <= indice; i++) {

                estrellas[i].classList.add("activa");

            }

            grupo.setAttribute("data-calificacion", indice + 1);

        });

    });

});

// BOTON ENVIAR

const botonEnviar = document.querySelector(".btn-enviar");

botonEnviar.addEventListener("click", () => {

    let resultados = [];

    gruposEstrellas.forEach((grupo) => {

        resultados.push(grupo.dataset.calificacion || 0);

    });

    const comentario = document.querySelector("textarea").value;

    console.log("Calificaciones:", resultados);

    console.log("Comentario:", comentario);

    alert("¡Gracias por calificar tu experiencia!");

});

// BOTON OMITIR

const botonOmitir = document.querySelector(".btn-omitir");

botonOmitir.addEventListener("click", () => {

    if(confirm("¿Deseas omitir la calificación?")){

        window.location.href="../home/indexhome.html";

    }

});

// BOTON CERRAR

const botonCerrar = document.querySelector(".cerrar");

botonCerrar.addEventListener("click", () => {

    window.location.href="../home/indexhome.html";

});