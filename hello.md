# I am learning to use git!

# Things I learned so far
## The GitHub flow 

git clone
- clone/copy the repo on GitHub


git chekcout -b newbranch
- creates a new branch
- does not affect main branch
- git switch branchname (switch branches)


git add .
- puts current file on staging area, ready for commit


git commit -m "message"
- saves changes of branch
- not yet merging with main branch


git push origin branchname
- push branch into GitHub repo


open a PR
- pull request
- if accepted, merges things with main branch
- NOTE: local repo not updated


merge PR & delete branch
- git switch main (switch current branch to main)
- git pull (updates main branch from GitHub repo)


git show / git log
- shows merges, PR, author, date, etc.