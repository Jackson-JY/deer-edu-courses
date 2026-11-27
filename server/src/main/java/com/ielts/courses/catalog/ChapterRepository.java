package com.ielts.courses.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ChapterRepository extends JpaRepository<Chapter, Long> {

    List<Chapter> findByCourseIdOrderBySortAsc(Long courseId);

    /** 稳定排序：sort 相同时按 id 兜底 */
    List<Chapter> findByCourseIdOrderBySortAscIdAsc(Long courseId);

    @Transactional
    long deleteByCourseId(Long courseId);
}
