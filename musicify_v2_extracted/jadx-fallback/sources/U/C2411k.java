package U;

/* JADX INFO: renamed from: U.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2411k extends W.r<U.C2408h> implements U.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.y0<U.C2408h> f21669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F.A f21670b;

    public C2411k(p308oi.l<? super U.E, kotlin.Unit> r2) {
            r1 = this;
            r1.<init>()
            W.y0 r0 = new W.y0
            r0.<init>()
            r1.f21669a = r0
            r2.invoke(r1)
            return
    }

    @Override // U.E
    public final void b(int r2, p308oi.l r3, p308oi.l r4, H0.h r5) {
            r1 = this;
            U.h r0 = new U.h
            r0.<init>(r3, r4, r5)
            W.y0<U.h> r1 = r1.f21669a
            r1.a(r2, r0)
            return
    }

    @Override // U.E
    public final void e(java.lang.String r4, H0.h r5) {
            r3 = this;
            F.A r0 = r3.f21670b
            if (r0 != 0) goto Lb
            F.A r0 = new F.A
            r0.<init>()
            r3.f21670b = r0
        Lb:
            W.y0<U.h> r1 = r3.f21669a
            int r2 = r1.f24646b
            r0.e(r2)
            int r0 = r1.f24646b
            U.j r1 = new U.j
            r1.<init>(r5, r0)
            H0.h r5 = new H0.h
            r0 = -1588696110(0xffffffffa14e6bd2, float:-6.9938214E-19)
            r2 = 1
            r5.<init>(r0, r1, r2)
            r0 = 0
            r3.g(r4, r0, r5)
            return
    }

    @Override // U.E
    public final void g(java.lang.Object r5, java.lang.String r6, p308oi.q r7) {
            r4 = this;
            U.h r0 = new U.h
            if (r5 == 0) goto Lb
            D0.b r1 = new D0.b
            r2 = 2
            r1.<init>(r5, r2)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            K.b0 r5 = new K.b0
            r2 = 2
            r5.<init>(r6, r2)
            U.i r6 = new U.i
            r6.<init>(r7)
            H0.h r7 = new H0.h
            r2 = -857469575(0xffffffffcce40d79, float:-1.19565256E8)
            r3 = 1
            r7.<init>(r2, r6, r3)
            r0.<init>(r1, r5, r7)
            W.y0<U.h> r4 = r4.f21669a
            r4.a(r3, r0)
            return
    }

    @Override // W.r
    public final W.y0 i() {
            r0 = this;
            W.y0<U.h> r0 = r0.f21669a
            return r0
    }
}
