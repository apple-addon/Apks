package com.apple.android.music.search;

import androidx.appcompat.widget.SearchView;
import p494Xh.C7846b;

/* JADX INFO: renamed from: com.apple.android.music.search.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14661e implements SearchView.InterfaceC8641m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7846b f50199a;

    public C14661e(C7846b c7846b) {
        this.f50199a = c7846b;
    }

    @Override // androidx.appcompat.widget.SearchView.InterfaceC8641m
    public final boolean onQueryTextChange(String str) {
        C7846b c7846b = this.f50199a;
        if (c7846b.m10288p()) {
            c7846b.mo1744c(new C14662f.a(str, false));
        }
        return false;
    }

    @Override // androidx.appcompat.widget.SearchView.InterfaceC8641m
    public final boolean onQueryTextSubmit(String str) {
        this.f50199a.mo1744c(new C14662f.a(str, true));
        return false;
    }
}
