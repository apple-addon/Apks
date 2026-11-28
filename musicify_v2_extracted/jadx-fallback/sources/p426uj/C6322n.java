package p426uj;

/* JADX INFO: renamed from: uj.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6322n extends p426uj.AbstractC6323o implements p426uj.InterfaceC6320l, p484xj.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.H f77070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77071c;

    /* JADX INFO: renamed from: uj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p426uj.C6322n a(p426uj.o0 r6, boolean r7) {
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r6, r0)
                boolean r0 = r6 instanceof p426uj.C6322n
                if (r0 == 0) goto Lc
                uj.n r6 = (p426uj.C6322n) r6
                return r6
            Lc:
                uj.Y r0 = r6.n0()
                boolean r0 = r0 instanceof vj.p
                r1 = 0
                r2 = 0
                if (r0 != 0) goto L2d
                uj.Y r0 = r6.n0()
                Ei.h r0 = r0.d()
                boolean r0 = r0 instanceof Ei.g0
                if (r0 != 0) goto L2d
                boolean r0 = r6 instanceof vj.i
                if (r0 != 0) goto L2d
                boolean r0 = r6 instanceof p426uj.Q
                if (r0 == 0) goto L2b
                goto L2d
            L2b:
                r0 = r2
                goto L73
            L2d:
                boolean r0 = r6 instanceof p426uj.Q
                if (r0 == 0) goto L36
                boolean r0 = p426uj.m0.e(r6)
                goto L73
            L36:
                uj.Y r0 = r6.n0()
                Ei.h r0 = r0.d()
                boolean r3 = r0 instanceof Hi.c0
                if (r3 == 0) goto L45
                Hi.c0 r0 = (Hi.c0) r0
                goto L46
            L45:
                r0 = r1
            L46:
                r3 = 1
                if (r0 == 0) goto L4f
                boolean r0 = r0.f6482x
                if (r0 != 0) goto L4f
                r0 = r3
                goto L73
            L4f:
                if (r7 == 0) goto L62
                uj.Y r0 = r6.n0()
                Ei.h r0 = r0.d()
                boolean r0 = r0 instanceof Ei.g0
                if (r0 == 0) goto L62
                boolean r0 = p426uj.m0.e(r6)
                goto L73
            L62:
                r0 = 24
                uj.X r0 = vj.a.a(r2, r1, r1, r0)
                uj.H r4 = L0.a.r(r6)
                uj.X$b$b r5 = uj.X.b.C0841b.f77029a
                boolean r0 = p426uj.C6311c.a(r0, r4, r5)
                r0 = r0 ^ r3
            L73:
                if (r0 == 0) goto L99
                boolean r0 = r6 instanceof p426uj.AbstractC6327t
                if (r0 == 0) goto L8b
                r0 = r6
                uj.t r0 = (p426uj.AbstractC6327t) r0
                uj.H r1 = r0.f77077b
                uj.Y r1 = r1.n0()
                uj.H r0 = r0.f77078c
                uj.Y r0 = r0.n0()
                kotlin.jvm.internal.l.c(r1, r0)
            L8b:
                uj.n r0 = new uj.n
                uj.H r6 = L0.a.r(r6)
                uj.H r6 = r6.O0(r2)
                r0.<init>(r6, r7)
                return r0
            L99:
                return r1
        }
    }

    static {
            return
    }

    public C6322n(p426uj.H r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f77070b = r1
            r0.f77071c = r2
            return
    }

    @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
    public final boolean I0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L8
            uj.H r0 = r0.f77070b
            uj.H r0 = r0.O0(r1)
        L8:
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r3) {
            r2 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.n r0 = new uj.n
            uj.H r1 = r2.f77070b
            uj.H r3 = r1.P0(r3)
            boolean r2 = r2.f77071c
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.H Q0() {
            r0 = this;
            uj.H r0 = r0.f77070b
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.AbstractC6323o S0(p426uj.H r2) {
            r1 = this;
            uj.n r0 = new uj.n
            boolean r1 = r1.f77071c
            r0.<init>(r2, r1)
            return r0
    }

    @Override // p426uj.InterfaceC6320l
    public final p426uj.o0 o(p426uj.AbstractC6333z r2) {
            r1 = this;
            java.lang.String r0 = "replacement"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.o0 r2 = r2.K0()
            boolean r1 = r1.f77071c
            uj.o0 r1 = p426uj.L.a(r2, r1)
            return r1
    }

    @Override // p426uj.H
    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            uj.H r1 = r1.f77070b
            r0.append(r1)
            java.lang.String r1 = " & Any"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // p426uj.InterfaceC6320l
    public final boolean u() {
            r1 = this;
            uj.H r1 = r1.f77070b
            uj.Y r0 = r1.n0()
            boolean r0 = r0 instanceof vj.p
            if (r0 != 0) goto L19
            uj.Y r1 = r1.n0()
            Ei.h r1 = r1.d()
            boolean r1 = r1 instanceof Ei.g0
            if (r1 == 0) goto L17
            goto L19
        L17:
            r1 = 0
            return r1
        L19:
            r1 = 1
            return r1
    }
}
