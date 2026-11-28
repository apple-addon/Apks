package G6;

import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> extends LinkedBlockingDeque<T> {
    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public final boolean offer(T t9) {
        return offerFirst(t9);
    }
}
