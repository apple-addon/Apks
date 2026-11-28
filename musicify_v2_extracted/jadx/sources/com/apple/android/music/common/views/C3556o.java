package com.apple.android.music.common.views;

import Nj.C1709l;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.common.views.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3556o extends RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.f<Object> f42618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3532c f42619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1709l f42620c;

    public C3556o(RecyclerView.f fVar, C3532c c3532c, long j10, C1709l c1709l) {
        this.f42618a = fVar;
        this.f42619b = c3532c;
        this.f42620c = c1709l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void a() {
        g(0, this.f42618a.d());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void b(int i10, int i11) {
        g(i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int i10, int i11) {
        g(i10, i11);
    }

    public final void g(int i10, int i11) {
        int iIntValue = ((Number) this.f42619b.invoke(Integer.valueOf(i10), Integer.valueOf(i11))).intValue();
        if (iIntValue >= 0) {
            this.f42618a.v(this);
            this.f42620c.resumeWith(Integer.valueOf(iIntValue));
        }
    }
}
