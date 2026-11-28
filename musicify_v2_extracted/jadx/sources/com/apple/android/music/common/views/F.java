package com.apple.android.music.common.views;

import androidx.fragment.app.ComponentCallbacksC2867o;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f42322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 f42323b;

    public F(ComponentCallbacksC2867o componentCallbacksC2867o, AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 awaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1) {
        this.f42322a = componentCallbacksC2867o;
        this.f42323b = awaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f42322a.getViewLifecycleOwnerLiveData().removeObserver(this.f42323b);
        return Unit.f62964a;
    }
}
