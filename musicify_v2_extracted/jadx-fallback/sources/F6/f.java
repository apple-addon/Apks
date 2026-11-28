package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3923b;

    public /* synthetic */ f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3922a = r2
            r0.f3923b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f3922a
            switch(r0) {
                case 0: goto L34;
                case 1: goto L2b;
                case 2: goto L23;
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f3923b
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r1 = (com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest) r1
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.j(r1)
            return
        Ld:
            java.lang.Object r1 = r1.f3923b
            com.apple.android.music.library2.LibraryRecyclerContentFragment r1 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r1
            q8.F4 r1 = r1.f44121x
            if (r1 == 0) goto L1c
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f69915a0
            r0 = 0
            r1.setRefreshing(r0)
            return
        L1c:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L23:
            java.lang.Object r1 = r1.f3923b
            com.apple.android.music.library.fragments.LibraryFragment r1 = (com.apple.android.music.library.fragments.LibraryFragment) r1
            r1.D1()
            return
        L2b:
            r0 = 1
            java.lang.Object r1 = r1.f3923b
            java.util.concurrent.atomic.AtomicBoolean r1 = (java.util.concurrent.atomic.AtomicBoolean) r1
            r1.set(r0)
            return
        L34:
            java.lang.Object r1 = r1.f3923b
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            r1.release()
            return
    }
}
