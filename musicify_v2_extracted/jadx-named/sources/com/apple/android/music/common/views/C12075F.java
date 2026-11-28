package com.apple.android.music.common.views;

import androidx.fragment.app.ComponentCallbacksC9028o;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12075F implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ComponentCallbacksC9028o f43520a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 f43521b;

    public C12075F(ComponentCallbacksC9028o componentCallbacksC9028o, AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 awaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1) {
        this.f43520a = componentCallbacksC9028o;
        this.f43521b = awaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f43520a.getViewLifecycleOwnerLiveData().removeObserver(this.f43521b);
        return Unit.f64582a;
    }
}
