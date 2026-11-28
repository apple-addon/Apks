package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3621d extends Sh.a<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryActivityFragment f43992b;

    public C3621d(com.apple.android.music.library.fragments.LibraryActivityFragment r1) {
            r0 = this;
            r0.f43992b = r1
            r0.<init>()
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            int r0 = com.apple.android.music.library.fragments.LibraryActivityFragment.f43778j
            return
    }

    @Override // p522zh.k
    public final void c(java.lang.Object r3) {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r3
            com.apple.android.music.library.fragments.LibraryActivityFragment r2 = r2.f43992b
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Lb
            goto L1e
        Lb:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r0 == r1) goto L18
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r0 == r1) goto L18
            goto L1e
        L18:
            int r3 = r3.f37761a
            r0 = 30
            if (r3 == r0) goto L1f
        L1e:
            return
        L1f:
            r2.s1()
            com.apple.android.music.library.fragments.d r2 = r2.f43785g
            r2.dispose()
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            int r0 = com.apple.android.music.library.fragments.LibraryActivityFragment.f43778j
            r1.toString()
            return
    }
}
