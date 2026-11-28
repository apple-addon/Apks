package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f28836b;

    public /* synthetic */ h(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f28835a = r2
            r0.f28836b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            androidx.fragment.app.o r0 = r1.f28836b
            int r1 = r1.f28835a
            switch(r1) {
                case 0: goto L1f;
                case 1: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment) r0
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.d1(r0, r2)
            return
        Ld:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r0
            boolean r1 = r0.isAdded()
            if (r1 == 0) goto L1e
            O4.w r1 = E1.M.g(r0)
            r1.f()
        L1e:
            return
        L1f:
            int r1 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r0 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r0
            r0.finish()
            return
    }
}
