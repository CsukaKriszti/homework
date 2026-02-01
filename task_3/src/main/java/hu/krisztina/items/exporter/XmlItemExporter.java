package hu.krisztina.items.exporter;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import hu.krisztina.items.model.Item;

import java.io.File;
import java.util.List;

public class XmlItemExporter implements ItemExporter {

    @Override
    public void export(List<Item> items) throws Exception {
        XmlMapper mapper = new XmlMapper();
        mapper.writeValue(new File("items.xml"), items);
    }
}