var stompClient = null;

function connect() {
    var socket = new SockJS('/ws');
    stompClient = Stomp.over(socket);
    stompClient.connect({}, function (frame) {
        console.log('Connected: ' + frame);
        stompClient.subscribe('/topic/allocations', function (message) {
            console.log('Received: ' + message.body);
            // Update dashboard DOM
            updateDashboard();
        });
    });
}

function updateDashboard() {
    // AJAX call to refresh tables
    fetch('/api/allocations')
        .then(response => response.json())
        .then(data => {
            // Update train list, platform status
            document.getElementById('trainList').innerHTML = ''; // Clear and rebuild
            data.forEach(allocation => {
                // Append rows
            });
        });
}

connect();