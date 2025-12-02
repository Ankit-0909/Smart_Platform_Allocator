document.addEventListener('DOMContentLoaded', function() {
    // Simple platform utilization chart using Canvas
    const ctx = document.getElementById('platformChart').getContext('2d');
    const chart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Platform 1', 'Platform 2'], // Dynamic in real, hardcoded for example
            datasets: [{
                label: 'Utilization %',
                data: [65, 80],
                backgroundColor: ['rgba(75, 192, 192, 0.2)', 'rgba(153, 102, 255, 0.2)']
            }]
        },
        options: {
            scales: {
                y: { beginAtZero: true }
            }
        }
    });

    // AJAX to fetch updates, but since WebSocket handles, optional
});