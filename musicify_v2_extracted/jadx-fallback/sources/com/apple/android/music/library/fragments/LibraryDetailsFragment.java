package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryDetailsFragment extends com.apple.android.music.common.BaseActivityFragment {
    public LibraryDetailsFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            gc.d r3 = p144gc.d.d()
            android.content.Context r0 = r2.getContext()
            r3.getClass()
            p144gc.d.f(r0)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L34
            java.lang.String r0 = "intent_key_library_detail_pagetype_position"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L34
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            int r1 = r1.getPosition()
            int r3 = r3.getInt(r0, r1)
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r3)
            java.lang.String r3 = r3.getPlayActivityFeatureName()
            r2.pushPlayActivityFeatureName(r3)
        L34:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            super.onCreateView(r4, r5, r6)
            r6 = 2131559411(0x7f0d03f3, float:1.8744165E38)
            r0 = 0
            android.view.View r4 = r4.inflate(r6, r5, r0)
            androidx.fragment.app.G r5 = r3.getChildFragmentManager()
            java.lang.String r6 = "StaticLibraryDetailsFragment"
            androidx.fragment.app.o r1 = r5.E(r6)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r1
            if (r1 != 0) goto L25
            android.os.Bundle r3 = r3.getArguments()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment
            r1.<init>()
            r1.setArguments(r3)
        L25:
            boolean r3 = r1.isAdded()
            if (r3 != 0) goto L40
            boolean r3 = r5.Q()
            if (r3 != 0) goto L40
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r5)
            r5 = 1
            r2 = 2131362550(0x7f0a02f6, float:1.8344884E38)
            r3.d(r2, r1, r6, r5)
            r3.h(r0)
        L40:
            return r4
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            if (r0 == 0) goto L13
            java.lang.String r1 = "StaticLibraryDetailsFragment"
            androidx.fragment.app.o r0 = r0.E(r1)
            boolean r1 = r0 instanceof com.apple.android.music.library.fragments.LibraryDetailsPageFragment
            if (r1 == 0) goto L13
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r0
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L1b
            boolean r2 = r0.onOptionsItemSelected(r3)
            return r2
        L1b:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int r3) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            java.lang.String r1 = "StaticLibraryDetailsFragment"
            androidx.fragment.app.o r0 = r0.E(r1)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r0
            if (r0 == 0) goto L11
            r0.refreshAdapter(r3)
        L11:
            super.refreshAdapter(r3)
            return
    }
}
