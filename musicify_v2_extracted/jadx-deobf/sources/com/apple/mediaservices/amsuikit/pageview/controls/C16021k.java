package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.controls.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16021k implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53347a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53348b;

    public /* synthetic */ C16021k(int i10, int i11) {
        this.f53347a = i11;
        this.f53348b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f53347a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f53348b;
        switch (i10) {
            case 0:
                return UpsellInformationLockupKt.UpsellInformationLockupTitlePreview$lambda$1(i11, interfaceC25604n, iIntValue);
            default:
                return UIKitViewFactoryKt.ViewNavigationPreview$lambda$3(i11, interfaceC25604n, iIntValue);
        }
    }
}
