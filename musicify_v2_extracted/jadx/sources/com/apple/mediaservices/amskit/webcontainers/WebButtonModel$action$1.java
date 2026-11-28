package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.ViewAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class WebButtonModel$action$1 extends C5267k implements p308oi.a<Unit> {
    public WebButtonModel$action$1(Object obj) {
        super(0, obj, ViewAction.class, "run", "run()V", 0);
    }

    @Override // p308oi.a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f62964a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ViewAction) this.receiver).run();
    }
}
