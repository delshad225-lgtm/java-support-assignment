public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

	    // FIX: Initialize result list to avoid NullPointerException
	    List<LoanAccount> result = new ArrayList<>();

	    for (LoanAccount account : accounts) {

	        // FIX: dueDate may be null for restructured accounts
	        if (account.getDueDate() != null
	                && account.getDueDate().before(new Date())) {

	            // outstanding balance must be greater than zero
	            if (account.getOutstandingBalance() > 0) {
	                result.add(account);
	            }
	        }
	    }

	    return result;
	}