package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.InterfaceC1032q f80424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f80425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p069d1.a f80426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f80427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f80428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f80429g;

    public U(boolean r1, Ck.InterfaceC1032q r2, p308oi.a<kotlin.Unit> r3, p069d1.a r4, p308oi.a<kotlin.Unit> r5, android.content.Context r6, com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r0 = this;
            r0.<init>()
            r0.f80423a = r1
            r0.f80424b = r2
            r0.f80425c = r3
            r0.f80426d = r4
            r0.f80427e = r5
            r0.f80428f = r6
            r0.f80429g = r7
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(O0.i r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            O0.i r10 = (O0.i) r10
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            java.lang.String r12 = "modifier"
            kotlin.jvm.internal.l.g(r10, r12)
            r12 = r11 & 6
            if (r12 != 0) goto L1e
            boolean r12 = r6.O(r10)
            if (r12 == 0) goto L1c
            r12 = 4
            goto L1d
        L1c:
            r12 = 2
        L1d:
            r11 = r11 | r12
        L1e:
            r11 = r11 & 19
            r12 = 18
            if (r11 != r12) goto L30
            boolean r11 = r6.j()
            if (r11 != 0) goto L2b
            goto L30
        L2b:
            r6.I()
            goto Ld7
        L30:
            r11 = 1786845230(0x6a81182e, float:7.803281E25)
            r6.P(r11)
            r11 = 1786851439(0x6a81306f, float:7.809008E25)
            r6.P(r11)
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            boolean r12 = r9.f80423a
            if (r12 != 0) goto L98
            r12 = 24930969(0x17c6a99, float:4.636157E-38)
            r6.P(r12)
            oi.a<kotlin.Unit> r12 = r9.f80425c
            boolean r0 = r6.O(r12)
            d1.a r1 = r9.f80426d
            boolean r2 = r6.C(r1)
            r0 = r0 | r2
            java.lang.Object r2 = r6.A()
            if (r0 != 0) goto L5d
            if (r2 != r11) goto L66
        L5d:
            P.e r2 = new P.e
            r0 = 5
            r2.<init>(r12, r0, r1)
            r6.t(r2)
        L66:
            oi.l r2 = (p308oi.l) r2
            r6.J()
            r12 = 24938712(0x17c88d8, float:4.638327E-38)
            r6.P(r12)
            oi.a<kotlin.Unit> r12 = r9.f80427e
            boolean r0 = r6.O(r12)
            boolean r3 = r6.C(r1)
            r0 = r0 | r3
            java.lang.Object r3 = r6.A()
            if (r0 != 0) goto L84
            if (r3 != r11) goto L8d
        L84:
            Gj.m r3 = new Gj.m
            r0 = 5
            r3.<init>(r12, r0, r1)
            r6.t(r3)
        L8d:
            oi.a r3 = (p308oi.a) r3
            r6.J()
            Ck.q r12 = r9.f80424b
            O0.i r10 = r12.b(r10, r2, r3)
        L98:
            r1 = r10
            r6.J()
            r6.J()
            r10 = 1786874652(0x6a818b1c, float:7.830418E25)
            r6.P(r10)
            java.lang.Object r10 = r6.A()
            if (r10 != r11) goto Lb4
            Sa.n r10 = new Sa.n
            r11 = 6
            r10.<init>(r11)
            r6.t(r10)
        Lb4:
            r0 = r10
            oi.a r0 = (p308oi.a) r0
            r6.J()
            w0.Y1 r10 = new w0.Y1
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r9.f80429g
            android.content.Context r9 = r9.f80428f
            r12 = 1
            r10.<init>(r9, r12, r11)
            r9 = 1760081792(0x68e8b780, float:8.791792E24)
            r11 = 1
            H0.h r5 = H0.i.c(r9, r11, r10, r6)
            r7 = 1572870(0x180006, float:2.20406E-39)
            r8 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            p446w0.N1.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        Ld7:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
