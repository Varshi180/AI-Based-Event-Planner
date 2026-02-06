# 🚀 Deploy EventMate to Railway - Step by Step

Follow these exact steps to deploy your EventMate project and get a public URL!

---

## **Step 1: Push Your Code to GitHub** 📤

1. **Create a GitHub repository** (if you haven't already)
   - Go to [github.com](https://github.com)
   - Click "New repository"
   - Name it: `eventmate`
   - Make it Public
   - Click "Create repository"

2. **Push your code to GitHub**
   ```bash
   git init
   git add .
   git commit -m "Initial commit - EventMate project"
   git branch -M main
   git remote add origin https://github.com/YOUR_USERNAME/eventmate.git
   git push -u origin main
   ```

---

## **Step 2: Create Railway Account** 🎫

1. Go to [railway.app](https://railway.app)
2. Click **"Login"** in the top right
3. Click **"Login with GitHub"**
4. Authorize Railway to access your GitHub account
5. You'll get **$5 free credit** every month!

---

## **Step 3: Create New Project** 🆕

1. On Railway dashboard, click **"New Project"**
2. Select **"Deploy from GitHub repo"**
3. Click **"Configure GitHub App"**
4. Select your `eventmate` repository
5. Click **"Deploy Now"**

Railway will start building your project automatically!

---

## **Step 4: Add MySQL Database** 🗄️

1. In your project dashboard, click **"+ New"** button
2. Select **"Database"**
3. Choose **"Add MySQL"**
4. Railway will create a MySQL database instantly!

---

## **Step 5: Configure Environment Variables** ⚙️

1. Click on your **Spring Boot service** (not the database)
2. Go to the **"Variables"** tab
3. Click **"+ New Variable"**
4. Add these variables one by one:

### **Required Variables:**

```
SPRING_PROFILES_ACTIVE
prod
```

```
DATABASE_URL
${{MySQL.MYSQL_URL}}
```

```
DB_USERNAME
${{MySQL.MYSQL_USER}}
```

```
DB_PASSWORD
${{MySQL.MYSQL_PASSWORD}}
```

```
PORT
8080
```

**Note:** The `${{MySQL.MYSQL_URL}}` syntax automatically references your MySQL database!

### **Optional Variables (if you have email configured):**

```
MAIL_USERNAME
your_email@gmail.com
```

```
MAIL_PASSWORD
your_app_password
```

---

## **Step 6: Get Your Public URL** 🌐

1. Click on your **Spring Boot service**
2. Go to **"Settings"** tab
3. Scroll down to **"Networking"** section
4. Click **"Generate Domain"**
5. Railway will give you a URL like: `https://eventmate-production-xxxx.up.railway.app`

**Copy this URL - this is your live website!** 🎉

---

## **Step 7: Wait for Deployment** ⏳

1. Go to **"Deployments"** tab
2. Watch the build logs
3. Wait for the status to show **"SUCCESS"** (takes 3-5 minutes)
4. You'll see: ✅ **"Deployed"**

---

## **Step 8: Test Your Live Website** 🧪

1. Open your Railway URL in a browser
2. You should see your EventMate homepage!
3. Try registering a new user
4. Test the booking flow

**Congratulations! Your project is now live!** 🎊

---

## **Troubleshooting** 🔧

### **Build Failed?**
- Check the build logs in "Deployments" tab
- Make sure `railway.toml` exists in your project root
- Verify your `pom.xml` is correct

### **Database Connection Error?**
- Make sure all environment variables are set correctly
- Check that `${{MySQL.MYSQL_URL}}` references are correct
- Restart the deployment

### **Application Not Starting?**
- Check if PORT is set to 8080
- Verify `application-prod.properties` exists
- Look at the logs for error messages

---

## **Updating Your Deployment** 🔄

Every time you push to GitHub, Railway will automatically redeploy!

```bash
git add .
git commit -m "Updated feature"
git push origin main
```

Railway will detect the changes and redeploy automatically!

---

## **Monitoring Your App** 📊

1. **View Logs:** Click "Deployments" → Select deployment → View logs
2. **Check Metrics:** See CPU, Memory, and Network usage
3. **Database:** Click MySQL service to see connection details

---

## **Cost Management** 💰

- You get **$5 free credit** every month
- Small projects typically use **$3-5/month**
- Monitor usage in "Usage" tab
- Set up billing alerts

---

## **Custom Domain (Optional)** 🌍

1. Buy a domain from Namecheap/GoDaddy
2. In Railway, go to Settings → Networking
3. Click "Custom Domain"
4. Add your domain (e.g., `eventmate.com`)
5. Update DNS records as shown

---

## **Next Steps** ✨

✅ Share your live URL on LinkedIn
✅ Add the URL to your resume
✅ Show it in your portfolio
✅ Share with friends and recruiters!

**Your EventMate project is now accessible to everyone on the internet!** 🌐

---

## **Quick Reference**

- **Railway Dashboard:** https://railway.app/dashboard
- **Your Project:** https://railway.app/project/YOUR_PROJECT_ID
- **Documentation:** https://docs.railway.app
- **Support:** https://help.railway.app

---

**Need help? Check the Railway docs or the build logs for detailed error messages!**
