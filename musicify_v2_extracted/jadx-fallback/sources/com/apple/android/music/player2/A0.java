package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47185a;

    public /* synthetic */ A0(int r1) {
            r0 = this;
            r0.f47185a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f47185a
            switch(r2) {
                case 0: goto La7;
                case 1: goto La0;
                case 2: goto L77;
                case 3: goto L70;
                case 4: goto L69;
                case 5: goto L5a;
                case 6: goto L1f;
                case 7: goto L11;
                default: goto L5;
            }
        L5:
            w1.L r3 = (p447w1.L) r3
            vi.l<java.lang.Object>[] r2 = p447w1.H.f80111a
            w1.K<kotlin.Unit> r2 = p447w1.D.f80087x
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r3.d(r2, r0)
            return r0
        L11:
            m7.d r3 = (p258m7.d) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            int r2 = r3.f65124a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L1f:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r2 = "splitPart"
            kotlin.jvm.internal.l.g(r3, r2)
            int r2 = r3.length()
            if (r2 <= 0) goto L59
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r0 = 0
            char r0 = r3.charAt(r0)
            boolean r1 = java.lang.Character.isLowerCase(r0)
            if (r1 == 0) goto L41
            java.lang.String r0 = Gj.C1149a.t(r0)
            goto L45
        L41:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L45:
            r2.append(r0)
            r0 = 1
            java.lang.String r3 = r3.substring(r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
        L59:
            return r3
        L5a:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            int r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.g(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L69:
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r3 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r3
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction.u(r3)
            return r2
        L70:
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener r3 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener) r3
            kotlin.Unit r2 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.AnonymousClass1.a(r3)
            return r2
        L77:
            java.lang.Float r3 = (java.lang.Float) r3
            float r2 = r3.floatValue()
            r3 = 994913820(0x3b4d2e1c, float:0.0031308)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 > 0) goto L89
            r3 = 1095678034(0x414eb852, float:12.92)
            float r2 = r2 * r3
            goto L9b
        L89:
            double r2 = (double) r2
            r0 = 1054168405(0x3ed55555, float:0.41666666)
            double r0 = (double) r0
            double r2 = java.lang.Math.pow(r2, r0)
            float r2 = (float) r2
            r3 = 1065814589(0x3f870a3d, float:1.055)
            float r2 = r2 * r3
            r3 = 1029785518(0x3d6147ae, float:0.055)
            float r2 = r2 - r3
        L9b:
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
        La0:
            com.apple.android.music.storeapi.model.Cookie r3 = (com.apple.android.music.storeapi.model.Cookie) r3
            java.lang.CharSequence r2 = com.apple.android.music.storeapi.stores.CookieStore.d(r3)
            return r2
        La7:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r2 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r2)
            p447w1.H.c(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
