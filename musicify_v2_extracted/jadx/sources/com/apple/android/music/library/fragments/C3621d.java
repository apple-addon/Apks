package com.apple.android.music.library.fragments;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3621d extends Sh.a<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryActivityFragment f43992b;

    public C3621d(LibraryActivityFragment libraryActivityFragment) {
        this.f43992b = libraryActivityFragment;
    }

    @Override // p522zh.k
    public final void b() {
        int i10 = LibraryActivityFragment.f43778j;
    }

    @Override // p522zh.k
    public final void c(Object obj) {
        UpdateLibraryEvent updateLibraryEvent = (UpdateLibraryEvent) obj;
        LibraryActivityFragment libraryActivityFragment = this.f43992b;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h;
        if ((mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS) && updateLibraryEvent.f37761a == 30) {
            libraryActivityFragment.s1();
            libraryActivityFragment.f43785g.dispose();
        }
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        int i10 = LibraryActivityFragment.f43778j;
        th2.toString();
    }
}
