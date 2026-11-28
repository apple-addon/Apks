package com.apple.android.music.library.fragments;

import android.text.Layout;
import android.view.View;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3637u implements p308oi.l<View, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f44037a;

    public C3637u(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f44037a = libraryDetailsPageFragment;
    }

    @Override // p308oi.l
    public final Unit invoke(View view) {
        int lineCount;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44037a;
        Layout layout = libraryDetailsPageFragment.f43820o0.f73448i0.getLayout();
        if (layout != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
            int i10 = LibraryDetailsPageFragment.f43795w0;
            libraryDetailsPageFragment.f43820o0.f73448i0.setLetterSpacing(0.0f);
        }
        return Unit.f62964a;
    }
}
