    package com.lucas.api_tabela_tarifaria_agua.core.domain;

    import com.lucas.api_tabela_tarifaria_agua.core.exception.DomainException;
    import lombok.Getter;

    import java.math.BigDecimal;

    @Getter
    public class FaixaConsumo {
        private Long id;
        private Integer faixaInicio;
        private Integer faixaFim;
        private BigDecimal valor;

        public FaixaConsumo(Integer faixaInicio, Integer faixaFim, BigDecimal valor) {
            if(faixaFim != null && faixaInicio >= faixaFim) {
                throw new DomainException("Faixa de consumo inicial deve ser menor que faixa de consumo final.");
            }
            setFaixaInicio(faixaInicio);
            setFaixaFim(faixaFim);
            setValor(valor);
        }

        public FaixaConsumo(Long id, Integer faixaInicio, Integer faixaFim, BigDecimal valor) {
            this(faixaInicio, faixaFim, valor);
            this.id = id;
        }

        private void setFaixaInicio(Integer faixaInicio) {
            if(faixaInicio == null || faixaInicio < 0) {
                throw new DomainException("Faixa de consumo inicial deve ser informada e ser maior ou igual a zero.");
            }
            this.faixaInicio = faixaInicio;
        }

        private void setFaixaFim(Integer faixaFim) {
            this.faixaFim = faixaFim;
        }

        private void setValor(BigDecimal valor) {
            if(valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
                throw new DomainException("Valor da faixa de consumo deve ser informado e ser maior que zero.");
            }
            this.valor = valor;
        }
    }
