function obtenerCarrito() {
    return JSON.parse(localStorage.getItem('carrito')) || [];
}

function guardarCarrito(carrito) {
    localStorage.setItem('carrito', JSON.stringify(carrito));
}

function actualizarContador() {
    const carrito = obtenerCarrito();
    const total = carrito.reduce((sum, item) => sum + item.cantidad, 0);
    const contador = document.getElementById('contador-carrito');
    if (contador) contador.textContent = total;
}

function anadirAlCarrito(id, nombre, precio, imagen) {
    const carrito = obtenerCarrito();
    const index = carrito.findIndex(item => item.id == id);

    if (index >= 0) {
        carrito[index].cantidad += 1;
    } else {
        carrito.push({ id, nombre, precio, imagen, cantidad: 1 });
    }

    guardarCarrito(carrito);
    actualizarContador();

    const btn = document.querySelector('[data-id="' + id + '"]');
    if (btn) {
        const textoOriginal = btn.textContent;
        btn.textContent = 'Añadido al carro';
        btn.classList.add('btn-success');
        btn.classList.remove('btn-dark');
        setTimeout(() => {
            btn.textContent = textoOriginal;
            btn.classList.remove('btn-success');
            btn.classList.add('btn-dark');
        }, 2000);
    }
}

document.addEventListener('DOMContentLoaded', actualizarContador);
