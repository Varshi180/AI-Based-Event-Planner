# 🚀 Quick Start - Deploy in 10 Minutes!

## **What You'll Get**
A live, public URL for your EventMate project that anyone can access!

Example: `https://eventmate-production-abc123.up.railway.app`

---

## **Step 1: Push to GitHub (2 minutes)**

```bash
# Initialize git (if not already done)
git init

# Add all files
git add .

# Commit
git commit -m "Ready for deployment"

# Create main branch
git branch -M main

# Add your GitHub repository
git remote add origin https://github.com/YOUR_USERNAME/eventmate.git

# Push
git push -u origin main
```

---

## **Step 2: Deploy on Railway (5 minutes)**

1. **Go to:** https://railway.app
2. **Click:** "Login with GitHub"
3. **Click:** "New Project"
4. **Select:** "Deploy from GitHub repo"
5. **Choose:** Your `eventmate` repository
6. **Click:** "Deploy Now"

---

## **Step 3: Add Database (1 minute)**

1. **Click:** "+ New" button
2. **Select:** "Database" → "MySQL"
3. **Done!** Database is created

---

## **Step 4: Set Variables (2 minutes)**

Click on your **Spring Boot service** → **Variables** tab → Add these:

| Variable Name | Value |
|--------------|-------|
| `SPRING_PROFILES_ACTIVE` | `prod` |
| `DATABASE_URL` | `${{MySQL.MYSQL_URL}}` |
| `DB_USERNAME` | `${{MySQL.MYSQL_USER}}` |
| `DB_PASSWORD` | `${{MySQL.MYSQL_PASSWORD}}` |
| `PORT` | `8080` |

**Important:** Type exactly as shown, including the `${{}}` syntax!

---

## **Step 5: Get Your URL (30 seconds)**

1. **Click:** Your Spring Boot service
2. **Go to:** Settings → Networking
3. **Click:** "Generate Domain"
4. **Copy:** Your URL!

---

## **Step 6: Wait & Test (3 minutes)**

1. Go to **"Deployments"** tab
2. Wait for **"SUCCESS"** status
3. Open your Railway URL
4. **Your site is LIVE!** 🎉

---

## **That's It!**

Your EventMate is now accessible to everyone on the internet!

**Share your URL:**
- LinkedIn post
- Resume
- Portfolio
- With recruiters

---

## **Need Help?**

Read the detailed guide: `RAILWAY-DEPLOYMENT.md`

Or check Railway docs: https://docs.railway.app

---

**Total Time: ~10 minutes** ⏱️
