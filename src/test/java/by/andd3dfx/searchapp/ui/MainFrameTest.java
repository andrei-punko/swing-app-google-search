package by.andd3dfx.searchapp.ui;

import by.andd3dfx.searchapp.search.model.SearchResultItem;
import org.junit.Test;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class MainFrameTest {

    @Test
    public void updateTablePopulatesUrls() {
        JTable table = new JTable(new DefaultTableModel());

        MainFrame.updateTable(List.of(
                new SearchResultItem("https://example.com/one", "One"),
                new SearchResultItem("https://example.com/two", "Two")
        ), table);

        assertThat(table.getColumnName(0), is("Search results"));
        assertThat(table.getRowCount(), is(2));
        assertThat(table.getValueAt(0, 0), is("https://example.com/one"));
        assertThat(table.getValueAt(1, 0), is("https://example.com/two"));
    }

    @Test
    public void updateTableClearsPreviousResults() {
        JTable table = new JTable(new DefaultTableModel());
        MainFrame.updateTable(List.of(new SearchResultItem("https://example.com/one", "One")), table);

        MainFrame.updateTable(List.of(), table);

        assertThat(table.getRowCount(), is(0));
    }
}
