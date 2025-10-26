document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("formCliente");

    form.addEventListener("submit", function (e) {
        let nome = document.querySelector("[name='nome']").value.trim();
        let idade = document.querySelector("[name='idade']").value;
        let telefone = document.querySelector("[name='telefone']").value.trim();

        let regexTelefone = /^\(\d{2}\)\s\d{5}-\d{4}$/;
        let erros = [];

        if (nome.length < 3) {
            erros.push("O nome deve ter pelo menos 3 caracteres.");
        }

        if (idade < 0 || idade > 120) {
            erros.push("A idade deve estar entre 0 e 120 anos.");
        }

        if (!regexTelefone.test(telefone)) {
            erros.push("Formato de telefone inválido. Use: (11) 99999-9999");
        }

        if (erros.length > 0) {
            e.preventDefault();
            alert(erros.join("\n"));
        }
    });
});

