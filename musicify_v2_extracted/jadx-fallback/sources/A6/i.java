package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements G6.a, C3.C1004w.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f342b;

    public /* synthetic */ i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f341a = r2
            r0.f342b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f341a
            switch(r0) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            java.lang.Object r1 = r1.f342b
            com.apple.android.music.library.fragments.X r1 = (com.apple.android.music.library.fragments.X) r1
            com.apple.android.music.library.fragments.Y r1 = r1.f43964a
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f43967L
            if (r1 == 0) goto L15
            r2 = 0
            r1.setRefreshing(r2)
        L15:
            return
        L16:
            java.lang.Object r1 = r1.f342b
            com.apple.android.music.library.LibraryShowsDetailViewModel r1 = (com.apple.android.music.library.LibraryShowsDetailViewModel) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            com.apple.android.music.library.LibraryShowsDetailViewModel.b(r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f341a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 1: goto L15;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f342b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            int r0 = r1.f8815t
            boolean r1 = r1.f8816u
            r2.onDeviceVolumeChanged(r0, r1)
            return
        L15:
            java.lang.Object r1 = r1.f342b
            I3.s0 r1 = (I3.s0) r1
            z3.E r1 = r1.f7153o
            r2.onPlaybackParametersChanged(r1)
            return
    }
}
