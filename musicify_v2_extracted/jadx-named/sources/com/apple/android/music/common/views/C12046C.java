package com.apple.android.music.common.views;

import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12046C implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MutableLiveData f43401a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 f43402b;

    public C12046C(MutableLiveData mutableLiveData, AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 awaitViewSuspendablesKt$awaitUntilCondition$2$observer$1) {
        this.f43401a = mutableLiveData;
        this.f43402b = awaitViewSuspendablesKt$awaitUntilCondition$2$observer$1;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f43401a.removeObserver(this.f43402b);
        return Unit.f64582a;
    }
}
