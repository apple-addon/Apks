package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryFragment f43764a;

    public H(com.apple.android.music.library.fragments.LibraryFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f43764a = r1
            return
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void a() {
            r0 = this;
            com.apple.android.music.library.fragments.LibraryFragment r0 = r0.f43764a
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
            r0.refresh()
            return
    }
}
