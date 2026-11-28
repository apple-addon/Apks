package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3919b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3918a = r2
            r0.f3919b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            java.lang.Object r0 = r1.f3919b
            int r1 = r1.f3918a
            switch(r1) {
                case 0: goto L2f;
                default: goto L7;
            }
        L7:
            int r1 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r0
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L2e
            boolean r1 = r0.isAdded()
            if (r1 == 0) goto L2e
            r1 = 0
            r0.showLoader(r1)
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = r0.f44122y
            if (r1 == 0) goto L2e
            com.airbnb.epoxy.s r1 = r1.getAdapter()
            if (r1 == 0) goto L2e
            int r1 = r1.l
            if (r1 != 0) goto L2e
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r0.a1(r1)
        L2e:
            return
        L2f:
            com.apple.android.medialibrary.results.i r0 = (com.apple.android.medialibrary.results.i) r0
            r0.release()
            return
    }
}
