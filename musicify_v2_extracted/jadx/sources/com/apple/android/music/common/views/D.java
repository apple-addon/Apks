package com.apple.android.music.common.views;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.H<Object> f42253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AwaitViewSuspendablesKt$awaitValue$2$observer$1 f42254b;

    public D(androidx.lifecycle.H<Object> h3, AwaitViewSuspendablesKt$awaitValue$2$observer$1 awaitViewSuspendablesKt$awaitValue$2$observer$1) {
        this.f42253a = h3;
        this.f42254b = awaitViewSuspendablesKt$awaitValue$2$observer$1;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f42253a.removeObserver(this.f42254b);
        return Unit.f62964a;
    }
}
