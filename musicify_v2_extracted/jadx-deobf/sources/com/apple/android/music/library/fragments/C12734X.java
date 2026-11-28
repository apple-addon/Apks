package com.apple.android.music.library.fragments;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import p006A6.C0083i;
import p006A6.C0084j;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12734X implements SwipeRefreshLayout.InterfaceC9513f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12735Y f45190a;

    public C12734X(C12735Y c12735y) {
        this.f45190a = c12735y;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC9513f
    /* JADX INFO: renamed from: a */
    public final void mo2680a() {
        C12735Y c12735y = this.f45190a;
        if (!c12735y.canLoadContent()) {
            c12735y.f45193L.setRefreshing(false);
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, new C0083i(this, 4), new C0084j(this));
        }
    }
}
