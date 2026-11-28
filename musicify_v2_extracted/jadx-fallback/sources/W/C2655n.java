package W;

/* JADX INFO: renamed from: W.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2655n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24551b;

    public /* synthetic */ C2655n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24550a = r2
            r0.f24551b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 4
            r1 = 0
            r2 = 1
            r3 = 0
            java.lang.Object r4 = r11.f24551b
            int r11 = r11.f24550a
            switch(r11) {
                case 0: goto L180;
                case 1: goto L171;
                case 2: goto L15e;
                case 3: goto L14a;
                case 4: goto L13e;
                case 5: goto L128;
                case 6: goto L11f;
                case 7: goto Lfa;
                case 8: goto Le3;
                case 9: goto L71;
                case 10: goto L59;
                case 11: goto L4f;
                case 12: goto L3d;
                case 13: goto L23;
                default: goto Lb;
            }
        Lb:
            O1.l r12 = (O1.l) r12
            long r11 = r12.f14406a
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r0
            int r11 = (int) r11
            float r11 = (float) r11
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            oi.l r4 = (p308oi.l) r4
            r4.invoke(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L23:
            w1.L r12 = (p447w1.L) r12
            java.lang.String r4 = (java.lang.String) r4
            p447w1.H.l(r4, r12)
            w1.K<java.lang.Float> r11 = p447w1.D.f80084t
            vi.l<java.lang.Object>[] r0 = p447w1.H.f80111a
            r1 = 11
            r0 = r0[r1]
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r12.d(r11, r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L3d:
            i1.x r12 = (p173i1.x) r12
            long r0 = r12.f59533c
            p0.q r4 = (p311p0.InterfaceC5634q) r4
            boolean r11 = r4.b(r0)
            if (r11 == 0) goto L4c
            r12.a()
        L4c:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L4f:
            z0.S r12 = (p506z0.S) r12
            i0.f r11 = new i0.f
            i0.c r4 = (p172i0.c) r4
            r11.<init>(r4)
            return r11
        L59:
            X0.c r12 = (X0.c) r12
            java.lang.String r11 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r12, r11)
            Ba.f0 r11 = new Ba.f0
            r0 = 7
            r11.<init>(r12, r0)
            Y0.e r4 = (Y0.e) r4
            X0.e.t0(r12, r4, r11)
            Y0.g.a(r12, r4)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L71:
            U.E r12 = (U.E) r12
            java.lang.String r11 = "$this$LazyColumnBottomSheet"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.ui.modal.y0 r4 = (com.apple.android.music.ui.modal.C4134y0) r4
            if (r4 == 0) goto Le0
            java.util.ArrayList r11 = r4.f51052a
            java.util.Iterator r4 = r11.iterator()
        L82:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Le0
            java.lang.Object r5 = r4.next()
            int r6 = r3 + 1
            if (r3 < 0) goto Ldc
            com.apple.android.music.ui.modal.K r5 = (com.apple.android.music.ui.modal.K) r5
            java.util.ArrayList r7 = r5.f50706a
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L9b
            goto Lda
        L9b:
            boolean r7 = r5.f50707b
            if (r7 == 0) goto Lb3
            com.apple.android.music.ui.modal.F r7 = new com.apple.android.music.ui.modal.F
            r7.<init>(r5)
            H0.h r5 = new H0.h
            r8 = 1984571230(0x764a275e, float:1.0250414E33)
            r5.<init>(r8, r7, r2)
            r7 = 2
            java.lang.String r8 = "library_pin_actions"
            U.E.f(r12, r8, r5, r7)
            goto Lce
        Lb3:
            java.util.ArrayList r5 = r5.f50706a
            int r7 = r5.size()
            b9.a r8 = new b9.a
            r8.<init>(r5, r0)
            com.apple.android.music.ui.modal.G r9 = new com.apple.android.music.ui.modal.G
            r9.<init>(r5)
            H0.h r5 = new H0.h
            r10 = 250578892(0xeef87cc, float:5.9048816E-30)
            r5.<init>(r10, r9, r2)
            U.E.d(r12, r7, r8, r5, r0)
        Lce:
            int r5 = p042bi.o.s(r11)
            if (r5 == r3) goto Lda
            H0.h r3 = com.apple.android.music.ui.modal.N.f50740a
            r5 = 3
            U.E.f(r12, r1, r3, r5)
        Lda:
            r3 = r6
            goto L82
        Ldc:
            p042bi.o.z()
            throw r1
        Le0:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Le3:
            android.view.View r12 = (android.view.View) r12
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.l.g(r12, r11)
            int r11 = r12.getWidth()
            int r12 = r12.getHeight()
            Y7.d r4 = (Y7.d) r4
            r4.f(r11, r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lfa:
            java.lang.String[] r12 = (java.lang.String[]) r12
            if (r12 == 0) goto L105
            java.lang.Object r11 = p042bi.n.S(r12)
            r1 = r11
            java.lang.String r1 = (java.lang.String) r1
        L105:
            if (r1 == 0) goto L11c
            int r11 = r1.length()
            if (r11 <= 0) goto L11c
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r1)
            P9.e r11 = new P9.e
            com.apple.android.music.viewmodel.g r12 = com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY
            r11.<init>(r12, r3)
            P9.f.a(r11)
        L11c:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L11f:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r4 = (com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel) r4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            kotlin.Unit r11 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.b(r4, r12)
            return r11
        L128:
            r9.c r12 = (p359r9.c) r12
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r4
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r11 = r4.f38789a
            if (r11 == 0) goto L13b
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r4.d1()
            com.apple.android.music.model.Playlist r0 = r0.getPlaylistCollectionItemView()
            r11.setData(r0, r12)
        L13b:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L13e:
            android.graphics.drawable.Drawable r12 = (android.graphics.drawable.Drawable) r12
            java.lang.String r11 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            q8.q4 r4 = (p338q8.AbstractC6074q4) r4
            r4.r0(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L14a:
            o5.c r12 = (p295o5.c) r12
            java.lang.String r11 = "it"
            kotlin.jvm.internal.l.g(r12, r11)
            androidx.room.b r11 = new androidx.room.b
            r11.<init>(r12)
            Ck.i0 r4 = (Ck.i0) r4
            r4.invoke(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L15e:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r12 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r12
            java.lang.String r11 = "listener"
            kotlin.jvm.internal.l.g(r12, r11)
            Y9.f r4 = (Y9.f) r4
            int r11 = r4.getShuffleMode()
            r12.onPlaybackShuffleModeChanged(r4, r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L171:
            b0.R0 r12 = (p024b0.R0) r12
            java.lang.String r11 = "$this$KeyboardActions"
            kotlin.jvm.internal.l.g(r12, r11)
            oi.a r4 = (p308oi.a) r4
            r4.invoke()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L180:
            m1.y0$a r12 = (m1.y0.a) r12
            m1.y0 r4 = (p252m1.y0) r4
            m1.y0.a.i(r12, r4, r3, r3)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
