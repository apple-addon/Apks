package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f47415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f47418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6998s0 f47419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f47420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47422h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f47423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1 f47424k;
    public final /* synthetic */ p506z0.InterfaceC7000t0 l;

    public g0(p506z0.InterfaceC7000t0 r1, java.lang.String r2, java.lang.String r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC6998s0 r5, p506z0.InterfaceC7000t0 r6, com.apple.android.music.player2.FullScreenVideoViewModel r7, java.lang.String r8, float r9, p506z0.D1 r10, p506z0.InterfaceC7000t0 r11) {
            r0 = this;
            r0.f47415a = r1
            r0.f47416b = r2
            r0.f47417c = r3
            r0.f47418d = r4
            r0.f47419e = r5
            r0.f47420f = r6
            r0.f47421g = r7
            r0.f47422h = r8
            r0.f47423j = r9
            r0.f47424k = r10
            r0.l = r11
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L19
            boolean r11 = r10.j()
            if (r11 != 0) goto L14
            goto L19
        L14:
            r10.I()
            goto L98
        L19:
            z0.t0 r11 = r9.f47415a
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r11.setValue(r0)
            r11 = 1368859021(0x5197218d, float:8.113787E10)
            r10.P(r11)
            z0.t0 r4 = r9.f47418d
            java.lang.Object r11 = r4.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L3b
            z0.s0 r11 = r9.f47419e
            long r0 = r11.m()
            goto L47
        L3b:
            z0.t0 r11 = r9.f47420f
            java.lang.Object r11 = r11.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            long r0 = r11.longValue()
        L47:
            O0.i$a r11 = O0.i.a.f14365a
            java.lang.String r2 = r9.f47416b
            O0.i r2 = p252m1.D.b(r11, r2)
            r3 = 0
            com.apple.android.music.player2.i0.a(r2, r0, r10, r3)
            java.lang.String r2 = r9.f47417c
            O0.i r11 = p252m1.D.b(r11, r2)
            com.apple.android.music.player2.r0.a(r11, r0, r10, r3)
            z0.E1 r11 = p446w0.W1.f78710c
            O1.f r0 = new O1.f
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.<init>(r1)
            z0.P0 r11 = r11.b(r0)
            z0.E1 r0 = p312p1.C5675o0.f67971n
            O1.n r1 = O1.n.Ltr
            z0.P0 r0 = r0.b(r1)
            z0.P0[] r11 = new p506z0.P0[]{r11, r0}
            com.apple.android.music.player2.c0 r0 = new com.apple.android.music.player2.c0
            com.apple.android.music.player2.FullScreenVideoViewModel r1 = r9.f47421g
            z0.D1 r7 = r9.f47424k
            z0.t0 r8 = r9.l
            java.lang.String r2 = r9.f47422h
            float r3 = r9.f47423j
            z0.s0 r5 = r9.f47419e
            z0.t0 r6 = r9.f47420f
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9 = -1960438137(0xffffffff8b261687, float:-3.1987385E-32)
            r1 = 1
            H0.h r9 = H0.i.c(r9, r1, r0, r10)
            r0 = 56
            p506z0.F.b(r11, r9, r10, r0)
            r10.J()
        L98:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
