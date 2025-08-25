# Author: Subramanya Thottimane Nagaprasad
# Student ID: 2416094
# BDD Test Cases for Student Registration Form Validation
# Simplified with single Excel sheet and row-based data access

Feature: Student Registration Form Validations
  As a student registration system
  I want to validate all mandatory fields in the registration form
  So that incomplete or invalid registrations are prevented

  @SCRUM-10
  Scenario: Submit form with all fields empty
    Given user is on registration page
    When user submits the form with all fields empty
    Then error should appear for all mandatory fields

  @SCRUM-11
  Scenario Outline: Submit form without filling all mandatory fields
    Given user is on registration page
    When user submits the form with test data from row <rowNumber> of "TestData" sheet
    Then error should appear for missing mandatory fields
    
    Examples:
      | rowNumber |
      | 1         |
      | 2         |
      | 3         |

  @SCRUM-12
  Scenario Outline: Leave SSLC Mark blank
    Given user is on registration page
    When user submits the form with test data from row <rowNumber> of "TestData" sheet
    Then error should appear for missing "sslcmark"
    
    Examples:
      | rowNumber |
      | 4         |
      | 5         |

  @SCRUM-13
  Scenario Outline: Submit form without selecting gender
    Given user is on registration page
    When user submits the form with test data from row <rowNumber> of "TestData" sheet
    Then error should appear for missing "gender"
    
    Examples:
      | rowNumber |
      | 6         |
      | 7         |

  @SCRUM-14
  Scenario Outline: Submit form without uploading photo
    Given user is on registration page
    When user submits the form with test data from row <rowNumber> of "TestData" sheet
    Then error should appear for missing "photo"
    
    Examples:
      | rowNumber |
      | 8         |

  @SCRUM-15
  Scenario Outline: Complete form validation with valid data
    Given user is on registration page
    When user submits the form with test data from row <rowNumber> of "TestData" sheet
    Then form should be submitted successfully
    
    Examples:
      | rowNumber |
      | 9         |
