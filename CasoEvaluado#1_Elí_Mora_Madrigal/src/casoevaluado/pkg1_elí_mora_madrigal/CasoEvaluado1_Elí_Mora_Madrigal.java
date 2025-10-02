/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casoevaluado.pkg1_elí_mora_madrigal;

import javax.swing.JOptionPane;

/**
 *
 * @author elimm
 */
public class CasoEvaluado1_Elí_Mora_Madrigal {
    
    public static void main(String[] args) {
        
        String nombre = JOptionPane.showInputDialog(null, "Digite su nombre: ");
        String apellidos = JOptionPane.showInputDialog(null, "Digite sus apellidos: ");
        int salarioinicial = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite su salario: "));
        double montoSEM = (salarioinicial * 0.0925);
        double montoIVM = (salarioinicial * 0.0508);
        double montoAsociacion = (salarioinicial * 0.025);
        double impuestoSalario=0;
        
        if (salarioinicial > 2373000){
            impuestoSalario = (salarioinicial - 2373000) * 0.2 ;
             if (salarioinicial > 1352000 && salarioinicial <= 2373000){
                impuestoSalario = (salarioinicial - 1352000) * 0.15 ;
                if (salarioinicial > 922000 && salarioinicial <= 1352000){
                    impuestoSalario = (salarioinicial - 922000) * 0.1 ;
                    if (salarioinicial <= 922000){
                        impuestoSalario = 0;
                
                        
                    }
                }  
            }
        
        }
        double salariofinal = ((((salarioinicial - montoSEM) - montoIVM) - montoAsociacion) - impuestoSalario);
        JOptionPane.showMessageDialog(null, "La empresa deberá abonar a la CCSS el monto de "+ (montoSEM + montoIVM) +" por concepto\n" +
        "de SEM y IVM." );
        JOptionPane.showMessageDialog(null, "La empresa deberá abonar a la CCSS el monto de "+ (montoSEM + montoIVM));
        JOptionPane.showMessageDialog(null, "La empresa deberá abonar al gobierno un monto de "+ impuestoSalario + " por concepto\n" +
        "impuesto al salario"); 
        JOptionPane.showMessageDialog(null, "Para la asociación de la empresa se le asigna un valor "+montoAsociacion);
        JOptionPane.showMessageDialog(null, "El salario del empleado es de "+ salariofinal);
       
        
    
    }
}
