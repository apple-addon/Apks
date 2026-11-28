package com.apple.android.music.shows;

import androidx.recyclerview.widget.GridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.shows.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15112b extends GridLayoutManager.AbstractC9388c {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ShowsFragment f51391e;

    public C15112b(ShowsFragment showsFragment) {
        this.f51391e = showsFragment;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
    /* JADX INFO: renamed from: f */
    public final int mo13363f(int i10) {
        ArrayList arrayList = ShowsFragment.f51378f;
        return this.f51391e.m19124s1();
    }
}
