package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f164b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f163a = r2
            r0.f164b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f164b
            int r2 = r2.f163a
            switch(r2) {
                case 0: goto L3c;
                case 1: goto L36;
                case 2: goto L30;
                case 3: goto L26;
                case 4: goto L1b;
                case 5: goto L15;
                case 6: goto Lf;
                default: goto L7;
            }
        L7:
            int r2 = p089e.i.f56998V
            e.i r0 = (p089e.i) r0
            r0.invalidateOptionsMenu()
            return
        Lf:
            com.google.android.material.timepicker.a r0 = (com.google.android.material.timepicker.a) r0
            r0.q()
            return
        L15:
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher) r0
            com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher.c(r0)
            return
        L1b:
            int r2 = com.apple.android.music.search2.RecentlySearchedFragment.f49053m0
            com.apple.android.music.search2.RecentlySearchedFragment r0 = (com.apple.android.music.search2.RecentlySearchedFragment) r0
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            r2 = 0
            com.apple.android.music.metrics.c.i(r0, r2)
            return
        L26:
            X3.e$a r0 = (X3.C2711e.a) r0
            X3.e r2 = r0.f25591b
            X3.J$a r2 = r2.f25587h
            r2.d()
            return
        L30:
            Qg.f r0 = (Qg.f) r0
            r0.a()
            return
        L36:
            J4.a3 r0 = (J4.C1373a3) r0
            r0.M()
            return
        L3c:
            A3.c$a r0 = (A3.c.a) r0
            A3.c r2 = r0.f171c
            boolean r2 = r2.f168d
            if (r2 == 0) goto L4f
            A3.c$b r2 = r0.f169a
            androidx.media3.exoplayer.c$b r2 = (androidx.media3.exoplayer.c.b) r2
            androidx.media3.exoplayer.c r2 = r2.f31752a
            r0 = 0
            r1 = 3
            r2.J0(r0, r1)
        L4f:
            return
    }
}
