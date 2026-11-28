package com.apple.android.music.common.views;

import androidx.lifecycle.AbstractC9138H;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12055D implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9138H<Object> f43451a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AwaitViewSuspendablesKt$awaitValue$2$observer$1 f43452b;

    public C12055D(AbstractC9138H<Object> abstractC9138H, AwaitViewSuspendablesKt$awaitValue$2$observer$1 awaitViewSuspendablesKt$awaitValue$2$observer$1) {
        this.f43451a = abstractC9138H;
        this.f43452b = awaitViewSuspendablesKt$awaitValue$2$observer$1;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f43451a.removeObserver(this.f43452b);
        return Unit.f64582a;
    }
}
