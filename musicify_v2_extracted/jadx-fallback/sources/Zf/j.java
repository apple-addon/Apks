package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j<V> extends Uf.AbstractC2499z implements java.util.concurrent.Future<V> {
    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r1) {
            r0 = this;
            Zf.k$a r0 = (Zf.k.a) r0
            Zf.b r0 = r0.f28423a
            boolean r0 = r0.cancel(r1)
            return r0
    }

    @Override // java.util.concurrent.Future
    public final V get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r0 = this;
            Zf.k$a r0 = (Zf.k.a) r0
            Zf.b r0 = r0.f28423a
            java.lang.Object r0 = r0.get()
            return r0
    }

    @Override // java.util.concurrent.Future
    public final V get(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
            r0 = this;
            Zf.k$a r0 = (Zf.k.a) r0
            Zf.b r0 = r0.f28423a
            java.lang.Object r0 = r0.get(r1, r3)
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            Zf.k$a r0 = (Zf.k.a) r0
            Zf.b r0 = r0.f28423a
            boolean r0 = r0.isCancelled()
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r0 = this;
            Zf.k$a r0 = (Zf.k.a) r0
            Zf.b r0 = r0.f28423a
            boolean r0 = r0.isDone()
            return r0
    }
}
