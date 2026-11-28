package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f33616b;

    public /* synthetic */ C(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f33615a = r2
            r0.f33616b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            java.lang.Object r0 = r7.f33616b
            int r7 = r7.f33615a
            switch(r7) {
                case 0: goto L23;
                case 1: goto L1b;
                default: goto L7;
            }
        L7:
            com.apple.android.music.search.d r7 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r0
            O4.w r1 = E1.M.g(r0)
            r3 = 0
            r6 = 14
            r2 = 2131364144(0x7f0a0930, float:1.8348117E38)
            r4 = 0
            r5 = 0
            M9.p.p(r1, r2, r3, r4, r5, r6)
            return
        L1b:
            java.lang.String r7 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r0
            r0.O1()
            return
        L23:
            androidx.room.RoomTrackingLiveData r0 = (androidx.room.RoomTrackingLiveData) r0
            androidx.room.RoomTrackingLiveData.access$invalidated(r0)
            return
    }
}
