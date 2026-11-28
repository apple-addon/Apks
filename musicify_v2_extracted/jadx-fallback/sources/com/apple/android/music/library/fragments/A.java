package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A extends androidx.recyclerview.widget.LinearLayoutManager {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43746h0;

    public A(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
            r0 = this;
            r0.f43746h0 = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int I0(int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            r0 = this;
            int r2 = super.I0(r1, r2, r3)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43746h0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$j r0 = r0.f43825t0
            if (r0 == 0) goto L15
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r3, r1)
        L15:
            return r2
    }
}
