package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<android.graphics.Bitmap> f82149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MusicSummaries f82151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f82152e;

    public r(int r1, java.util.List<android.graphics.Bitmap> r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MusicSummaries r4, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.f82148a = r1
            r0.f82149b = r2
            r0.f82150c = r3
            r0.f82151d = r4
            r0.f82152e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r19
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L1f
            boolean r2 = r1.j()
            if (r2 != 0) goto L1a
            goto L1f
        L1a:
            r1.I()
            goto L100
        L1f:
            O0.i$a r3 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r3, r2)
            O0.e r5 = O0.c.a.f14339a
            r6 = 0
            m1.a0 r5 = S.C2076l.d(r5, r6)
            long r7 = r1.m()
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r1.q()
            O0.i r4 = O0.h.c(r4, r1)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r1.k()
            r11 = 0
            if (r10 == 0) goto L107
            r1.G()
            boolean r10 = r1.g()
            if (r10 == 0) goto L59
            r1.H(r9)
            goto L5c
        L59:
            r1.r()
        L5c:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r1)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r7)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r12, r1)
            O0.i r4 = S.C2062f1.d(r3, r2)
            java.util.List<android.graphics.Bitmap> r13 = r0.f82149b
            int r14 = r0.f82148a
            r15 = 6
            p456wa.J0.a(r4, r14, r13, r1, r15)
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r13 = O0.c.a.f14350m
            S.z r4 = S.C2099x.a(r4, r13, r1, r6)
            long r13 = r1.m()
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r1.q()
            O0.i r15 = O0.h.c(r3, r1)
            z0.c r16 = r1.k()
            if (r16 == 0) goto L103
            r1.G()
            boolean r16 = r1.g()
            if (r16 == 0) goto Lb0
            r1.H(r9)
            goto Lb3
        Lb0:
            r1.r()
        Lb3:
            p506z0.H1.c(r4, r10, r1)
            p506z0.H1.c(r14, r5, r1)
            F9.k.e(r13, r1, r8, r1, r7)
            p506z0.H1.c(r15, r12, r1)
            r4 = 280501107(0x10b81b73, float:7.2617495E-29)
            r1.P(r4)
            java.lang.String r4 = r0.f82150c
            if (r4 == 0) goto Lcc
            p456wa.C6703v.a(r6, r11, r4, r1)
        Lcc:
            r1.J()
            double r4 = (double) r2
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto Ld7
            goto Ldc
        Ld7:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        Ldc:
            S.x0 r4 = new S.x0
            r5 = 1
            r4.<init>(r2, r5)
            E1.M.c(r4, r1)
            com.apple.android.music.mediaapi.models.MusicSummaries r2 = r0.f82151d
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r0 = r0.f82152e
            r4 = 6
            p456wa.C6703v.f(r2, r0, r1, r4)
            float r7 = p456wa.C6704w.f82190d
            r4 = 0
            r8 = 7
            r5 = 0
            r6 = 0
            O0.i r0 = S.O0.j(r3, r4, r5, r6, r7, r8)
            E1.M.c(r0, r1)
            r1.u()
            r1.u()
        L100:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L103:
            Nj.K.g()
            throw r11
        L107:
            Nj.K.g()
            throw r11
    }
}
