My submission for Task 10.1D. I utilised my previous submission as a base and then added the new required functionality on top. I utilised this tutorial for implementing the google pay elements: https://developers.google.com/pay/api/android/guides/tutorial#success-activity which was very helpful. 

History was added by creating a new class called HistoryClass which stores the user, questions, and their answeres and can then be recalled to display a user's question answering history. Sharing was added through generating links with profile information which can be detected when the app launches and redirect to a view profile fragment where user data can be recalled and displayed depending on the target user.

Other than that, most things are the same to the previous task. The complete feature list of this program now is as follows:
-Signing up

-Logging in

-Profile page, with displays for total questions answered, total correct questions answered, and total incorrect questions answered

-Options to choose interests for quiz fields (currently functional for choosing interestests, but does not affect quiz content)

-Local data persistence

-Quizzes with multiple choice questions

-Results page to display results on quizzes 

-Local AI powered quiz assistance, including automatic AI powered explanations for why question answers may be right or wrong, and for generating hints to questions

-Integrated payments with Google pay for premium accounts

-User quiz history with questions and answers

-Ability to share and view user profiles with a link. Without purchasing a domain to provide a proper redirect to the app however, this link has to be run through a command unfortunately

-Consistent colouring and theming
