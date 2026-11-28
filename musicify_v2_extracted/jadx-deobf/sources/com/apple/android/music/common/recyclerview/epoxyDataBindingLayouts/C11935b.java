package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11935b implements InterfaceC9170h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f42936a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RecyclerView.AbstractC9412m f42937b;

    public C11935b(RecyclerView recyclerView, RecyclerView.AbstractC9412m abstractC9412m) {
        this.f42936a = recyclerView;
        this.f42937b = abstractC9412m;
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onDestroy(InterfaceC9131C interfaceC9131C) {
        interfaceC9131C.getLifecycle().mo12772d(this);
        RecyclerView.AbstractC9412m abstractC9412m = this.f42937b;
        RecyclerView recyclerView = this.f42936a;
        recyclerView.m13477i0(abstractC9412m);
        recyclerView.setTag(R.id.system_bars_avoiding_item_decoration, null);
    }
}
