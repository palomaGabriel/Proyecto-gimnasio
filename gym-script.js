function mostrarSaludo() {
    alert("¡Bienvenido al Gym!");
}

function cambiarColor() {
    const colores = ["#186ed7", "#ffd6a5", "#caffbf", "#9bf6ff", "#bdb2ff"];
    const colorAleatorio = colores[Math.floor(Math.random() * colores.length)];
    document.body.style.backgroundColor = colorAleatorio;
}