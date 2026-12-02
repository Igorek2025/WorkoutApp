package ru.igorek.diplom.Workout.app;

import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WorkoutAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkoutAppApplication.class, args);
	}

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration()
                .setSkipNullEnabled(true)
                .setPropertyCondition(Conditions.isNotNull());

        return mapper;
    }
}

// Для получения кода в текстовом файле
// cd Workout-app; Get-ChildItem -Path src, pom.xml, dockerfile, docker-compose.yml -Recurse -File | ForEach-Object { "=== $($_.Name) ==="; Get-Content $_.FullName } | Out-File -Encoding utf8 backend.txt

//сборка проекта докер
//cd "Workout-app"
//./mvnw package
//docker compose down
//docker compose up --build