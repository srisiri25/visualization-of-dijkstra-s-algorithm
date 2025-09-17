/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package newpackage;

import javax.swing.SwingUtilities;

/**
 *
 * @author Gottumukkala
 */
public class run {
    public static void main(String []args)
    {
        SwingUtilities.invokeLater(GameFrame::new);
    }
    
}
