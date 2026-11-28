package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1097c;

    public /* synthetic */ d0(com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r2, p506z0.InterfaceC7000t0 r3) {
            r1 = this;
            r0 = 5
            r1.f1095a = r0
            r1.<init>()
            r1.f1097c = r2
            r1.f1096b = r3
            return
    }

    public /* synthetic */ d0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1095a = r2
            r0.f1096b = r1
            r0.f1097c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 3
            java.lang.Object r1 = r8.f1096b
            java.lang.Object r2 = r8.f1097c
            int r8 = r8.f1095a
            switch(r8) {
                case 0: goto L141;
                case 1: goto L129;
                case 2: goto L107;
                case 3: goto L3f;
                case 4: goto L34;
                case 5: goto L1c;
                default: goto La;
            }
        La:
            T0.G r9 = (T0.G) r9
            x0.I r8 = new x0.I
            w0.i6 r2 = (p446w0.i6) r2
            r3 = 0
            r8.<init>(r9, r2, r3)
            Nj.G r1 = (Nj.G) r1
            Nj.C1699g.c(r1, r3, r3, r8, r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            if (r8 == 0) goto L2a
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r2 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c) r2
            r2.invoke()
            goto L31
        L2a:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r8)
        L31:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L34:
            Pe.a r2 = (Pe.C1817a) r2
            android.location.Location r9 = (android.location.Location) r9
            com.apple.android.music.concerts.ConcertHubViewModel r1 = (com.apple.android.music.concerts.ConcertHubViewModel) r1
            kotlin.Unit r8 = com.apple.android.music.concerts.ConcertHubViewModel.a(r1, r2, r9)
            return r8
        L3f:
            U.E r9 = (U.E) r9
            java.lang.String r8 = "$this$LazyColumnBottomSheet"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.player2.FullScreenVideoViewModel r1 = (com.apple.android.music.player2.FullScreenVideoViewModel) r1
            int r8 = r1.getBottomSheetMenuId()
            java.util.List r3 = r1.getLanguageTracks()
            java.util.List r1 = r1.getSubtitleTracks()
            r4 = -1677905150(0xffffffff9bfd3302, float:-4.1888302E-22)
            r5 = 1
            r6 = 4
            oi.p r2 = (p308oi.p) r2
            switch(r8) {
                case 2131364032: goto Lea;
                case 2131364034: goto Lcb;
                case 2131364040: goto Lb0;
                case 2131364041: goto L60;
                default: goto L5e;
            }
        L5e:
            goto L104
        L60:
            java.lang.String r8 = "onItemSelected"
            kotlin.jvm.internal.l.g(r2, r8)
            com.apple.android.music.player2.p$a r8 = com.apple.android.music.player2.EnumC3999p.Companion
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r8.getClass()
            com.apple.android.music.player2.p r8 = com.apple.android.music.player2.EnumC3999p.ON
            com.apple.android.music.player2.p r1 = com.apple.android.music.player2.EnumC3999p.OFF
            com.apple.android.music.player2.p r3 = com.apple.android.music.player2.EnumC3999p.LANGUAGE
            com.apple.android.music.player2.p[] r8 = new com.apple.android.music.player2.EnumC3999p[]{r8, r1, r3}
            java.util.ArrayList r8 = p042bi.o.v(r8)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r3 = "android.settings.CAPTIONING_SETTINGS"
            r1.<init>(r3)
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.ComponentName r0 = r1.resolveActivity(r0)
            if (r0 == 0) goto L94
            com.apple.android.music.player2.p r0 = com.apple.android.music.player2.EnumC3999p.STYLE
            r8.add(r0)
        L94:
            int r0 = r8.size()
            Gj.l r1 = new Gj.l
            r3 = 8
            r1.<init>(r8, r3)
            com.apple.android.music.player2.r r3 = new com.apple.android.music.player2.r
            r3.<init>(r8, r2)
            H0.h r8 = new H0.h
            r2 = -259363338(0xfffffffff08a6df6, float:-3.4273493E29)
            r8.<init>(r2, r3, r5)
            U.E.d(r9, r0, r1, r8, r6)
            goto L104
        Lb0:
            if (r1 == 0) goto L104
            com.apple.android.music.player2.m r8 = com.apple.android.music.player2.EnumC3996m.SUBTITLES
            int r3 = r1.size()
            K.F r7 = new K.F
            r7.<init>(r1, r0)
            com.apple.android.music.player2.y r0 = new com.apple.android.music.player2.y
            r0.<init>(r1, r2, r8)
            H0.h r8 = new H0.h
            r8.<init>(r4, r0, r5)
            U.E.d(r9, r3, r7, r8, r6)
            goto L104
        Lcb:
            com.apple.android.music.player2.m r8 = com.apple.android.music.player2.EnumC3996m.LANGUAGES
            com.apple.android.music.player2.m r1 = com.apple.android.music.player2.EnumC3996m.SUBTITLES
            com.apple.android.music.player2.m[] r8 = new com.apple.android.music.player2.EnumC3996m[]{r8, r1}
            Ck.W r1 = new Ck.W
            r1.<init>(r8, r0)
            com.apple.android.music.player2.w r0 = new com.apple.android.music.player2.w
            r0.<init>(r8, r2)
            H0.h r8 = new H0.h
            r2 = 933975307(0x37ab550b, float:2.042439E-5)
            r8.<init>(r2, r0, r5)
            r0 = 2
            U.E.d(r9, r0, r1, r8, r6)
            goto L104
        Lea:
            if (r3 == 0) goto L104
            com.apple.android.music.player2.m r8 = com.apple.android.music.player2.EnumC3996m.LANGUAGES
            int r1 = r3.size()
            K.F r7 = new K.F
            r7.<init>(r3, r0)
            com.apple.android.music.player2.y r0 = new com.apple.android.music.player2.y
            r0.<init>(r3, r2, r8)
            H0.h r8 = new H0.h
            r8.<init>(r4, r0, r5)
            U.E.d(r9, r1, r7, r8, r6)
        L104:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L107:
            androidx.lifecycle.C r9 = (androidx.lifecycle.C) r9
            java.lang.String r8 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            if (r9 == 0) goto L126
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            android.view.View r8 = r1.getView()
            if (r8 == 0) goto L126
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            com.apple.android.music.collection.fragment.DialogHostFragment r2 = (com.apple.android.music.collection.fragment.DialogHostFragment) r2
            O4.w r0 = E1.M.g(r2)
            r9.<init>(r0)
            r0 = 2131363875(0x7f0a0823, float:1.8347571E38)
            r8.setTag(r0, r9)
        L126:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L129:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r9 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r9
            java.lang.String r8 = "it"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.playback.model.MediaPlayerException r8 = new com.apple.android.music.playback.model.MediaPlayerException
            java.lang.Exception r1 = (java.lang.Exception) r1
            r0 = 12
            r8.<init>(r0, r1)
            Y9.f r2 = (Y9.f) r2
            r9.onPlaybackError(r2, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L141:
            z0.S r9 = (p506z0.S) r9
            java.lang.String r8 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r9, r8)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r8 = r1.getValue()
            oi.l r8 = (p308oi.l) r8
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r9 = r2.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            r9.booleanValue()
            r8.invoke(r9)
            Ba.j0$b r8 = new Ba.j0$b
            r8.<init>()
            return r8
    }
}
