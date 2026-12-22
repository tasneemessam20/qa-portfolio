# End-to-end test cases: asset to closed maintenance order

These test cases were written for a training web application used for facility maintenance: a company records its **assets**, staff report **faults** on those assets, a fault is turned into a **maintenance order**, and the order is worked on and **closed**.

The system is described here in words only. All names, branches, assets and people in this document are fictional examples. No company data, screenshots or internal links are included.

Scope: the main business flow (asset → fault → maintenance order → closed), plus the validation and access rules around it.

| Field | Meaning |
| --- | --- |
| Priority | How early the case should run in a regression pass |
| Precondition | State the system must be in before step 1 |

---

## TC-01 — Log in with a valid account

**Priority:** High
**Precondition:** A user account exists and is active.

**Steps**
1. Open the application's login page.
2. Enter a valid email and password.
3. Submit the form.

**Expected result**
The user is signed in and lands on the main dashboard. The dashboard shows the modules the account has access to.

---

## TC-02 — Log in with a wrong password

**Priority:** High
**Precondition:** A user account exists.

**Steps**
1. Open the login page.
2. Enter a valid email with an incorrect password.
3. Submit the form.

**Expected result**
The user stays on the login page. An error message says the email or password is incorrect. No session is created.

---

## TC-03 — Create a new asset through the three-step form

**Priority:** High
**Precondition:** Signed in as a user who can add assets. At least one branch and one asset category exist.

**Steps**
1. Open the assets module and choose "New asset".
2. Step 1: enter the asset name, choose the branch and the category, then continue.
3. Step 2: enter the asset details (serial number, location inside the branch, purchase date) and continue.
4. Step 3: review the summary and save.

**Expected result**
- Each step validates its own fields before letting the user continue.
- After saving, the asset appears in the asset list with the values entered.
- The asset opens with its detail page showing the same data, and its status is active.

---

## TC-04 — Required fields are enforced on the new asset form

**Priority:** High
**Precondition:** Signed in as a user who can add assets. The "New asset" form is open on step 1.

**Steps**
1. Leave the asset name empty and try to continue.
2. Fill the name, leave the branch unselected and try to continue.
3. Fill the name and the branch, and continue.

**Expected result**
- Steps 1 and 2 are blocked with a message on the missing field, and the form stays on step 1.
- Step 3 moves the user to step 2.

---

## TC-05 — An asset cannot be saved twice by double-clicking save

**Priority:** Medium
**Precondition:** The new asset form is filled and on the last step.

**Steps**
1. Click "Save" twice in quick succession.
2. Open the asset list and search for the asset name.

**Expected result**
Only one asset is created. The list shows a single record for that name, not two.

---

## TC-06 — Report a fault against an existing asset

**Priority:** High
**Precondition:** Signed in as a user who can report faults. An active asset exists.

**Steps**
1. Open the asset's detail page.
2. Choose "Report a fault".
3. Enter a fault description and a priority, and save.

**Expected result**
- The fault is created and linked to that asset.
- The fault appears in the faults list with status open and the priority chosen.
- The asset's detail page shows the new fault under its fault history.

---

## TC-07 — A fault cannot be created without a description

**Priority:** Medium
**Precondition:** The "Report a fault" form is open on an asset.

**Steps**
1. Leave the description empty and save.

**Expected result**
The fault is not created. A validation message points to the description field, and the form stays open with the data already entered kept.

---

## TC-08 — Turn an open fault into a maintenance order

**Priority:** High
**Precondition:** An open fault exists on an asset.

**Steps**
1. Open the fault.
2. Choose "Create maintenance order".
3. Assign a technician, set a planned date, and save.

**Expected result**
- A maintenance order is created and linked to the fault.
- The fault's status changes to "in progress" or the equivalent state that shows it is being handled.
- The order appears in the maintenance orders list with the assigned technician and the planned date.

---

## TC-09 — Maintenance order status moves through its states

**Priority:** High
**Precondition:** A maintenance order exists and is assigned to a technician.

**Steps**
1. Sign in as the assigned technician and open the order.
2. Move the order to "in progress".
3. Add a work note and move the order to "done".

**Expected result**
- Each status change is accepted in order, and the current status is shown on the order.
- The work note is saved with the author and the time.
- The status history shows the transitions in the order they happened.

---

## TC-10 — Close a completed maintenance order

**Priority:** High
**Precondition:** A maintenance order is in the "done" state.

**Steps**
1. Open the order as a user who can close orders.
2. Choose "Close" and confirm.

**Expected result**
- The order status becomes closed.
- The linked fault is closed as well.
- The closed order no longer appears in the open orders list.

---

## TC-11 — A closed maintenance order cannot be edited

**Priority:** Medium
**Precondition:** A closed maintenance order exists.

**Steps**
1. Open the closed order.
2. Try to change the technician or the planned date.
3. Try to move it back to "in progress".

**Expected result**
The order opens in read-only form, or the edit and status controls are not available. No change is saved.

---

## TC-12 — Access is limited by role

**Priority:** Medium
**Precondition:** Two accounts exist: one with the technician role and one with an administrative role.

**Steps**
1. Sign in as the technician and try to open the user management module directly.
2. Sign out, sign in as the administrative user and open the same module.

**Expected result**
- The technician does not see the user management module and cannot open it, even by entering its address.
- The administrative user opens it and sees the user list.

---

## How these cases were used

The cases were written from the business flow first, then split into steps that can be run one by one in a test management tool. Fictional data was used for every record: branch names, asset names, serial numbers and people are examples, not real records.
