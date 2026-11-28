package com.apple.android.music.common.views;

import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MutableLiveData f42204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 f42205b;

    public C(MutableLiveData mutableLiveData, AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 awaitViewSuspendablesKt$awaitUntilCondition$2$observer$1) {
        this.f42204a = mutableLiveData;
        this.f42205b = awaitViewSuspendablesKt$awaitUntilCondition$2$observer$1;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f42204a.removeObserver(this.f42205b);
        return Unit.f62964a;
    }
}
