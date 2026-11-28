package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16086k implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53450b;

    public /* synthetic */ C16086k(int i10, int i11) {
        this.f53449a = i11;
        this.f53450b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f53449a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f53450b;
        switch (i10) {
            case 0:
                return LoadingViewKt.LoadingViewPreview$lambda$2(i11, interfaceC25604n, iIntValue);
            default:
                return UIKitBarButtonItemKt.BarButtonItemSFSymbolWithTextPreview$lambda$5(i11, interfaceC25604n, iIntValue);
        }
    }
}
