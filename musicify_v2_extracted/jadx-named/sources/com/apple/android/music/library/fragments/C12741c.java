package com.apple.android.music.library.fragments;

import com.apple.android.medialibrary.library.C10503a;
import p083Dh.InterfaceC0875g;
import p230Kh.C3335p;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12741c implements InterfaceC0875g<Boolean, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryActivityFragment f45216a;

    public C12741c(LibraryActivityFragment libraryActivityFragment) {
        this.f45216a = libraryActivityFragment;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final Boolean mo32311apply(Boolean bool) throws Throwable {
        if (!bool.booleanValue()) {
            return Boolean.FALSE;
        }
        C3335p c3335pM32278i = ((C10503a) C10503a.m15114d0()).f38381q.m32278i(C25431a.m31570a());
        int i10 = LibraryActivityFragment.f45004j;
        LibraryActivityFragment libraryActivityFragment = this.f45216a;
        C12743d c12743d = new C12743d(libraryActivityFragment);
        libraryActivityFragment.f45011g = c12743d;
        c3335pM32278i.mo32274d(c12743d);
        return Boolean.TRUE;
    }
}
