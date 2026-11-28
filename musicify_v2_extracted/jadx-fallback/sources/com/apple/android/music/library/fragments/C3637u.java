package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3637u implements p308oi.l<android.view.View, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f44037a;

    public C3637u(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f44037a = r1
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(android.view.View r2) {
            r1 = this;
            android.view.View r2 = (android.view.View) r2
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = r1.f44037a
            q8.s8 r2 = r1.f43820o0
            com.apple.android.music.common.views.CustomTextView r2 = r2.f73448i0
            android.text.Layout r2 = r2.getLayout()
            if (r2 == 0) goto L26
            int r0 = r2.getLineCount()
            if (r0 <= 0) goto L26
            int r0 = r0 + (-1)
            int r2 = r2.getEllipsisCount(r0)
            if (r2 <= 0) goto L26
            int r2 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            q8.s8 r1 = r1.f43820o0
            com.apple.android.music.common.views.CustomTextView r1 = r1.f73448i0
            r2 = 0
            r1.setLetterSpacing(r2)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
