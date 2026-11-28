package p446w0;

/* JADX INFO: renamed from: w0.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6492s1 implements p446w0.InterfaceC6518w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p446w0.C6492s1 f79713a = null;

    /* JADX INFO: renamed from: w0.s1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p446w0.C6525x f79714a;

        public a(p446w0.C6525x r1) {
                r0 = this;
                r0.<init>()
                r0.f79714a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                z0.n r8 = (p506z0.InterfaceC6988n) r8
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                r0 = r9 & 3
                r1 = 0
                r2 = 2
                r3 = 1
                if (r0 == r2) goto L11
                r0 = r3
                goto L12
            L11:
                r0 = r1
            L12:
                r9 = r9 & r3
                boolean r9 = r8.s(r9, r0)
                if (r9 == 0) goto Lbb
                r9 = 2132018828(0x7f14068c, float:1.9675974E38)
                java.lang.String r9 = B3.h.l(r8, r9)
                w0.x r7 = r7.f79714a
                float r0 = p446w0.C6442l.f79334a
                float r2 = p446w0.C6442l.f79335b
                r4 = 0
                r5 = 10
                O0.i r6 = r7.f79948b
                O0.i r0 = S.C2062f1.r(r6, r0, r4, r2, r5)
                O0.i$a r2 = O0.i.a.f14365a
                boolean r4 = r8.O(r9)
                java.lang.Object r5 = r8.A()
                if (r4 != 0) goto L3f
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                if (r5 != r4) goto L48
            L3f:
                com.apple.android.music.collection.mediaapi.fragment.f0 r5 = new com.apple.android.music.collection.mediaapi.fragment.f0
                r4 = 1
                r5.<init>(r9, r4)
                r8.t(r5)
            L48:
                oi.l r5 = (p308oi.l) r5
                O0.i r9 = p447w1.v.b(r2, r1, r5)
                O0.i r9 = r0.d1(r9)
                O0.e r0 = O0.c.a.f14339a
                m1.a0 r0 = S.C2076l.d(r0, r3)
                int r2 = r8.K()
                z0.J0 r3 = r8.q()
                O0.i r9 = O0.h.c(r9, r8)
                o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
                r4.getClass()
                o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r5 = r8.k()
                if (r5 == 0) goto Lb6
                r8.G()
                boolean r5 = r8.g()
                if (r5 == 0) goto L7e
                r8.H(r4)
                goto L81
            L7e:
                r8.r()
            L81:
                o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r4, r8)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r3, r0, r8)
                o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
                boolean r3 = r8.g()
                if (r3 != 0) goto La1
                java.lang.Object r3 = r8.A()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto La4
            La1:
                F9.f.d(r2, r8, r2, r0)
            La4:
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r9, r0, r8)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
                H0.h r7 = r7.f79950d
                r7.invoke(r8, r9)
                r8.u()
                goto Lbe
            Lb6:
                Nj.K.g()
                r7 = 0
                throw r7
            Lbb:
                r8.I()
            Lbe:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            w0.s1 r0 = new w0.s1
            r0.<init>()
            p446w0.C6492s1.f79713a = r0
            return
    }

    @Override // p446w0.InterfaceC6518w
    public final void a(p446w0.C6525x r5, p506z0.InterfaceC6988n r6, int r7) {
            r4 = this;
            r0 = 1565826668(0x5d549e6c, float:9.575501E17)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.O(r5)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r7
            r2 = r0 & 3
            r3 = 1
            if (r2 == r1) goto L19
            r1 = r3
            goto L1a
        L19:
            r1 = 0
        L1a:
            r0 = r0 & r3
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L37
            w0.s1$a r0 = new w0.s1$a
            r0.<init>(r5)
            r1 = 1163527043(0x455a0383, float:3488.2195)
            H0.h r0 = H0.i.c(r1, r3, r0, r6)
            r1 = 384(0x180, float:5.38E-43)
            S1.H r2 = r5.f79949c
            oi.a<kotlin.Unit> r3 = r5.f79947a
            S1.C2115j.a(r3, r2, r0, r6, r1)
            goto L3a
        L37:
            r6.I()
        L3a:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L47
            w0.r1 r0 = new w0.r1
            r0.<init>(r4, r5, r7)
            r6.f85921d = r0
        L47:
            return
    }
}
