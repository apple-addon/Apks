package Hh;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> extends AtomicInteger implements Th.b<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // Th.g
    public final boolean offer(T t9) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
