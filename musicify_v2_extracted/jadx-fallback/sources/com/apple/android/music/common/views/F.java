package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f42322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 f42323b;

    public F(androidx.fragment.app.ComponentCallbacksC2867o r1, com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 r2) {
            r0 = this;
            r0.<init>()
            r0.f42322a = r1
            r0.f42323b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            androidx.fragment.app.o r1 = r0.f42322a
            androidx.lifecycle.H r1 = r1.getViewLifecycleOwnerLiveData()
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 r0 = r0.f42323b
            r1.removeObserver(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
