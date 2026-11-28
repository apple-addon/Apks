package p456wa;

/* JADX INFO: renamed from: wa.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6700s implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<android.graphics.Bitmap> f82157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MusicSummaries f82158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f82159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f82161f;

    public C6700s(int r1, java.util.List<android.graphics.Bitmap> r2, com.apple.android.music.mediaapi.models.MusicSummaries r3, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r4, java.lang.String r5, p308oi.a<kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.f82156a = r1
            r0.f82157b = r2
            r0.f82158c = r3
            r0.f82159d = r4
            r0.f82160e = r5
            r0.f82161f = r6
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r5 = r13
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r13 = r13 & 3
            r14 = 2
            if (r13 != r14) goto L1a
            boolean r13 = r5.j()
            if (r13 != 0) goto L15
            goto L1a
        L15:
            r5.I()
            goto L196
        L1a:
            O0.i$a r6 = O0.i.a.f14365a
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r14 = S.C2062f1.d(r6, r13)
            O0.e r0 = O0.c.a.f14339a
            r1 = 0
            m1.a0 r2 = S.C2076l.d(r0, r1)
            long r3 = r5.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r5.q()
            O0.i r14 = O0.h.c(r14, r5)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r5.k()
            if (r8 == 0) goto L199
            r5.G()
            boolean r8 = r5.g()
            if (r8 == 0) goto L53
            r5.H(r7)
            goto L56
        L53:
            r5.r()
        L56:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r7, r5)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r2, r5)
            S.q r14 = S.C2086q.f18836a
            O0.i r13 = S.C2062f1.d(r6, r13)
            java.util.List<android.graphics.Bitmap> r2 = r12.f82157b
            r3 = 6
            int r4 = r12.f82156a
            p456wa.C6694o.a(r13, r4, r2, r5, r3)
            float r9 = p456wa.C6704w.f82187a
            r7 = 0
            r11 = 11
            r8 = 0
            r10 = 0
            O0.i r13 = S.O0.j(r6, r7, r8, r9, r10, r11)
            r2 = r9
            O0.i r13 = r14.a(r13, r0)
            com.apple.android.music.mediaapi.models.MusicSummaries r0 = r12.f82158c
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r3 = r12.f82159d
            p456wa.C6703v.b(r13, r0, r3, r5, r1)
            com.apple.android.music.mediaapi.models.Type r13 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
            java.lang.String r13 = r13.getType()
            java.lang.String r0 = r12.f82160e
            boolean r13 = kotlin.jvm.internal.l.c(r0, r13)
            if (r13 == 0) goto Lbf
            r13 = -2008690907(0xffffffff8845cf25, float:-5.952603E-34)
            r5.P(r13)
            java.lang.String r13 = java.lang.String.valueOf(r4)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            r0 = 2132019362(0x7f1408a2, float:1.9677057E38)
            java.lang.String r13 = O1.q.r(r0, r13, r5)
            r5.J()
            goto L113
        Lbf:
            com.apple.android.music.mediaapi.models.Type r13 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r13 = r13.getType()
            boolean r13 = kotlin.jvm.internal.l.c(r0, r13)
            if (r13 == 0) goto Le4
            r13 = -2008685917(0xffffffff8845e2a3, float:-5.954894E-34)
            r5.P(r13)
            java.lang.String r13 = java.lang.String.valueOf(r4)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            r0 = 2132019364(0x7f1408a4, float:1.967706E38)
            java.lang.String r13 = O1.q.r(r0, r13, r5)
            r5.J()
            goto L113
        Le4:
            com.apple.android.music.mediaapi.models.Type r13 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
            java.lang.String r13 = r13.getType()
            boolean r13 = kotlin.jvm.internal.l.c(r0, r13)
            if (r13 == 0) goto L109
            r13 = -2008680956(0xffffffff8845f604, float:-5.957172E-34)
            r5.P(r13)
            java.lang.String r13 = java.lang.String.valueOf(r4)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            r0 = 2132019361(0x7f1408a1, float:1.9677055E38)
            java.lang.String r13 = O1.q.r(r0, r13, r5)
            r5.J()
            goto L113
        L109:
            r13 = -2008676925(0xffffffff884605c3, float:-5.959023E-34)
            r0 = 2132019620(0x7f1409a4, float:1.967758E38)
            java.lang.String r13 = C3.C0993k.b(r5, r13, r0, r5)
        L113:
            float r9 = p456wa.C6704w.f82188b
            r8 = 0
            r11 = 3
            r7 = 0
            r10 = r9
            O0.i r0 = S.O0.j(r6, r7, r8, r9, r10, r11)
            O0.i r0 = S.C2062f1.n(r0, r2)
            O0.e r2 = O0.c.a.f14347i
            O0.i r6 = r14.a(r0, r2)
            r14 = -2008660685(0xffffffff88464533, float:-5.96648E-34)
            r5.P(r14)
            oi.a<kotlin.Unit> r12 = r12.f82161f
            boolean r14 = r5.O(r12)
            java.lang.Object r0 = r5.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != 0) goto L13d
            if (r0 != r2) goto L146
        L13d:
            com.apple.mediaservices.amsuikit.pageview.controls.g r0 = new com.apple.mediaservices.amsuikit.pageview.controls.g
            r14 = 2
            r0.<init>(r14, r12)
            r5.t(r0)
        L146:
            r10 = r0
            oi.a r10 = (p308oi.a) r10
            r5.J()
            r8 = 0
            r11 = 15
            r7 = 0
            r9 = 0
            O0.i r12 = K.U.c(r6, r7, r8, r9, r10, r11)
            r14 = -2008656973(0xffffffff884653b3, float:-5.9681846E-34)
            r5.P(r14)
            boolean r14 = r5.O(r13)
            java.lang.Object r0 = r5.A()
            if (r14 != 0) goto L167
            if (r0 != r2) goto L170
        L167:
            w0.L0 r0 = new w0.L0
            r14 = 2
            r0.<init>(r13, r14)
            r5.t(r0)
        L170:
            oi.l r0 = (p308oi.l) r0
            r5.J()
            O0.i r2 = p447w1.v.b(r12, r1, r0)
            r12 = 2131231957(0x7f0804d5, float:1.808001E38)
            r13 = 54
            b1.d r0 = p411u1.f.b(r12, r5, r13)
            z0.E1 r12 = Rb.n.f17009d
            java.lang.Object r12 = r5.y(r12)
            bc.a r12 = (p036bc.a) r12
            long r3 = r12.f35667z
            r1 = 0
            r6 = 48
            r7 = 0
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            r5.u()
        L196:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L199:
            Nj.K.g()
            r12 = 0
            throw r12
    }
}
