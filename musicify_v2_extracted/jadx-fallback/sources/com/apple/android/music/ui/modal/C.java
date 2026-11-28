package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.b1 f50658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.ui.modal.e1> f50659b;

    public C(com.apple.android.music.ui.modal.b1 r1, java.util.List<com.apple.android.music.ui.modal.e1> r2) {
            r0 = this;
            r0.<init>()
            r0.f50658a = r1
            r0.f50659b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
            r5 = this;
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r7 = r7 & 3
            r0 = 2
            if (r7 != r0) goto L18
            boolean r7 = r6.j()
            if (r7 != 0) goto L14
            goto L18
        L14:
            r6.I()
            goto L70
        L18:
            O0.i$a r7 = O0.i.a.f14365a
            r0 = 0
            com.apple.android.music.ui.modal.b1 r1 = r5.f50658a
            r2 = 0
            if (r1 == 0) goto L4a
            r3 = -2130369711(0xffffffff81052351, float:-2.445358E-38)
            r6.P(r3)
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r3 = r6.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35822g
            float r4 = com.apple.android.music.ui.modal.H.f50680a
            O0.i r7 = S.O0.g(r7, r3, r4)
            com.apple.android.music.ui.modal.D.b(r7, r1, r6, r2)
            com.apple.android.music.ui.modal.J.a(r0, r6, r2)
            com.apple.android.music.ui.modal.X r7 = r1.f50854c
            if (r7 == 0) goto L46
            com.apple.android.music.ui.modal.D.c(r7, r6, r2)
            com.apple.android.music.ui.modal.J.a(r0, r6, r2)
        L46:
            r6.J()
            goto L5c
        L4a:
            r1 = -2129713968(0xffffffff810f24d0, float:-2.6291364E-38)
            r6.P(r1)
            float r1 = com.apple.android.music.ui.modal.H.f50688i
            O0.i r7 = S.C2062f1.f(r7, r1)
            E1.M.c(r7, r6)
            r6.J()
        L5c:
            java.util.List<com.apple.android.music.ui.modal.e1> r5 = r5.f50659b
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto L70
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L6a
            goto L70
        L6a:
            Sb.P2.a(r5, r6, r2)
            com.apple.android.music.ui.modal.J.a(r0, r6, r2)
        L70:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
