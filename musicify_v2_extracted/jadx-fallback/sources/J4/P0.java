package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P0 implements C3.C1004w.a, Dh.e, p377s6.InterfaceC6270n, p405tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8221b;

    public /* synthetic */ P0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8220a = r2
            r0.f8221b = r1
            r0.<init>()
            return
    }

    @Override // p405tg.a
    public void a(android.os.Bundle r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8221b
            rg.a r0 = (p366rg.a) r0
            tg.a r0 = r0.f75135a
            r0.a(r1)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f8220a
            switch(r0) {
                case 1: goto L20;
                case 2: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f8221b
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$a r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment.a) r1
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = r1.f43828a
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f43803X
            if (r1 == 0) goto L15
            r2 = 0
            r1.setRefreshing(r2)
        L15:
            return
        L16:
            java.lang.Object r1 = r1.f8221b
            com.apple.android.music.library.LibraryBaseViewModel r1 = (com.apple.android.music.library.LibraryBaseViewModel) r1
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            com.apple.android.music.library.LibraryBaseViewModel.a(r1, r2)
            return
        L20:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f8221b
            com.apple.android.music.connect.activity.ConnectPostDetailPageActivity r1 = (com.apple.android.music.connect.activity.ConnectPostDetailPageActivity) r1
            com.apple.android.music.common.views.Loader r2 = r1.f42907U0
            r2.b()
            java.lang.Throwable r2 = new java.lang.Throwable
            java.lang.String r0 = "empty response"
            r2.<init>(r0)
            r2.printStackTrace()
            r2 = 1
            r1.R0(r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8221b
            z3.D r0 = (p509z3.D) r0
            r1.onPlayerError(r0)
            return
    }

    @Override // p377s6.InterfaceC6270n
    public void onPurchasesUpdated(com.android.billingclient.api.d r1, java.util.List r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8221b
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask) r0
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.i(r0, r1, r2)
            return
    }
}
