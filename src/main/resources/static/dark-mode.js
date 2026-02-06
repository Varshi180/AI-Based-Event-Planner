// Dark Mode Toggle Functionality
(function() {
    // Check for saved theme preference or default to light mode
    const currentTheme = localStorage.getItem('theme') || 'light';
    document.documentElement.setAttribute('data-theme', currentTheme);
    
    // Create toggle button
    function createDarkModeToggle() {
        const toggle = document.createElement('button');
        toggle.id = 'darkModeToggle';
        toggle.innerHTML = currentTheme === 'dark' ? '☀️' : '🌙';
        toggle.style.cssText = `
            position: fixed;
            bottom: 30px;
            right: 30px;
            width: 60px;
            height: 60px;
            border-radius: 50%;
            border: none;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            font-size: 24px;
            cursor: pointer;
            box-shadow: 0 4px 15px rgba(0,0,0,0.3);
            z-index: 1000;
            transition: all 0.3s ease;
        `;
        
        toggle.addEventListener('mouseenter', function() {
            this.style.transform = 'scale(1.1)';
        });
        
        toggle.addEventListener('mouseleave', function() {
            this.style.transform = 'scale(1)';
        });
        
        toggle.addEventListener('click', function() {
            const currentTheme = document.documentElement.getAttribute('data-theme');
            const newTheme = currentTheme === 'dark' ? 'light' : 'dark';
            
            document.documentElement.setAttribute('data-theme', newTheme);
            localStorage.setItem('theme', newTheme);
            this.innerHTML = newTheme === 'dark' ? '☀️' : '🌙';
        });
        
        document.body.appendChild(toggle);
    }
    
    // Wait for DOM to load
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', createDarkModeToggle);
    } else {
        createDarkModeToggle();
    }
    
    // Add dark mode CSS
    const style = document.createElement('style');
    style.textContent = `
        :root {
            --bg-primary: #ffffff;
            --bg-secondary: #f5f6fa;
            --text-primary: #333333;
            --text-secondary: #666666;
            --border-color: #e0e0e0;
            --card-bg: #ffffff;
            --shadow: rgba(0,0,0,0.1);
        }
        
        [data-theme="dark"] {
            --bg-primary: #1a1a2e;
            --bg-secondary: #16213e;
            --text-primary: #eaeaea;
            --text-secondary: #b0b0b0;
            --border-color: #2d3748;
            --card-bg: #0f3460;
            --shadow: rgba(0,0,0,0.5);
        }
        
        body {
            background-color: var(--bg-secondary) !important;
            color: var(--text-primary) !important;
            transition: background-color 0.3s ease, color 0.3s ease;
        }
        
        [data-theme="dark"] .navbar,
        [data-theme="dark"] .chat-header {
            background: linear-gradient(135deg, #0f3460 0%, #16213e 100%) !important;
        }
        
        [data-theme="dark"] .sidebar-nav {
            background: #0f3460 !important;
        }
        
        [data-theme="dark"] .section,
        [data-theme="dark"] .form-card,
        [data-theme="dark"] .chart-card,
        [data-theme="dark"] .stat-card,
        [data-theme="dark"] .review-card,
        [data-theme="dark"] .cta-section,
        [data-theme="dark"] table,
        [data-theme="dark"] .message.received .message-bubble {
            background-color: var(--card-bg) !important;
            color: var(--text-primary) !important;
            border-color: var(--border-color) !important;
        }
        
        [data-theme="dark"] th {
            background: #16213e !important;
        }
        
        [data-theme="dark"] td,
        [data-theme="dark"] th,
        [data-theme="dark"] input,
        [data-theme="dark"] select,
        [data-theme="dark"] textarea {
            border-color: var(--border-color) !important;
            color: var(--text-primary) !important;
        }
        
        [data-theme="dark"] input,
        [data-theme="dark"] select,
        [data-theme="dark"] textarea {
            background-color: var(--bg-secondary) !important;
        }
        
        [data-theme="dark"] .messages-container {
            background: var(--bg-secondary) !important;
        }
        
        [data-theme="dark"] h1,
        [data-theme="dark"] h2,
        [data-theme="dark"] h3,
        [data-theme="dark"] h4,
        [data-theme="dark"] p,
        [data-theme="dark"] label,
        [data-theme="dark"] .reviewer-name,
        [data-theme="dark"] .stat-card .value {
            color: var(--text-primary) !important;
        }
        
        [data-theme="dark"] .event-name,
        [data-theme="dark"] .reviewer-details,
        [data-theme="dark"] .stat-card h3 {
            color: var(--text-secondary) !important;
        }
    `;
    document.head.appendChild(style);
})();
