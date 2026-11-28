package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.p588ui.components.ModalTopBarKt;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16065K implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53420a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53421b;

    public /* synthetic */ C16065K(int i10, int i11) {
        this.f53420a = i11;
        this.f53421b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f53420a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f53421b;
        switch (i10) {
            case 0:
                return VerifySMSViewKt.VerifySMSPreview$lambda$18(i11, interfaceC25604n, iIntValue);
            default:
                return ModalTopBarKt.TopBarPreview$lambda$4(i11, interfaceC25604n, iIntValue);
        }
    }
}
