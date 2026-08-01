// Basic client-side validation before the form is POSTed to the servlet.
document.getElementById('feedbackForm').addEventListener('submit', function (e) {
    const name = document.getElementById('name').value.trim();
    const feedback = document.getElementById('feedback').value.trim();
    const errorMsg = document.getElementById('errorMsg');

    if (name.length < 2) {
        e.preventDefault();
        errorMsg.textContent = 'Please enter a valid name.';
        return;
    }

    if (feedback.length < 5) {
        e.preventDefault();
        errorMsg.textContent = 'Feedback should be at least 5 characters.';
        return;
    }

    errorMsg.textContent = '';
    // If validation passes, the browser proceeds to POST the form
    // to the servlet mapped at /submitFeedback.
});
