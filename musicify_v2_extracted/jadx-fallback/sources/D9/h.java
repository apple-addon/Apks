package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2808b;

    public /* synthetic */ h(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2807a = r2
            r0.f2808b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            java.lang.Object r0 = r1.f2808b
            int r1 = r1.f2807a
            switch(r1) {
                case 0: goto L19;
                case 1: goto L13;
                default: goto L7;
            }
        L7:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            r1.clonePlWithNonCollaboratableContent()
            return
        L13:
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController) r0
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.e(r0, r2)
            return
        L19:
            D9.i r0 = (D9.i) r0
            com.apple.android.music.model.BaseContentItem r1 = r0.f2811i
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            F9.o.a(r1, r2)
            return
    }
}
