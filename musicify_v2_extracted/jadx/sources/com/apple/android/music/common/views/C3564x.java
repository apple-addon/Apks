package com.apple.android.music.common.views;

import androidx.databinding.ViewDataBinding;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3564x implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewDataBinding f42676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3565y f42677b;

    public C3564x(ViewDataBinding viewDataBinding, C3565y c3565y) {
        this.f42676a = viewDataBinding;
        this.f42677b = c3565y;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        C3565y c3565y = this.f42677b;
        androidx.databinding.c<androidx.databinding.m, ViewDataBinding, Void> cVar = this.f42676a.f30565e;
        if (cVar != null) {
            cVar.g(c3565y);
        }
        return Unit.f62964a;
    }
}
