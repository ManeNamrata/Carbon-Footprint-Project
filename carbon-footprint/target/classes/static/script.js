let step = 0;

const answers = {
    hasCar: null,
    carDistance: 0,
    hasBike: null,
    bikeDistance: 0,
    laptopHours: 0,
    mobileHours: 0
};

// PAGE SWITCH
function nextStep(current) {

    if (current === 0) {
        if (!document.getElementById("username").value.trim()) {
            alert("Please enter your name");
            return;
        }
    }

    showStep(current + 1);
    updateProgress(current + 1);
}

// SHOW STEP
function showStep(n) {
    document.querySelectorAll(".card").forEach(c => c.classList.remove("show"));
    document.getElementById("step" + n).classList.add("show");
}

// PROGRESS BAR
function updateProgress(stepNumber) {
    const percentage = (stepNumber / 3) * 100;
    document.getElementById("progress").style.width = percentage + "%";
}

// YES/NO SELECTOR
function selectOption(field, value) {
    answers[field] = value;

    let buttons = document.querySelectorAll(`#step${step + 1} .opt`);
    buttons.forEach(b => b.classList.remove("selected"));

    event.target.classList.add("selected");

    if (field === "hasCar") {
        document.getElementById("carDistance").classList.toggle("hidden", value !== "yes");
    }

    if (field === "hasBike") {
        document.getElementById("bikeDistance").classList.toggle("hidden", value !== "yes");
    }
}

// CALCULATE FOOTPRINT
function calculateFootprint() {

    let data = {
        username: document.getElementById("username").value,
        hasCar: answers.hasCar === "yes",
        carDistance: Number(document.getElementById("carDistance").value || 0),
        hasBike: answers.hasBike === "yes",
        bikeDistance: Number(document.getElementById("bikeDistance").value || 0),
        laptopHours: Number(document.getElementById("laptopHours").value || 0),
        mobileHours: Number(document.getElementById("mobileHours").value || 0)
    };

    fetch("http://localhost:8097/api/footprint/calculate", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(data)
    })
        .then(res => res.json())
        .then(res => {

            document.querySelectorAll(".card").forEach(c => c.classList.remove("show"));
            document.getElementById("result").classList.add("show");

            document.getElementById("greeting").innerHTML =
                `Hi ${data.username} 👋 Your Daily Footprint`;

            document.getElementById("resultDaily").innerHTML = res.daily.toFixed(2);
            document.getElementById("dailyCard").innerHTML = res.daily.toFixed(2);
            document.getElementById("weeklyCard").innerHTML = res.weekly.toFixed(2);
            document.getElementById("monthlyCard").innerHTML = (res.daily * 30).toFixed(2);

            buildChart(res.daily, res.weekly, res.daily * 30);
        });
}

// CHART
function buildChart(daily, weekly, monthly) {
    new Chart(document.getElementById("barChart"), {
        type: "bar",
        data: {
            labels: ["Daily", "Weekly", "Monthly"],
            datasets: [{
                data: [daily, weekly, monthly],
                backgroundColor: ["#ffde59", "#ffa726", "#ff7043"]
            }]
        },
        options: { plugins: { legend: { display: false } } }
    });
}

function goToTips() {
    document.querySelectorAll(".card").forEach(c => c.classList.remove("show"));
    document.getElementById("tips").classList.add("show");
}

function restart() {
    location.reload();
}
