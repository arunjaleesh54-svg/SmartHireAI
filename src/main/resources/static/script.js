const API = "http://localhost:8080";

// Read CSRF cookie
function getCookie(name) {
    const cookies = document.cookie.split(";");

    for (let cookie of cookies) {
        cookie = cookie.trim();

        if (cookie.startsWith(name + "=")) {
            return decodeURIComponent(
                cookie.substring(name.length + 1)
            );
        }
    }

    return null;
}

// Get CSRF token
async function getCsrfToken() {
    const response = await fetch(
        API + "/api/visitor-session/csrf",
        { credentials: "include" }
    );

    if (!response.ok) {
        throw new Error("Unable to get CSRF token");
    }

    const data = await response.json();

    return data.token || getCookie("XSRF-TOKEN");
}


// PAGE 1: VISITOR REGISTRATION

const registerForm = document.getElementById("registerForm");

if (registerForm) {

    registerForm.addEventListener("submit", async function(event) {
        event.preventDefault();

        const email = document.getElementById("email").value.trim();
        const message = document.getElementById("message");
        const button = document.getElementById("registerBtn");

        try {
            button.disabled = true;
            button.textContent = "Registering...";

            const csrfToken = await getCsrfToken();

            if (!csrfToken) {
                throw new Error("CSRF token not found");
            }

            const response = await fetch(
                API + "/api/visitor-session",
                {
                    method: "POST",
                    credentials: "include",
                    headers: {
                        "Content-Type": "application/json",
                        "X-XSRF-TOKEN": csrfToken
                    },
                    body: JSON.stringify({ email: email })
                }
            );

            if (!response.ok) {
                throw new Error("Registration failed");
            }

            sessionStorage.setItem("visitorEmail", email);

            window.location.href = "upload.html";

        } catch (error) {
            message.textContent = error.message;
        } finally {
            button.disabled = false;
            button.textContent = "Register";
        }
    });
}


// PAGE 2: RESUME UPLOAD

const uploadForm = document.getElementById("uploadForm");

if (uploadForm) {

    uploadForm.addEventListener("submit", async function(event) {
        event.preventDefault();

        const file = document.getElementById("resumeFile").files[0];
        const jobDescription =
            document.getElementById("jobDescription").value.trim();

        const message = document.getElementById("message");
        const button = document.getElementById("analyzeBtn");

        if (!file) {
            message.textContent = "Please select a resume";
            return;
        }

        const formData = new FormData();

        formData.append("file", file);
        formData.append("jobDescription", jobDescription);

        try {
            button.disabled = true;
            button.textContent = "Analysing...";
            message.textContent = "";

            const csrfToken = await getCsrfToken();

            if (!csrfToken) {
                throw new Error("CSRF token not found");
            }

            const response = await fetch(
                API + "/api/resume/upload",
                {
                    method: "POST",
                    credentials: "include",
                    headers: {
                        "X-XSRF-TOKEN": csrfToken
                    },
                    body: formData
                }
            );

            const result = await response.json();

            if (!response.ok) {
                throw new Error(
                    result.message || "Resume analysis failed"
                );
            }

            sessionStorage.setItem(
                "analysisResult",
                JSON.stringify(result)
            );

            window.location.href = "results.html";

        } catch (error) {
            message.textContent = error.message;
        } finally {
            button.disabled = false;
            button.textContent = "Analyze Resume";
        }
    });
}
// PAGE 3: DISPLAY RESULTS

if (document.getElementById("percentage")) {

    const resultData = sessionStorage.getItem("analysisResult");

    if (!resultData) {
        window.location.href = "index.html";
    } else {

        const result = JSON.parse(resultData);

        const matched = result.matchedSkills || [];
        const missing = result.missingSkills || [];
        const suggestions = result.aiSuggestions || [];

        const percentage = Number(result.matchPercentage) || 0;

        const total = matched.length + missing.length;

        // Match percentage
        document.getElementById("percentage").textContent =
            percentage.toFixed(2) + "%";

        // Score circle
        document.getElementById("scoreCircle").style.background =
            `conic-gradient(#20ae70 ${percentage}%, #e8edf2 ${percentage}%)`;

        // Score description
        let description = "Your resume match score";

        if (percentage >= 80) {
            description = "Strong match";
        } else if (percentage >= 50) {
            description = "Moderate match";
        } else {
            description = "Needs improvement";
        }

        document.getElementById("scoreDescription").textContent =
            description;

        // Skill counts
        document.getElementById("matchedCount").textContent =
            matched.length + " skills";

        document.getElementById("missingCount").textContent =
            missing.length + " skills";

        // Progress bars
        const matchedWidth = total === 0
            ? 0 : (matched.length / total) * 100;

        const missingWidth = total === 0
            ? 0 : (missing.length / total) * 100;

        document.getElementById("matchedProgress").style.width =
            matchedWidth + "%";

        document.getElementById("missingProgress").style.width =
            missingWidth + "%";

        // Display list items safely
        function displayList(elementId, items, emptyMessage) {

            const list = document.getElementById(elementId);
            list.innerHTML = "";

            if (items.length === 0) {
                const li = document.createElement("li");
                li.textContent = emptyMessage;
                list.appendChild(li);
                return;
            }

            items.forEach(item => {
                const li = document.createElement("li");
                li.textContent = item;
                list.appendChild(li);
            });
        }

        displayList(
            "matchedSkills",
            matched,
            "No matching skills found"
        );

        displayList(
            "missingSkills",
            missing,
            "No missing skills found"
        );

        displayList(
            "suggestions",
            suggestions,
            "No suggestions available"
        );
    }
}
