package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25769b;

    public /* synthetic */ x(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f25768a = r2
            r0.f25769b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            r0 = 0
            java.lang.Object r1 = r2.f25769b
            int r2 = r2.f25768a
            switch(r2) {
                case 0: goto L4a;
                case 1: goto L44;
                case 2: goto L17;
                default: goto L8;
            }
        L8:
            androidx.appcompat.widget.Toolbar r1 = (androidx.appcompat.widget.Toolbar) r1
            androidx.appcompat.widget.Toolbar$f r2 = r1.f29766r0
            if (r2 != 0) goto Lf
            goto L11
        Lf:
            androidx.appcompat.view.menu.h r0 = r2.f29781b
        L11:
            if (r0 == 0) goto L16
            r0.collapseActionView()
        L16:
            return
        L17:
            int r2 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            com.apple.android.music.library2.LibraryTabbedContentFragment r1 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r1
            android.content.Context r2 = r1.getContext()
            if (r2 == 0) goto L43
            boolean r2 = r1.isAdded()
            if (r2 == 0) goto L43
            r2 = 0
            r1.showLoader(r2)
            com.apple.android.music.library2.H r0 = r1.f44152g
            if (r0 == 0) goto L35
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r2 = r0.l
            int r2 = r2.size()
        L35:
            boolean r0 = r1.V()
            if (r0 == 0) goto L3e
            if (r2 <= 0) goto L3e
            goto L43
        L3e:
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r1.a1(r2)
        L43:
            return
        L44:
            androidx.media3.exoplayer.drm.a r1 = (androidx.media3.exoplayer.drm.a) r1
            r1.d(r0)
            return
        L4a:
            X3.q$c r1 = (X3.q.c) r1
            android.view.Choreographer r2 = r1.f25763a
            X3.w.b(r2, r1)
            return
    }
}
