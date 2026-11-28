package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends U1.j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public U1.n.b f21811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList<U1.C2424g> f21813g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p082de.AbstractC4927f implements p252m1.InterfaceC5475v0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final U1.C2424g f21814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.l<U1.C2423f, kotlin.Unit> f21815c;

        public a(U1.C2424g r2, p308oi.l<? super U1.C2423f, kotlin.Unit> r3) {
                r1 = this;
                p1.G0$a r0 = p312p1.G0.f67799a
                r1.<init>(r0)
                r1.f21814b = r2
                r1.f21815c = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof U1.n.a
                r1 = 0
                if (r0 == 0) goto L8
                U1.n$a r3 = (U1.n.a) r3
                goto L9
            L8:
                r3 = r1
            L9:
                if (r3 == 0) goto Ld
                oi.l<U1.f, kotlin.Unit> r1 = r3.f21815c
            Ld:
                oi.l<U1.f, kotlin.Unit> r2 = r2.f21815c
                if (r2 != r1) goto L13
                r2 = 1
                return r2
            L13:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                oi.l<U1.f, kotlin.Unit> r0 = r0.f21815c
                int r0 = r0.hashCode()
                return r0
        }

        @Override // p252m1.InterfaceC5475v0
        public final java.lang.Object q(O1.c r1, java.lang.Object r2) {
                r0 = this;
                U1.m r1 = new U1.m
                U1.g r2 = r0.f21814b
                oi.l<U1.f, kotlin.Unit> r0 = r0.f21815c
                r1.<init>(r2, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.n f21816a;

        public b(U1.n r1) {
                r0 = this;
                r0.<init>()
                r0.f21816a = r1
                return
        }
    }

    public n() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r0 = 0
            r1.f21812f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f21813g = r0
            return
    }

    public static O0.i k(O0.i r1, U1.C2424g r2, p308oi.l r3) {
            U1.n$a r0 = new U1.n$a
            r0.<init>(r2, r3)
            O0.i r1 = r1.d1(r0)
            return r1
    }

    public final U1.C2424g l() {
            r3 = this;
            java.util.ArrayList<U1.g> r0 = r3.f21813g
            int r1 = r3.f21812f
            int r2 = r1 + 1
            r3.f21812f = r2
            java.lang.Object r1 = p042bi.v.e0(r1, r0)
            U1.g r1 = (U1.C2424g) r1
            if (r1 != 0) goto L1e
            U1.g r1 = new U1.g
            int r3 = r3.f21812f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.<init>(r3)
            r0.add(r1)
        L1e:
            return r1
    }

    public final U1.n.b m() {
            r1 = this;
            U1.n$b r0 = r1.f21811e
            if (r0 != 0) goto Lb
            U1.n$b r0 = new U1.n$b
            r0.<init>(r1)
            r1.f21811e = r0
        Lb:
            return r0
    }

    public final void n() {
            r1 = this;
            Y1.f r0 = r1.f21797a
            java.util.ArrayList<Y1.c> r0 = r0.f26592e
            r0.clear()
            int r0 = r1.f21799c
            r1.f21800d = r0
            r0 = 0
            r1.f21798b = r0
            r1.f21812f = r0
            return
    }
}
