package com.example.demolombok1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j

public class SpringJdbcApplication implements ApplicationRunner {
    private final MemberRepository memberRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception{
        //create
//        Member member = Member.builder()
//                .name("Bryne")
//                .email("Blank5@gmail.com").age(20).build();
//        memberRepository.save(member);

        //update
//        member.setAge(21);
//        memberRepository.save(member);

        //find all members
        var members = memberRepository.findAll();
        log.info("{}", members);

        //find member
        var member = memberRepository.findById(1L);
        log.info("{}", member);
    }
}
