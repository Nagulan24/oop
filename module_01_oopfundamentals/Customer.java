package module_01_oopfundamentals;

    public class Customer {

        // field
        String customerName;
        String customerId;
        String email;
        String phoneNo;

        // constructor
        Customer() {
            this("XXXX", "not assigned", "null", "0000000000");
        }

        Customer(String customerName) {
            this(customerName, "not assigned", "null", "0000000000");
        }

        Customer(String customerName, String customerId) {
            this(customerName, customerId, "null", "0000000000");
        }

        Customer(String customerName, String customerId, String email) {
            this(customerName, customerId, email, "0000000000");
        }

        Customer(String customerName, String customerId, String email, String phoneNo) {

            this.customerName = customerName;
            this.customerId = customerId;
            this.email = email;
            this.phoneNo = phoneNo;
        }

        // behaviour
        public void displayCustomerDetails() {
            System.out.println("\nCustomer Name :" + customerName);
            System.out.println("Customer Id  :" + customerId);
            System.out.println("Customer Email :" + email);
            System.out.println("Customer Phone Number : " + phoneNo + "\n");
        }

        // 1. Email validation
        public boolean isValidEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
                return false;
            }
            return true;
        }

        // 2. Phone number validation
        public boolean isValidPhoneNo(String phoneNo) {
            if (phoneNo == null || phoneNo.length() != 10) {
                return false;
            }

            if (phoneNo.charAt(0) < '6' || phoneNo.charAt(0) > '9') {
                return false;
            }

            return true;
        }

        // 3. Update email
        public void updateEmail(String email) {
            if (isValidEmail(email)) {
                this.email = email;
                System.out.println("Email Updated Successfully");
            } else {
                System.out.println("Invalid Email");
            }
        }

        // 4. Update phone number
            public void updatePhoneNo(String phoneNo) {
                if (isValidPhoneNo(phoneNo)) {
                    this.phoneNo = phoneNo;
                    System.out.println("Phone Number Updated Successfully");
                } else {
                    System.out.println("Invalid Phone Number");
                }
        }
    }
