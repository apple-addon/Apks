package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f44486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f44487c;

    public M0(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, boolean r3, p506z0.InterfaceC7000t0<java.lang.String> r4) {
            r0 = this;
            r0.<init>()
            r0.f44485a = r2
            r0.f44486b = r3
            r0.f44487c = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r21, p506z0.InterfaceC6988n r22, java.lang.Integer r23) {
            r20 = this;
            r0 = r20
            r1 = 2
            r2 = r21
            S.A r2 = (S.A) r2
            r3 = r22
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            r4 = r23
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r5 = "$this$Card"
            kotlin.jvm.internal.l.g(r2, r5)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L2a
            boolean r2 = r3.j()
            if (r2 != 0) goto L25
            goto L2a
        L25:
            r3.I()
            goto L18f
        L2a:
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r2, r4)
            O0.e r5 = O0.c.a.f14343e
            r6 = 0
            m1.a0 r5 = S.C2076l.d(r5, r6)
            long r7 = r3.m()
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r3.q()
            O0.i r4 = O0.h.c(r4, r3)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r3.k()
            if (r10 == 0) goto L192
            r3.G()
            boolean r10 = r3.g()
            if (r10 == 0) goto L63
            r3.H(r9)
            goto L66
        L63:
            r3.r()
        L66:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r9, r3)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r5, r7)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r3, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r5, r3)
            z0.t0<java.lang.String> r4 = r0.f44487c
            java.lang.Object r5 = r4.getValue()
            java.lang.String r5 = (java.lang.String) r5
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.f44485a
            r5.getImageAspectRatio()
            r5.getContentType()
            int r7 = r5.getContentType()
            r8 = -157487718(0xfffffffff69ced9a, float:-1.5914403E33)
            r3.P(r8)
            z0.T r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r8 = r3.y(r8)
            android.content.res.Configuration r8 = (android.content.res.Configuration) r8
            int r8 = r8.screenWidthDp
            float r8 = (float) r8
            float r8 = com.apple.android.music.utils.ExtensionsKt.B(r8, r3)
            r9 = -1529486548(0xffffffffa4d5e32c, float:-9.275887E-17)
            r3.P(r9)
            z0.E1 r9 = Rb.n.f17008c
            java.lang.Object r9 = r3.y(r9)
            bc.l r9 = (p036bc.l) r9
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r9 = r9.f35816a
            W8.c r10 = W8.c.f24807b
            r11 = 6
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            java.lang.Object r9 = r9.invoke(r10, r3, r12)
            W8.b r9 = (W8.b) r9
            float r9 = r9.f24803c
            int r9 = (int) r9
            r3.J()
            float r9 = (float) r9
            float r8 = r8 / r9
            r9 = 30
            if (r7 != r9) goto Ld7
            float r7 = (float) r1
            float r8 = r8 / r7
        Ld7:
            int r7 = (int) r8
            java.util.concurrent.atomic.AtomicReference<Ic.f> r8 = p179i7.e.f59690a
            int r8 = r7 % 50
            if (r8 == 0) goto Le1
            int r8 = 50 - r8
            int r7 = r7 + r8
        Le1:
            float r7 = (float) r7
            int r8 = java.lang.Float.floatToRawIntBits(r7)
            long r12 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r7 = (long) r7
            r10 = 32
            long r12 = r12 << r10
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r14
            long r7 = r7 | r12
            r3.J()
            float r10 = r5.getImageAspectRatio()
            O0.i r2 = S.J0.a(r2, r10, r6)
            r10 = -1743321762(0xffffffff9817055e, float:-1.9519002E-24)
            r3.P(r10)
            int r10 = r5.getContentType()
            if (r10 != r11) goto L110
            a0.g r10 = p003a0.h.f28635a
            goto L11a
        L110:
            z0.E1 r10 = Rb.n.f17011f
            java.lang.Object r10 = r3.y(r10)
            bc.f r10 = (p036bc.f) r10
            a0.g r10 = r10.f35682g
        L11a:
            r3.J()
            O0.i r2 = Kf.f.f(r2, r10)
            java.lang.Object r10 = r4.getValue()
            java.lang.String r10 = (java.lang.String) r10
            int r11 = r5.getContentType()
            if (r11 != r9) goto L134
            j7.a r9 = p199j7.a.BOUNDED_BOX
            java.lang.String r9 = r9.a()
            goto L13a
        L134:
            j7.a r9 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r9 = r9.a()
        L13a:
            boolean r0 = r0.f44486b
            if (r0 == 0) goto L141
            m1.k$a$d r0 = p252m1.InterfaceC5453k.a.f64982d
            goto L143
        L141:
            m1.k$a$e r0 = p252m1.InterfaceC5453k.a.f64980b
        L143:
            int r11 = com.apple.android.music.utils.C4170q0.c(r5)
            Z0.c r13 = p411u1.c.a(r11, r3, r6)
            U0.f r14 = new U0.f
            r14.<init>(r7)
            r6 = -1015038678(0xffffffffc37fbd2a, float:-255.73892)
            r3.P(r6)
            boolean r6 = r3.C(r5)
            boolean r7 = r3.O(r4)
            r6 = r6 | r7
            java.lang.Object r7 = r3.A()
            if (r6 != 0) goto L169
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto L171
        L169:
            U5.J r7 = new U5.J
            r7.<init>(r5, r1, r4)
            r3.t(r7)
        L171:
            r15 = r7
            oi.l r15 = (p308oi.l) r15
            r3.J()
            r18 = 8
            r19 = 722(0x2d2, float:1.012E-42)
            r4 = 0
            r7 = 0
            r6 = r9
            r9 = 0
            r5 = r10
            r10 = 0
            r11 = 3
            r12 = 0
            r17 = 0
            r8 = r0
            r16 = r3
            r3 = r2
            Sb.F0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r16.u()
        L18f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L192:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
