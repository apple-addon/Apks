package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import p524Z6.C8237d;

/* JADX INFO: renamed from: com.apple.android.music.common.views.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12142k0 extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8237d.b f43812a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12144l0 f43813b;

    public C12142k0(C12144l0 c12144l0, C8237d.b bVar) {
        this.f43813b = c12144l0;
        this.f43812a = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: a */
    public final void mo13322a(RecyclerView recyclerView, int i10) {
        if (i10 == 0) {
            this.f43813b.m16196a(recyclerView, this.f43812a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        String strM10775v = this.f43812a.m10775v();
        if (strM10775v == null || i10 == 0) {
            return;
        }
        this.f43813b.f43816a.add(strM10775v);
    }
}
