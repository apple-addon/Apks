package com.apple.android.music.library2;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: com.apple.android.music.library2.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12777C implements TabLayout.InterfaceC17672d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryTabbedContentFragment f45281a;

    public C12777C(LibraryTabbedContentFragment libraryTabbedContentFragment) {
        this.f45281a = libraryTabbedContentFragment;
    }

    @Override // com.google.android.material.tabs.TabLayout.InterfaceC17671c
    /* JADX INFO: renamed from: a */
    public final void mo16536a(TabLayout.C17675g c17675g) {
        this.f45281a.f45372U = c17675g.f56622d;
        int i10 = LibraryTabbedContentFragment.f45366W;
    }

    @Override // com.google.android.material.tabs.TabLayout.InterfaceC17671c
    /* JADX INFO: renamed from: b */
    public final void mo16537b(TabLayout.C17675g c17675g) {
        this.f45281a.f45372U = c17675g != null ? c17675g.f56622d : -1;
        int i10 = LibraryTabbedContentFragment.f45366W;
    }
}
