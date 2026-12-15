package by.andd3dfx.searchapp.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class SearchEventListener implements ActionListener {

    private final Runnable runnable;
    private final Executor executor;

    public SearchEventListener(Runnable runnable) {
        this(runnable, task -> CompletableFuture.runAsync(task));
    }

    SearchEventListener(Runnable runnable, Executor executor) {
        this.runnable = runnable;
        this.executor = executor;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        executor.execute(runnable);
    }
}
