package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f41742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.m f41743b;

    public b(RecyclerView recyclerView, RecyclerView.m mVar) {
        this.f41742a = recyclerView;
        this.f41743b = mVar;
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(C c10) {
        c10.getLifecycle().d(this);
        RecyclerView.m mVar = this.f41743b;
        RecyclerView recyclerView = this.f41742a;
        recyclerView.i0(mVar);
        recyclerView.setTag(R.id.system_bars_avoiding_item_decoration, null);
    }
}
