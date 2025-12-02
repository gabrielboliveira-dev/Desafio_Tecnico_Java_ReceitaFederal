package com.auth.receita.batch;

import com.auth.receita.model.ContribuinteInput;
import com.auth.receita.model.DeclaracaoImposto;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class ImpostoProcessor implements ItemProcessor<ContribuinteInput, DeclaracaoImposto> {

    @Override
    public DeclaracaoImposto process(ContribuinteInput item) throws Exception {
        double renda = item.getRenda();
        double imposto = 0;
        String status = "ISENTO";

        if (renda > 28000 && renda <= 50000) {
            imposto = renda * 0.15;
            status = "TRIBUTAVEL";
        } else if (renda > 50000) {
            imposto = renda * 0.275;
            status = "TRIBUTAVEL";
        }

        System.out.println("Processando CPF: " + item.getCpf());

        return new DeclaracaoImposto(item.getCpf(), imposto, status);
    }
}