package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f47186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f47187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.H.a f47188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f47189d;

    public B0(boolean r1, I.C1231c<java.lang.Float, I.C1255o> r2, com.apple.android.music.player2.H.a r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f47186a = r1
            r0.f47187b = r2
            r0.f47188c = r3
            r0.f47189d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            r5 = r10
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            r10 = r10 & 3
            r11 = 2
            if (r10 != r11) goto L1a
            boolean r10 = r5.j()
            if (r10 != 0) goto L15
            goto L1a
        L15:
            r5.I()
            goto La5
        L1a:
            boolean r10 = r9.f47186a
            if (r10 == 0) goto L22
            r11 = 2131232335(0x7f08064f, float:1.8080776E38)
            goto L25
        L22:
            r11 = 2131232339(0x7f080653, float:1.8080784E38)
        L25:
            r0 = 6
            b1.d r0 = p411u1.f.b(r11, r5, r0)
            O0.i$a r11 = O0.i.a.f14365a
            r1 = 373431295(0x16421bff, float:1.5680029E-25)
            r5.P(r1)
            java.lang.Object r1 = r5.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L43
            com.apple.android.music.player2.A0 r1 = new com.apple.android.music.player2.A0
            r3 = 0
            r1.<init>(r3)
            r5.t(r1)
        L43:
            oi.l r1 = (p308oi.l) r1
            r5.J()
            r3 = 0
            O0.i r1 = p447w1.v.b(r11, r3, r1)
            r3 = 373433231(0x1642238f, float:1.5682416E-25)
            r5.P(r3)
            I.c<java.lang.Float, I.o> r3 = r9.f47187b
            boolean r4 = r5.C(r3)
            java.lang.Object r6 = r5.A()
            if (r4 != 0) goto L61
            if (r6 != r2) goto L6a
        L61:
            U5.G r6 = new U5.G
            r2 = 5
            r6.<init>(r3, r2)
            r5.t(r6)
        L6a:
            oi.l r6 = (p308oi.l) r6
            r5.J()
            O0.i r1 = V0.L.a(r1, r6)
            com.apple.android.music.player2.H$a r2 = r9.f47188c
            float r8 = r2.f47264b
            O0.i r2 = S.C2062f1.n(r1, r8)
            r6 = 48
            r7 = 0
            r1 = 0
            long r3 = r9.f47189d
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            r0 = 2131232340(0x7f080654, float:1.8080786E38)
            r1 = 54
            b1.d r0 = p411u1.f.b(r0, r5, r1)
            if (r10 == 0) goto L93
            r10 = 2132017754(0x7f14025a, float:1.9673795E38)
            goto L96
        L93:
            r10 = 2132017758(0x7f14025e, float:1.9673803E38)
        L96:
            java.lang.String r1 = O1.q.s(r5, r10)
            O0.i r2 = S.C2062f1.n(r11, r8)
            long r3 = r9.f47189d
            r6 = 0
            r7 = 0
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
        La5:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
