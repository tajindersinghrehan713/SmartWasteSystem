
let currentUser = "";

let totalEntries = 0;

let rewardPoints = 0;

let wasteData = [];

// ================= SHOW REGISTER =================

function showRegister() {

    document.getElementById(
        "loginPage"
    ).style.display = "none";

    document.getElementById(
        "registerPage"
    ).style.display = "block";
}

// ================= SHOW LOGIN =================

function showLogin() {

    document.getElementById(
        "registerPage"
    ).style.display = "none";

    document.getElementById(
        "loginPage"
    ).style.display = "block";
}

// ================= REGISTER =================

function register() {

    let username =
        document.getElementById(
            "registerUser"
        ).value;

    let password =
        document.getElementById(
            "registerPass"
        ).value;

    if(username.trim() === "" ||
        password.trim() === "") {

        alert(
            "Please fill all fields"
        );

        return;
    }

    localStorage.setItem(
        username,
        password
    );

    alert(
        "Registration Successful"
    );

    showLogin();
}

// ================= LOGIN =================

function login() {

    let username =
        document.getElementById(
            "loginUser"
        ).value;

    let password =
        document.getElementById(
            "loginPass"
        ).value;

    let storedPassword =
        localStorage.getItem(
            username
        );

    // ADMIN LOGIN

    if(username === "admin" &&
        password === "admin123") {

        currentUser = "admin";

        document.getElementById(
            "loginPage"
        ).style.display = "none";

        document.getElementById(
            "dashboard"
        ).style.display = "block";

        updateDashboard();

        generateCollectorPanel();

        alert(
            "Admin Login Successful"
        );

        return;
    }

    // USER LOGIN

    if(storedPassword === password) {

        currentUser = username;

        document.getElementById(
            "loginPage"
        ).style.display = "none";

        document.getElementById(
            "dashboard"
        ).style.display = "block";

        updateDashboard();

        generateCollectorPanel();

        alert(
            "Login Successful"
        );

    } else {

        alert(
            "Invalid Username or Password"
        );
    }
}

// ================= LOGOUT =================

function logout() {

    currentUser = "";

    document.getElementById(
        "dashboard"
    ).style.display = "none";

    document.getElementById(
        "registerPage"
    ).style.display = "none";

    document.getElementById(
        "loginPage"
    ).style.display = "block";

    document.getElementById(
        "loginUser"
    ).value = "";

    document.getElementById(
        "loginPass"
    ).value = "";
}

// ================= SHOW SECTION =================

function showSection(sectionId) {

    let sections =
        document.getElementsByClassName(
            "section"
        );

    for(let i = 0; i < sections.length; i++) {

        sections[i].style.display =
            "none";
    }

    document.getElementById(
        sectionId
    ).style.display = "block";
}

// ================= ADD WASTE =================

function addWaste() {

    let type =
        document.getElementById(
            "wasteType"
        ).value;

    let quantity =
        parseInt(
            document.getElementById(
                "wasteQuantity"
            ).value
        );

    if(type.trim() === "" ||
        isNaN(quantity) ||
        quantity <= 0) {

        alert(
            "Enter valid data"
        );

        return;
    }

    // 1 KG = 10 POINTS

    let reward =
        quantity * 10;

    rewardPoints += reward;

    totalEntries++;

    wasteData.push({

        type: type,

        quantity: quantity,

        reward: reward,

        verified: false
    });

    alert(
        "Waste Added Successfully!"
    );

    document.getElementById(
        "wasteType"
    ).value = "";

    document.getElementById(
        "wasteQuantity"
    ).value = "";

    updateDashboard();

    generateReport();

    generateCollectorPanel();
}

// ================= UPDATE DASHBOARD =================

function updateDashboard() {

    document.getElementById(
        "totalEntries"
    ).innerText =
        totalEntries;

    document.getElementById(
        "rewardPoints"
    ).innerText =
        rewardPoints;

    let totalWaste = 0;

    for(let i = 0; i < wasteData.length; i++) {

        totalWaste +=
            wasteData[i].quantity;
    }

    document.getElementById(
        "totalWaste"
    ).innerText =
        totalWaste;
}

// ================= GENERATE REPORT =================

function generateReport() {

    let reportDiv =
        document.getElementById(
            "reportData"
        );

    reportDiv.innerHTML = "";

    for(let i = 0; i < wasteData.length; i++) {

        let waste =
            wasteData[i];

        reportDiv.innerHTML += `

        <div class="report-card">

            <h3>
                ${waste.type}
            </h3>

            <p>
                Quantity:
                ${waste.quantity} KG
            </p>

            <p>
                Reward:
                ${waste.reward} Points
            </p>

            <p>
                Verified:
                ${waste.verified}
            </p>

        </div>
        `;
    }
}

// ================= SEARCH =================

function searchWaste() {

    let search =
        document.getElementById(
            "searchInput"
        ).value.toLowerCase();

    let reportDiv =
        document.getElementById(
            "reportData"
        );

    reportDiv.innerHTML = "";

    let found = false;

    for(let i = 0; i < wasteData.length; i++) {

        if(wasteData[i].type
            .toLowerCase()
            .includes(search)) {

            found = true;

            reportDiv.innerHTML += `

            <div class="report-card">

                <h3>
                    ${wasteData[i].type}
                </h3>

                <p>
                    Quantity:
                    ${wasteData[i].quantity}
                </p>

                <p>
                    Reward:
                    ${wasteData[i].reward}
                </p>

                <p>
                    Verified:
                    ${wasteData[i].verified}
                </p>

            </div>
            `;
        }
    }

    if(!found) {

        reportDiv.innerHTML =
            "<h3>No Records Found</h3>";
    }
}

// ================= SORT =================

function sortWaste() {

    wasteData.sort(
        (a, b) =>
        a.quantity - b.quantity
    );

    generateReport();

    alert(
        "Waste Sorted Successfully!"
    );
}

// ================= REWARD STORE =================

function redeemRewards() {

    let choice =
        prompt(

            "Reward Store\n\n" +

            "1. Dustbin (100 Points)\n" +

            "2. Paper Bag Pack (50 Points)\n" +

            "3. Eco Bottle (150 Points)\n" +

            "4. Cloth Bag (80 Points)\n" +

            "5. Plant Sapling (120 Points)\n\n" +

            "Enter Choice:"
        );

    let requiredPoints = 0;

    let rewardName = "";

    switch(choice) {

        case "1":

            requiredPoints = 100;
            rewardName = "Dustbin";

            break;

        case "2":

            requiredPoints = 50;
            rewardName = "Paper Bag Pack";

            break;

        case "3":

            requiredPoints = 150;
            rewardName = "Eco Bottle";

            break;

        case "4":

            requiredPoints = 80;
            rewardName = "Cloth Bag";

            break;

        case "5":

            requiredPoints = 120;
            rewardName = "Plant Sapling";

            break;

        default:

            alert(
                "Invalid Choice!"
            );

            return;
    }

    if(rewardPoints >= requiredPoints) {

        rewardPoints -= requiredPoints;

        updateDashboard();

        alert(
            rewardName +
            " Redeemed Successfully!"
        );

    } else {

        alert(
            "Not Enough Points!"
        );
    }
}

// ================= COLLECTOR PANEL =================

function generateCollectorPanel() {

    let collectorDiv =
        document.getElementById(
            "collectorData"
        );

    collectorDiv.innerHTML = "";

    for(let i = 0; i < wasteData.length; i++) {

        collectorDiv.innerHTML += `

        <div class="report-card">

            <h3>
                ${wasteData[i].type}
            </h3>

            <p>
                Quantity:
                ${wasteData[i].quantity} KG
            </p>

            <p>
                Verified:
                ${wasteData[i].verified}
            </p>

            ${
                currentUser === "admin"

                ?

                `<button onclick="verifyWaste(${i})">

                    ${
                        wasteData[i].verified

                        ?

                        "Unverify"

                        :

                        "Verify"
                    }

                </button>`

                :

                ""
            }

        </div>
        `;
    }
}

// ================= VERIFY / UNVERIFY =================

function verifyWaste(index) {

    if(currentUser !== "admin") {

        alert(
            "Only Admin Can Verify Waste!"
        );

        return;
    }

    if(wasteData[index].verified === false) {

        wasteData[index].verified = true;

        alert(
            "Waste Verified Successfully!"
        );

    } else {

        wasteData[index].verified = false;

        alert(
            "Waste Marked Unverified!"
        );
    }

    generateCollectorPanel();

    generateReport();
}