package com.apple.android.music.library.fragments;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import p394Sh.AbstractC6205a;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12743d extends AbstractC6205a<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryActivityFragment f45218b;

    public C12743d(LibraryActivityFragment libraryActivityFragment) {
        this.f45218b = libraryActivityFragment;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        int i10 = LibraryActivityFragment.f45004j;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(Object obj) {
        UpdateLibraryEvent updateLibraryEvent = (UpdateLibraryEvent) obj;
        LibraryActivityFragment libraryActivityFragment = this.f45218b;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((C10503a) mediaLibraryM15114d0).f38372h;
        if ((mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS) && updateLibraryEvent.f38354a == 30) {
            libraryActivityFragment.m16466s1();
            libraryActivityFragment.f45011g.dispose();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        int i10 = LibraryActivityFragment.f45004j;
        th2.toString();
    }
}
