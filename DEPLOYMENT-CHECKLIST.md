# ✅ Railway Deployment Checklist

Use this checklist to ensure smooth deployment!

## **Before You Start**

- [ ] Your project builds successfully locally
  ```bash
  ./mvnw clean package
  ```

- [ ] All files are committed to Git
  ```bash
  git status
  ```

- [ ] You have a GitHub account

- [ ] You have these files in your project:
  - [ ] `railway.toml`
  - [ ] `src/main/resources/application-prod.properties`
  - [ ] `pom.xml`

---

## **Deployment Steps**

### **1. GitHub Setup**
- [ ] Created GitHub repository named `eventmate`
- [ ] Pushed all code to GitHub
- [ ] Repository is Public (so Railway can access it)

### **2. Railway Account**
- [ ] Created account at railway.app
- [ ] Logged in with GitHub
- [ ] Verified $5 free credit is available

### **3. Project Creation**
- [ ] Clicked "New Project"
- [ ] Selected "Deploy from GitHub repo"
- [ ] Connected `eventmate` repository
- [ ] Build started automatically

### **4. Database Setup**
- [ ] Clicked "+ New" in project
- [ ] Added MySQL database
- [ ] Database is running (green status)

### **5. Environment Variables**
Set these in your Spring Boot service (not database):

- [ ] `SPRING_PROFILES_ACTIVE` = `prod`
- [ ] `DATABASE_URL` = `${{MySQL.MYSQL_URL}}`
- [ ] `DB_USERNAME` = `${{MySQL.MYSQL_USER}}`
- [ ] `DB_PASSWORD` = `${{MySQL.MYSQL_PASSWORD}}`
- [ ] `PORT` = `8080`

Optional (if using email):
- [ ] `MAIL_USERNAME` = your email
- [ ] `MAIL_PASSWORD` = your app password

### **6. Generate Public URL**
- [ ] Went to Settings → Networking
- [ ] Clicked "Generate Domain"
- [ ] Copied the URL

### **7. Deployment Complete**
- [ ] Build status shows "SUCCESS"
- [ ] Deployment status shows "DEPLOYED"
- [ ] No errors in logs

### **8. Testing**
- [ ] Opened Railway URL in browser
- [ ] Homepage loads correctly
- [ ] Can register new user
- [ ] Can login successfully
- [ ] Can create event booking

---

## **Your Live URLs**

**Railway Dashboard:** https://railway.app/dashboard

**Your Project URL:** (paste here after generation)
```
https://eventmate-production-xxxx.up.railway.app
```

**GitHub Repository:** (paste your repo URL)
```
https://github.com/YOUR_USERNAME/eventmate
```

---

## **Common Issues & Solutions**

### ❌ Build Failed
**Solution:** Check build logs, ensure `pom.xml` is correct

### ❌ Database Connection Error
**Solution:** Verify environment variables use `${{MySQL.MYSQL_URL}}` syntax

### ❌ Port Already in Use
**Solution:** Make sure `PORT` variable is set to `8080`

### ❌ Application Crashes on Start
**Solution:** Check logs for errors, verify `application-prod.properties` exists

---

## **After Deployment**

- [ ] Shared URL on LinkedIn
- [ ] Added URL to resume
- [ ] Tested all features work
- [ ] Monitored usage in Railway dashboard

---

**Congratulations! Your EventMate is now live! 🎉**
