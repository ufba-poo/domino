package br.ufba.poo.lista3;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.junit.Test;

public class PecaDominoTest {

    @Test
    public void testGetNumeros() {
        PecaDomino domino = new PecaDomino(-50, 99);
        List<Integer> expected = Arrays.asList(-50, 99);
        List<Integer> result = new ArrayList<Integer>(domino.getNumeros());
        assertEquals(expected, result);
    }

    @Test
    public void testGetNumeros2() {
        PecaDomino domino = new PecaDomino(947, -346);
        List<Integer> expected = Arrays.asList(947, -346);
        List<Integer> result = new ArrayList<Integer>(domino.getNumeros());
        assertTrue(expected.equals(result));
    }

    @Test
    public void testPossuiNumero() {
        PecaDomino domino = new PecaDomino(5, 6);
        assertTrue(domino.possuiNumero(5));
        assertTrue(domino.possuiNumero(6));
        assertFalse(domino.possuiNumero(0));
    }

    @Test
    public void testPossuiNumero2() {
        PecaDomino domino = new PecaDomino(54, 64);
        assertTrue(domino.possuiNumero(54));
        assertTrue(domino.possuiNumero(64));
        assertFalse(domino.possuiNumero(5));
    }

    @Test
    public void testImutabilidade() {
        PecaDomino domino = new PecaDomino(5, 6);
        Collection<Integer> numeros = domino.getNumeros();
        try {
            numeros.remove(6);
            numeros.add(4);
        } catch (Exception e) {
        }
        List<Integer> expected = Arrays.asList(5, 6);
        List<Integer> result = new ArrayList<Integer>(domino.getNumeros());
        assertEquals(expected, result);
    }

    @Test
    public void testImutabilidade2() {
        PecaDomino domino = new PecaDomino(51, 61);
        Collection<Integer> numeros = domino.getNumeros();
        try {
            numeros.remove(61);
            numeros.add(41);
        } catch (Exception e) {
        }
        List<Integer> expected = Arrays.asList(51, 61);
        List<Integer> result = new ArrayList<Integer>(domino.getNumeros());
        assertTrue(expected.equals(result));
        assertFalse(domino.possuiNumero(41));
        assertTrue(domino.possuiNumero(61));
    }
}

