package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.ViewAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public /* synthetic */ class WebButtonModel$action$1 extends C19980k implements InterfaceC21222a<Unit> {
    public WebButtonModel$action$1(Object obj) {
        super(0, obj, ViewAction.class, "run", "run()V", 0);
    }

    @Override // p803oi.InterfaceC21222a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ViewAction) this.receiver).run();
    }
}
