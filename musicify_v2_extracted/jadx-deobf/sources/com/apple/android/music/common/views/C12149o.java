package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12149o extends RecyclerView.AbstractC9407h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9405f<Object> f43824a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12125c f43825b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4111l f43826c;

    public C12149o(RecyclerView.AbstractC9405f abstractC9405f, C12125c c12125c, long j10, C4111l c4111l) {
        this.f43824a = abstractC9405f;
        this.f43825b = c12125c;
        this.f43826c = c4111l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: a */
    public final void mo206a() {
        m16199g(0, this.f43824a.mo8627d());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: b */
    public final void mo207b(int i10, int i11) {
        m16199g(i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: d */
    public final void mo209d(int i10, int i11) {
        m16199g(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public final void m16199g(int i10, int i11) {
        int iIntValue = ((Number) this.f43825b.invoke(Integer.valueOf(i10), Integer.valueOf(i11))).intValue();
        if (iIntValue >= 0) {
            this.f43824a.m13540v(this);
            this.f43826c.resumeWith(Integer.valueOf(iIntValue));
        }
    }
}
