package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b0 implements Ck.InterfaceC1029n, Fi.a, Rf.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f2301a;

    public b0(Fi.g r1) {
            r0 = this;
            if (r1 == 0) goto L8
            r0.<init>()
            r0.f2301a = r1
            return
        L8:
            r0 = 0
            I0(r0)
            r0 = 0
            throw r0
    }

    public /* synthetic */ b0(java.lang.Object r1) {
            r0 = this;
            r0.f2301a = r1
            r0.<init>()
            return
    }

    public static /* synthetic */ void I0(int r7) {
            r0 = 1
            if (r7 == r0) goto L6
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L8
        L6:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L8:
            r2 = 2
            if (r7 == r0) goto Ld
            r3 = 3
            goto Le
        Ld:
            r3 = r2
        Le:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl"
            r5 = 0
            if (r7 == r0) goto L1a
            java.lang.String r6 = "annotations"
            r3[r5] = r6
            goto L1c
        L1a:
            r3[r5] = r4
        L1c:
            if (r7 == r0) goto L21
            r3[r0] = r4
            goto L25
        L21:
            java.lang.String r4 = "getAnnotations"
            r3[r0] = r4
        L25:
            if (r7 == r0) goto L2b
            java.lang.String r4 = "<init>"
            r3[r2] = r4
        L2b:
            java.lang.String r1 = java.lang.String.format(r1, r3)
            if (r7 == r0) goto L37
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r1)
            goto L3c
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
        L3c:
            throw r7
    }

    public java.lang.String J0() {
            r2 = this;
            java.lang.String r2 = android.os.Build.MANUFACTURER
            java.lang.String r0 = android.os.Build.MODEL
            kotlin.jvm.internal.l.d(r0)
            kotlin.jvm.internal.l.d(r2)
            r1 = 0
            boolean r1 = Gj.w.E(r0, r2, r1)
            if (r1 == 0) goto L12
            return r0
        L12:
            java.lang.String r2 = r2.concat(r0)
            return r2
    }

    @Override // Ck.InterfaceC1029n
    public java.lang.Object U(float r1, I.C1250l0 r2, Ck.T r3) {
            r0 = this;
            java.lang.Object r0 = r0.f2301a
            V.Z r0 = (V.Z) r0
            java.lang.Object r0 = D1.c.c(r0, r1, r2, r3)
            return r0
    }

    @Override // Fi.a
    public Fi.g getAnnotations() {
            r0 = this;
            java.lang.Object r0 = r0.f2301a
            Fi.g r0 = (Fi.g) r0
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 1
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ck.InterfaceC1029n
    public Ck.InterfaceC1028m n0() {
            r1 = this;
            java.lang.Object r1 = r1.f2301a
            V.Z r1 = (V.Z) r1
            V.E r1 = r1.i()
            Ck.a0 r0 = new Ck.a0
            r0.<init>(r1)
            return r0
    }

    @Override // Rf.s
    public /* bridge */ /* synthetic */ java.lang.Object o() {
            r1 = this;
            java.lang.Object r1 = r1.f2301a
            Rf.p r1 = (Rf.p) r1
            java.lang.Object r1 = r1.o()
            Mf.t r0 = new Mf.t
            Mf.p r1 = (Mf.p) r1
            r0.<init>(r1)
            return r0
    }

    @Override // Ck.InterfaceC1029n
    public int t() {
            r0 = this;
            java.lang.Object r0 = r0.f2301a
            V.Z r0 = (V.Z) r0
            int r0 = r0.h()
            return r0
    }

    @Override // Ck.InterfaceC1029n
    public int u() {
            r0 = this;
            java.lang.Object r0 = r0.f2301a
            V.Z r0 = (V.Z) r0
            int r0 = r0.g()
            return r0
    }

    @Override // Ck.InterfaceC1029n
    public kotlin.Unit y(int r5, int r6) {
            r4 = this;
            java.lang.Object r4 = r4.f2301a
            V.Z r4 = (V.Z) r4
            O.D r0 = r4.f23087h
            boolean r0 = r0.b()
            if (r0 == 0) goto L20
            z0.C0 r0 = r4.f23084e
            java.lang.Object r0 = r0.getValue()
            V.H r0 = (V.H) r0
            Nj.G r0 = r0.f22997h
            V.Y r1 = new V.Y
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L20:
            r0 = 0
            r4.j(r5, r6, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
