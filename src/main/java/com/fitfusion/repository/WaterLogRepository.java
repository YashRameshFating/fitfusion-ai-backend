
package com.fitfusion.repository;

import com.fitfusion.entity.WaterLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface WaterLogRepository extends JpaRepository<WaterLog, Long> {

    List<WaterLog> findByUserId(Long userId);
    List<WaterLog> findByLogDate(LocalDate logDate);
    List<WaterLog>  findByUserIdAndLogDate(Long userId,LocalDate logDate);

}