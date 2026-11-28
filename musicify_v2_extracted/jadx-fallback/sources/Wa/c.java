package Wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24835b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24834a = r2
            r0.f24835b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            java.lang.Object r1 = r0.f24835b
            int r0 = r0.f24834a
            switch(r0) {
                case 0: goto L17;
                case 1: goto Lf;
                default: goto L7;
            }
        L7:
            int r0 = com.google.android.material.search.SearchView.f54946i0
            com.google.android.material.search.SearchView r1 = (com.google.android.material.search.SearchView) r1
            r1.k()
            return
        Lf:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r1
            r1.C1()
            return
        L17:
            Wa.d r1 = (Wa.d) r1
            com.apple.android.music.utils.ExtensionsKt.w(r1)
            return
    }
}
