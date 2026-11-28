package com.apple.android.music.library.fragments;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A extends LinearLayoutManager {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f43746h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        super(1);
        this.f43746h0 = libraryDetailsPageFragment;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        int iI0 = super.I0(i10, uVar, zVar);
        LibraryDetailsPageFragment.j jVar = this.f43746h0.f43825t0;
        if (jVar != null) {
            jVar.invoke(Integer.valueOf(iI0), Integer.valueOf(i10));
        }
        return iI0;
    }
}
