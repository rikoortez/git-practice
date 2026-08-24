# I am learning to use git!

# Things I learned so far
## The GitHub flow 

git clone
- clone/copy the repo on GitHub


git checkout -b newbranch
- creates a new branch
- does not affect main branch
- git switch branchname (switch branches)


git switch -c branchname
- modern: create new and switches to that new branch


git switch branchname
- switch to existing branchname


git add .
- puts files on cwd on staging area, ready for commit
- git add hello.md (specific file)


git commit -m "message"
- saves changes of branch
- not yet merging with main branch


git push -u origin branchname
- push first time into GitHub
- git push (used after setting the upstream relation already)


open a PR
- pull request
- if accepted, merges things with main branch
- NOTE: local repo not updated
    - git switch main -> git pull (pull branch into main)
    - git branch -d branchname (delete branched already merged with main)


merge PR & delete branch
- git switch main (switch current branch to main)
- git pull (updates main branch from GitHub repo)
- git branch -d branchname (delete branch)
    - d - safe deletion
    - D - force deletion
- git push origin --delete branchname (delete remote branch)
- git merge branchname (merge branchname to current branch)

    
git show / git log / git status
- log: commit history, commit hash, author, date, commit message
- show: details of commit
- status: show current working directory, staging area, current branch, modified files, staged files, untracked files


git fetch / pull
- fetch doesnt merge latest changes on current branch
- pull merge latest changes