package com.apple.android.music.library2;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements TabLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryTabbedContentFragment f44055a;

    public C(LibraryTabbedContentFragment libraryTabbedContentFragment) {
        this.f44055a = libraryTabbedContentFragment;
    }

    @Override // com.google.android.material.tabs.TabLayout.c
    public final void a(TabLayout.g gVar) {
        this.f44055a.f44144U = gVar.f55153d;
        int i10 = LibraryTabbedContentFragment.f44138W;
    }

    @Override // com.google.android.material.tabs.TabLayout.c
    public final void b(TabLayout.g gVar) {
        this.f44055a.f44144U = gVar != null ? gVar.f55153d : -1;
        int i10 = LibraryTabbedContentFragment.f44138W;
    }
}
