package br.ufrn.imd;

public class ProximoDia {

    private static final int ANO_MINIMO = 1900;
    private static final int ANO_MAXIMO = 2100;
    private static final int MES_MINIMO = 1;
    private static final int MES_MAXIMO = 12;
    private static final int DIA_MINIMO = 1;
    private static final int DIAS_MES_31 = 31;
    private static final int DIAS_MES_30 = 30;
    private static final int DIAS_FEVEREIRO_BISSEXTO = 29;
    private static final int DIAS_FEVEREIRO_NORMAL = 28;

    public static String proximoDia(int ano, int mes, int dia) {
        validarData(ano, mes, dia);

        int novoAno = ano;
        int novoMes = mes;
        int novoDia = dia + 1;

        int diasNoMes = obterDiasNoMes(ano, mes);

        if (novoDia > diasNoMes) {
            novoDia = DIA_MINIMO;
            novoMes++;

            if (novoMes > MES_MAXIMO) {
                novoMes = MES_MINIMO;
                novoAno++;
                validarAnoResultante(novoAno);
            }
        }

        return formatarData(novoAno, novoMes, novoDia);
    }

    private static void validarData(int ano, int mes, int dia) {
        validarAno(ano);
        validarMes(mes);
        validarDia(ano, mes, dia);
    }

    private static void validarAno(int ano) {
        if (ano < ANO_MINIMO || ano > ANO_MAXIMO) {
            throw new IllegalArgumentException(
                String.format("Ano deve estar entre %d e %d", ANO_MINIMO, ANO_MAXIMO)
            );
        }
    }

    private static void validarAnoResultante(int ano) {
        if (ano > ANO_MAXIMO) {
            throw new IllegalArgumentException(
                String.format("Ano resultante excede o limite máximo de %d", ANO_MAXIMO)
            );
        }
    }

    private static void validarMes(int mes) {
        if (mes < MES_MINIMO || mes > MES_MAXIMO) {
            throw new IllegalArgumentException(
                String.format("Mês deve estar entre %d e %d", MES_MINIMO, MES_MAXIMO)
            );
        }
    }

    private static void validarDia(int ano, int mes, int dia) {
        if (dia < DIA_MINIMO) {
            throw new IllegalArgumentException(
                String.format("Dia deve ser maior ou igual a %d", DIA_MINIMO)
            );
        }

        int diasNoMes = obterDiasNoMes(ano, mes);
        if (dia > diasNoMes) {
            throw new IllegalArgumentException(
                String.format("Dia inválido para o mês %02d/%d. Máximo: %d", mes, ano, diasNoMes)
            );
        }
    }

    private static int obterDiasNoMes(int ano, int mes) {
        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return DIAS_MES_31;
            case 4: case 6: case 9: case 11:
                return DIAS_MES_30;
            case 2:
                return ehAnoBissexto(ano) ? DIAS_FEVEREIRO_BISSEXTO : DIAS_FEVEREIRO_NORMAL;
            default:
                throw new IllegalArgumentException(
                    String.format("Mês inválido: %d", mes)
                );
        }
    }

    private static boolean ehAnoBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

    private static String formatarData(int ano, int mes, int dia) {
        return String.format("%04d/%02d/%02d", ano, mes, dia);
    }
}

