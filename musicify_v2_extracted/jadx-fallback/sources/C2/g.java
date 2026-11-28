package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Ve.g, Dh.e, Dh.g, Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1602a;

    public /* synthetic */ g(java.lang.Object r1) {
            r0 = this;
            r0.f1602a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.Object r2 = r2.f1602a
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r2 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction) r2
            r2.a()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RemoveOfflineAvailableMLAction getPid threw for type "
            r0.<init>(r1)
            int r1 = r2.f45409j
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.String r3 = r3.getMessage()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.apple.android.music.model.BaseContentItem r0 = r2.f45406g
            r2.q(r0, r3)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f1602a
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r0 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r0
            com.apple.android.music.search.f$a r1 = (com.apple.android.music.search.f.a) r1
            Kh.i r0 = com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.r1(r0, r1)
            return r0
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r1) {
            r0 = this;
            java.lang.Object r0 = r0.f1602a
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            r0 = 0
            return r0
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r2) {
            r1 = this;
            int r0 = androidx.credentials.playservices.HiddenActivity.f30545c
            java.lang.Object r1 = r1.f1602a
            C2.i r1 = (C2.i) r1
            r1.invoke(r2)
            return
    }
}
