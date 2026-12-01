package com.ecommerceproject.utils;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;

import java.io.FileNotFoundException;

public class ExcelUtils {


	public String[] getLoginData(int rowNum) throws IOException {

	    String path = "C:/Users/jkmen/eclipse-workspace/EcommerceAutomation/src/main/resources/TestData.xlsx";

	    File file = new File(path);

	    // Check whether file exists
	    if (!file.exists()) {
	        throw new FileNotFoundException(
	            "Excel file not found: " + path);
	    }

	    // Check whether file is empty
	    if (file.length() == 0) {
	        throw new IOException(
	            "Excel file is empty: " + path);
	    }

	    try (FileInputStream fis = new FileInputStream(file);
	         Workbook workbook = new XSSFWorkbook(fis)) {

	        Sheet sheet = workbook.getSheetAt(0);

	        Row row = sheet.getRow(rowNum);

	        if (row == null) {
	            throw new IllegalArgumentException(
	                "No data found in Excel row: " + (rowNum + 1));
	        }

	        DataFormatter formatter = new DataFormatter();

	        String username = formatter.formatCellValue(
	            row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
	        ).trim();

	        String password = formatter.formatCellValue(
	            row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
	        ).trim();

	        System.out.println("Excel Username: " + username);
	        System.out.println("Excel Password Length: " + password.length());

	        return new String[] { username, password };
	    }
	}


public String[] getNegativeLoginData(int rowNum) throws IOException {

    String path = "C:/Users/jkmen/eclipse-workspace/EcommerceAutomation/src/main/resources/TestData.xlsx";

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("NegativeLoginTest");

        if (sheet == null) {
            throw new IOException("NegativeLoginTest sheet not found.");
        }

        Row row = sheet.getRow(rowNum);

        if (row == null) {

            // NL01 intentionally uses blank username and password
            if (rowNum == 1) {

                System.out.println(
                    "NL01: Reading intentionally blank username and password");

                return new String[] {"", ""};
            }

            throw new IllegalArgumentException(
                "No data found in NegativeLoginTest Excel row: " + (rowNum + 1));
        }
        DataFormatter formatter = new DataFormatter();

        String username = formatter.formatCellValue(
            row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
        ).trim();

        String password = formatter.formatCellValue(
            row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
        ).trim();

        System.out.println("Negative Login Username: " + username);
        System.out.println("Negative Login Password Length: " + password.length());

        return new String[] { username, password };
    }
}


	public void saveProductDetails(List<String[]> productDetails) throws IOException {

	    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

	    try (FileInputStream fis = new FileInputStream(path);
	         Workbook workbook = new XSSFWorkbook(fis)) {

	        Sheet sheet = workbook.getSheet("ProductData");

	        if (sheet == null) {
	            sheet = workbook.createSheet("ProductData");
	        }

	        // Preserve existing TestSelection values using Product ID
	        java.util.Map<String, String> selectionMap = new java.util.HashMap<>();

	        DataFormatter formatter = new DataFormatter();

	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

	            Row row = sheet.getRow(i);

	            if (row != null) {

	                String id = formatter.formatCellValue(
	                    row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
	                ).trim();

	                String selection = formatter.formatCellValue(
	                    row.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
	                ).trim();

	                if (!id.isEmpty()) {
	                    selectionMap.put(id, selection);
	                }
	            }
	        }

	        // Clear existing rows
	        for (int i = sheet.getLastRowNum(); i >= 0; i--) {

	            Row row = sheet.getRow(i);

	            if (row != null) {
	                sheet.removeRow(row);
	            }
	        }

	        // Create headers
	        Row header = sheet.createRow(0);

	        header.createCell(0).setCellValue("ProductID");
	        header.createCell(1).setCellValue("ProductName");
	        header.createCell(2).setCellValue("Price");
	        header.createCell(3).setCellValue("TestSelection");

	        // Write refreshed product details
	        int rowNum = 1;

	        for (String[] product : productDetails) {

	            Row row = sheet.createRow(rowNum++);

	            String productId = product[0];

	            row.createCell(0).setCellValue(productId);
	            row.createCell(1).setCellValue(product[1]);
	            row.createCell(2).setCellValue(product[2]);

	            // Restore previous selection
	            String selection = selectionMap.getOrDefault(productId, "No");

	            row.createCell(3).setCellValue(selection);
	        }

	        try (FileOutputStream fos = new FileOutputStream(path)) {
	            workbook.write(fos);
	        }
	    }

	    System.out.println("Product details and TestSelection saved successfully.");
	}
public List<String[]> getProductData() throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    List<String[]> products = new ArrayList<>();

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("ProductData");

        if (sheet == null) {
            throw new IOException("ProductData sheet not found. Run verifyProductDetails first.");
        }

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            if (row != null) {

                String productId = row.getCell(0).toString().trim();
                String productName = row.getCell(1).toString().trim();
                String price = row.getCell(2).toString().trim();

                products.add(new String[] {
                    productId, productName, price
                });
            }
        }
    }

    System.out.println("Total products read from Excel: " + products.size());

    return products;
}

public List<String[]> getSelectedProductData() throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    List<String[]> selectedProducts = new ArrayList<>();

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("ProductData");

        if (sheet == null) {
            throw new IOException("ProductData sheet not found.");
        }

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            if (row == null) {
                continue;
            }

            String productId = formatter.formatCellValue(
                row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
            ).trim();

            String productName = formatter.formatCellValue(
                row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
            ).trim();

            String price = formatter.formatCellValue(
                row.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
            ).trim();

            String selection = formatter.formatCellValue(
                row.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
            ).trim();

            if ("Yes".equalsIgnoreCase(selection)) {

                selectedProducts.add(new String[] {
                    productId, productName, price
                });

                System.out.println(
                    "Selected Product ID: " + productId +
                    " | Product Name: " + productName +
                    " | Price: " + price
                );
            }
        }
    }

    if (selectedProducts.isEmpty()) {
        throw new IOException("No products marked Yes in TestSelection.");
    }

    System.out.println(
        "Total selected products: " + selectedProducts.size()
    );

    return selectedProducts;
}

public void saveCartPageData(List<String[]> cartDetails) throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    try (FileInputStream fis = new FileInputStream(path);
         Workbook wb = new XSSFWorkbook(fis)) {

        Sheet sheet = wb.getSheet("CartPageData");

        if (sheet == null) {
            sheet = wb.createSheet("CartPageData");
        }

        // Clear old execution data, keeping the header
        for (int i = sheet.getLastRowNum(); i >= 1; i--) {
            Row row = sheet.getRow(i);
            if (row != null) {
                sheet.removeRow(row);
            }
        }

        // Final column headers
        String[] headers = {
            "ProductID",
            "ProductName",
            "Initial Qty",
            "Removed",
            "Increased qty",
            "Decreased",
            "Unit Price",
            "Total Price",
            "Status"
        };

        Row header = sheet.getRow(0);

        if (header == null) {
            header = sheet.createRow(0);
        }

        for (int i = 0; i < headers.length; i++) {
            header.createCell(i).setCellValue(headers[i]);
        }

        // Write execution details
        int rowNum = 1;

        for (String[] cart : cartDetails) {

            Row row = sheet.createRow(rowNum++);

            for (int j = 0; j < headers.length; j++) {

                String value = (j < cart.length && cart[j] != null)
                        ? cart[j] : "";

                row.createCell(j).setCellValue(value);
            }
        }

        try (FileOutputStream fos = new FileOutputStream(path)) {
            wb.write(fos);
        }
    }

    System.out.println("Cart page execution data saved successfully.");
}

public void saveFavoritesData(List<String[]> favoriteDetails) throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    Workbook workbook;

    try (FileInputStream fis = new FileInputStream(path)) {
        workbook = new XSSFWorkbook(fis);
    }

    try (Workbook wb = workbook) {

        Sheet sheet = wb.getSheet("FavoritesData");

        if (sheet == null) {
            sheet = wb.createSheet("FavoritesData");
        }

        // Clear previous data
        for (int i = sheet.getLastRowNum(); i >= 0; i--) {
            Row row = sheet.getRow(i);
            if (row != null) {
                sheet.removeRow(row);
            }
        }

        // Headers
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ProductID");
        header.createCell(1).setCellValue("ProductName");
        header.createCell(2).setCellValue("Price");
        header.createCell(3).setCellValue("Action");
        header.createCell(4).setCellValue("ExpectedResult");
        header.createCell(5).setCellValue("ExecutionDetails");
        header.createCell(6).setCellValue("Status");

        // Write favorite details
        int rowNum = 1;

        for (String[] favorite : favoriteDetails) {

            Row row = sheet.createRow(rowNum++);

            for (int j = 0; j < favorite.length; j++) {
                row.createCell(j).setCellValue(favorite[j]);
            }
        }

        try (FileOutputStream fos = new FileOutputStream(path)) {
            wb.write(fos);
        }
    }

    System.out.println("Favorite details saved successfully to Excel.");
}
public void saveCartData(List<String[]> cartDetails) throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    try (FileInputStream fis = new FileInputStream(path);
         Workbook wb = new XSSFWorkbook(fis)) {

        Sheet sheet = wb.getSheet("CartData");

        if (sheet == null) {
            sheet = wb.createSheet("CartData");
        }

        // Clear previous execution data
        for (int i = sheet.getLastRowNum(); i >= 1; i--) {
            Row row = sheet.getRow(i);
            if (row != null) {
                sheet.removeRow(row);
            }
        }

        String[] headers = {
            "ProductID",
            "ProductName",
            "Price",
            "Action",
            "ExpectedResult"
        };

        Row header = sheet.getRow(0);

        if (header == null) {
            header = sheet.createRow(0);
        }

        for (int i = 0; i < headers.length; i++) {
            header.createCell(i).setCellValue(headers[i]);
        }

        int rowNum = 1;

        for (String[] cart : cartDetails) {

            Row row = sheet.createRow(rowNum++);

            for (int j = 0; j < headers.length; j++) {
                row.createCell(j).setCellValue(
                    j < cart.length && cart[j] != null
                        ? cart[j] : ""
                );
            }
        }

        try (FileOutputStream fos = new FileOutputStream(path)) {
            wb.write(fos);
        }
    }

    System.out.println("CartData sheet updated successfully.");
}

public List<String[]> getCartData() throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    List<String[]> data = new ArrayList<>();

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("CartData");

        if (sheet == null) {
            throw new IOException("CartData sheet not found.");
        }

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            if (row != null) {

                String[] record = new String[5];

                for (int j = 0; j < 5; j++) {
                    record[j] = formatter.formatCellValue(
                        row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                    ).trim();
                }

                data.add(record);
            }
        }
    }

    System.out.println("CartData records read: " + data.size());

    return data;
}


public List<String[]> getFavoritesData() throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    List<String[]> data = new ArrayList<>();

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("FavoritesData");

        if (sheet == null) {
            throw new IOException("FavoritesData sheet not found.");
        }

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            if (row != null) {

                String[] record = new String[7];

                for (int j = 0; j < 7; j++) {
                    record[j] = formatter.formatCellValue(
                        row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                    ).trim();
                }

                data.add(record);
            }
        }
    }

    System.out.println("FavoritesData records read: " + data.size());

    return data;
}

public List<String[]> getCheckoutInfoData() throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    List<String[]> checkoutData = new ArrayList<>();

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("CheckoutInfo");

        if (sheet == null) {
            throw new IOException("CheckoutInfo sheet not found.");
        }

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            if (row != null) {

                String[] record = new String[5];

                for (int j = 0; j < 5; j++) {

                    record[j] = formatter.formatCellValue(
                        row.getCell(j,
                            Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                    ).trim();
                }

                checkoutData.add(record);

                System.out.println(
                    "Checkout Test Data: " +
                    java.util.Arrays.toString(record)
                );
            }
        }
    }

    System.out.println(
        "Total Checkout records read: " + checkoutData.size()
    );

    return checkoutData;
}



public void saveCheckoutInfoResults(List<String[]> results)
        throws IOException {

    String path = "C:\\Users\\jkmen\\eclipse-workspace\\EcommerceAutomation\\src\\main\\resources\\TestData.xlsx";

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("CheckoutInfoResults");

        if (sheet == null) {
            sheet = workbook.createSheet("CheckoutInfoResults");
        }

        // Clear previous execution results
        for (int i = sheet.getLastRowNum(); i >= 1; i--) {
            Row row = sheet.getRow(i);
            if (row != null) {
                sheet.removeRow(row);
            }
        }

        // Headers
        String[] headers = {
            "ID",
            "First Name",
            "Last Name",
            "Zip",
            "Type",
            "Expected Result",
            "Actual Result",
            "Status"
        };

        Row header = sheet.getRow(0);

        if (header == null) {
            header = sheet.createRow(0);
        }

        for (int i = 0; i < headers.length; i++) {
            header.createCell(i).setCellValue(headers[i]);
        }

        // Save execution results
        int rowNum = 1;

        for (String[] data : results) {

            Row row = sheet.createRow(rowNum++);

            for (int i = 0; i < headers.length; i++) {

                String value = (i < data.length && data[i] != null)
                        ? data[i] : "";

                row.createCell(i).setCellValue(value);
            }
        }

        try (FileOutputStream fos = new FileOutputStream(path)) {
            workbook.write(fos);
        }
    }

    System.out.println("CheckoutInfoResults saved successfully.");
}


public String getProductIdByName(String productName) throws IOException {

    String path = "C:/Users/jkmen/eclipse-workspace/EcommerceAutomation/src/main/resources/TestData.xlsx";

    String productId = null;

    try (FileInputStream fis = new FileInputStream(path);
         Workbook workbook = new XSSFWorkbook(fis)) {

        Sheet sheet = workbook.getSheet("ProductData");

        if (sheet == null) {
            throw new IOException("ProductData sheet not found.");
        }

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            if (row == null) {
                continue;
            }

            String name = formatter.formatCellValue(
                row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
            ).trim();

            if (name.equalsIgnoreCase(productName)) {

                productId = formatter.formatCellValue(
                    row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                ).trim();

                break;
            }
        }
    }

    if (productId == null) {
        throw new RuntimeException(
            "Product not found in Excel: " + productName
        );
    }

    return productId;
}

//============================================
//SAVE FINAL CART DATA
//============================================

public void saveFinalCartData(
        List<String[]> finalCart,
        String itemTotal,
        String tax,
        String grandTotal
) throws IOException {
 String path = "C:/Users/jkmen/eclipse-workspace/EcommerceAutomation/src/main/resources/TestData.xlsx";

 try (FileInputStream fis = new FileInputStream(path);
      Workbook workbook = new XSSFWorkbook(fis)) {

     Sheet sheet = workbook.getSheet("FinalCart");

     if (sheet == null) {
         sheet = workbook.createSheet("FinalCart");
     }

     // Clear previous FinalCart data
     for (int i = sheet.getLastRowNum(); i >= 0; i--) {
         Row row = sheet.getRow(i);
         if (row != null) {
             sheet.removeRow(row);
         }
     }

     // Product headers
     String[] headers = {
         "Product ID",
         "Product Name",
         "Quantity",
         "Unit Price",
         "Item Total"
     };

     Row header = sheet.createRow(0);

     for (int i = 0; i < headers.length; i++) {
         header.createCell(i).setCellValue(headers[i]);
     }

     // Write final cart products
     int rowNum = 1;

     for (String[] product : finalCart) {

         Row row = sheet.createRow(rowNum++);

         for (int j = 0; j < 5; j++) {
             row.createCell(j).setCellValue(product[j]);
         }
        
     }

     

  

  // Summary section
     rowNum++;

     Row summaryHeader = sheet.createRow(rowNum++);
     summaryHeader.createCell(0).setCellValue("Description");
     summaryHeader.createCell(1).setCellValue("Amount");

     Row itemRow = sheet.createRow(rowNum++);
     itemRow.createCell(0).setCellValue("Item Total");
     itemRow.createCell(1).setCellValue(itemTotal);

     Row taxRow = sheet.createRow(rowNum++);
     taxRow.createCell(0).setCellValue("Tax");
     taxRow.createCell(1).setCellValue(
         Double.parseDouble(tax.replace("$", "").replace(",", "").trim())
     );

     Row grandTotalRow = sheet.createRow(rowNum++);
     grandTotalRow.createCell(0).setCellValue("Grand Total");
     grandTotalRow.createCell(1).setCellValue(
         Double.parseDouble(grandTotal.replace("$", "").replace(",", "").trim())
     );

     // Adjust column widths
     for (int i = 0; i < 5; i++) {
         sheet.autoSizeColumn(i);
     }

     try (FileOutputStream fos = new FileOutputStream(path)) {
         workbook.write(fos);
     }
 }

 System.out.println("FinalCart sheet saved successfully.");
}


//============================================
//READ FINAL CART DATA
//============================================

public List<String[]> getFinalCartData() throws IOException {

 String path = "C:/Users/jkmen/eclipse-workspace/EcommerceAutomation/src/main/resources/TestData.xlsx";

 List<String[]> finalCart = new ArrayList<>();

 try (FileInputStream fis = new FileInputStream(path);
      Workbook workbook = new XSSFWorkbook(fis)) {

     Sheet sheet = workbook.getSheet("FinalCart");

     if (sheet == null) {
         throw new IOException("FinalCart sheet not found.");
     }

     DataFormatter formatter = new DataFormatter();

     for (int i = 1; i <= sheet.getLastRowNum(); i++) {

         Row row = sheet.getRow(i);

         if (row == null) {
             continue;
         }

         String productId = formatter.formatCellValue(
             row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
         ).trim();

         // Stop when the summary section begins
         if (productId.isEmpty() ||
             productId.equalsIgnoreCase("Description")) {
             break;
         }

         String[] product = new String[5];

         for (int j = 0; j < 5; j++) {
             product[j] = formatter.formatCellValue(
                 row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
             ).trim();
         }

         finalCart.add(product);

         System.out.println(
             "Final Cart Product: " +
             java.util.Arrays.toString(product)
         );
     }
 }

 System.out.println(
     "Total products read from FinalCart: " + finalCart.size()
 );

 return finalCart;
}

}