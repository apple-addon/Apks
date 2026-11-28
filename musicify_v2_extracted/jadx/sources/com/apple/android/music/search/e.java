package com.apple.android.music.search;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements SearchView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Xh.b f48835a;

    public e(Xh.b bVar) {
        this.f48835a = bVar;
    }

    @Override // androidx.appcompat.widget.SearchView.m
    public final boolean onQueryTextChange(String str) {
        Xh.b bVar = this.f48835a;
        if (bVar.p()) {
            bVar.c(new f.a(str, false));
        }
        return false;
    }

    @Override // androidx.appcompat.widget.SearchView.m
    public final boolean onQueryTextSubmit(String str) {
        this.f48835a.c(new f.a(str, true));
        return false;
    }
}
