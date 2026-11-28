package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements C3.C1004w.a, J4.i4.f, com.google.android.material.bottomnavigation.BottomNavigationView.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6994a;

    public /* synthetic */ M(java.lang.Object r1) {
            r0 = this;
            r0.f6994a = r1
            r0.<init>()
            return
    }

    @Override // uf.j.a
    public void a(android.view.MenuItem r5) {
            r4 = this;
            java.lang.String r0 = "menuItem"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f6994a
            com.apple.android.music.common.MainContentActivity r4 = (com.apple.android.music.common.MainContentActivity) r4
            androidx.navigation.fragment.NavHostFragment r4 = r4.b()
            if (r4 == 0) goto L5a
            androidx.fragment.app.G r0 = r4.getChildFragmentManager()
            if (r0 == 0) goto L5a
            int r0 = r0.H()
            if (r0 != 0) goto L5a
            androidx.fragment.app.G r4 = r4.getChildFragmentManager()
            androidx.fragment.app.o r4 = r4.f30903y
            if (r4 == 0) goto L59
            com.apple.android.music.common.f0 r5 = new com.apple.android.music.common.f0
            r5.<init>(r4)
            ai.m r0 = p020ai.m.NONE
            com.apple.android.music.common.g0 r1 = new com.apple.android.music.common.g0
            r2 = 0
            r1.<init>(r5, r2)
            ai.k r5 = p020ai.l.a(r0, r1)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r1 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.common.h0 r1 = new com.apple.android.music.common.h0
            r1.<init>(r5)
            com.apple.android.music.common.i0 r2 = new com.apple.android.music.common.i0
            r2.<init>(r5)
            com.apple.android.music.common.j0 r3 = new com.apple.android.music.common.j0
            r3.<init>(r4, r5)
            androidx.lifecycle.d0 r4 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.common.BaseActivityFragmentViewModel r4 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r4
            r5 = 1
            r4.notifyEvent(r5)
        L59:
            return
        L5a:
            int r5 = r5.getItemId()
            r0 = 2131364216(0x7f0a0978, float:1.8348263E38)
            r1 = 0
            if (r5 != r0) goto Lab
            if (r4 == 0) goto L6a
            android.content.Context r1 = r4.getContext()
        L6a:
            M9.o r4 = M9.o.b()
            r4.getClass()
            r4 = 2131364167(0x7f0a0947, float:1.8348163E38)
            boolean r5 = M9.o.c(r1, r4)
            if (r5 == 0) goto L85
            M9.o r5 = M9.o.b()
            r5.getClass()
            M9.o.d(r1, r4)
            return
        L85:
            M9.o r4 = M9.o.b()
            r4.getClass()
            r4 = 2131364144(0x7f0a0930, float:1.8348117E38)
            boolean r5 = M9.o.c(r1, r4)
            if (r5 == 0) goto La0
            M9.o r5 = M9.o.b()
            r5.getClass()
            M9.o.d(r1, r4)
            return
        La0:
            M9.o r4 = M9.o.b()
            r4.getClass()
            M9.o.a(r1)
            return
        Lab:
            M9.o r5 = M9.o.b()
            if (r4 == 0) goto Lb5
            android.content.Context r1 = r4.getContext()
        Lb5:
            r5.getClass()
            M9.o.a(r1)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6994a
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider) r0
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.h(r0, r1)
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            J4.b2 r1 = (J4.C1377b2) r1
            java.lang.Object r0 = r0.f6994a
            J4.A1$a r0 = (J4.A1.a) r0
            Zf.q r0 = r1.G(r2, r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f6994a
            androidx.media3.exoplayer.c$b r0 = (androidx.media3.exoplayer.c.b) r0
            androidx.media3.exoplayer.c r0 = r0.f31752a
            z3.y r0 = r0.f31701R
            r1.onMediaMetadataChanged(r0)
            return
    }
}
