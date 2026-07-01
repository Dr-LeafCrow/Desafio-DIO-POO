import br.com.dio.desafio.dominio.*;

import java.time.LocalDate;

public class Main {
    static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("curso java");
        curso1.setDescricao("descrição curso de java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso arte");
        curso2.setDescricao("descrição curso de arte");
        curso2.setCargaHoraria(6);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("mentoria de java");
        mentoria.setDescricao("descrição da mentoria de java");
        mentoria.setData(LocalDate.now());

//        System.out.println(curso1);
//        System.out.println(curso2);
//        System.out.println(mentoria);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp java developer");
        bootcamp.setDescricao("Descrição Bootcamp java developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devAlberto = new Dev();
        devAlberto.setNome("Alberto");
        devAlberto.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos Alberto" + devAlberto.getConteudosInscritos());

            System.out.println("___________");

        devAlberto.progredir();
        devAlberto.progredir();
        System.out.println("Conteúdos Inscritos Alberto" + devAlberto.getConteudosInscritos());
        System.out.println("Conteúdos Concluidos Alberto" + devAlberto.getConteudosConcluidos());
        System.out.println("XP:" + devAlberto.calcularTotalXp());

            System.out.println("_________________");

        Dev devEnrique = new Dev();
        devEnrique.inscreverBootcamp(bootcamp);
        devEnrique.setNome("Enrique");
        System.out.println("Conteúdos Inscritos Enrique" + devEnrique.getConteudosInscritos());

            System.out.println("__________");

        devEnrique.progredir();
        devEnrique.progredir();
        devEnrique.progredir();
        System.out.println("Conteúdos Inscritos Enrique" + devEnrique.getConteudosInscritos());
        System.out.println("Conteúdos Concluidos Enrique" + devEnrique.getConteudosConcluidos());
        System.out.println("Xp" + devEnrique.calcularTotalXp());

    }
}
