package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Z implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40208b;

    public /* synthetic */ Z(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f40207a = r2
            r0.f40208b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ Z(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40207a = r2
            r0.f40208b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            java.lang.Object r1 = r4.f40208b
            int r4 = r4.f40207a
            switch(r4) {
                case 0: goto L157;
                case 1: goto L142;
                case 2: goto L12f;
                case 3: goto L11c;
                case 4: goto L109;
                default: goto L8;
            }
        L8:
            com.apple.android.music.replayinapp.a r5 = (com.apple.android.music.replayinapp.a) r5
            android.os.Bundle r6 = (android.os.Bundle) r6
            java.lang.String r4 = "assetKind"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "extras"
            kotlin.jvm.internal.l.g(r6, r4)
            java.lang.String r4 = "KEY_RELATIONSHIP_TITLE"
            java.lang.String r4 = r6.getString(r4)
            java.lang.String r2 = "KEY_SHELF_INDEX"
            int r6 = r6.getInt(r2)
            int r2 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r1 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r1
            com.apple.android.music.replayinapp.ReplayInAppViewModel r2 = r1.t1()
            Qj.x0 r2 = r2.getSelectedTabStateFlow()
            java.lang.Object r2 = r2.getValue()
            wa.B0 r2 = (p456wa.B0) r2
            java.util.HashMap r4 = com.apple.android.music.metrics.c.e(r6, r4)
            com.apple.android.music.common.t0 r6 = r1.getViewController()
            r6.f41698e = r4
            int[] r4 = com.apple.android.music.replayinapp.ReplayInAppFragment.a.C0563a.f48415a
            int r6 = r5.ordinal()
            r4 = r4[r6]
            r6 = 0
            if (r4 == r0) goto Lbb
            r0 = 2
            if (r4 == r0) goto L99
            r0 = 3
            if (r4 == r0) goto L77
            r0 = 4
            if (r4 == r0) goto L55
        L52:
            r4 = r6
            goto Ldc
        L55:
            android.content.Context r4 = r1.getContext()
            if (r4 == 0) goto L52
            if (r2 == 0) goto L66
            int r0 = r2.getYear()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L67
        L66:
            r0 = r6
        L67:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r3 = 2132019365(0x7f1408a5, float:1.9677063E38)
            java.lang.String r4 = r4.getString(r3, r0)
            goto Ldc
        L77:
            android.content.Context r4 = r1.getContext()
            if (r4 == 0) goto L52
            if (r2 == 0) goto L88
            int r0 = r2.getYear()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L89
        L88:
            r0 = r6
        L89:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r3 = 2132019342(0x7f14088e, float:1.9677016E38)
            java.lang.String r4 = r4.getString(r3, r0)
            goto Ldc
        L99:
            android.content.Context r4 = r1.getContext()
            if (r4 == 0) goto L52
            if (r2 == 0) goto Laa
            int r0 = r2.getYear()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Lab
        Laa:
            r0 = r6
        Lab:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r3 = 2132019344(0x7f140890, float:1.967702E38)
            java.lang.String r4 = r4.getString(r3, r0)
            goto Ldc
        Lbb:
            android.content.Context r4 = r1.getContext()
            if (r4 == 0) goto L52
            if (r2 == 0) goto Lcc
            int r0 = r2.getYear()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Lcd
        Lcc:
            r0 = r6
        Lcd:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r3 = 2132019367(0x7f1408a7, float:1.9677067E38)
            java.lang.String r4 = r4.getString(r3, r0)
        Ldc:
            android.content.Context r0 = r1.requireContext()
            com.apple.android.music.metrics.b.L(r0, r4)
            if (r2 != 0) goto L103
            com.apple.android.music.ui.modal.a r4 = new com.apple.android.music.ui.modal.a
            android.content.Context r5 = r1.getContext()
            if (r5 == 0) goto Lf5
            r0 = 2132019345(0x7f140891, float:1.9677022E38)
            java.lang.String r5 = r5.getString(r0)
            goto Lf6
        Lf5:
            r5 = r6
        Lf6:
            com.apple.android.music.library2.q r0 = new com.apple.android.music.library2.q
            r2 = 6
            r0.<init>(r1, r2)
            r4.<init>(r5, r6, r0)
            r1.showAlertDialog(r4)
            goto L106
        L103:
            r1.u1(r2, r5)
        L106:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L109:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            int r4 = com.apple.android.music.library3.librarypin.o.m(r0)
            mc.s r1 = (p263mc.AbstractC5499s) r1
            r1.f1(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L11c:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            int r4 = com.apple.android.music.library3.librarypin.o.m(r0)
            N8.d r1 = (N8.d) r1
            p423ue.a.b(r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L12f:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            int r4 = com.apple.android.music.library3.librarypin.o.m(r0)
            com.apple.android.music.ui.modal.X r1 = (com.apple.android.music.ui.modal.X) r1
            com.apple.android.music.ui.modal.ContextMenuImageKt.a(r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L142:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            int r4 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            int r4 = com.apple.android.music.library3.librarypin.o.m(r0)
            com.apple.android.music.library.fragments.LibraryPinsFragment r1 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r1
            r1.w1(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L157:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            Nj.G r6 = (Nj.G) r6
            java.lang.String r4 = "cause"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "<unused var>"
            kotlin.jvm.internal.l.g(r6, r4)
            r4 = 0
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r1 = (com.apple.android.music.commerce.fragments.WelcomeUpsellFragment) r1
            r1.showLoader(r4, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
