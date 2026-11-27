package com.ielts.courses.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {

    List<Lesson> findByCourseIdOrderBySortAsc(Long courseId);

    List<Lesson> findByChapterIdOrderBySortAsc(Long chapterId);

    /** 稳定排序：sort 相同时按 id 兜底，避免顺序不确定 */
    List<Lesson> findByChapterIdOrderBySortAscIdAsc(Long chapterId);

    /** 该章节当前最大 sort，用于新课时追加到末尾 */
    @Query("select coalesce(max(l.sort), -1) from Lesson l where l.chapterId = :chapterId")
    int findMaxSortByChapterId(@Param("chapterId") Long chapterId);

    long countByCourseId(Long courseId);

    /** 已被课时绑定的点播 fileId，用于「从点播选择」时排除 */
    @Query("select l.vodFileId from Lesson l where l.vodFileId is not null and l.vodFileId <> ''")
    List<String> findBoundVodFileIds();

    @Transactional
    long deleteByCourseId(Long courseId);

    /** 批量查询多门课程的课时数，返回 [courseId, count] 列表 */
    @Query("select l.courseId, count(l) from Lesson l where l.courseId in :courseIds group by l.courseId")
    List<Object[]> countByCourseIdBatch(@Param("courseIds") List<Long> courseIds);
}
