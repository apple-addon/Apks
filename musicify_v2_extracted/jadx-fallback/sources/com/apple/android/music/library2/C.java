package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements com.google.android.material.tabs.TabLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44055a;

    public C(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f44055a = r1
            return
    }

    @Override // com.google.android.material.tabs.TabLayout.c
    public final void a(com.google.android.material.tabs.TabLayout.g r1) {
            r0 = this;
            int r1 = r1.f55153d
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44055a
            r0.f44144U = r1
            int r0 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            return
    }

    @Override // com.google.android.material.tabs.TabLayout.c
    public final void b(com.google.android.material.tabs.TabLayout.g r1) {
            r0 = this;
            if (r1 == 0) goto L5
            int r1 = r1.f55153d
            goto L6
        L5:
            r1 = -1
        L6:
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44055a
            r0.f44144U = r1
            int r0 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            return
    }
}
