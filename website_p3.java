const products = [
    { id: 1, name: "Mouse Gamer", price: 150.00, img: "https://placeholder.com" },
    { id: 2, name: "Teclado Mecânico", price: 350.00, img: "https://placeholder.com" },
    { id: 3, name: "Monitor 144hz", price: 1200.00, img: "https://placeholder.com" }
];

let cart = [];

// Renderizar produtos na tela
const grid = document.getElementById('product-grid');
products.forEach(p => {
    grid.innerHTML += `
        <div class="product-card">
            <img src="${p.img}">
            <h3>${p.name}</h3>
            <p>R$ ${p.price.toFixed(2)}</p>
            <button onclick="addToCart(${p.id})">Adicionar ao Carrinho</button>
        </div>`;
});

function addToCart(id) {
    const product = products.find(p => p.id === id);
    cart.push(product);
    updateCart();
}

function updateCart() {
    document.getElementById('cart-count').innerText = cart.length;
    const cartItems = document.getElementById('cart-items');
    cartItems.innerHTML = cart.map(i => `<p>${i.name} - R$ ${i.price}</p>`).join('');
    const total = cart.reduce((acc, curr) => acc + curr.price, 0);
    document.getElementById('cart-total').innerText = total.toFixed(2);
}

function toggleCart() {
    document.getElementById('cart').classList.toggle('cart-hidden');
}

function checkout() {
    if(cart.length === 0) return alert("Carrinho vazio!");
    alert("Pedido enviado! Total: R$ " + document.getElementById('cart-total').innerText);
    cart = [];
    updateCart();
    toggleCart();
}
