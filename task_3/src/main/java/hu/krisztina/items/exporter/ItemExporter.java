package hu.krisztina.items.exporter;

import hu.krisztina.items.model.Item;
import java.util.List;

public interface ItemExporter {
    void export(List<Item> items) throws Exception;
}