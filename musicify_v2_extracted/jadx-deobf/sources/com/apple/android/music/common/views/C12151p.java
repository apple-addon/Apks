package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12151p implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f43833a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12153q f43834b;

    public C12151p(RecyclerView recyclerView, C12153q c12153q) {
        this.f43833a = recyclerView;
        this.f43834b = c12153q;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f43833a.m13481k0(this.f43834b);
        return Unit.f64582a;
    }
}
