package p533Zf;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p434Uf.AbstractC6836z;

/* JADX INFO: renamed from: Zf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractFutureC8290j<V> extends AbstractC6836z implements Future<V> {
    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return ((AbstractC8291k.a) this).f28830a.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        return ((AbstractC8291k.a) this).f28830a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return ((AbstractC8291k.a) this).f28830a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return ((AbstractC8291k.a) this).f28830a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return ((AbstractC8291k.a) this).f28830a.get(j10, timeUnit);
    }
}
