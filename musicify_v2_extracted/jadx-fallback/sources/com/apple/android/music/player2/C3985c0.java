package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3985c0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f47379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f47380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6998s0 f47381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f47382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<O1.f> f47383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f47384h;

    public C3985c0(com.apple.android.music.player2.FullScreenVideoViewModel r1, java.lang.String r2, float r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC6998s0 r5, p506z0.InterfaceC7000t0 r6, p506z0.D1 r7, p506z0.InterfaceC7000t0 r8) {
            r0 = this;
            r0.<init>()
            r0.f47377a = r1
            r0.f47378b = r2
            r0.f47379c = r3
            r0.f47380d = r4
            r0.f47381e = r5
            r0.f47382f = r6
            r0.f47383g = r7
            r0.f47384h = r8
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
            r22 = this;
            r0 = r22
            r11 = r23
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            r1 = r24
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r11.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r11.I()
            goto L11d
        L1f:
            com.apple.android.music.player2.FullScreenVideoViewModel r4 = r0.f47377a
            boolean r1 = r4.getDisableScrubbing()
            r10 = 1
            r1 = r1 ^ r10
            long r5 = r4.getTotalDurationMillis()
            r7 = 1
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L32
            r5 = r7
        L32:
            z0.t0<java.lang.Boolean> r7 = r0.f47380d
            java.lang.Object r3 = r7.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            z0.s0 r12 = r0.f47381e
            if (r3 == 0) goto L47
            long r8 = r12.m()
            goto L5e
        L47:
            boolean r3 = r4.getDisableScrubbing()
            if (r3 == 0) goto L52
            long r8 = r4.getTotalDurationMillis()
            goto L5e
        L52:
            z0.t0 r3 = r0.f47382f
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            long r8 = r3.longValue()
        L5e:
            float r3 = (float) r8
            float r8 = (float) r5
            float r13 = r3 / r8
            ui.a r14 = new ui.a
            r3 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r14.<init>(r3, r8)
            O0.i$a r3 = O0.i.a.f14365a
            java.lang.String r8 = r0.f47378b
            O0.i r15 = p252m1.D.b(r3, r8)
            float r3 = p486y0.M.l
            float r2 = (float) r2
            float r3 = r3 / r2
            float r8 = r0.f47379c
            float r8 = r8 - r3
            z0.D1<O1.f> r3 = r0.f47383g
            java.lang.Object r9 = r3.getValue()
            O1.f r9 = (O1.f) r9
            float r9 = r9.f14397a
            float r9 = r9 / r2
            float r16 = r9 + r8
            java.lang.Object r9 = r3.getValue()
            O1.f r9 = (O1.f) r9
            float r9 = r9.f14397a
            float r9 = r9 / r2
            float r18 = r9 + r8
            java.lang.Object r8 = r3.getValue()
            O1.f r8 = (O1.f) r8
            float r8 = r8.f14397a
            float r9 = com.apple.android.music.player2.K.f47273b
            float r8 = r8 - r9
            float r19 = r8 / r2
            r17 = 0
            r20 = 2
            O0.i r2 = S.O0.j(r15, r16, r17, r18, r19, r20)
            r8 = -1379317433(0xffffffffadc94947, float:-2.2883596E-11)
            r11.P(r8)
            boolean r8 = r11.C(r4)
            boolean r9 = r11.f(r5)
            r8 = r8 | r9
            java.lang.Object r9 = r11.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto Lbf
            if (r9 != r15) goto Lc1
        Lbf:
            r8 = r3
            goto Lc3
        Lc1:
            r0 = r3
            goto Ld6
        Lc3:
            com.apple.android.music.player2.Z r3 = new com.apple.android.music.player2.Z
            r9 = r8
            z0.t0<java.lang.Boolean> r8 = r0.f47384h
            z0.s0 r0 = r0.f47381e
            r21 = r9
            r9 = r0
            r0 = r21
            r3.<init>(r4, r5, r7, r8, r9)
            r11.t(r3)
            r9 = r3
        Ld6:
            oi.l r9 = (p308oi.l) r9
            r11.J()
            r3 = -1379283094(0xffffffffadc9cf6a, float:-2.2943165E-11)
            r11.P(r3)
            boolean r3 = r11.C(r4)
            java.lang.Object r5 = r11.A()
            if (r3 != 0) goto Led
            if (r5 != r15) goto Lf5
        Led:
            com.apple.android.music.player2.a0 r5 = new com.apple.android.music.player2.a0
            r5.<init>(r4, r12, r7)
            r11.t(r5)
        Lf5:
            r4 = r5
            oi.a r4 = (p308oi.a) r4
            r11.J()
            H0.h r8 = com.apple.android.music.player2.C3982b.f47372a
            com.apple.android.music.player2.b0 r3 = new com.apple.android.music.player2.b0
            r3.<init>(r1, r0)
            r0 = -809616150(0xffffffffcfbe3cea, float:-6.383326E9)
            H0.h r0 = H0.i.c(r0, r10, r3, r11)
            r3 = r13
            r13 = 0
            r10 = r14
            r14 = 224(0xe0, float:3.14E-43)
            r5 = 0
            r6 = 0
            r7 = 0
            r12 = 905969664(0x36000000, float:1.9073486E-6)
            r21 = r9
            r9 = r0
            r0 = r3
            r3 = r1
            r1 = r21
            p446w0.D4.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L11d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
