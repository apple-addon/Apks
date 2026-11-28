package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P extends RecyclerView.f<J> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC3245w<?> f37435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewGroup f37436e;

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        ViewGroup viewGroup2 = this.f37436e;
        AbstractC3245w<?> abstractC3245w = this.f37435d;
        kotlin.jvm.internal.l.d(abstractC3245w);
        View viewK = abstractC3245w.k(viewGroup);
        AbstractC3245w<?> abstractC3245w2 = this.f37435d;
        kotlin.jvm.internal.l.d(abstractC3245w2);
        return new J(viewGroup2, viewK, abstractC3245w2.y());
    }
}
