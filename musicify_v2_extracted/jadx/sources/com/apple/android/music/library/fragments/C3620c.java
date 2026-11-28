package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3620c implements Dh.g<Boolean, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryActivityFragment f43990a;

    public C3620c(LibraryActivityFragment libraryActivityFragment) {
        this.f43990a = libraryActivityFragment;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final Boolean mo3apply(Boolean bool) throws Throwable {
        if (!bool.booleanValue()) {
            return Boolean.FALSE;
        }
        Kh.p pVarI = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37787q.i(p502yh.a.a());
        int i10 = LibraryActivityFragment.f43778j;
        LibraryActivityFragment libraryActivityFragment = this.f43990a;
        C3621d c3621d = new C3621d(libraryActivityFragment);
        libraryActivityFragment.f43785g = c3621d;
        pVarI.d(c3621d);
        return Boolean.TRUE;
    }
}
