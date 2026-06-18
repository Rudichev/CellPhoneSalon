function checkAuth() {
    const user = JSON.parse(localStorage.getItem('user') || 'null');
    if (!user) {
        window.location.href = '/login';
        return null;
    }
    return user;
}


function logout() {
    localStorage.removeItem('user');
    alert('Вы вышли из аккаунта');
    window.location.href = '/';
}


function formatDate(dateString) {
    const date = new Date(dateString);
    return date.toLocaleString('ru-RU', {
        day: '2-digit',
        month: '2-digit',
        year: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}


function handleError(error) {
    console.error('Ошибка:', error);
    alert('Произошла ошибка: ' + (error.message || error));
}