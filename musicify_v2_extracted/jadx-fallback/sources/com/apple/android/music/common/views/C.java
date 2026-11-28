package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.MutableLiveData f42204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 f42205b;

    public C(androidx.lifecycle.MutableLiveData r1, com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 r2) {
            r0 = this;
            r0.<init>()
            r0.f42204a = r1
            r0.f42205b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 r1 = r0.f42205b
            androidx.lifecycle.MutableLiveData r0 = r0.f42204a
            r0.removeObserver(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
