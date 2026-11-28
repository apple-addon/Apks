package I3;

/* JADX INFO: renamed from: I3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1299u implements C3.C1004w.b, J4.C1391e1.c, Z7.d.a, p522zh.e, Dh.e, com.apple.android.music.player.PlayerTransitionImageView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7164a;

    public /* synthetic */ C1299u(java.lang.Object r1) {
            r0 = this;
            r0.f7164a = r1
            r0.<init>()
            return
    }

    @Override // C3.C1004w.b
    public void a(java.lang.Object r2, p509z3.C7054q r3) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f7164a
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.getClass()
            z3.F$b r0 = new z3.F$b
            r0.<init>(r3)
            androidx.media3.exoplayer.c r1 = r1.f31719f
            r2.onEvents(r1, r0)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7164a
            com.apple.android.music.library.LibraryDetailsViewModel r0 = (com.apple.android.music.library.LibraryDetailsViewModel) r0
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.library.LibraryDetailsViewModel.d(r0, r1)
            return
    }

    @Override // Z7.d.a
    public void b(java.util.List r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7164a
            androidx.paging.e0$c r0 = (androidx.paging.e0.c) r0
            r0.a(r1)
            return
    }

    @Override // p522zh.e
    public void d(Ih.e.b r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7164a
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            com.apple.android.music.common.N.a(r0, r1)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f7164a
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.B3(r0, r2)
            return
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public void f(android.graphics.Bitmap r3) {
            r2 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            if (r3 == 0) goto L3d
            boolean r0 = r3.isRecycled()
            if (r0 != 0) goto L3d
            java.lang.Object r2 = r2.f7164a
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r2 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r2
            com.apple.android.music.model.BaseContentItem r0 = r2.f46818c
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.getArtworkBGColor()
            int r0 = com.apple.android.music.utils.F.o(r0)
            r1 = -1
            if (r0 != r1) goto L3a
            r0 = 0
            int r3 = r3.getPixel(r0, r0)
            q8.oa r0 = r2.f46499r0
            if (r0 == 0) goto L33
            q8.d8 r0 = r0.f73136Z
            com.google.android.material.card.MaterialCardView r0 = r0.f72151b0
            com.apple.android.music.player.fragment.q r1 = new com.apple.android.music.player.fragment.q
            r1.<init>(r2, r3)
            r0.post(r1)
            goto L3a
        L33:
            java.lang.String r2 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L3a:
            r2.g1()
        L3d:
            return
    }
}
