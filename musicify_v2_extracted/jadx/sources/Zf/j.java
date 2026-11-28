package Zf;

import Uf.AbstractC2499z;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j<V> extends AbstractC2499z implements Future<V> {
    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return ((k.a) this).f28423a.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        return ((k.a) this).f28423a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return ((k.a) this).f28423a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return ((k.a) this).f28423a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return ((k.a) this).f28423a.get(j10, timeUnit);
    }
}
