package Sh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T> implements p522zh.k<T>, Ah.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Ah.b> f20646a;

    public a() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f20646a = r0
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r1.f20646a
            java.lang.Class r1 = r1.getClass()
            p229kg.b.d(r0, r2, r1)
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r0.f20646a
            Eh.b.a(r0)
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<Ah.b> r1 = r1.f20646a
            java.lang.Object r1 = r1.get()
            Eh.b r0 = Eh.b.DISPOSED
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }
}
