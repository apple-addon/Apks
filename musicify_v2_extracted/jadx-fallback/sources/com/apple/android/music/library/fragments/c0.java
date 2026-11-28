package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements p522zh.k<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.Y f43991a;

    public c0(com.apple.android.music.library.fragments.Y r1) {
            r0 = this;
            r0.<init>()
            r0.f43991a = r1
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r1) {
            r0 = this;
            com.apple.android.music.library.fragments.Y r0 = r0.f43991a
            Ah.a r0 = r0.f43974X
            r0.c(r1)
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            int r0 = com.apple.android.music.library.fragments.Y.f43965Z
            return
    }

    @Override // p522zh.k
    public final void c(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3) {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r3
            com.apple.android.music.library.fragments.Y r2 = r2.f43991a
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Lb
            goto L29
        Lb:
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r2.f43967L
            r1 = 0
            if (r0 == 0) goto L13
            r0.setRefreshing(r1)
        L13:
            int r3 = r3.f37761a
            r0 = 30
            if (r3 == r0) goto L30
            r0 = 50
            if (r3 == r0) goto L2a
            r0 = 51
            if (r3 == r0) goto L2a
            r0 = 60
            if (r3 == r0) goto L30
            r0 = 61
            if (r3 == r0) goto L30
        L29:
            return
        L2a:
            android.view.View r2 = r2.f45379h
            r2.setVisibility(r1)
            return
        L30:
            r2.loadData()
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            int r0 = com.apple.android.music.library.fragments.Y.f43965Z
            r1.toString()
            return
    }
}
