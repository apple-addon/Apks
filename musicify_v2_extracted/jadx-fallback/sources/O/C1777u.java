package O;

/* JADX INFO: renamed from: O.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1777u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14260a;

    public /* synthetic */ C1777u(int r1) {
            r0 = this;
            r0.f14260a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f14260a
            switch(r0) {
                case 0: goto L3f;
                case 1: goto L38;
                case 2: goto L31;
                case 3: goto L2a;
                case 4: goto L1f;
                case 5: goto La;
                default: goto L5;
            }
        L5:
            w1.L r1 = (p447w1.L) r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        La:
            z1.c$d r1 = (p507z1.C7015c.d) r1
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r1, r0)
            T r0 = r1.f86357a
            boolean r0 = r0 instanceof p507z1.AbstractC7027o
            if (r0 == 0) goto L1a
            bi.x r0 = p042bi.x.f36258a
            goto L1e
        L1a:
            java.util.List r0 = Bd.c.l(r1)
        L1e:
            return r0
        L1f:
            kotlin.Pair r1 = (kotlin.Pair) r1
            boolean r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.a(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2a:
            gk.z r1 = (gk.z) r1
            kotlin.Unit r0 = com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.a(r1)
            return r0
        L31:
            com.apple.mediaservices.amskit.bindings.Session r1 = (com.apple.mediaservices.amskit.bindings.Session) r1
            com.apple.mediaservices.amskit.bindings.Session r0 = com.apple.mediaservices.amskit.AMSKit.c(r1)
            return r0
        L38:
            o5.a r1 = (p295o5.a) r1
            kotlin.Unit r0 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.i(r1)
            return r0
        L3f:
            z0.D r1 = (p506z0.D) r1
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r1.n(r0)
            android.content.Context r0 = (android.content.Context) r0
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.lang.String r1 = "android.software.leanback"
            boolean r0 = r0.hasSystemFeature(r1)
            if (r0 != 0) goto L5d
            O.t$a r0 = O.InterfaceC1775t.f14241a
            r0.getClass()
            O.t$a$a r0 = O.InterfaceC1775t.a.f14244c
            goto L5f
        L5d:
            O.v$a r0 = O.C1779v.f14273b
        L5f:
            return r0
    }
}
