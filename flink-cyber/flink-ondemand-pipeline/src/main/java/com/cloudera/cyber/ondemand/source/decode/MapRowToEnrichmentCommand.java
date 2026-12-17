package com.cloudera.cyber.ondemand.source.decode;

import com.cloudera.cyber.EnrichmentEntry;
import com.cloudera.cyber.commands.CommandType;
import com.cloudera.cyber.commands.EnrichmentCommand;
import org.apache.flink.streaming.api.functions.ProcessFunction;
import org.apache.flink.types.Row;
import org.apache.flink.util.Collector;

import java.util.Collections;
import java.util.Objects;

public class MapRowToEnrichmentCommand extends ProcessFunction<Row, EnrichmentCommand> {

    @Override
    public void processElement(Row row, ProcessFunction<Row, EnrichmentCommand>.Context context, Collector<EnrichmentCommand> collector) {
        EnrichmentCommand enrichmentCommand = EnrichmentCommand.builder().headers(Collections.emptyMap()).
                type(CommandType.ADD).
                payload(EnrichmentEntry.builder().
                        ts(Objects.requireNonNull(TimestampDecoder.decode(row.getField("ts")))).
                        type(row.getFieldAs("type")).
                        key(row.getFieldAs("key")).
                        entries(row.getFieldAs("entries")).build()).
                build();
        collector.collect(enrichmentCommand);
    }
}
