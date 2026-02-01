package hu.krisztina.items.service;

import hu.krisztina.items.exporter.ItemExporter;
import hu.krisztina.items.model.Item;

import java.util.List;

public class ItemService {

    private final ItemExporter exporter;

    public ItemService(ItemExporter exporter) {
        this.exporter = exporter;
    }

    public void exportItems(List<Item> items) throws Exception {
        exporter.export(items);
    }
}