let card = document.querySelector(".card");
let btnCriarContato = document.querySelector(".btnCriarContato");
let btnListaContato = document.querySelector(".btnListaContato");
let paragrafo =document.querySelector(".paragrafo");
let btnIntegrantes = document.querySelector(".btnIntegrantes");

btnListaContato.onclick = () => {
    card.classList.toggle("cadastroActive");
    card.classList.toggle("listaActive");
}

btnCriarContato.onclick = () => {
    card.classList.toggle("listaActive");
    card.classList.toggle("cadastroActive");
}

btnIntegrantes.onclick = () =>{
    paragrafo.classList.toggle("noActive");
    paragrafo.classList.toggle("active");
}

btnIntegrantes.onclick = () =>{
    paragrafo.classList.toggle("active");
    paragrafo.classList.toggle("noActive");
}

//MUDANCA DE CLASSES


