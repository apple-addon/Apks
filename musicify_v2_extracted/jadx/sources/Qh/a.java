package Qh;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T> extends AtomicInteger implements Th.d<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // Th.g
    public final boolean offer(T t9) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
