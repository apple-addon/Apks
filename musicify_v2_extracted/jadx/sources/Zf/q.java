package Zf;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface q<V> extends Future<V> {
    void o(Runnable runnable, Executor executor);
}
