package p331q0;

/* JADX INFO: renamed from: q0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5765j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sb.N2 f69201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ck.h0 f69202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<T, java.lang.Boolean> f69203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p331q0.C5756e0 f69204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f69205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.M f69206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C7012z0 f69207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C7012z0 f69208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.C0 f69209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f69210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p331q0.C5759g f69211k;

    public C5765j(p331q0.N r1, Sb.N2 r2, Ck.h0 r3, I.R0 r4, p308oi.l r5) {
            r0 = this;
            r0.<init>()
            r0.f69201a = r2
            r0.f69202b = r3
            r0.f69203c = r5
            q0.e0 r2 = new q0.e0
            r2.<init>()
            r0.f69204d = r2
            q0.i r2 = new q0.i
            r2.<init>(r0)
            z0.C0 r1 = C4.f.h(r1)
            r0.f69205e = r1
            O4.C r1 = new O4.C
            r2 = 6
            r1.<init>(r0, r2)
            C4.f.f(r1)
            F7.v r1 = new F7.v
            r1.<init>(r0, r2)
            z0.M r1 = C4.f.f(r1)
            r0.f69206f = r1
            z0.z0 r1 = new z0.z0
            r2 = 2143289344(0x7fc00000, float:NaN)
            r1.<init>(r2)
            r0.f69207g = r1
            z0.G1 r1 = p506z0.G1.f85886a
            K.k1 r2 = new K.k1
            r3 = 8
            r2.<init>(r0, r3)
            C4.f.g(r2, r1)
            z0.z0 r1 = new z0.z0
            r2 = 0
            r1.<init>(r2)
            r0.f69208h = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f69209i = r1
            q0.g0 r1 = new q0.g0
            bi.y r2 = p042bi.y.f36259a
            r1.<init>(r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f69210j = r1
            q0.g r1 = new q0.g
            r1.<init>(r0)
            r0.f69211k = r1
            return
    }

    public final java.lang.Object a(K.O0 r9, p331q0.C5761h r10, p150gi.c r11) {
            r8 = this;
            boolean r0 = r11 instanceof p331q0.C5755e
            if (r0 == 0) goto L13
            r0 = r11
            q0.e r0 = (p331q0.C5755e) r0
            int r1 = r0.f69139c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f69139c = r1
            goto L18
        L13:
            q0.e r0 = new q0.e
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f69137a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f69139c
            oi.l<T, java.lang.Boolean> r3 = r8.f69203c
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 1
            z0.z0 r6 = r8.f69207g
            if (r2 == 0) goto L37
            if (r2 != r5) goto L2f
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L2d
            goto L53
        L2d:
            r9 = move-exception
            goto L88
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            p020ai.r.b(r11)
            q0.e0 r11 = r8.f69204d     // Catch: java.lang.Throwable -> L2d
            q0.f r2 = new q0.f     // Catch: java.lang.Throwable -> L2d
            r7 = 0
            r2.<init>(r7, r10, r8)     // Catch: java.lang.Throwable -> L2d
            r0.f69139c = r5     // Catch: java.lang.Throwable -> L2d
            r11.getClass()     // Catch: java.lang.Throwable -> L2d
            q0.f0 r10 = new q0.f0     // Catch: java.lang.Throwable -> L2d
            r10.<init>(r9, r11, r2, r7)     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r9 = Nj.H.e(r10, r0)     // Catch: java.lang.Throwable -> L2d
            if (r9 != r1) goto L53
            return r1
        L53:
            q0.J r9 = r8.b()
            float r10 = r6.a()
            java.lang.Object r9 = r9.b(r10)
            if (r9 == 0) goto L85
            float r10 = r6.a()
            q0.J r11 = r8.b()
            float r11 = r11.c(r9)
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 > 0) goto L85
            java.lang.Object r10 = r3.invoke(r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L85
            r8.c(r9)
        L85:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L88:
            q0.J r10 = r8.b()
            float r11 = r6.a()
            java.lang.Object r10 = r10.b(r11)
            if (r10 == 0) goto Lba
            float r11 = r6.a()
            q0.J r0 = r8.b()
            float r0 = r0.c(r10)
            float r11 = r11 - r0
            float r11 = java.lang.Math.abs(r11)
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 > 0) goto Lba
            java.lang.Object r11 = r3.invoke(r10)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lba
            r8.c(r10)
        Lba:
            throw r9
    }

    public final p331q0.J<T> b() {
            r0 = this;
            z0.C0 r0 = r0.f69210j
            java.lang.Object r0 = r0.getValue()
            q0.J r0 = (p331q0.J) r0
            return r0
    }

    public final void c(T r1) {
            r0 = this;
            z0.C0 r0 = r0.f69205e
            r0.setValue(r1)
            return
    }
}
