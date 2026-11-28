package com.apple.android.music.library.fragments;

import android.text.Layout;
import android.view.View;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12764u implements InterfaceC21233l<View, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryDetailsPageFragment f45263a;

    public C12764u(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f45263a = libraryDetailsPageFragment;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(View view) {
        int lineCount;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f45263a;
        Layout layout = libraryDetailsPageFragment.f45046o0.f75156i0.getLayout();
        if (layout != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
            int i10 = LibraryDetailsPageFragment.f45021w0;
            libraryDetailsPageFragment.f45046o0.f75156i0.setLetterSpacing(0.0f);
        }
        return Unit.f64582a;
    }
}
