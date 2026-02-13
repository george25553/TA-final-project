
## Group Members

| Name                | Role |
|---------------------|------|
| Giorgi Tsikhelashvili | Project Structure & Framework Setup
| Vano Gongladze      | API Tests
| Bichiko Qoniashvili | UI Tests, API Tests

## Test Case Mapping

### UI Test Cases

| Test Case # | Description | Automated By |
|-------------|-------------|--------------|
| TC 1 | Register User | Giorgi Tsikhelashvili |
| TC 2 | Login User with correct email and password | Giorgi Tsikhelashvili |
| TC 3 | Login User with incorrect email and password | Giorgi Tsikhelashvili |
| TC 4 | Logout User | Giorgi Tsikhelashvili |
| TC 5 | Register User with existing email | Giorgi Tsikhelashvili |
| TC 6 | Contact Us Form | Giorgi Tsikhelashvili |
| TC 8 | Verify All Products and product detail page | Bichiko Qoniashvili |
| TC 9 | Search Product | Bichiko Qoniashvili |
| TC 10 | Verify Subscription in home page | Bichiko Qoniashvili |
| TC 11 | Verify Subscription in Cart page | Bichiko Qoniashvili |

### API Test Cases

| API # | Description | Automated By |
|-------|-------------|--------------|
| API 1 | Get All Products List | Vano Gongladze  |
| API 2 | POST To All Products List | Vano Gongladze  |
| API 3 | Get All Brands List | Vano Gongladze  |
| API 4 | PUT To All Brands List | Vano Gongladze  |
| API 5 | POST To Search Product | Vano Gongladze  |
| API 6 | POST To Search Product without parameter | Vano Gongladze  |
| API 7 | POST To Verify Login with valid details | Vano Gongladze |
| API 8 | POST To Verify Login without email parameter | Bichiko Qoniashvili |
| API 9 | DELETE To Verify Login | Bichiko Qoniashvili |
| API 10 | POST To Verify Login with invalid details | Bichiko Qoniashvili |

## Running the Tests

bash mvn clean test

##Generating Allure Reports

bash mvn allure:serve