package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20846b;

    public /* synthetic */ C(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20845a = r2
            r0.f20846b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            java.lang.Object r0 = r1.f20846b
            int r1 = r1.f20845a
            switch(r1) {
                case 0: goto L1a;
                default: goto L7;
            }
        L7:
            int r1 = com.apple.android.music.groupings.EditorialGroupingViewFragment.f43256j
            com.apple.android.music.groupings.EditorialGroupingViewFragment r0 = (com.apple.android.music.groupings.EditorialGroupingViewFragment) r0
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L19
            r1 = 0
            r0.showLoader(r1)
            r1 = 1
            r0.showResponseErrorPage(r1)
        L19:
            return
        L1a:
            androidx.paging.LivePagedList r0 = (androidx.paging.LivePagedList) r0
            androidx.paging.LivePagedList.a(r0)
            return
    }
}
