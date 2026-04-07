package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClipboardFactoryTest {

    @Test
    public void testCriacaoFamiliaWindows() {
        ClipboardFactory factory = new WindowsClipboardFactory();
        ConteudoTexto texto = factory.criarTexto();
        ConteudoImagem imagem = factory.criarImagem();

        assertTrue(texto instanceof TextoWindows);
        assertTrue(imagem instanceof ImagemWindows);
    }

    @Test
    public void testCriacaoFamiliaMac() {
        ClipboardFactory factory = new MacClipboardFactory();
        ConteudoTexto texto = factory.criarTexto();
        ConteudoImagem imagem = factory.criarImagem();

        assertTrue(texto instanceof TextoMac);
        assertTrue(imagem instanceof ImagemMac);
    }
}