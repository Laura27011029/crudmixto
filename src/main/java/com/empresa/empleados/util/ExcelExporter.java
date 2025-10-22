package com.empresa.empleados.util;

import com.empresa.empleados.entity.Empleado;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelExporter {

    public static ByteArrayInputStream empleadosToExcel(List<Empleado> empleados) throws IOException {
        String[] COLUMNAS = {"ID", "Nombre", "Correo", "Cargo", "Salario"};
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Empleados");

            // Estilo de encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);

            // Encabezados
            Row headerRow = sheet.createRow(0);
            for (int col = 0; col < COLUMNAS.length; col++) {
                Cell cell = headerRow.createCell(col);
                cell.setCellValue(COLUMNAS[col]);
                cell.setCellStyle(headerStyle);
            }

            // Datos
            int rowIdx = 1;
            for (Empleado emp : empleados) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(emp.getId());
                row.createCell(1).setCellValue(emp.getNombre());
                row.createCell(2).setCellValue(emp.getEmail());
                row.createCell(3).setCellValue(emp.getCargo());
                row.createCell(4).setCellValue(emp.getSalario());
            }

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        }
    }
}
