package top.monkeyans.ddd.domain.vo;

import java.time.LocalDateTime;

public record AuditInfo(LocalDateTime createTime, LocalDateTime updateTime) {
}
