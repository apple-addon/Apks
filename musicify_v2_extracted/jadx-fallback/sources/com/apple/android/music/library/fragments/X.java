package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.Y f43964a;

    public X(com.apple.android.music.library.fragments.Y r1) {
            r0 = this;
            r0.<init>()
            r0.f43964a = r1
            return
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void a() {
            r4 = this;
            com.apple.android.music.library.fragments.Y r0 = r4.f43964a
            boolean r1 = r0.canLoadContent()
            if (r1 == 0) goto L1f
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.medialibrary.library.MediaLibrary$g r1 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
            A6.i r2 = new A6.i
            r3 = 4
            r2.<init>(r4, r3)
            A6.j r3 = new A6.j
            r3.<init>(r4)
            r0.l(r1, r2, r3)
            return
        L1f:
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r4 = r0.f43967L
            r0 = 0
            r4.setRefreshing(r0)
            return
    }
}
