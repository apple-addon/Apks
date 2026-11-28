package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10398P extends RecyclerView.AbstractC9405f<C10392J> {

    /* JADX INFO: renamed from: d */
    public AbstractC10469w<?> f38023d;

    /* JADX INFO: renamed from: e */
    public ViewGroup f38024e;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        ViewGroup viewGroup2 = this.f38024e;
        AbstractC10469w<?> abstractC10469w = this.f38023d;
        C19981l.m26522d(abstractC10469w);
        View viewMo14692k = abstractC10469w.mo14692k(viewGroup);
        AbstractC10469w<?> abstractC10469w2 = this.f38023d;
        C19981l.m26522d(abstractC10469w2);
        return new C10392J(viewGroup2, viewMo14692k, abstractC10469w2.mo14695y());
    }
}
