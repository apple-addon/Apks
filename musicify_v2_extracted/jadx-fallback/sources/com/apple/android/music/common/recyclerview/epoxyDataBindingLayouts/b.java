package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements androidx.lifecycle.InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.m f41743b;

    public b(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.m r2) {
            r0 = this;
            r0.<init>()
            r0.f41742a = r1
            r0.f41743b = r2
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(androidx.lifecycle.C r2) {
            r1 = this;
            androidx.lifecycle.u r2 = r2.getLifecycle()
            r2.d(r1)
            androidx.recyclerview.widget.RecyclerView$m r2 = r1.f41743b
            androidx.recyclerview.widget.RecyclerView r1 = r1.f41742a
            r1.i0(r2)
            r2 = 2131364503(0x7f0a0a97, float:1.8348845E38)
            r0 = 0
            r1.setTag(r2, r0)
            return
    }
}
