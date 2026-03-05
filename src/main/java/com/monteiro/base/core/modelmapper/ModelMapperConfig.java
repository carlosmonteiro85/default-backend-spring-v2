package com.monteiro.base.core.modelmapper;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;

import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mapping.MappingException;


@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(false);

        // lancamento
/*        modelMapper.typeMap(ClassDTO.class, Classe.class).addMappings(mapper -> {
            mapper.skip(Classe::setSublist);
            mapper.using(ctx -> {
                Integer cod = (Integer) ctx.getSource();
                return cod != null ? ExempleEnum.findByCod(cod) : null;
            }).map(ClassDTO::getStatus, Classe::setStatus);
        });

        modelMapper.typeMap(Lancamento.class, LancamentoDTO.class).addMappings(mapper ->
                mapper.using(ctx -> {
                    StatusLancamentoEnum status = (StatusLancamentoEnum) ctx.getSource();
                    return status != null ? status.getCod() : null;
                }).map(Lancamento::getStatus, LancamentoDTO::setStatus)
        );*/

        Converter<String, BigDecimal> stringToBigDecimal = context -> {
            if (context.getSource() == null || context.getSource().isEmpty())
                return null;
            String formattedValue = context.getSource().replace(",", "");
            try {
                DecimalFormat decimalFormat = new DecimalFormat();
                decimalFormat.setParseBigDecimal(true);
                return (BigDecimal) decimalFormat.parse(formattedValue);
            } catch (ParseException e) {
                throw new MappingException("O valor: " + context.getSource() + " é inválido.");
            }
        };

        modelMapper.addConverter(stringToBigDecimal);

        return modelMapper;
    }
}