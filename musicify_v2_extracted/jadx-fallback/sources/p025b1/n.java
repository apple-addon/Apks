package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends Z0.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f34961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f34962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p025b1.j f34963h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f34964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34965k;
    public V0.C2559z l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p025b1.n f34966a;

        public a(p025b1.n r1) {
                r0 = this;
                r0.f34966a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                b1.n r1 = r1.f34966a
                z0.C0 r1 = r1.f34964j
                r1.setValue(r0)
                return r0
        }
    }

    public n() {
            r1 = this;
            b1.c r0 = new b1.c
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public n(p025b1.c r4) {
            r3 = this;
            r3.<init>()
            U0.f r0 = new U0.f
            r1 = 0
            r0.<init>(r1)
            z0.C0 r0 = C4.f.h(r0)
            r3.f34961f = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r3.f34962g = r0
            b1.j r0 = new b1.j
            r0.<init>(r4)
            b1.n$a r4 = new b1.n$a
            r4.<init>(r3)
            r0.f34939f = r4
            r3.f34963h = r0
            kotlin.Unit r4 = kotlin.Unit.f62964a
            z0.v0 r0 = p506z0.C7004v0.f86196a
            z0.C0 r1 = new z0.C0
            r1.<init>(r4, r0)
            r3.f34964j = r1
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.f34965k = r4
            return
    }

    @Override // Z0.c
    public final boolean a(float r1) {
            r0 = this;
            r0.f34965k = r1
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final boolean b(V0.C2559z r1) {
            r0 = this;
            r0.l = r1
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final long h() {
            r2 = this;
            z0.C0 r2 = r2.f34961f
            java.lang.Object r2 = r2.getValue()
            U0.f r2 = (U0.f) r2
            long r0 = r2.f21757a
            return r0
    }

    @Override // Z0.c
    public final void i(X0.e r11) {
            r10 = this;
            V0.z r0 = r10.l
            b1.j r1 = r10.f34963h
            if (r0 != 0) goto Le
            z0.C0 r0 = r1.f34940g
            java.lang.Object r0 = r0.getValue()
            V0.z r0 = (V0.C2559z) r0
        Le:
            z0.C0 r2 = r10.f34962g
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L4e
            O1.n r2 = r11.getLayoutDirection()
            O1.n r3 = O1.n.Rtl
            if (r2 != r3) goto L4e
            long r2 = r11.t()
            X0.a$b r4 = r11.E1()
            long r5 = r4.d()
            V0.x r7 = r4.a()
            r7.save()
            X0.b r7 = r4.f25374a     // Catch: java.lang.Throwable -> L49
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9 = 1065353216(0x3f800000, float:1.0)
            r7.b(r8, r9, r2)     // Catch: java.lang.Throwable -> L49
            float r2 = r10.f34965k     // Catch: java.lang.Throwable -> L49
            r1.e(r11, r2, r0)     // Catch: java.lang.Throwable -> L49
            H.C1151a.i(r4, r5)
            goto L53
        L49:
            r10 = move-exception
            H.C1151a.i(r4, r5)
            throw r10
        L4e:
            float r2 = r10.f34965k
            r1.e(r11, r2, r0)
        L53:
            z0.C0 r10 = r10.f34964j
            r10.getValue()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return
    }
}
