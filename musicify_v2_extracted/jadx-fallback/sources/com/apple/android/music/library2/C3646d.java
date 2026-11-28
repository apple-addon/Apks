package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3646d extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.C3647e f44241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryEditEpoxyController f44242c;

    public C3646d(com.apple.android.music.library2.C3647e r1, com.apple.android.music.library2.LibraryEditEpoxyController r2) {
            r0 = this;
            r0.f44241b = r1
            r0.f44242c = r2
            r1 = 10
            r0.<init>(r1)
            return
    }

    @Override // p082de.AbstractC4927f
    public final boolean X0(com.airbnb.epoxy.AbstractC3245w r1) {
            r0 = this;
            com.apple.android.music.k0 r1 = (com.apple.android.music.C3613k0) r1
            int r1 = com.apple.android.music.library2.C3647e.f44243e
            com.apple.android.music.library2.e r0 = r0.f44241b
            com.apple.android.music.library2.LibraryViewModel r0 = r0.r1()
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r1) goto L14
            r0 = 1
            return r0
        L14:
            r0 = 0
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final void Z0(int r1, int r2, android.view.View r3, com.airbnb.epoxy.AbstractC3245w r4) {
            r0 = this;
            com.apple.android.music.k0 r4 = (com.apple.android.music.C3613k0) r4
            int r3 = com.apple.android.music.library2.C3647e.f44243e
            com.apple.android.music.library2.e r3 = r0.f44241b
            com.apple.android.music.library2.LibraryViewModel r3 = r3.r1()
            androidx.lifecycle.H r3 = r3.getHeadersLiveResult()
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L2b
            com.apple.android.music.library2.LibraryEditEpoxyController r0 = r0.f44242c
            int r4 = r0.getNumModelsBeforeLibrarySections()
            int r1 = r1 - r4
            java.lang.Object r1 = r3.remove(r1)
            com.apple.android.music.library.model.LibrarySections r1 = (com.apple.android.music.library.model.LibrarySections) r1
            int r0 = r0.getNumModelsBeforeLibrarySections()
            int r2 = r2 - r0
            r3.add(r2, r1)
        L2b:
            return
    }
}
