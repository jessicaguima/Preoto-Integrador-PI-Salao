document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("AgendamentoForm");

    form.addEventListener("submit", function (e) {
        let tipo = document.getElementById("servico").value.trim();
        let data = document.getElementById("data").value;
        let hora = document.getElementById("hora").value;

        let erros = [];

        if (tipo.length < 3) {
            erros.push("O tipo de serviço deve ter pelo menos 3 caracteres.");
        }

        if (!data) {
            erros.push("A data é obrigatória.");
        }

        if (!hora) {
            erros.push("A hora é obrigatória.");
        }
        
    });
});
