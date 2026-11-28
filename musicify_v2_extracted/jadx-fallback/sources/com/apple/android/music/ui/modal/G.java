package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f50674a;

    public G(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f50674a = r1
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r8, java.lang.Integer r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r7 = this;
            U.d r8 = (U.InterfaceC2404d) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.String r0 = "$this$items"
            kotlin.jvm.internal.l.g(r8, r0)
            r8 = r11 & 48
            if (r8 != 0) goto L25
            boolean r8 = r10.e(r9)
            if (r8 == 0) goto L22
            r8 = 32
            goto L24
        L22:
            r8 = 16
        L24:
            r11 = r11 | r8
        L25:
            r8 = r11 & 145(0x91, float:2.03E-43)
            r11 = 144(0x90, float:2.02E-43)
            if (r8 != r11) goto L37
            boolean r8 = r10.j()
            if (r8 != 0) goto L32
            goto L37
        L32:
            r10.I()
            goto L100
        L37:
            java.util.ArrayList r7 = r7.f50674a
            java.lang.Object r7 = r7.get(r9)
            com.apple.android.music.ui.modal.Z r7 = (com.apple.android.music.ui.modal.Z) r7
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r8, r9)
            float r9 = com.apple.android.music.ui.modal.H.f50681b
            r11 = 0
            r0 = 1
            O0.i r1 = S.C2062f1.b(r8, r11, r9, r0)
            r8 = -420659689(0xffffffffe6ed3e17, float:-5.601731E23)
            r10.P(r8)
            boolean r8 = r10.C(r7)
            java.lang.Object r9 = r10.A()
            if (r8 != 0) goto L63
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r8) goto L6c
        L63:
            F5.j r9 = new F5.j
            r8 = 6
            r9.<init>(r7, r8)
            r10.t(r9)
        L6c:
            r5 = r9
            oi.a r5 = (p308oi.a) r5
            r10.J()
            r3 = 0
            r6 = 15
            r2 = 0
            r4 = 0
            O0.i r8 = K.U.c(r1, r2, r3, r4, r5, r6)
            float r9 = com.apple.android.music.ui.modal.H.f50690k
            r0 = 2
            O0.i r8 = S.O0.h(r8, r9, r11, r0)
            O0.e$b r9 = O0.c.a.f14349k
            S.e$k r11 = S.C2057e.f18731a
            float r11 = com.apple.android.music.ui.modal.H.l
            S.e$j r11 = S.C2057e.g(r11)
            r0 = 54
            S.a1 r9 = S.Y0.a(r11, r9, r10, r0)
            long r0 = r10.m()
            int r11 = java.lang.Long.hashCode(r0)
            z0.J0 r0 = r10.q()
            O0.i r8 = O0.h.c(r8, r10)
            o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
            r1.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r2 = r10.k()
            if (r2 == 0) goto L103
            r10.G()
            boolean r2 = r10.g()
            if (r2 == 0) goto Lbc
            r10.H(r1)
            goto Lbf
        Lbc:
            r10.r()
        Lbf:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r1, r10)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r0, r9, r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r9, r11)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r9, r10)
            r8 = -1683067190(0xffffffff9bae6eca, float:-2.885748E-22)
            r10.P(r8)
            com.apple.android.music.ui.modal.X r8 = r7.f50832b
            r9 = 0
            if (r8 == 0) goto Lea
            com.apple.android.music.ui.modal.ContextMenuImageKt.a(r8, r10, r9)
        Lea:
            r10.J()
            r8 = -1683063128(0xffffffff9bae7ea8, float:-2.8867735E-22)
            r10.P(r8)
            com.apple.android.music.ui.modal.c0 r7 = r7.f50833c
            if (r7 == 0) goto Lfa
            com.apple.android.music.ui.modal.C4089b0.a(r7, r10, r9)
        Lfa:
            r10.J()
            r10.u()
        L100:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L103:
            Nj.K.g()
            r7 = 0
            throw r7
    }
}
