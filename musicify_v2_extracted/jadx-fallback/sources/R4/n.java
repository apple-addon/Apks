package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16914b;

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16913a = r2
            r0.f16914b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            r1 = 1
            int r2 = r4.f16913a
            switch(r2) {
                case 0: goto L1ca;
                case 1: goto L1a4;
                case 2: goto L18c;
                case 3: goto L176;
                case 4: goto L11d;
                case 5: goto Ldc;
                case 6: goto L57;
                case 7: goto L4c;
                case 8: goto L2b;
                case 9: goto L12;
                default: goto L7;
            }
        L7:
            java.lang.Object r4 = r4.f16914b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents) r4
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage) r5
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.pageview.pagecontents.ChannelLinkPageContentsKt.a(r4, r5)
            return r4
        L12:
            T0.G r5 = (T0.G) r5
            java.lang.String r0 = "focusState"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r5 = r5.e()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.Object r4 = r4.f16914b
            oi.l r4 = (p308oi.l) r4
            r4.invoke(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L2b:
            java.lang.Object r4 = r4.f16914b
            com.apple.android.music.settings2.fragment.SettingsFragment r4 = (com.apple.android.music.settings2.fragment.SettingsFragment) r4
            java.lang.String r5 = (java.lang.String) r5
            int r0 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r5, r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1)
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r0.setData(r5)
            r4.startActivity(r0)     // Catch: android.content.ActivityNotFoundException -> L49
        L49:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4c:
            java.lang.Object r4 = r4.f16914b
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r4 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r4
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            com.apple.android.medialibrary.results.l r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.a(r4, r5)
            return r4
        L57:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r5
            com.apple.android.music.library2.J$a r2 = com.apple.android.music.library2.J.f44065t
            java.lang.String r2 = "state"
            kotlin.jvm.internal.l.g(r5, r2)
            java.lang.Object r4 = r4.f16914b
            com.apple.android.music.library2.J r4 = (com.apple.android.music.library2.J) r4
            r4.getClass()
            r5.toString()
            boolean r2 = r4.I0(r5)
            if (r2 == 0) goto L81
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r5 != r2) goto L75
            goto L81
        L75:
            r4.removeErrorPage()
            java.lang.String r5 = r4.S0(r5)
            r0 = 0
            r4.K0(r0, r5, r1)
            goto Ld9
        L81:
            r4.g0()
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r5 == r1) goto L93
            Nj.r0 r5 = r4.m()
            if (r5 == 0) goto L93
            java.lang.String r1 = "MediaLibrary is no longer in initial import. No longer need to observe state."
            J3.I.a(r5, r1)
        L93:
            boolean r5 = r4.canLoadContent()
            if (r5 != 0) goto La3
            boolean r5 = F9.o.t()
            if (r5 == 0) goto La3
            r4.F()
            goto Ld9
        La3:
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 == 0) goto Lae
            r0 = r5
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f37782k
        Lae:
            if (r0 == 0) goto Ld9
            if (r5 == 0) goto Ld9
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            boolean r5 = r5.E()
            if (r5 != 0) goto Ld9
            com.apple.android.medialibrary.results.SVMediaError$a r5 = r0.code()
            r5.name()
            com.apple.android.medialibrary.results.SVMediaError$a r5 = r0.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
            if (r5 != r1) goto Lcd
            r4.a1(r1)
            goto Ld9
        Lcd:
            com.apple.android.medialibrary.results.SVMediaError$a r5 = r0.code()
            java.lang.String r0 = "code(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r4.a1(r5)
        Ld9:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Ldc:
            java.lang.Object r4 = r4.f16914b
            com.apple.android.music.common.views.VocalAttenuationControl r4 = (com.apple.android.music.common.views.VocalAttenuationControl) r4
            java.lang.Float r5 = (java.lang.Float) r5
            float r0 = r5.floatValue()
            com.apple.android.music.common.views.VocalAttenuationControl$a r4 = r4.f42505d
            if (r4 == 0) goto L11a
            java.lang.String r4 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            p202ja.C5143u0.f60958C = r5
            ja.u0 r4 = p202ja.C5143u0.f60961a
            r4.getClass()
            ja.E0 r4 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Float> r1 = p202ja.C5143u0.f60978s
            r4.h(r1, r5)
            com.apple.android.music.player.L0 r4 = com.apple.android.music.player.L0.f45981a
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r5 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL"
            r4.putFloat(r5, r0)
            J4.r4 r5 = new J4.r4
            java.lang.String r0 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"
            r5.<init>(r0, r4)
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L11a
            Zf.q r4 = r0.q0(r5, r4)
            kotlin.jvm.internal.l.d(r4)
        L11a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L11d:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            java.lang.Object r4 = r4.f16914b
            com.apple.android.music.common.QRCodeFragment r4 = (com.apple.android.music.common.QRCodeFragment) r4
            q8.f5 r1 = r4.f40615a
            java.lang.String r2 = "binding"
            if (r1 == 0) goto L172
            com.apple.android.music.common.views.Loader r1 = r1.f72310X
            r3 = 8
            r1.setVisibility(r3)
            q8.f5 r1 = r4.f40615a
            if (r1 == 0) goto L16e
            com.apple.android.music.common.CustomImageView r1 = r1.f72312Z
            r1.setImageBitmap(r5)
            android.content.Context r5 = r4.getContext()
            boolean r5 = com.apple.android.music.utils.f1.j(r5)
            if (r5 == 0) goto L16b
            android.util.DisplayMetrics r5 = com.apple.android.music.utils.f1.g()
            int r5 = r5.heightPixels
            int r5 = r5 / 2
            q8.f5 r1 = r4.f40615a
            if (r1 == 0) goto L167
            com.apple.android.music.common.CustomImageView r1 = r1.f72312Z
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            r1.width = r5
            r1.height = r5
            q8.f5 r4 = r4.f40615a
            if (r4 == 0) goto L163
            com.apple.android.music.common.CustomImageView r4 = r4.f72312Z
            r4.setLayoutParams(r1)
            goto L16b
        L163:
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L167:
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L16b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L16e:
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L172:
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L176:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.Object r4 = r4.f16914b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r4
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r4.A1()
            r4.onEditTextFocusChanged(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L18c:
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r5 = r5.getFirst()
            java.lang.Object r4 = r4.f16914b
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L1a4:
            o1.L0 r5 = (p291o1.L0) r5
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
            kotlin.jvm.internal.l.e(r5, r0)
            W.M0 r5 = (W.M0) r5
            W.f0 r5 = r5.f24427L
            java.lang.Object r4 = r4.f16914b
            kotlin.jvm.internal.F r4 = (kotlin.jvm.internal.F) r4
            T r0 = r4.f62969a
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L1bd
            r0.add(r5)
            goto L1c5
        L1bd:
            W.f0[] r5 = new W.C2640f0[]{r5}
            java.util.ArrayList r0 = p042bi.o.v(r5)
        L1c5:
            r4.f62969a = r0
            o1.K0 r4 = p291o1.K0.SkipSubtreeAndContinueTraversal
            return r4
        L1ca:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f16914b
            O4.E r4 = (O4.E) r4
            java.util.ArrayList r4 = r4.b()
            boolean r4 = r4.contains(r5)
            r4 = r4 ^ r1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }
}
