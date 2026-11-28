package com.airbnb.epoxy;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.airbnb.epoxy.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10409a0 extends RecyclerView.AbstractC9407h {

    /* JADX INFO: renamed from: a */
    public boolean f38049a;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: a */
    public final void mo206a() {
        if (!this.f38049a) {
            throw new IllegalStateException("You cannot notify item changes directly. Call `requestModelBuild` instead.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: b */
    public final void mo207b(int i10, int i11) {
        mo206a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: c */
    public final void mo208c(int i10, int i11, Object obj) {
        mo206a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: d */
    public final void mo209d(int i10, int i11) {
        mo206a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: e */
    public final void mo210e(int i10, int i11) {
        mo206a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: f */
    public final void mo211f(int i10, int i11) {
        mo206a();
    }
}
