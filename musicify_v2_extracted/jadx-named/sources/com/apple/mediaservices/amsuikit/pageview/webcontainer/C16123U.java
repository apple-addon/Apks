package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16123U implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53560a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53561b;

    public /* synthetic */ C16123U(Object obj, int i10) {
        this.f53560a = i10;
        this.f53561b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f53560a) {
            case 0:
                return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$2$lambda$1$lambda$0((PageInfo) this.f53561b, ((Boolean) obj).booleanValue());
            default:
                return BarImage.IconUrl.Render_Iv8Zu3U$lambda$1$lambda$0((BarImage.IconUrl) this.f53561b, (InterfaceC24253L) obj);
        }
    }
}
