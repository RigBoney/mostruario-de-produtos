
function montarCard(produto) {
    return `<div class="card">
            <img src="${produto.fotoUrl}" alt="${produto.nome}">
            <h3>${produto.nome}</h3>
            <p>${produto.marca}</p>
            <p>${produto.preco}</p>
            <span class= "esgotado">${produto.disponivel ? "" : "ESGOTADO"}</span>
            </div>`
}