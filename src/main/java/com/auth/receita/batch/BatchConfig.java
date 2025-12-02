package com.auth.receita.batch;

import com.auth.receita.model.ContribuinteInput;
import com.auth.receita.model.DeclaracaoImposto;
import com.auth.receita.repository.DeclaracaoRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.data.builder.RepositoryItemWriterBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    @Bean
    public FlatFileItemReader<ContribuinteInput> reader() {
        return new FlatFileItemReaderBuilder<ContribuinteInput>()
                .name("contribuinteItemReader")
                .resource(new ClassPathResource("dados.csv"))
                .delimited()
                .names("cpf", "nome", "renda")
                .targetType(ContribuinteInput.class)
                .build();
    }

    @Bean
    public RepositoryItemWriter<DeclaracaoImposto> writer(DeclaracaoRepository repository) {
        return new RepositoryItemWriterBuilder<DeclaracaoImposto>()
                .repository(repository)
                .methodName("save")
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager,
                      FlatFileItemReader<ContribuinteInput> reader,
                      ImpostoProcessor processor,
                      RepositoryItemWriter<DeclaracaoImposto> writer) {
        return new StepBuilder("step-calculo-imposto", jobRepository)
                .<ContribuinteInput, DeclaracaoImposto>chunk(2, transactionManager) // O carrinho de mão leva 2 tijolos por vez
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job importUserJob(JobRepository jobRepository, Step step1) {
        return new JobBuilder("job-receita-federal", jobRepository)
                .start(step1)
                .build();
    }
}