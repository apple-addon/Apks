package Qh;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> extends AtomicLong implements Th.d<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // Th.g
    public final boolean offer(T t9) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
