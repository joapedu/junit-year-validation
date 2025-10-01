package br.ufrn.imd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("ProximoDia - Testes de Validação e Cálculo")
public class ProximoDiaTest {

    @Nested
    @DisplayName("Validação de Ano")
    class ValidacaoAno {

        @Test
        @DisplayName("Deve rejeitar ano menor que 1900")
        void deveRejeitarAnoMenorQue1900() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(1899, 5, 15)
            );
        }

        @Test
        @DisplayName("Deve aceitar ano igual a 1900")
        void deveAceitarAnoIgual1900() {
            String resultado = ProximoDia.proximoDia(1900, 1, 1);
            assertEquals("1900/01/02", resultado);
        }

        @Test
        @DisplayName("Deve processar ano intermediário corretamente")
        void deveProcessarAnoIntermediario() {
            String resultado = ProximoDia.proximoDia(2000, 6, 15);
            assertEquals("2000/06/16", resultado);
        }

        @Test
        @DisplayName("Deve aceitar ano igual a 2100")
        void deveAceitarAnoIgual2100() {
            String resultado = ProximoDia.proximoDia(2100, 12, 30);
            assertEquals("2100/12/31", resultado);
        }

        @Test
        @DisplayName("Deve rejeitar ano maior que 2100")
        void deveRejeitarAnoMaiorQue2100() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(2101, 5, 15)
            );
        }

        @Test
        @DisplayName("Deve rejeitar ano resultante maior que 2100")
        void deveRejeitarAnoResultanteMaiorQue2100() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(2100, 12, 31)
            );
        }
    }

    @Nested
    @DisplayName("Validação de Mês")
    class ValidacaoMes {

        @Test
        @DisplayName("Deve rejeitar mês menor que 1")
        void deveRejeitarMesMenorQue1() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(2000, 0, 15)
            );
        }

        @Test
        @DisplayName("Deve aceitar mês igual a 1")
        void deveAceitarMesIgual1() {
            String resultado = ProximoDia.proximoDia(2000, 1, 15);
            assertEquals("2000/01/16", resultado);
        }

        @Test
        @DisplayName("Deve processar mês intermediário corretamente")
        void deveProcessarMesIntermediario() {
            String resultado = ProximoDia.proximoDia(2000, 7, 15);
            assertEquals("2000/07/16", resultado);
        }

        @Test
        @DisplayName("Deve aceitar mês igual a 12")
        void deveAceitarMesIgual12() {
            String resultado = ProximoDia.proximoDia(2000, 12, 15);
            assertEquals("2000/12/16", resultado);
        }

        @Test
        @DisplayName("Deve rejeitar mês maior que 12")
        void deveRejeitarMesMaiorQue12() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(2000, 13, 15)
            );
        }
    }

    @Nested
    @DisplayName("Validação de Dia")
    class ValidacaoDia {

        @Test
        @DisplayName("Deve rejeitar dia menor que 1")
        void deveRejeitarDiaMenorQue1() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(2000, 5, 0)
            );
        }

        @Test
        @DisplayName("Deve aceitar dia igual a 1")
        void deveAceitarDiaIgual1() {
            String resultado = ProximoDia.proximoDia(2000, 5, 1);
            assertEquals("2000/05/02", resultado);
        }

        @Test
        @DisplayName("Deve processar dia intermediário corretamente")
        void deveProcessarDiaIntermediario() {
            String resultado = ProximoDia.proximoDia(2000, 5, 15);
            assertEquals("2000/05/16", resultado);
        }

        @Test
        @DisplayName("Deve rejeitar dia inválido para o mês")
        void deveRejeitarDiaInvalidoParaMes() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(2000, 4, 31)
            );
        }
    }

    @Nested
    @DisplayName("Transições de Meses")
    class TransicoesMeses {

        @ParameterizedTest(name = "Transição do mês {0} para o mês {1}")
        @CsvSource({
            "2000, 1, 31, 2000/02/01",
            "2000, 3, 31, 2000/04/01",
            "2000, 5, 31, 2000/06/01",
            "2000, 7, 31, 2000/08/01",
            "2000, 8, 31, 2000/09/01",
            "2000, 10, 31, 2000/11/01"
        })
        @DisplayName("Deve transicionar corretamente entre meses com 31 dias")
        void deveTransicionarCorretamenteEntreMeses(int ano, int mes, int dia, String esperado) {
            String resultado = ProximoDia.proximoDia(ano, mes, dia);
            assertEquals(esperado, resultado);
        }

        @Test
        @DisplayName("Deve transicionar de mês com 31 dias para mês seguinte")
        void deveTransicionarMesCom31Dias() {
            String resultado = ProximoDia.proximoDia(2000, 1, 31);
            assertEquals("2000/02/01", resultado);
        }

        @Test
        @DisplayName("Deve transicionar de mês com 30 dias para mês seguinte")
        void deveTransicionarMesCom30Dias() {
            String resultado = ProximoDia.proximoDia(2000, 4, 30);
            assertEquals("2000/05/01", resultado);
        }

        @Test
        @DisplayName("Deve transicionar de último dia do ano para próximo ano")
        void deveTransicionarParaProximoAno() {
            String resultado = ProximoDia.proximoDia(2000, 12, 31);
            assertEquals("2001/01/01", resultado);
        }
    }

    @Nested
    @DisplayName("Anos Bissextos")
    class AnosBissextos {

        @Test
        @DisplayName("Deve processar 28 de fevereiro em ano não bissexto")
        void deveProcessarFevereiro28EmAnoNaoBissexto() {
            String resultado = ProximoDia.proximoDia(2001, 2, 28);
            assertEquals("2001/03/01", resultado);
        }

        @Test
        @DisplayName("Deve rejeitar 29 de fevereiro em ano não bissexto")
        void deveRejeitarFevereiro29EmAnoNaoBissexto() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(2001, 2, 29)
            );
        }

        @Test
        @DisplayName("Deve processar 29 de fevereiro em ano bissexto")
        void deveProcessarFevereiro29EmAnoBissexto() {
            String resultado = ProximoDia.proximoDia(2000, 2, 29);
            assertEquals("2000/03/01", resultado);
        }

        @Test
        @DisplayName("Deve processar 28 de fevereiro em ano bissexto")
        void deveProcessarFevereiro28EmAnoBissexto() {
            String resultado = ProximoDia.proximoDia(2000, 2, 28);
            assertEquals("2000/02/29", resultado);
        }

        @Test
        @DisplayName("Deve identificar ano bissexto divisível por 400")
        void deveIdentificarAnoBissextoDivisivelPor400() {
            String resultado = ProximoDia.proximoDia(2000, 2, 29);
            assertEquals("2000/03/01", resultado);
        }

        @Test
        @DisplayName("Deve rejeitar 29 de fevereiro em ano divisível por 100 mas não por 400")
        void deveRejeitarAnoNaoBissextoDivisivelPor100() {
            assertThrows(IllegalArgumentException.class, () -> 
                ProximoDia.proximoDia(1900, 2, 29)
            );
        }

        @Test
        @DisplayName("Deve identificar ano bissexto divisível por 4")
        void deveIdentificarAnoBissextoDivisivelPor4() {
            String resultado = ProximoDia.proximoDia(2004, 2, 29);
            assertEquals("2004/03/01", resultado);
        }
    }

    @Nested
    @DisplayName("Formatação de Saída")
    class FormatacaoSaida {

        @Test
        @DisplayName("Deve formatar data com zeros à esquerda")
        void deveFormatarComZerosAEsquerda() {
            String resultado = ProximoDia.proximoDia(2025, 8, 31);
            assertEquals("2025/09/01", resultado);
        }

        @ParameterizedTest(name = "Formatação: {0}/{1}/{2} -> {3}")
        @CsvSource({
            "2000, 1, 1, 2000/01/02",
            "2000, 9, 9, 2000/09/10",
            "1999, 12, 31, 2000/01/01"
        })
        @DisplayName("Deve formatar corretamente diferentes datas")
        void deveFormatarCorretamenteDiferentesDatas(int ano, int mes, int dia, String esperado) {
            String resultado = ProximoDia.proximoDia(ano, mes, dia);
            assertEquals(esperado, resultado);
        }
    }
}

