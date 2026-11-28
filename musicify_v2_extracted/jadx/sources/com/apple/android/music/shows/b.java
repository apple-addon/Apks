package com.apple.android.music.shows;

import androidx.recyclerview.widget.GridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowsFragment f50020e;

    public b(ShowsFragment showsFragment) {
        this.f50020e = showsFragment;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int i10) {
        ArrayList arrayList = ShowsFragment.f50007f;
        return this.f50020e.s1();
    }
}
