package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5030b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5029a = r2
            r0.f5030b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            r0 = 2
            r1 = 0
            r2 = 0
            r3 = 1
            java.lang.Object r4 = r11.f5030b
            int r11 = r11.f5029a
            switch(r11) {
                case 0: goto L12f;
                case 1: goto Ld4;
                case 2: goto Lcf;
                case 3: goto Lb2;
                case 4: goto La4;
                case 5: goto L9d;
                case 6: goto L90;
                case 7: goto L84;
                case 8: goto L77;
                case 9: goto L6b;
                case 10: goto L25;
                case 11: goto L15;
                default: goto Lb;
            }
        Lb:
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r4.setValue(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L15:
            u0.m r4 = (p410u0.m) r4
            z0.z0 r11 = r4.f76383f
            float r11 = r11.a()
            r0 = 1056964608(0x3f000000, float:0.5)
            float r11 = r11 * r0
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            return r11
        L25:
            nc.e r4 = (p281nc.e) r4
            androidx.fragment.app.G r11 = r4.getParentFragmentManager()
            boolean r11 = r11.Q()
            if (r11 == 0) goto L32
            goto L68
        L32:
            com.apple.android.music.widget.charts.a r11 = new com.apple.android.music.widget.charts.a
            r11.<init>()
            android.os.Bundle r0 = r4.getArguments()
            android.os.Bundle r5 = new android.os.Bundle
            if (r0 == 0) goto L43
            r5.<init>(r0)
            goto L46
        L43:
            r5.<init>()
        L46:
            r11.setArguments(r5)
            androidx.fragment.app.G r0 = r4.getParentFragmentManager()
            r0.getClass()
            androidx.fragment.app.a r5 = new androidx.fragment.app.a
            r5.<init>(r0)
            r5.l(r4)
            r0 = 2131362017(0x7f0a00e1, float:1.8343803E38)
            r5.d(r0, r11, r2, r3)
            java.lang.String r11 = r4.getTag()
            r5.c(r11)
            r5.h(r1)
        L68:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L6b:
            m0.q r4 = (p251m0.q) r4
            oi.a<kotlin.Unit> r11 = r4.f64751m
            if (r11 == 0) goto L74
            r11.invoke()
        L74:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L77:
            Sb.i5 r4 = (Sb.C2214i5) r4
            z0.A0 r11 = r4.f20216a
            int r11 = r11.p()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            return r11
        L84:
            la.v0 r4 = (p242la.C5382v0) r4
            oi.a<kotlin.Unit> r11 = r4.f64199h
            if (r11 == 0) goto L8d
            r11.invoke()
        L8d:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L90:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.String r11 = r4.getMessage()
            java.lang.String r0 = "accept: recommendedFriendsResponseObservable "
            java.lang.String r11 = A.b.e(r0, r11)
            return r11
        L9d:
            oi.a r4 = (p308oi.a) r4
            kotlin.Unit r11 = com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt.a(r4)
            return r11
        La4:
            int r11 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            ic.a r11 = new ic.a
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r4 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r4
            androidx.fragment.app.t r0 = r4.getActivity()
            r11.<init>(r0)
            return r11
        Lb2:
            int r11 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            com.apple.android.music.player2.FullScreenVideoActivity$c r11 = new com.apple.android.music.player2.FullScreenVideoActivity$c
            com.apple.android.music.player2.FullScreenVideoActivity r4 = (com.apple.android.music.player2.FullScreenVideoActivity) r4
            r11.<init>(r4, r2)
            Qj.b r11 = com.apple.android.music.library3.Q0.h(r11)
            r1 = -1
            Qj.g r11 = com.apple.android.music.library3.Q0.g(r11, r1)
            com.apple.android.music.player2.FullScreenVideoActivity$d r1 = new com.apple.android.music.player2.FullScreenVideoActivity$d
            r1.<init>(r0, r2)
            Qj.y r0 = new Qj.y
            r0.<init>(r11, r1)
            return r0
        Lcf:
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            O4.s r4 = (O4.C1808s) r4
            return r4
        Ld4:
            b9.x r4 = (p033b9.AbstractC3109x) r4
            z0.C0 r11 = r4.f35578f
            java.lang.Object r11 = r11.getValue()
            r7 = r11
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto Le5
            r4.z1()
            goto L12c
        Le5:
            com.apple.android.music.ui.modal.V r5 = new com.apple.android.music.ui.modal.V
            int r11 = r4.A1()
            java.lang.String r6 = r4.getString(r11)
            com.apple.android.music.ui.modal.V$b r11 = new com.apple.android.music.ui.modal.V$b
            r1 = 2132019990(0x7f140b16, float:1.967833E38)
            java.lang.String r1 = r4.getString(r1)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            G5.e r3 = new G5.e
            r8 = 4
            r3.<init>(r4, r8)
            r11.<init>(r1, r3, r0)
            com.apple.android.music.ui.modal.V$b r1 = new com.apple.android.music.ui.modal.V$b
            r3 = 2132019989(0x7f140b15, float:1.9678328E38)
            java.lang.String r3 = r4.getString(r3)
            kotlin.jvm.internal.l.f(r3, r2)
            G5.f r2 = new G5.f
            r8 = 5
            r2.<init>(r4, r8)
            r1.<init>(r3, r2, r0)
            com.apple.android.music.ui.modal.V$b[] r11 = new com.apple.android.music.ui.modal.V.b[]{r11, r1}
            java.util.List r8 = p042bi.o.t(r11)
            r9 = 0
            r10 = 56
            r5.<init>(r6, r7, r8, r9, r10)
            r4.showAlertDialog(r5)
        L12c:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L12f:
            G5.g r4 = (G5.g) r4
            java.lang.ClassLoader r11 = r4.f5035a
            java.lang.String r0 = "androidx.window.extensions.layout.DisplayFoldFeature"
            java.lang.Class r11 = r11.loadClass(r0)
            java.lang.String r0 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r11, r0)
            java.lang.Class[] r0 = new java.lang.Class[r1]
            java.lang.String r2 = "getType"
            java.lang.reflect.Method r0 = r11.getMethod(r2, r0)
            java.lang.Class r2 = java.lang.Integer.TYPE
            java.lang.Class[] r4 = new java.lang.Class[]{r2}
            java.lang.String r5 = "hasProperty"
            java.lang.reflect.Method r4 = r11.getMethod(r5, r4)
            java.lang.Class<int[]> r5 = int[].class
            java.lang.Class[] r5 = new java.lang.Class[]{r5}
            java.lang.String r6 = "hasProperties"
            java.lang.reflect.Method r11 = r11.getMethod(r6, r5)
            kotlin.jvm.internal.l.d(r0)
            int r5 = r0.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isPublic(r5)
            if (r5 == 0) goto L19a
            boolean r0 = D1.c.j(r2, r0)
            if (r0 == 0) goto L19a
            kotlin.jvm.internal.l.d(r4)
            int r0 = r4.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 == 0) goto L19a
            java.lang.Class r0 = java.lang.Boolean.TYPE
            boolean r2 = D1.c.j(r0, r4)
            if (r2 == 0) goto L19a
            kotlin.jvm.internal.l.d(r11)
            int r2 = r11.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isPublic(r2)
            if (r2 == 0) goto L19a
            boolean r11 = D1.c.j(r0, r11)
            if (r11 == 0) goto L19a
            r1 = r3
        L19a:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r1)
            return r11
    }
}
