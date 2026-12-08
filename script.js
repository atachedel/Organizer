function mostrarMensagemad() {
    document.getElementById("a").value = "";
    document.getElementById("b").value = "";
    document.getElementById("c").value = "";
    document.getElementById("d").value = "";

    let mensagem = document.getElementById("mensagem");

    mensagem.classList.add("mostrar");

    setTimeout(() => { // tempo do pop up
        mensagem.classList.remove("mostrar");
    }, 4000);

}