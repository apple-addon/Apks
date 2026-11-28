package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12147n implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC9405f<Object> f43821a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12149o f43822b;

    public C12147n(RecyclerView.AbstractC9405f<Object> abstractC9405f, C12149o c12149o) {
        this.f43821a = abstractC9405f;
        this.f43822b = c12149o;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f43821a.m13540v(this.f43822b);
        return Unit.f64582a;
    }
}
