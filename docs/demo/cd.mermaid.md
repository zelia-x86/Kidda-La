```mermaid
classDiagram
direction TB

namespace control {
    class CustomerSearchJSP["CustomerSearch.jsp"] {
    }

    class KiddaLaController {
        #doGet(request: HttpServletRequest, response: HttpServletResponse) void
        #doPost(request: HttpServletRequest, response: HttpServletResponse) void
    }
}

namespace action {
    class CustomerModifyAction {
        +execute(customer: Customer) int
    }

    class CustomerSearchAction {
        +execute(data: String[]) String[][]
    }

    class DeliveryCompleteAction {
        +execute(custId: int) int
    }

    class DeliveryConfirmAction {
        +execute(custId: int) ArrayList~OrderDetail~
    }

    class ItemMenuDisplayAction {
        +execute() String[][]
    }

    class OrderInputDisplayAction {
        +execute(custId: String) Customer
    }

    class OrderRegisterAction {
        +execute(orderDetailList: ArrayList~OrderDetail~) ArrayList~OrderDetail~
    }
}

namespace dao {
    class ControlDBAccess {
        #createConnection() Connection
        #closeConnection(con: Connection) void
    }

    class CustomerModifyDBAccess {
        +modifyCustomer(customer: Customer) int
    }

    class CustomerSearchDBAccess {
        +searchCustomerByTel(tel: String) ArrayList~Customer~
        +searchCustomerByKana(kana: String) ArrayList~Customer~
        +searchCustomer(tel: String, kana: String) ArrayList~Customer~
        +searchCustomerById(custId: int) Customer
    }

    class DeliveryCompleteDBAccess {
        +completeDeliveryByCustId(custId: int) int
    }

    class DeliveryConfirmDBAccess {
        +searchDeliveryByCustId(custId: int) ArrayList~OrderDetail~
    }

    class ItemMenuDisplayDBAccess {
        +searchAllItem() ArrayList~Item~
    }

    class OrderConfirmDBAccess {
        +searchOrderByCustId(custId: int) ArrayList~OrderDetail~
    }

    class OrderInputDisplayDBAccess {
        +searchCustomerById(custId: int) Customer
    }

    class OrderRegisterDBAccess {
        +registerOrder(list: ArrayList~OrderDetail~) void
    }

    class TaxSearchDBAccess {
        +searchCurrentTax() Tax
    }
}

namespace model {
    class Customer {
        -custId: int
        -custName: String
        -kana: String
        -tel: String
        -address: String
        +Customer()
        +Customer(custId: int, custName: String, kana: String, tel: String, address: String)
        +getCustId() int
        +getCustName() String
        +getKana() String
        +getTel() String
        +getAddress() String
        +setCustId(custId: int) void
        +setCustName(custName: String) void
        +setKana(kana: String) void
        +setTel(tel: String) void
        +setAddress(address: String) void
    }

    class Item {
        -itemId: String
        -itemName: String
        -size: String
        -price: int
        +Item()
        +Item(itemId: String, itemName: String, size: String, price: int)
        +getItemId() String
        +getItemName() String
        +getSize() String
        +getPrice() int
        +setItemId(itemId: String) void
        +setItemName(itemName: String) void
        +setSize(size: String) void
        +setPrice(price: int) void
    }

    class OrderDetail {
        -no: long
        -customer: Customer
        -item: Item
        -orderDate: String
        -quantity: int
        -tax: Tax
        -status: int
        +OrderDetail()
        +OrderDetail(no: long, customer: Customer, item: Item, orderDate: String, quantity: int, tax: Tax, status: int)
        +getNo() long
        +getCustomer() Customer
        +getItem() Item
        +getOrderDate() String
        +getQuantity() int
        +getTax() Tax
        +getStatus() int
        +setNo(no: int) void
        +setCustomer(customer: Customer) void
        +setItem(item: Item) void
        +setOrderDate(orderDate: String) void
        +setQuantity(quantity: int) void
        +setTax(tax: Tax) void
        +setStatus(status: int) void
    }

    class Tax {
        -taxId: int
        -rate: double
        -endDate: String
        +Tax()
        +Tax(taxId: int, rate: double, endDate: String)
        +getTaxId() int
        +getRate() double
        +getEndDate() String
        +setTaxId(taxId: int) void
        +setRate(rate: double) void
        +setEndDate(endDate: String) void
    }

    class OrderControlUtility {
        +customerToArray(list: ArrayList~Customer~)$ String[][]
        +itemToArray(list: ArrayList~Item~)$ String[][]
        +orderToArray(orderDetailList: ArrayList~OrderDetail~)$ String[][]
        +getDate()$ String
    }
}

%% Controller dependencies
CustomerSearchJSP ..> KiddaLaController : request
KiddaLaController ..> CustomerModifyAction : uses
KiddaLaController ..> CustomerSearchAction : uses
KiddaLaController ..> DeliveryCompleteAction : uses
KiddaLaController ..> DeliveryConfirmAction : uses
KiddaLaController ..> ItemMenuDisplayAction : uses
KiddaLaController ..> OrderInputDisplayAction : uses
KiddaLaController ..> OrderRegisterAction : uses

%% Action to DAO dependencies
CustomerModifyAction ..> CustomerModifyDBAccess : uses
CustomerSearchAction ..> CustomerSearchDBAccess : uses
DeliveryCompleteAction ..> DeliveryCompleteDBAccess : uses
DeliveryConfirmAction ..> DeliveryConfirmDBAccess : uses
ItemMenuDisplayAction ..> ItemMenuDisplayDBAccess : uses
OrderInputDisplayAction ..> OrderInputDisplayDBAccess : uses
OrderRegisterAction ..> OrderRegisterDBAccess : uses
OrderRegisterAction ..> OrderConfirmDBAccess : uses
OrderRegisterAction ..> TaxSearchDBAccess : uses

%% Action to Model dependencies
CustomerModifyAction ..> Customer : uses
CustomerSearchAction ..> Customer : uses
CustomerSearchAction ..> OrderControlUtility : uses
DeliveryConfirmAction ..> OrderDetail : uses
ItemMenuDisplayAction ..> OrderControlUtility : uses
OrderInputDisplayAction ..> Customer : uses
OrderRegisterAction ..> OrderDetail : uses

%% DAO inheritance
CustomerModifyDBAccess --|> ControlDBAccess
CustomerSearchDBAccess --|> ControlDBAccess
DeliveryCompleteDBAccess --|> ControlDBAccess
DeliveryConfirmDBAccess --|> ControlDBAccess
ItemMenuDisplayDBAccess --|> ControlDBAccess
OrderConfirmDBAccess --|> ControlDBAccess
OrderInputDisplayDBAccess --|> ControlDBAccess
OrderRegisterDBAccess --|> ControlDBAccess
TaxSearchDBAccess --|> ControlDBAccess

%% DAO to Model dependencies
CustomerModifyDBAccess ..> Customer : uses
CustomerSearchDBAccess ..> Customer : creates
DeliveryConfirmDBAccess ..> OrderDetail : creates
DeliveryConfirmDBAccess ..> Customer : creates
DeliveryConfirmDBAccess ..> Item : creates
DeliveryConfirmDBAccess ..> Tax : creates
ItemMenuDisplayDBAccess ..> Item : creates
OrderConfirmDBAccess ..> OrderDetail : creates
OrderConfirmDBAccess ..> Customer : creates
OrderConfirmDBAccess ..> Item : creates
OrderConfirmDBAccess ..> Tax : creates
OrderInputDisplayDBAccess ..> Customer : x  creates
OrderRegisterDBAccess ..> OrderDetail : uses
TaxSearchDBAccess ..> Tax : creates

%% Utility dependencies
OrderControlUtility ..> Customer : uses
OrderControlUtility ..> Item : uses
OrderControlUtility ..> OrderDetail : uses
OrderControlUtility ..> Tax : uses

%% Model associations
OrderDetail "0..*" --> "1" Customer : customer
OrderDetail "0..*" --> "1" Item : item
OrderDetail "0..*" --> "1" Tax : tax
```