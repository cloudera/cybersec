package com.cloudera.cyber.ondemand.source.decode;

import com.cloudera.cyber.rules.DynamicRuleCommandType;
import com.cloudera.cyber.rules.RuleType;
import com.cloudera.cyber.scoring.ScoringRule;
import com.cloudera.cyber.scoring.ScoringRuleCommand;
import org.apache.flink.streaming.api.functions.ProcessFunction;
import org.apache.flink.types.Row;
import org.apache.flink.util.Collector;

import java.time.Instant;
import java.util.Collections;
import java.util.Objects;

public class MapRowToScoringRuleCommand extends ProcessFunction<Row, ScoringRuleCommand> {
    @Override
    public void processElement(Row row, ProcessFunction<Row, ScoringRuleCommand>.Context context, Collector<ScoringRuleCommand> collector) {
        String ruleId = row.getFieldAs("ruleid");
        ScoringRuleCommand scoringRuleCommand = ScoringRuleCommand.builder().headers(Collections.emptyMap()).
                id(row.getFieldAs("commandid")).
                type(DynamicRuleCommandType.UPSERT).
                ts(Objects.requireNonNull(TimestampDecoder.decode(row.getField("ts")))).
                ruleId(ruleId).
                rule(ScoringRule.builder().id(ruleId).
                                name(row.getFieldAs("rulename")).
                                order(row.getFieldAs("ruleorder")).
                                version(row.getFieldAs("ruleversion")).
                                tsStart(Instant.ofEpochSecond(Objects.requireNonNull(TimestampDecoder.decode(row.getField("tsstart"))))).
                                tsEnd(Instant.ofEpochSecond(Objects.requireNonNull(TimestampDecoder.decode(row.getField("tsend"))))).
                                ruleScript(row.getFieldAs("rulescript")).
                                type(RuleType.valueOf(row.getFieldAs("ruletype"))).
                                enabled(row.getFieldAs("ruleenabled")).
                                build()).
                build();
        collector.collect(scoringRuleCommand);
    }
}
