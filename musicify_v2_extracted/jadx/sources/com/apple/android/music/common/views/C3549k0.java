package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.common.views.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3549k0 extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z6.d.b f42606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3551l0 f42607b;

    public C3549k0(C3551l0 c3551l0, Z6.d.b bVar) {
        this.f42607b = c3551l0;
        this.f42606a = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(RecyclerView recyclerView, int i10) {
        if (i10 == 0) {
            this.f42607b.a(recyclerView, this.f42606a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        String strV = this.f42606a.v();
        if (strV == null || i10 == 0) {
            return;
        }
        this.f42607b.f42610a.add(strV);
    }
}
