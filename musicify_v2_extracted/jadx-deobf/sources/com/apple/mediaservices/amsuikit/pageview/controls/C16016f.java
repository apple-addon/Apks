package com.apple.mediaservices.amsuikit.pageview.controls;

import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.controls.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16016f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53327a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f53328b;

    public /* synthetic */ C16016f(int i10, InterfaceC21222a interfaceC21222a) {
        this.f53327a = i10;
        this.f53328b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f53327a) {
            case 0:
                return SMSScaffoldKt.SMSScaffold$lambda$5$lambda$1$lambda$0(this.f53328b);
            default:
                this.f53328b.invoke();
                return Unit.f64582a;
        }
    }
}
