<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Md Tasnimul Hasan Zihad — Portfolio</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link
        href="https://fonts.googleapis.com/css2?family=Space+Grotesk:wght@500;600;700&family=Inter:wght@400;500;600;700&family=JetBrains+Mono:wght@400;500;600&display=swap"
        rel="stylesheet">
    <style>
        :root {
            --navy-950: #070c16;
            --navy-900: #0b1220;
            --navy-800: #101b2d;
            --navy-700: #16233a;
            --line: #20304a;
            --cyan: #22d3ee;
            --cyan-dim: #0ea5b7;
            --amber: #f5c065;
            --text: #e9eef5;
            --muted: #8fa3b8;
            --radius: 14px;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        html {
            scroll-behavior: smooth;
        }

        body {
            background: var(--navy-900);
            color: var(--text);
            font-family: 'Inter', sans-serif;
            line-height: 1.6;
            overflow-x: hidden;
        }

        body::before {
            content: "";
            position: fixed;
            inset: 0;
            background-image:
                radial-gradient(circle at 15% 10%, rgba(34, 211, 238, 0.07), transparent 40%),
                radial-gradient(circle at 85% 30%, rgba(245, 192, 101, 0.06), transparent 45%),
                linear-gradient(var(--line) 1px, transparent 1px),
                linear-gradient(90deg, var(--line) 1px, transparent 1px);
            background-size: auto, auto, 64px 64px, 64px 64px;
            opacity: 0.35;
            pointer-events: none;
            z-index: 0;
        }

        .wrap {
            max-width: 1120px;
            margin: 0 auto;
            padding: 0 32px;
            position: relative;
            z-index: 1;
        }

        h1,
        h2,
        h3 {
            font-family: 'Space Grotesk', sans-serif;
            letter-spacing: -0.01em;
        }

        a {
            color: inherit;
            text-decoration: none;
        }

        .mono {
            font-family: 'JetBrains Mono', monospace;
        }

        ::selection {
            background: var(--cyan);
            color: var(--navy-950);
        }

        /* ---------- NAV ---------- */
        nav {
            position: sticky;
            top: 0;
            z-index: 50;
            backdrop-filter: blur(10px);
            background: rgba(7, 12, 22, 0.75);
            border-bottom: 1px solid var(--line);
        }

        nav .wrap {
            display: flex;
            align-items: center;
            justify-content: space-between;
            height: 72px;
        }

        .logo {
            font-family: 'JetBrains Mono', monospace;
            font-weight: 600;
            font-size: 15px;
            color: var(--cyan);
            border: 1px solid var(--line);
            padding: 6px 12px;
            border-radius: 8px;
            letter-spacing: 0.02em;
        }

        .nav-links {
            display: flex;
            gap: 36px;
            list-style: none;
        }

        .nav-links a {
            font-size: 14px;
            color: var(--muted);
            font-weight: 500;
            transition: color .2s;
            position: relative;
        }

        .nav-links a:hover {
            color: var(--text);
        }

        .nav-links a::after {
            content: "";
            position: absolute;
            left: 0;
            bottom: -6px;
            width: 0;
            height: 1px;
            background: var(--cyan);
            transition: width .25s;
        }

        .nav-links a:hover::after {
            width: 100%;
        }

        .nav-cta {
            font-family: 'JetBrains Mono', monospace;
            font-size: 12px;
            color: var(--navy-950);
            background: var(--cyan);
            padding: 9px 16px;
            border-radius: 8px;
            font-weight: 600;
        }

        .menu-btn {
            display: none;
            background: none;
            border: 1px solid var(--line);
            border-radius: 8px;
            padding: 8px 10px;
            color: var(--text);
            cursor: pointer;
        }

        .menu-btn span {
            display: block;
            width: 18px;
            height: 2px;
            background: var(--text);
            margin: 4px 0;
        }

        /* ---------- HERO ---------- */
        .hero {
            padding: 88px 0 96px;
            position: relative;
        }

        .hero .wrap {
            display: grid;
            grid-template-columns: 1.1fr 0.9fr;
            gap: 64px;
            align-items: center;
        }

        .hero-visual {
            display: flex;
            flex-direction: column;
            gap: 24px;
            align-items: center;
        }

        .hero-visual .photo-frame {
            max-width: 200px;
        }

        .hero-visual .terminal {
            width: 100%;
        }

        .status-badge {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            font-family: 'JetBrains Mono', monospace;
            font-size: 12px;
            color: var(--cyan);
            border: 1px solid rgba(34, 211, 238, 0.35);
            background: rgba(34, 211, 238, 0.06);
            padding: 6px 12px;
            border-radius: 999px;
            margin-bottom: 24px;
        }

        .status-dot {
            width: 7px;
            height: 7px;
            border-radius: 50%;
            background: var(--cyan);
            box-shadow: 0 0 0 0 rgba(34, 211, 238, 0.6);
            animation: pulse 2s infinite;
        }

        @keyframes pulse {
            0% {
                box-shadow: 0 0 0 0 rgba(34, 211, 238, 0.55);
            }

            70% {
                box-shadow: 0 0 0 8px rgba(34, 211, 238, 0);
            }

            100% {
                box-shadow: 0 0 0 0 rgba(34, 211, 238, 0);
            }
        }

        .eyebrow {
            font-family: 'JetBrains Mono', monospace;
            font-size: 13px;
            color: var(--muted);
            letter-spacing: 0.06em;
            margin-bottom: 14px;
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .eyebrow::before {
            content: "";
            width: 22px;
            height: 1px;
            background: var(--cyan-dim);
        }

        .hero h1 {
            font-size: clamp(36px, 5.2vw, 58px);
            font-weight: 700;
            line-height: 1.05;
            margin-bottom: 18px;
        }

        .hero h1 span {
            color: var(--cyan);
        }

        .hero p.lead {
            color: var(--muted);
            font-size: 17px;
            max-width: 48ch;
            margin-bottom: 32px;
        }

        .hero-ctas {
            display: flex;
            gap: 14px;
            flex-wrap: wrap;
            margin-bottom: 36px;
        }

        .btn {
            font-family: 'JetBrains Mono', monospace;
            font-size: 13px;
            font-weight: 600;
            padding: 13px 22px;
            border-radius: 9px;
            display: inline-flex;
            align-items: center;
            gap: 8px;
            transition: transform .2s, box-shadow .2s, background .2s;
        }

        .btn-primary {
            background: var(--cyan);
            color: var(--navy-950);
        }

        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 10px 24px rgba(34, 211, 238, 0.25);
        }

        .btn-ghost {
            border: 1px solid var(--line);
            color: var(--text);
        }

        .btn-ghost:hover {
            border-color: var(--cyan-dim);
            transform: translateY(-2px);
        }

        .hero-meta {
            display: flex;
            gap: 28px;
            flex-wrap: wrap;
        }

        .hero-meta div {
            font-size: 13px;
            color: var(--muted);
        }

        .hero-meta strong {
            display: block;
            color: var(--text);
            font-family: 'Space Grotesk', sans-serif;
            font-size: 20px;
            font-weight: 600;
        }

        /* terminal card */
        .terminal {
            background: var(--navy-800);
            border: 1px solid var(--line);
            border-radius: var(--radius);
            overflow: hidden;
            box-shadow: 0 30px 60px rgba(0, 0, 0, 0.35);
        }

        .terminal-bar {
            display: flex;
            align-items: center;
            gap: 8px;
            padding: 12px 16px;
            border-bottom: 1px solid var(--line);
            background: var(--navy-700);
        }

        .dot {
            width: 10px;
            height: 10px;
            border-radius: 50%;
        }

        .dot.r {
            background: #ef6b5b;
        }

        .dot.y {
            background: #f2c14e;
        }

        .dot.g {
            background: #61c454;
        }

        .terminal-title {
            margin-left: 8px;
            font-family: 'JetBrains Mono', monospace;
            font-size: 12px;
            color: var(--muted);
        }

        .terminal-body {
            padding: 22px 20px;
            font-family: 'JetBrains Mono', monospace;
            font-size: 13.5px;
            min-height: 220px;
        }

        .terminal-body .line {
            margin-bottom: 10px;
            color: var(--muted);
            white-space: pre-wrap;
        }

        .terminal-body .prompt {
            color: var(--cyan);
        }

        .terminal-body .out {
            color: var(--text);
        }

        .terminal-body .amber {
            color: var(--amber);
        }

        .cursor {
            display: inline-block;
            width: 7px;
            height: 15px;
            background: var(--cyan);
            vertical-align: middle;
            animation: blink 1s step-end infinite;
        }

        @keyframes blink {
            50% {
                opacity: 0;
            }
        }

        /* photo frame */
        .photo-frame {
            position: relative;
            margin: 0 auto;
            width: 100%;
            max-width: 320px;
            aspect-ratio: 1/1.05;
            border-radius: 18px;
            overflow: hidden;
            background: var(--navy-800);
        }

        .photo-frame img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            display: block;
            filter: saturate(1.02) contrast(1.03);
        }

        .photo-frame::after {
            content: "";
            position: absolute;
            inset: 0;
            background: linear-gradient(180deg, transparent 55%, rgba(7, 12, 22, 0.65) 100%);
        }

        .corner {
            position: absolute;
            width: 26px;
            height: 26px;
            border-color: var(--cyan);
            z-index: 2;
        }

        .corner.tl {
            top: -1px;
            left: -1px;
            border-top: 2px solid var(--cyan);
            border-left: 2px solid var(--cyan);
            border-top-left-radius: 8px;
        }

        .corner.br {
            bottom: -1px;
            right: -1px;
            border-bottom: 2px solid var(--cyan);
            border-right: 2px solid var(--cyan);
            border-bottom-right-radius: 8px;
        }

        /* ---------- SECTIONS SHARED ---------- */
        section {
            padding: 88px 0;
            border-top: 1px solid var(--line);
            position: relative;
        }

        .section-head {
            margin-bottom: 48px;
            max-width: 640px;
        }

        .section-head h2 {
            font-size: clamp(26px, 3.4vw, 36px);
            font-weight: 700;
            margin-top: 10px;
        }

        .section-head p {
            color: var(--muted);
            margin-top: 12px;
            font-size: 15px;
        }

        /* ---------- ABOUT ---------- */
        .about-grid {
            display: grid;
            grid-template-columns: 0.9fr 1.1fr;
            gap: 56px;
            align-items: start;
        }

        .fact-card {
            background: var(--navy-800);
            border: 1px solid var(--line);
            border-radius: var(--radius);
            padding: 22px;
        }

        .fact-row {
            display: flex;
            justify-content: space-between;
            padding: 12px 0;
            border-bottom: 1px dashed var(--line);
            font-size: 14px;
        }

        .fact-row:last-child {
            border-bottom: none;
        }

        .fact-row span:first-child {
            color: var(--muted);
            font-family: 'JetBrains Mono', monospace;
            font-size: 12.5px;
        }

        .fact-row span:last-child {
            text-align: right;
            font-weight: 500;
        }

        .about-text p {
            color: var(--muted);
            margin-bottom: 16px;
            font-size: 15.5px;
        }

        .about-text strong {
            color: var(--text);
        }

        .lang-tags {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
            margin-top: 18px;
        }

        .lang-tag {
            font-family: 'JetBrains Mono', monospace;
            font-size: 12px;
            background: var(--navy-800);
            border: 1px solid var(--line);
            padding: 6px 12px;
            border-radius: 999px;
            color: var(--muted);
        }

        /* ---------- SKILLS ---------- */
        .skill-groups {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 24px;
        }

        .skill-card {
            background: var(--navy-800);
            border: 1px solid var(--line);
            border-radius: var(--radius);
            padding: 24px;
        }

        .skill-card h3 {
            font-family: 'JetBrains Mono', monospace;
            font-size: 13px;
            font-weight: 600;
            color: var(--amber);
            text-transform: uppercase;
            letter-spacing: 0.05em;
            margin-bottom: 16px;
        }

        .tag-row {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
        }

        .tag {
            font-family: 'JetBrains Mono', monospace;
            font-size: 12.5px;
            background: rgba(34, 211, 238, 0.07);
            border: 1px solid rgba(34, 211, 238, 0.25);
            color: var(--cyan);
            padding: 6px 11px;
            border-radius: 6px;
        }

        /* ---------- EXPERIENCE ---------- */
        .timeline {
            position: relative;
            padding-left: 28px;
            border-left: 1px solid var(--line);
        }

        .tl-item {
            position: relative;
            padding-bottom: 44px;
        }

        .tl-item:last-child {
            padding-bottom: 0;
        }

        .tl-item::before {
            content: "";
            position: absolute;
            left: -33px;
            top: 4px;
            width: 10px;
            height: 10px;
            border-radius: 50%;
            background: var(--navy-900);
            border: 2px solid var(--cyan);
        }

        .tl-date {
            font-family: 'JetBrains Mono', monospace;
            font-size: 12px;
            color: var(--cyan);
            margin-bottom: 6px;
            display: block;
        }

        .tl-card {
            background: var(--navy-800);
            border: 1px solid var(--line);
            border-radius: var(--radius);
            padding: 24px 26px;
        }

        .tl-card h3 {
            font-size: 19px;
            font-weight: 600;
            margin-bottom: 4px;
        }

        .tl-card .company {
            font-family: 'JetBrains Mono', monospace;
            font-size: 13px;
            color: var(--muted);
            margin-bottom: 14px;
            display: block;
        }

        .tl-card ul {
            padding-left: 18px;
            color: var(--muted);
            font-size: 14.5px;
        }

        .tl-card li {
            margin-bottom: 6px;
        }

        .tl-card li::marker {
            color: var(--cyan);
        }

        /* ---------- PROJECTS ---------- */
        .project-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 24px;
        }

        .project-card {
            background: var(--navy-800);
            border: 1px solid var(--line);
            border-radius: var(--radius);
            padding: 28px;
            display: flex;
            flex-direction: column;
            height: 100%;
            transition: border-color .2s, transform .2s;
        }

        .project-card:hover {
            border-color: var(--cyan-dim);
            transform: translateY(-4px);
        }

        .project-tag {
            font-family: 'JetBrains Mono', monospace;
            font-size: 11.5px;
            color: var(--amber);
            text-transform: uppercase;
            letter-spacing: 0.05em;
            margin-bottom: 14px;
        }

        .project-card h3 {
            font-size: 20px;
            font-weight: 600;
            margin-bottom: 10px;
        }

        .project-card p {
            color: var(--muted);
            font-size: 14.5px;
            margin-bottom: 18px;
            flex-grow: 1;
        }

        .project-stack {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
            margin-top: auto;
        }

        .stack-chip {
            font-family: 'JetBrains Mono', monospace;
            font-size: 11.5px;
            border: 1px solid var(--line);
            padding: 5px 10px;
            border-radius: 6px;
            color: var(--muted);
        }

        /* ---------- CERTIFICATES ---------- */
        .cert-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 18px;
        }

        .cert-card {
            background: var(--navy-800);
            border: 1px solid var(--line);
            border-radius: 12px;
            padding: 20px 22px;
            display: flex;
            align-items: flex-start;
            gap: 14px;
        }

        .cert-icon {
            width: 38px;
            height: 38px;
            border-radius: 9px;
            flex-shrink: 0;
            background: rgba(245, 192, 101, 0.1);
            border: 1px solid rgba(245, 192, 101, 0.3);
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: 'JetBrains Mono', monospace;
            color: var(--amber);
            font-size: 14px;
            font-weight: 600;
        }

        .cert-card h4 {
            font-size: 15px;
            font-weight: 600;
            margin-bottom: 4px;
        }

        .cert-card span {
            font-size: 13px;
            color: var(--muted);
        }

        .cert-status {
            display: inline-block;
            margin-top: 6px;
            font-family: 'JetBrains Mono', monospace;
            font-size: 11px;
            padding: 3px 9px;
            border-radius: 999px;
        }

        .cert-status.done {
            color: #61c454;
            background: rgba(97, 196, 84, 0.1);
            border: 1px solid rgba(97, 196, 84, 0.3);
        }

        .cert-status.progress {
            color: var(--cyan);
            background: rgba(34, 211, 238, 0.08);
            border: 1px solid rgba(34, 211, 238, 0.3);
        }

        /* ---------- CONTACT ---------- */
        .contact-box {
            background: linear-gradient(135deg, var(--navy-800), var(--navy-700));
            border: 1px solid var(--line);
            border-radius: 20px;
            padding: 56px;
            text-align: center;
            position: relative;
            overflow: hidden;
        }

        .contact-box::before {
            content: "";
            position: absolute;
            top: -60px;
            right: -60px;
            width: 220px;
            height: 220px;
            background: radial-gradient(circle, rgba(34, 211, 238, 0.15), transparent 70%);
        }

        .contact-box h2 {
            font-size: clamp(26px, 4vw, 38px);
            margin-bottom: 14px;
        }

        .contact-box p {
            color: var(--muted);
            max-width: 46ch;
            margin: 0 auto 30px;
        }

        .contact-links {
            display: flex;
            gap: 16px;
            justify-content: center;
            flex-wrap: wrap;
        }

        footer {
            padding: 32px 0;
            text-align: center;
            font-family: 'JetBrains Mono', monospace;
            font-size: 12.5px;
            color: var(--muted);
            border-top: 1px solid var(--line);
        }

        /* ---------- RESPONSIVE ---------- */
        @media (max-width:860px) {

            .nav-links,
            .nav-cta {
                display: none;
            }

            .menu-btn {
                display: block;
            }

            .hero .wrap {
                grid-template-columns: 1fr;
                gap: 48px;
            }

            .hero-visual .photo-frame {
                max-width: 180px;
            }

            .about-grid {
                grid-template-columns: 1fr;
                gap: 32px;
            }

            .skill-groups {
                grid-template-columns: 1fr;
            }

            .project-grid {
                grid-template-columns: 1fr;
            }

            .cert-grid {
                grid-template-columns: 1fr;
            }

            .contact-box {
                padding: 36px 24px;
            }

            .wrap {
                padding: 0 22px;
            }
        }

        @media (prefers-reduced-motion: reduce) {
            * {
                animation: none !important;
                transition: none !important;
            }
        }
    </style>
</head>

<body>

    <nav>
        <div class="wrap">
            <a href="#top" class="logo">ZH_</a>
            <ul class="nav-links">
                <li><a href="#about">About</a></li>
                <li><a href="#skills">Skills</a></li>
                <li><a href="#experience">Experience</a></li>
                <li><a href="#projects">Projects</a></li>
                <li><a href="#certificates">Certificates</a></li>
            </ul>
            <a href="#contact" class="nav-cta">Contact</a>
            <button class="menu-btn" id="menuBtn"
                aria-label="Toggle menu"><span></span><span></span><span></span></button>
        </div>
    </nav>

    <header class="hero" id="top">
        <div class="wrap">
            <div>
                <div class="status-badge"><span class="status-dot"></span>Open to remote roles &amp; internships</div>
                <div class="eyebrow">SOFTWARE ENGINEERING STUDENT</div>
                <h1>Md Tasnimul Hasan<br><span>Zihad</span></h1>
                <p class="lead">I build things for the web and I'm teaching myself to build things that learn. Currently
                    interning, always researching, occasionally chasing a mystery on camera.</p>
                <div class="hero-ctas">
                    <a href="#projects" class="btn btn-primary">View my work →</a>
                    <a href="#contact" class="btn btn-ghost">Get in touch</a>
                </div>
                <div class="hero-meta">
                    <div><strong>BS SE</strong>COMSATS University</div>
                    <div><strong>5</strong>Languages spoken</div>
                </div>
            </div>
            <div class="hero-visual">
                <div class="photo-frame">
                    <span class="corner tl"></span>
                    <span class="corner br"></span>
                    <img src="data:image/jpeg;base64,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"
                        alt="Md Tasnimul Hasan Zihad">
                </div>
                <div class="terminal">
                    <div class="terminal-bar">
                        <span class="dot r"></span><span class="dot y"></span><span class="dot g"></span>
                        <span class="terminal-title">zihad.sh</span>
                    </div>
                    <div class="terminal-body" id="termBody"></div>
                </div>
            </div>
        </div>
    </header>

    <section id="about">
        <div class="wrap about-grid">
            <div class="fact-card">
                <div class="fact-row"><span>ROLE</span><span>Software Engineering Student</span></div>
                <div class="fact-row"><span>EDUCATION</span><span>BS SE, COMSATS University, Islamabad</span></div>
                <div class="fact-row"><span>PRIOR</span><span>HSC, Cumilla Govt. College</span></div>
                <div class="fact-row"><span>FOCUS</span><span>Web Development, Machine Learning</span></div>
                <div class="fact-row"><span>STATUS</span><span>Interning · Open to remote work</span></div>
                <div class="lang-tags">
                    <span class="lang-tag">English</span>
                    <span class="lang-tag">Bangla</span>
                    <span class="lang-tag">Urdu</span>
                    <span class="lang-tag">Hindi</span>
                    <span class="lang-tag">Chinese (HSK-1)</span>
                </div>
            </div>
            <div class="about-text">
                <div class="eyebrow">ABOUT</div>
                <h2 style="font-size:28px;margin-bottom:18px;">A little about how I work</h2>
                <p>I'm a <strong>BS Software Engineering</strong> student at COMSATS University, Islamabad, with a
                    foundation in <strong>Java and Python</strong> and a habit of picking things apart until I
                    understand how they work — from logic flow tools like Raptor to the fundamentals of the Microsoft
                    Office suite.</p>
                <p>Right now I'm splitting my time between internships in <strong>web development</strong> and
                    <strong>machine learning</strong>, sharpening my HTML/CSS and Python skills on real tasks, and
                    actively looking for a <strong>remote role</strong> where I can keep growing.
                </p>
                <p>Outside of coursework, I run a small research-driven YouTube channel, and I've built a scam-detection
                    concept, <strong>ScamShield PK</strong>, during a buildathon — proof that I like turning curiosity
                    into something shippable.</p>
            </div>
        </div>
    </section>

    <section id="skills">
        <div class="wrap">
            <div class="section-head">
                <div class="eyebrow">SKILLS</div>
                <h2>What I work with</h2>
                <p>Still early in the journey on some of these, further along on others — I learn by building.</p>
            </div>
            <div class="skill-groups">
                <div class="skill-card">
                    <h3>Programming &amp; Tech</h3>
                    <div class="tag-row">
                        <span class="tag">Java</span>
                        <span class="tag">Python</span>
                        <span class="tag">HTML</span>
                        <span class="tag">CSS</span>
                        <span class="tag">Raptor</span>
                        <span class="tag">Machine Learning (learning)</span>
                    </div>
                </div>
                <div class="skill-card">
                    <h3>Tools &amp; Software</h3>
                    <div class="tag-row">
                        <span class="tag">Git</span>
                        <span class="tag">Microsoft Excel</span>
                        <span class="tag">PowerPoint</span>
                        <span class="tag">Word</span>
                        <span class="tag">Replit</span>
                    </div>
                </div>
                <div class="skill-card">
                    <h3>Core Competencies</h3>
                    <div class="tag-row">
                        <span class="tag">Research &amp; Analysis</span>
                        <span class="tag">Content Creation</span>
                        <span class="tag">Problem Solving</span>
                        <span class="tag">Adaptability</span>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <section id="experience">
        <div class="wrap">
            <div class="section-head">
                <div class="eyebrow">EXPERIENCE</div>
                <h2>Where I've been working</h2>
                <p>Three internships, three different angles on building software.</p>
            </div>
            <div class="timeline">
                <div class="tl-item">
                    <span class="tl-date">2026 — Present</span>
                    <div class="tl-card">
                        <h3>Web Development Intern</h3>
                        <span class="company">Codveda Technology</span>
                        <ul>
                            <li>Building web development tasks across a structured, multi-level internship program.</li>
                            <li>Practicing HTML, CSS and layout/design fundamentals on real deliverables.</li>
                            <li>Documenting and sharing project progress as part of the program's completion process.
                            </li>
                        </ul>
                    </div>
                </div>
                <div class="tl-item">
                    <span class="tl-date">2026 — Present</span>
                    <div class="tl-card">
                        <h3>Machine Learning Intern</h3>
                        <span class="company">Codveda Technology</span>
                        <ul>
                            <li>Working through applied machine learning tasks alongside the web development track.</li>
                            <li>Building foundational understanding of ML concepts and workflows through hands-on tasks.
                            </li>
                            <li>Contributing to project documentation and internship deliverables.</li>
                        </ul>
                    </div>
                </div>
                <div class="tl-item">
                    <span class="tl-date">2026 — Present</span>
                    <div class="tl-card">
                        <h3>Web Development · Machine Learning · Python Development Intern</h3>
                        <span class="company">Auspify</span>
                        <ul>
                            <li>Working across three tracks — web development, machine learning, and Python development.
                            </li>
                            <li>Applying Python fundamentals to practical development and ML-adjacent tasks.</li>
                            <li>Gaining cross-functional experience by contributing to different parts of the stack.
                            </li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <section id="projects">
        <div class="wrap">
            <div class="section-head">
                <div class="eyebrow">FEATURED PROJECTS</div>
                <h2>Things I've built</h2>
            </div>
            <div class="project-grid">
                <div class="project-card">
                    <span class="project-tag">Buildathon Project</span>
                    <h3>ScamShield PK</h3>
                    <p>A scam-detection concept built during a buildathon, aimed at helping people in Pakistan spot and
                        avoid common online scams before they lose money.</p>
                    <div class="project-stack">
                        <span class="stack-chip">Replit</span>
                        <span class="stack-chip">Python</span>
                        <span class="stack-chip">Buildathon</span>
                    </div>
                </div>
                <div class="project-card">
                    <span class="project-tag">Content &amp; Research</span>
                    <h3>"Unseen to All" — YouTube Channel</h3>
                    <p>Founder and content researcher for a channel covering mysterious and research-heavy topics —
                        end-to-end research, scripting and analysis behind every video.</p>
                    <div class="project-stack">
                        <span class="stack-chip">Research</span>
                        <span class="stack-chip">Scripting</span>
                        <span class="stack-chip">YouTube</span>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <section id="certificates">
        <div class="wrap">
            <div class="section-head">
                <div class="eyebrow">CERTIFICATES &amp; ACHIEVEMENTS</div>
                <h2>Credentials &amp; recognition</h2>
            </div>
            <div class="cert-grid">
                <div class="cert-card">
                    <div class="cert-icon">Du</div>
                    <div>
                        <h4>Duolingo English Test</h4>
                        <span>Score: 105 / 160</span><br>
                        <span class="cert-status done">Completed</span>
                    </div>
                </div>
                <div class="cert-card">
                    <div class="cert-icon">Py</div>
                    <div>
                        <h4>Python Developer Course</h4>
                        <span>Full course completion</span><br>
                        <span class="cert-status done">Completed</span>
                    </div>
                </div>
                <div class="cert-card">
                    <div class="cert-icon">FS</div>
                    <div>
                        <h4>FDE-Minded Full Stack Engineering Course</h4>
                        <span>In progress</span><br>
                        <span class="cert-status progress">Pursuing</span>
                    </div>
                </div>
                <div class="cert-card">
                    <div class="cert-icon">Sc</div>
                    <div>
                        <h4>Allama Iqbal Scholarship</h4>
                        <span>Bangladesh–Pakistan Knowledge Corridor</span><br>
                        <span class="cert-status done">Fully Funded Scholar</span>
                    </div>
                </div>
                <div class="cert-card">
                    <div class="cert-icon">Nj</div>
                    <div>
                        <h4>Njtech Freshman Scholarship</h4>
                        <span>Nanjing Tech University, Sept 2025 Intake</span><br>
                        <span class="cert-status done">Awardee</span>
                    </div>
                </div>
                <div class="cert-card">
                    <div class="cert-icon">Ev</div>
                    <div>
                        <h4>Webinars &amp; Hackathons</h4>
                        <span>Nestlé NesDrive Webinar 2026, Google Cloud AI Seekho Hackathon 2026, LinkedIn Professional
                            Networking Seminar — and counting. I regularly participate in webinars &amp; hackathons,
                            with many more ahead throughout my degree.</span><br>
                        <span class="cert-status progress">Ongoing</span>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <section id="contact">
        <div class="wrap">
            <div class="contact-box">
                <div class="eyebrow" style="justify-content:center;">CONTACT</div>
                <h2>Let's build something together</h2>
                <p>Currently interning, always learning, and actively looking for remote opportunities in web
                    development and machine learning. Feel free to reach out.</p>
                <div class="contact-links">
                    <a href="mailto:mthzihad369@gmail.com" class="btn btn-primary">Email me →</a>
                    <a href="https://wa.me/8801743745579" target="_blank" class="btn btn-ghost">WhatsApp</a>
                    <a href="https://www.linkedin.com/in/md-tasnimul-hasan-zihad-1a9b5339b" target="_blank" class="btn btn-ghost">LinkedIn</a>
                    <a href="https://github.com/mthzihad369" target="_blank" class="btn btn-ghost">GitHub</a>
                </div>
            </div>
        </div>
    </section>

    <footer>
        <div class="wrap">© 2026 Md Tasnimul Hasan Zihad — built line by line.</div>
    </footer>

    <script>
        // mobile menu toggle
        const menuBtn = document.getElementById('menuBtn');
        const navLinks = document.querySelector('.nav-links');
        const navCta = document.querySelector('.nav-cta');
        menuBtn.addEventListener('click', () => {
            const open = navLinks.style.display === 'flex';
            navLinks.style.display = open ? 'none' : 'flex';
            navCta.style.display = open ? 'none' : 'inline-flex';
            if (!open) {
                navLinks.style.flexDirection = 'column';
                navLinks.style.position = 'absolute';
                navLinks.style.top = '72px';
                navLinks.style.left = '0';
                navLinks.style.right = '0';
                navLinks.style.background = 'var(--navy-900)';
                navLinks.style.padding = '24px 22px';
                navLinks.style.gap = '18px';
                navLinks.style.borderBottom = '1px solid var(--line)';
                navCta.style.margin = '0 22px 20px';
            }
        });

        // terminal typing effect
        const lines = [
            { text: "> whoami", cls: "prompt", pause: 400 },
            { text: "Md Tasnimul Hasan Zihad", cls: "out", pause: 500 },
            { text: "> role", cls: "prompt", pause: 300 },
            { text: "BS Software Engineering student @ COMSATS", cls: "out", pause: 500 },
            { text: "> currently", cls: "prompt", pause: 300 },
            { text: "Web Dev + ML Intern · building ScamShield PK", cls: "amber", pause: 500 },
            { text: "> status --remote", cls: "prompt", pause: 300 },
            { text: "seeking remote opportunities ✓", cls: "out", pause: 0 },
        ];
        const body = document.getElementById('termBody');

        function typeLine(el, text, speed, cb) {
            let i = 0;
            const span = document.createElement('span');
            span.className = 'line';
            el.appendChild(span);
            const iv = setInterval(() => {
                span.textContent = text.slice(0, i + 1);
                i++;
                if (i >= text.length) {
                    clearInterval(iv);
                    cb && cb(span);
                }
            }, speed);
        }

        function runTerminal() {
            if (!body) return;
            body.innerHTML = '';
            let idx = 0;
            function next() {
                if (idx >= lines.length) {
                    const cursorLine = document.createElement('span');
                    cursorLine.className = 'line';
                    cursorLine.innerHTML = '<span class="cursor"></span>';
                    body.appendChild(cursorLine);
                    return;
                }
                const l = lines[idx];
                typeLine(body, l.text, 28, (span) => {
                    span.classList.add(l.cls);
                    idx++;
                    setTimeout(next, l.pause);
                });
            }
            next();
        }
        window.addEventListener('DOMContentLoaded', runTerminal);
    </script>

</body>

</html>