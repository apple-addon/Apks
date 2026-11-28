package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4500a;

    public /* synthetic */ o(int r1) {
            r0 = this;
            r0.f4500a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            java.lang.String r1 = "it"
            r2 = 0
            int r7 = r7.f4500a
            switch(r7) {
                case 0: goto Lf2;
                case 1: goto Led;
                case 2: goto Le2;
                case 3: goto Lb8;
                case 4: goto Lab;
                case 5: goto L8d;
                case 6: goto L78;
                case 7: goto L6e;
                case 8: goto L67;
                case 9: goto L60;
                case 10: goto L59;
                case 11: goto L40;
                default: goto L9;
            }
        L9:
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r8, r7)
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r7 = r8.get(r2)
            if (r7 == 0) goto L19
            java.lang.String r7 = (java.lang.String) r7
            goto L1a
        L19:
            r7 = r0
        L1a:
            kotlin.jvm.internal.l.d(r7)
            r1 = 1
            java.lang.Object r8 = r8.get(r1)
            L0.u r1 = p507z1.H.f86256j
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.l.c(r8, r2)
            if (r2 == 0) goto L2e
        L2c:
            r8 = r0
            goto L3a
        L2e:
            if (r8 == 0) goto L2c
            java.lang.Object r1 = r1.f11357b
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r8 = r1.invoke(r8)
            z1.S r8 = (p507z1.S) r8
        L3a:
            z1.o$a r1 = new z1.o$a
            r1.<init>(r7, r8, r0)
            return r1
        L40:
            java.lang.String r8 = (java.lang.String) r8
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "{\"id\":\""
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r8 = "\",\"type\":\"library-playlists\"}"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            return r7
        L59:
            gk.z r8 = (gk.z) r8
            kotlin.Unit r7 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.a(r8)
            return r7
        L60:
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r8 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r8
            com.apple.mediaservices.amskit.datastorage.AMSAny r7 = com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler.a(r8)
            return r7
        L67:
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r8 = (com.apple.mediaservices.amskit.bindings.AuthenticateResult) r8
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r7 = com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTask.a(r8)
            return r7
        L6e:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.booleanValue()
            int r7 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L78:
            V.x r8 = (V.InterfaceC2532x) r8
            int r7 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r7 = "$this$item"
            kotlin.jvm.internal.l.g(r8, r7)
            r7 = 12
            long r7 = Gj.C1149a.b(r7)
            V.c r0 = new V.c
            r0.<init>(r7)
            return r0
        L8d:
            p0.g0 r8 = (p311p0.g0) r8
            java.lang.Integer r7 = r8.b()
            if (r7 == 0) goto Laa
            int r7 = r7.intValue()
            E1.h r0 = new E1.h
            long r3 = r8.f67632f
            int r8 = p507z1.W.f86328c
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r8 = (int) r3
            int r8 = r8 - r7
            r0.<init>(r8, r2)
        Laa:
            return r0
        Lab:
            android.webkit.WebView r8 = (android.webkit.WebView) r8
            int r7 = com.apple.android.music.ui.fragment.WebViewFragment.f50643a
            kotlin.jvm.internal.l.g(r8, r1)
            r8.destroy()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lb8:
            o5.a r8 = (p295o5.a) r8
            java.lang.String r7 = "_connection"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "SELECT DISTINCT work_spec_id FROM SystemIdInfo"
            o5.c r7 = r8.J0(r7)
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld8
            r8.<init>()     // Catch: java.lang.Throwable -> Ld8
        Lca:
            boolean r0 = r7.H0()     // Catch: java.lang.Throwable -> Ld8
            if (r0 == 0) goto Lda
            java.lang.String r0 = r7.y0(r2)     // Catch: java.lang.Throwable -> Ld8
            r8.add(r0)     // Catch: java.lang.Throwable -> Ld8
            goto Lca
        Ld8:
            r8 = move-exception
            goto Lde
        Lda:
            r7.close()
            return r8
        Lde:
            r7.close()
            throw r8
        Le2:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            kotlin.Unit r7 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.j(r7)
            return r7
        Led:
            I.k r8 = (I.C1247k) r8
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lf2:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            kotlin.jvm.internal.l.g(r8, r1)
            java.util.Iterator r7 = r8.iterator()
            return r7
    }
}
