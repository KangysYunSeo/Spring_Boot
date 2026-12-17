package com.example.demolombok1;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface MemberRepository extends CrudRepository<Member, Long> {
//기본적인 CRUD 메서드(save, findById, findAll, deleteById)자동 제공
}
