package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3554n implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.f<Object> f42615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3556o f42616b;

    public C3554n(RecyclerView.f<Object> fVar, C3556o c3556o) {
        this.f42615a = fVar;
        this.f42616b = c3556o;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f42615a.v(this.f42616b);
        return Unit.f62964a;
    }
}
