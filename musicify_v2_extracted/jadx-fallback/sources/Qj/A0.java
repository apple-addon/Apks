package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends Rj.d<Qj.y0<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.Object> f15920a;

    public A0() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r2.f15920a = r0
            return
    }

    @Override // Rj.d
    public final boolean a(Rj.AbstractC2044b r1) {
            r0 = this;
            Qj.y0 r1 = (Qj.y0) r1
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r0.f15920a
            java.lang.Object r1 = r0.get()
            if (r1 == 0) goto Lc
            r0 = 0
            return r0
        Lc:
            Uj.y r1 = Qj.z0.f16279a
            r0.set(r1)
            r0 = 1
            return r0
    }

    @Override // Rj.d
    public final kotlin.coroutines.Continuation[] b(Rj.AbstractC2044b r1) {
            r0 = this;
            Qj.y0 r1 = (Qj.y0) r1
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r0.f15920a
            r1 = 0
            r0.set(r1)
            kotlin.coroutines.Continuation<kotlin.Unit>[] r0 = Rj.c.f18466a
            return r0
    }
}
