package com.apple.android.music.library.fragments;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X implements SwipeRefreshLayout.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f43964a;

    public X(Y y10) {
        this.f43964a = y10;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void a() {
        Y y10 = this.f43964a;
        if (!y10.canLoadContent()) {
            y10.f43967L.setRefreshing(false);
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.c().l(MediaLibrary.g.UserInitiatedPoll, new A6.i(this, 4), new A6.j(this));
        }
    }
}
