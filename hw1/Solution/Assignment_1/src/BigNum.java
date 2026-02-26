//Written by Daniel Rosman-211765565 and Michael Markovsky-322595489


// Constructor to create a BigNum from a string of digits
// Input: A string of digits representing a large non-negative integer (e.g., "123456789").

public class BigNum {
    private Link head;
    private Link tail;

    // Constructor to create a BigNum from a string of digits
    // Input: A string of digits representing a large non-negative integer (e.g., "123456789").
    // This method should convert the string into a doubly linked list where each node stores a single digit.
    // The most significant digit will be stored at the head, and the least significant digit will be at the tail.
    public BigNum(String numberStr) {

        if (numberStr == null || numberStr.isEmpty()) {
            throw new IllegalArgumentException("Input string must be a number.");
        }

        this.head = null;
        this.tail = null;

        for (int i = 0; i < numberStr.length(); i++) {
            //convert character to numeric value
            int digit = Character.getNumericValue(numberStr.charAt(i));

            if (digit < 0 || digit > 9) {
                throw new IllegalArgumentException("Input string must contain only digits.");
            }

            Link newLink = new Link(digit);
            if (this.head == null) {
                //for the first digit, set both head and tail
                this.head = newLink;
                this.tail = newLink;
            } else {
                //append to the tail and update the tail
                this.tail.next = newLink;
                newLink.prev = this.tail;
                this.tail = newLink;
            }
        }
    }

    // Default constructor that creates an empty BigNum with no digits.
    public BigNum() {
        this.head = null;
        this.tail = null;
    }

    // Adds two BigNum objects and returns the result as a new BigNum
    // Input: Another BigNum object representing a large non-negative integer.
    // This method should add the current BigNum object with the input BigNum digit by digit.
    // It must handle carry-over when the sum of two digits exceeds 9.
    // Output: A new BigNum object representing the sum of the two numbers.
    public BigNum add(BigNum other) {
        Link current1 = this.tail;
        Link current2 = other.tail;
        BigNum result = new BigNum();
        int carry = 0;

        // Loop until all digits and carry are processed
        while (current1 != null || current2 != null || carry != 0) {
            int digit1 = (current1 != null) ? current1.digit : 0;
            int digit2 = (current2 != null) ? current2.digit : 0;
            int digitSum = digit1 + digit2 + carry;
            carry = digitSum / 10;
            int newDigit = digitSum % 10;

            Link newLink = new Link(newDigit);
            if (result.head == null) {
                result.head = newLink;
                result.tail = newLink;
            } else {
                newLink.next = result.head;
                result.head.prev = newLink;
                result.head = newLink;
            }
            // Move to the next digits
            if (current1 != null) {
                current1 = current1.prev;
            }
            if (current2 != null) {
                current2 = current2.prev;
            }
        }
        return result;
    }

    // Multiplies two BigNum objects and returns the result as a new BigNum
    // Input: Another BigNum object representing a large non-negative integer.
    // This method multiplies the current BigNum object with the input BigNum, handling partial products and carries.
    // You need to shift the partial results as required, similar to how manual long multiplication is done.
    // Output: A new BigNum object representing the product of the two numbers.
    public BigNum multiply(BigNum other) {
        Link current1 = this.tail;
        BigNum result = new BigNum("0");
        int shift = 0;
        if (other.head.digit == 0 || this.head.digit == 0) {
            return new BigNum("0");
        }

        // Loop through each digit of the first number
        while (current1 != null) {
            BigNum tempRes = new BigNum();
            addZeros(tempRes, shift);
            Link current2 = other.tail;
            int carry = 0;

            // Loop through each digit of the second number
            while (current2 != null || carry != 0) {
                int dig1 = current1.digit;
                int dig2 = (current2 != null) ? current2.digit : 0;
                int product = dig1 * dig2 + carry;
                carry = product / 10;
                int newNum = product % 10;

                Link newLink = new Link(newNum);
                if (tempRes.head == null) {
                    tempRes.head = newLink;
                    tempRes.tail = newLink;
                } else {
                    newLink.next = tempRes.head;
                    tempRes.head.prev = newLink;
                    tempRes.head = newLink;
                }

                if (current2 != null) {
                    current2 = current2.prev;
                }
            }
            result = result.add(tempRes);
            shift++;
            current1 = current1.prev;
        }
        return result;
    }

    // Adds zeros at the head of the BigNum (used for shifting in multiplication)
    private void addZeros(BigNum number, int count) {
        for (int i = 0; i < count; i++) {
            Link zeroLink = new Link(0);
            if (number.head == null) {
                number.head = zeroLink;
                number.tail = zeroLink;
            } else {
                zeroLink.next = number.head;
                number.head.prev = zeroLink;
                number.head = zeroLink;
            }
        }
    }

    // Converts the linked list back to a string representation of the number
    // Output: A string that represents the linked list as a number (e.g., "123456789").
    public String toString() {
        StringBuilder result = new StringBuilder();
        Link current = head;
        while (current != null) {
            result.append(current.digit);
            current = current.next;
        }
        return result.toString();
    }
}