function checkAQI() {
  const city = document.getElementById("cityInput").value;
  const resultDiv = document.getElementById("result");

  if (!city) {
    resultDiv.innerHTML = "Please enter a city name.";
    return;
  }

  const aqi = Math.floor(Math.random() * 301); // Mock AQI between 0–300
  let quality = "";

  if (aqi <= 50) quality = "Good";
  else if (aqi <= 100) quality = "Moderate";
  else if (aqi <= 150) quality = "Unhealthy for Sensitive Groups";
  else if (aqi <= 200) quality = "Unhealthy";
  else quality = "Very Unhealthy";

  resultDiv.innerHTML = `
    <strong>${city}</strong><br>
    Estimated AQI: <strong>${aqi}</strong><br>
    Air Quality: <strong>${quality}</strong>
  `;
}