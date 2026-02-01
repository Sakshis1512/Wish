package com.wish.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BirthdayController {

	@GetMapping("/happy-birthday")
	public String wish() {
	    return """
	<!DOCTYPE html>
	<html lang="en">
	<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>For You ❤️</title>

	<style>
	body {
	    margin: 0;
	    min-height: 100vh;
	    background: linear-gradient(135deg, #ff758c, #ff7eb3);
	    font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
	    display: flex;
	    align-items: center;
	    justify-content: center;
	    color: #444;
	}

	/* Intro Screen */
	.intro {
	    text-align: center;
	    color: white;
	}

	.intro h1 {
	    font-size: 2rem;
	    margin-bottom: 20px;
	}

	.open-btn {
	    background: white;
	    color: #ff4d6d;
	    border: none;
	    padding: 14px 26px;
	    font-size: 1rem;
	    border-radius: 30px;
	    cursor: pointer;
	    box-shadow: 0 8px 20px rgba(0,0,0,0.25);
	}

	/* Card */
	.card {
	    display: none;
	    background: white;
	    padding: 24px;
	    border-radius: 22px;
	    max-width: 340px;
	    text-align: center;
	    box-shadow: 0 12px 30px rgba(0,0,0,0.25);
	}

	h2 {
	    color: #ff4d6d;
	}

	.heart {
	    font-size: 2.5rem;
	    animation: beat 1s infinite;
	}

	@keyframes beat {
	    0% { transform: scale(1); }
	    50% { transform: scale(1.3); }
	    100% { transform: scale(1); }
	}

	.gallery {
	    display: flex;
	    gap: 10px;
	    overflow-x: auto;
	    margin: 12px 0;
	}

.hero-img {
    width: 100%;
    max-width: 260px;
    border-radius: 18px;
    margin: 16px auto;
    display: block;
    object-fit: contain;   /* ✅ NO cropping */
    box-shadow: 0 8px 20px rgba(0,0,0,0.2);
}

	.typing {
	    min-height: 80px;
	    font-size: 0.95rem;
	    line-height: 1.5;
	}

	/* Confetti */
	.confetti {
	    position: fixed;
	    width: 8px;
	    height: 8px;
	    top: -10px;
	    animation: fall linear infinite;
	}

	@keyframes fall {
	    to { transform: translateY(110vh) rotate(360deg); }
	}
	</style>
	</head>

	<body>

	<audio id="music" loop>
	  <source src="/music.mp3" type="audio/mpeg">
	</audio>

	<!-- INTRO -->
	<div class="intro" id="intro">
	    <h1>Hey Love ❤️</h1>
	    <p>I made something special for you…</p>
	    <button class="open-btn" onclick="openSurprise()">Open My Surprise 🎁</button>
	</div>

	<!-- CARD -->
	<div class="card" id="card">
	    <h2>🎂 Happy Birthday Shantanu</h2>
	    <div class="heart">❤️</div>

	    <div class="typing" id="typing"></div>
<img 
   src="/img1.jpg"
   class="hero-img"
   onclick="window.open(this.src)"
   alt="Us ❤️">


	    <p><b>Forever yours 💕</b></p>
	    <p>— Your Sarkar 😘</p>
	</div>

	<script>
	function openSurprise() {
	    document.getElementById("intro").style.display = "none";
	    document.getElementById("card").style.display = "block";
	    document.getElementById("music").play();

	    startConfetti();
	    typeMessage();
	}

	function typeMessage() {
	    const text = "You are my favorite person, my safe place, and the best thing that ever happened to me. I am so grateful to have you in my life. ❤️";
	    let i = 0;
	    const target = document.getElementById("typing");
	    const interval = setInterval(() => {
	        target.innerHTML += text.charAt(i);
	        i++;
	        if (i >= text.length) clearInterval(interval);
	    }, 40);
	}

	function startConfetti() {
	    for (let i = 0; i < 60; i++) {
	        const c = document.createElement("div");
	        c.className = "confetti";
	        c.style.left = Math.random() * 100 + "vw";
	        c.style.animationDuration = (Math.random() * 3 + 3) + "s";
	        c.style.backgroundColor =
	            ["#ff4d6d","#ffd166","#06d6a0","#4dabf7"][Math.floor(Math.random()*4)];
	        document.body.appendChild(c);
	    }
	}
	</script>

	</body>
	</html>
	""";
	}

}
