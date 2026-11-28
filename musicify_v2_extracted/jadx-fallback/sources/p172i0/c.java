package p172i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p172i0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.h f59393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K.Q0 f59394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f59395c;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p090e0.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p172i0.h f59396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Pj.c f59397b;

        public a(p172i0.h r3) {
                r2 = this;
                r2.<init>()
                r2.f59396a = r3
                r3 = 7
                r0 = 0
                r1 = 0
                Pj.c r3 = Pj.k.a(r0, r3, r1)
                r2.f59397b = r3
                return
        }

        @Override // p090e0.g
        public final void close() {
                r1 = this;
                Pj.c r1 = r1.f59397b
                kotlin.Unit r0 = kotlin.Unit.f62964a
                r1.e(r0)
                return
        }
    }

    public c(H0.h r1) {
            r0 = this;
            r0.<init>()
            r0.f59393a = r1
            K.Q0 r1 = new K.Q0
            r1.<init>()
            r0.f59394b = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f59395c = r1
            return
    }

    @Override // p172i0.i
    public final java.lang.Object a(p172i0.h r4, p150gi.i r5) {
            r3 = this;
            i0.c$a r0 = new i0.c$a
            r0.<init>(r4)
            i0.d r4 = new i0.d
            r1 = 0
            r4.<init>(r3, r0, r1)
            K.O0 r0 = K.O0.Default
            K.Q0 r3 = r3.f59394b
            r3.getClass()
            K.R0 r2 = new K.R0
            r2.<init>(r0, r3, r4, r1)
            java.lang.Object r3 = Nj.H.e(r2, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L20
            return r3
        L20:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public final void b(p308oi.a<? extends p252m1.A> r8, p506z0.InterfaceC6988n r9, int r10) {
            r7 = this;
            r0 = 723898654(0x2b25d11e, float:5.8909984E-13)
            z0.q r5 = r9.i(r0)
            boolean r9 = r5.O(r7)
            if (r9 == 0) goto L10
            r9 = 32
            goto L12
        L10:
            r9 = 16
        L12:
            r9 = r9 | r10
            r0 = r9 & 19
            r1 = 18
            r2 = 1
            if (r0 == r1) goto L1c
            r0 = r2
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r9 = r9 & r2
            boolean r9 = r5.s(r9, r0)
            if (r9 == 0) goto L4d
            z0.C0 r9 = r7.f59395c
            java.lang.Object r9 = r9.getValue()
            r2 = r9
            i0.c$a r2 = (i0.c.a) r2
            if (r2 != 0) goto L3e
            z0.S0 r9 = r5.a0()
            if (r9 == 0) goto L5f
            i0.a r0 = new i0.a
            r1 = 0
            r0.<init>(r7, r8, r10, r1)
            r9.f85921d = r0
            return
        L3e:
            r9 = 384(0x180, float:5.38E-43)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            H0.h r1 = r7.f59393a
            i0.h r3 = r2.f59396a
            r4 = r8
            r1.k(r2, r3, r4, r5, r6)
            goto L51
        L4d:
            r4 = r8
            r5.I()
        L51:
            z0.S0 r8 = r5.a0()
            if (r8 == 0) goto L5f
            i0.b r9 = new i0.b
            r0 = 0
            r9.<init>(r10, r0, r7, r4)
            r8.f85921d = r9
        L5f:
            return
    }
}
