package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V<T> extends Uj.u<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f13590e = null;
    private volatile /* synthetic */ int _decision$volatile;

    static {
            java.lang.Class<Nj.V> r0 = Nj.V.class
            java.lang.String r1 = "_decision$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Nj.V.f13590e = r0
            return
    }

    public V() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // Uj.u, Nj.C1733x0
    public final void K(java.lang.Object r1) {
            r0 = this;
            r0.M(r1)
            return
    }

    @Override // Uj.u, Nj.C1733x0
    public final void M(java.lang.Object r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.V.f13590e
            int r1 = r0.get(r3)
            if (r1 == 0) goto L21
            r0 = 1
            if (r1 != r0) goto L19
            kotlin.coroutines.Continuation<T> r3 = r3.f22960d
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            java.lang.Object r4 = Eg.b.f(r4)
            Uj.C2509h.a(r4, r3)
            return
        L19:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Already resumed"
            r3.<init>(r4)
            throw r3
        L21:
            r1 = 2
            r2 = 0
            boolean r0 = r0.compareAndSet(r3, r2, r1)
            if (r0 == 0) goto L0
            return
    }
}
