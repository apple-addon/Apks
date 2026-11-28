package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22107b;

    public /* synthetic */ N(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f22106a = r2
            r0.f22107b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            r1 = 0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            java.lang.Object r4 = r7.f22107b
            int r7 = r7.f22106a
            switch(r7) {
                case 0: goto Lf9;
                case 1: goto Lec;
                case 2: goto Lde;
                case 3: goto Ld5;
                case 4: goto La1;
                case 5: goto L80;
                case 6: goto L63;
                case 7: goto L48;
                default: goto Le;
            }
        Le:
            S0.f r8 = (S0.f) r8
            java.lang.String r7 = "$this$drawWithCache"
            kotlin.jvm.internal.l.g(r8, r7)
            S0.b r7 = r8.f18920a
            long r0 = r7.c()
            r7 = 32
            long r0 = r0 >> r7
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = p347qi.a.b(r0)
            S0.b r1 = r8.f18920a
            long r5 = r1.c()
            long r5 = r5 & r2
            int r1 = (int) r5
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = p347qi.a.b(r1)
            long r5 = (long) r0
            long r5 = r5 << r7
            long r0 = (long) r1
            long r0 = r0 & r2
            long r0 = r0 | r5
            v7.n r7 = new v7.n
            Y0.e r4 = (Y0.e) r4
            r7.<init>(r4, r0)
            lh.f r7 = r8.d(r7)
            return r7
        L48:
            V0.M r8 = (V0.M) r8
            u0.m r4 = (p410u0.m) r4
            z0.z0 r7 = r4.f76382e
            float r7 = r7.a()
            long r0 = r8.c()
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r7 = r7 - r0
            r8.F(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L63:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r8 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r8
            int r7 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            com.apple.android.music.player2.FullScreenVideoActivity r4 = (com.apple.android.music.player2.FullScreenVideoActivity) r4
            if (r8 == 0) goto L7a
            int r7 = r8.getId()
            r0 = -1
            if (r7 != r0) goto L7a
            com.apple.android.music.player2.FullScreenVideoViewModel r7 = r4.U()
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r8 = r7.getAvailableTrack(r8)
        L7a:
            r4.W(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L80:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            com.apple.android.music.library2.LibraryTabbedContentFragment r4 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r4
            r4.f44140L = r1
            if (r8 != 0) goto L9b
            android.os.Handler r7 = new android.os.Handler
            android.os.Looper r8 = android.os.Looper.getMainLooper()
            r7.<init>(r8)
            X3.x r8 = new X3.x
            r0 = 2
            r8.<init>(r4, r0)
            r7.post(r8)
            goto L9e
        L9b:
            r8.toString()
        L9e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        La1:
            m1.A r8 = (p252m1.A) r8
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r4 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r4
            android.view.View r7 = r4.f43815j0
            if (r7 == 0) goto Ld2
            boolean r0 = r7.isLaidOut()
            if (r0 == 0) goto Lca
            boolean r0 = r7.isLayoutRequested()
            if (r0 != 0) goto Lca
            q8.s8 r7 = r4.f43820o0
            if (r7 == 0) goto Lc6
            q8.T0 r7 = r7.f73446g0
            if (r7 == 0) goto Lc6
            com.google.android.material.card.MaterialCardView r7 = r7.f71144X
            if (r7 == 0) goto Lc6
            android.view.View r0 = r4.f43815j0
            r4.configureTooltipPointer(r7, r0, r1, r8)
        Lc6:
            p202ja.Y.w()
            goto Ld2
        Lca:
            com.apple.android.music.library.fragments.m r0 = new com.apple.android.music.library.fragments.m
            r0.<init>(r4, r8)
            r7.addOnLayoutChangeListener(r0)
        Ld2:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Ld5:
            com.apple.android.music.common.BaseActivityFragment r4 = (com.apple.android.music.common.BaseActivityFragment) r4
            com.apple.android.music.viewmodel.h r8 = (com.apple.android.music.viewmodel.h) r8
            kotlin.Unit r7 = com.apple.android.music.common.BaseActivityFragment.o1(r4, r8)
            return r7
        Lde:
            J9.a r8 = (J9.a) r8
            java.util.HashMap<java.lang.String, java.lang.String> r7 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            r7 = 57
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r4
            r4.notifyActivityOfEvent(r7, r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lec:
            L0.n r4 = (L0.n) r4
            if (r4 == 0) goto Lf4
            boolean r0 = r4.a(r8)
        Lf4:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            return r7
        Lf9:
            java.lang.String r4 = (java.lang.String) r4
            o5.a r8 = (p295o5.a) r8
            java.lang.String r7 = "_connection"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)"
            o5.c r7 = r8.J0(r7)
            r7.J(r0, r4)     // Catch: java.lang.Throwable -> L11f
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11f
            r8.<init>()     // Catch: java.lang.Throwable -> L11f
        L110:
            boolean r0 = r7.H0()     // Catch: java.lang.Throwable -> L11f
            if (r0 == 0) goto L121
            r0 = 0
            java.lang.String r0 = r7.y0(r0)     // Catch: java.lang.Throwable -> L11f
            r8.add(r0)     // Catch: java.lang.Throwable -> L11f
            goto L110
        L11f:
            r8 = move-exception
            goto L125
        L121:
            r7.close()
            return r8
        L125:
            r7.close()
            throw r8
    }
}
