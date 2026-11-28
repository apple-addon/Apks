package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.controls.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16017g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53329a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f53330b;

    public /* synthetic */ C16017g(int i10, InterfaceC21222a interfaceC21222a) {
        this.f53329a = i10;
        this.f53330b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f53329a) {
            case 0:
                return SMSScaffoldKt.SMSScaffold$lambda$5$lambda$4$lambda$3(this.f53330b);
            case 1:
                return VerifySMSViewKt.VerifyView$lambda$14$lambda$13(this.f53330b);
            default:
                this.f53330b.invoke();
                return Unit.f64582a;
        }
    }
}
