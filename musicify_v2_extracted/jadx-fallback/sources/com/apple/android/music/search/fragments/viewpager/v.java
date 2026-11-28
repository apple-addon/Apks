package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v extends Da.a {
    public v() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void I1(java.lang.String r1, Da.a.EnumC0030a r2);

    public boolean Y0(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            J9.a r0 = r1.getPlaylistSession()     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L33
            J9.a r1 = r1.getPlaylistSession()     // Catch: java.lang.Exception -> L38
            boolean r1 = r1.C()     // Catch: java.lang.Exception -> L38
            r0 = 1
            if (r1 != r0) goto L33
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r2.getLibraryAttributes()     // Catch: java.lang.Exception -> L38
            boolean r1 = r1 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes     // Catch: java.lang.Exception -> L38
            if (r1 == 0) goto L33
            boolean r1 = r2.isAvailable()     // Catch: java.lang.Exception -> L38
            if (r1 == 0) goto L31
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r2.getLibraryAttributes()     // Catch: java.lang.Exception -> L38
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1     // Catch: java.lang.Exception -> L38
            java.lang.Integer r1 = r1.getEndPointType()     // Catch: java.lang.Exception -> L38
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L38
            r2 = 2
            if (r1 == r2) goto L31
            return r0
        L31:
            r1 = 0
            return r1
        L33:
            boolean r1 = r2.isAvailable()
            return r1
        L38:
            boolean r1 = r2.isAvailable()
            return r1
    }

    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            super.onViewCreated(r1, r2)
            androidx.fragment.app.t r1 = r0.getActivity()
            if (r1 == 0) goto L1c
            Da.a$a r1 = Da.a.EnumC0030a.STORE
            boolean r2 = r0 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment
            if (r2 != 0) goto L13
            boolean r2 = r0 instanceof com.apple.android.music.search.fragments.viewpager.C4063b
            if (r2 == 0) goto L1c
        L13:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r2 = r0.f2844c0
            java.lang.String r2 = r2.getNewSearchTerm()
            r0.I1(r2, r1)
        L1c:
            return
    }
}
