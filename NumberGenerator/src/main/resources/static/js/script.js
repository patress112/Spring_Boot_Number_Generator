document.addEventListener('DOMContentLoaded', function() {
    const resultDiv = document.getElementById('result');
    const errorDiv = document.getElementById('error');

    // Funkcia na zobrazenie výsledku
    window.showResult = function(number) {
        errorDiv.classList.remove('show');
        resultDiv.textContent = number;
        resultDiv.classList.add('show');
    };

    // Funkcia na zobrazenie chyby
    window.showError = function(message) {
        resultDiv.classList.remove('show');
        errorDiv.textContent = message;
        errorDiv.classList.add('show');
    };

    // Funkcia na skrytie výsledku a chyby
    window.hideMessages = function() {
        resultDiv.classList.remove('show');
        errorDiv.classList.remove('show');
    };
});