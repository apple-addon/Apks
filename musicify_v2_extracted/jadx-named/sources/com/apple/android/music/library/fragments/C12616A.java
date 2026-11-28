package com.apple.android.music.library.fragments;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12616A extends LinearLayoutManager {

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ LibraryDetailsPageFragment f44972h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12616A(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        super(1);
        this.f44972h0 = libraryDetailsPageFragment;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: I0 */
    public final int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        int iMo13338I0 = super.mo13338I0(i10, c9420u, c9425z);
        LibraryDetailsPageFragment.C12667j c12667j = this.f44972h0.f45051t0;
        if (c12667j != null) {
            c12667j.invoke(Integer.valueOf(iMo13338I0), Integer.valueOf(i10));
        }
        return iMo13338I0;
    }
}
