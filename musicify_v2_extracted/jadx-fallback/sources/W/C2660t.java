package W;

/* JADX INFO: renamed from: W.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2660t implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24617c;

    public /* synthetic */ C2660t(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f24615a = r2
            r0.f24616b = r1
            r0.f24617c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = r6.f24617c
            java.lang.Object r1 = r6.f24616b
            int r6 = r6.f24615a
            switch(r6) {
                case 0: goto Le0;
                case 1: goto L9a;
                case 2: goto L8f;
                case 3: goto L7e;
                case 4: goto L5e;
                default: goto L9;
            }
        L9:
            V0.M r7 = (V0.M) r7
            w0.n4 r1 = (p446w0.C6461n4) r1
            x0.v<w0.o4> r6 = r1.f79432d
            z0.z0 r6 = r6.f82718j
            float r6 = r6.a()
            long r1 = r7.c()
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            boolean r2 = java.lang.Float.isNaN(r6)
            if (r2 != 0) goto L5b
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 != 0) goto L5b
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L36
            goto L5b
        L36:
            I.c r0 = (I.C1231c) r0
            java.lang.Object r0 = r0.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r2 = p446w0.N2.d(r7, r0)
            r7.r0(r2)
            float r0 = p446w0.N2.e(r7, r0)
            r7.f1(r0)
            float r6 = r6 + r1
            float r6 = r6 / r1
            r0 = 1056964608(0x3f000000, float:0.5)
            long r0 = V0.C2551q.a(r0, r6)
            r7.y0(r0)
        L5b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5e:
            w1.L r7 = (p447w1.L) r7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r1 = (java.lang.String) r1
            r6.append(r1)
            java.lang.String r1 = ", "
            r6.append(r1)
            java.lang.String r0 = (java.lang.String) r0
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            p447w1.H.h(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L7e:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r6 = "it"
            kotlin.jvm.internal.l.g(r7, r6)
            tb.c$a r1 = (tb.c.a) r1
            java.lang.String r0 = (java.lang.String) r0
            r1.g(r0, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L8f:
            java.lang.String r7 = (java.lang.String) r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts) r1
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0
            java.io.InputStream r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.b(r1, r0, r7)
            return r6
        L9a:
            m1.A r7 = (p252m1.A) r7
            int r6 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r6 = "lc"
            kotlin.jvm.internal.l.g(r7, r6)
            m1.A r1 = (p252m1.A) r1
            if (r1 == 0) goto Ldd
            boolean r6 = r1.b()
            r2 = 1
            if (r6 != r2) goto Ldd
            r2 = 0
            long r4 = r7.y(r2)
            long r6 = r7.a()
            long r6 = O1.m.c(r6)
            U0.d r6 = L0.a.e(r4, r6)
            long r2 = r1.y(r2)
            long r4 = r1.a()
            long r4 = O1.m.c(r4)
            U0.d r7 = L0.a.e(r2, r4)
            boolean r6 = r6.i(r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r6)
        Ldd:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Le0:
            I.c r7 = (I.C1231c) r7
            java.lang.Object r6 = r7.d()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            Y0.e r1 = (Y0.e) r1
            r1.h(r6)
            W.s r0 = (W.C2659s) r0
            N5.P r6 = r0.f24582c
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
