const stompClient = new StompJs.Client({
    brokerURL: 'ws://localhost:8080/bond-websocket'
});

stompClient.onConnect = (frame) => {
    setConnected(true);
    console.log('Connected: ' + frame);
    stompClient.subscribe('/topic/bonds', (bond) => {
        showBond(JSON.parse(bond.body)); // TODO: parse an array of bonds
    });
};

stompClient.onWebSocketError = (error) => {
    console.error('Error with websocket', error);
};

stompClient.onStompError = (frame) => {
    console.error('Broker reported error: ' + frame.headers['message']);
    console.error('Additional details: ' + frame.body);
};

function setConnected(connected) {
    $("#connect").prop("disabled", connected);
    $("#disconnect").prop("disabled", !connected);
    if (connected) {
        $("#history").show();
    }
    else {
        $("#history").hide();
    }
    $("#bonds").html("");
}

function connect() {
    stompClient.activate();
}

function disconnect() {
    stompClient.deactivate();
    setConnected(false);
    console.log("Disconnected");
}

function sendBond() {
    stompClient.publish({
        destination: "/app/bond",
        body: JSON.stringify({'bond': $("#bond").val()})
    });
}

function showBond(message) {
    console.log(message)
    $("#bond-history").append("<tr><td>" + message + "</td></tr>");
}

$(function () {
    $( "form" ).on('submit', (e) => e.preventDefault());
    $( "#connect" ).click(() => connect());
    $( "#disconnect" ).click(() => disconnect());
    $( "#send" ).click(() => sendBond());
});
