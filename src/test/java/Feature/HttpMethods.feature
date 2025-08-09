Feature:Combined github details
Scenario:Get a repo in github
Given baseurl is already set
When set the get pathparams "<owner>","<repo>"
And perform get operation with "<endpoint>"
Then the response for get is 200

Examples:

|owner|repo|endpoint|
|amitthomasgeorge|spiderman|/repos/{owner}/{repo}|

Scenario:update a repo in github
Given baseurl is already set
When set the patch pathparams "<owner>","<repo>"
And set the patch authentication
And perform patch operation with "<endpoint>"
Then the response for patch is 200

Examples:

|owner|repo|endpoint|
|amitthomasgeorge|spiderman|/repos/{owner}/{repo}|

Scenario:delete a repo in github
Given baseurl is already set
When set the authentication
And set the pathparams "<owner>","<repo>"
And perform delete operation with "<endpoint>"
Then the response is 204

Examples:

|owner|repo|endpoint|
|amitthomasgeorge|spiderman|/repos/{owner}/{repo}|


Scenario:post a repo in github
Given baseurl is already set
When set the post authentication
And set the body for post
And perform post operation with "<endpoint>"
Then the response for post is 201

Examples:

|endpoint|
|/user/repos|