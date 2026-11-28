package com.apple.mediaservices.amsuikit.p588ui.components;

import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16238c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53685a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f53686b;

    public /* synthetic */ C16238c(int i10, InterfaceC21222a interfaceC21222a) {
        this.f53685a = i10;
        this.f53686b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f53685a) {
            case 0:
                return AppleDialogKt.AppleDialog$lambda$1$lambda$0(this.f53686b);
            default:
                this.f53686b.invoke();
                return Unit.f64582a;
        }
    }
}
