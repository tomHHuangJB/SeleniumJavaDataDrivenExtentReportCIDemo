# Introduction

This repo demos the follow:

Java, Selenium, TestNG, Log4j, ExtendReport, Jenkins and git.

# local Jenkins setup

download .war file from https://www.jenkins.io/download/.
check you java is installed:
java -version
run jenkins on you desired port, 8080 if not specified:

java -jar jenkins.war --httpPort=8282

take note of the admin password for later steps
[LF]> Jenkins initial setup is required. An admin user has been created and a password generated.
[LF]> Please use the following password to proceed to installation:
[LF]>
[LF]> 78e43021a34b470facb403e4ca633131
[LF]>
[LF]> This may also be found at: /Users/tomhuang/.jenkins/secrets/initialAdminPassword

in browser, access the Jenkins UI:
http://localhost:8282
copy admin password: 78e43021a34b470facb403e4ca633131

navigate to manage Jenkins/plugins, install/enable maven integrations, testng results, at available plugins,
git should already be installed.

at manage Jenkins  > tools

Add JDK select the one you have > Install automatically, if not find and set you java home of existing one.

same for git and mvn.

verify works for jenkins:

New Item > Verify_Java_Maven_Git > Freestyle project, at Build steps, add build step:

echo "Java version: "
java -version
echo "Maven version: "
mvn --version
echo "git version: "
git --version

save and run the job, check output at console.

For Selenium project, create another Freestyle Jenkins project. e.g.: Selinum Java CI
At detail of your new job:
Source Code Management > git
give you public github repo http url
trigger: Poll SCM, schedule H/2 * * * * , let it check every 2 minutes, build if there's change.
Maven, set version and goals: clean test.
post action:
Post-build Actions: Public testNG Results, then add archive the artifacts target/surefire-reports/*.html
