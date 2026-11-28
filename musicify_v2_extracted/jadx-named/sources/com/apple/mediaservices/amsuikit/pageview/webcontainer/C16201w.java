package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amsuikit.p588ui.components.AppleDialogKt;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16201w implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53648a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53649b;

    public /* synthetic */ C16201w(int i10, int i11) {
        this.f53648a = i11;
        this.f53649b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f53648a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f53649b;
        switch (i10) {
            case 0:
                return UIKitLabelPreviewKt.LabelTextAlignmentsPreview$lambda$0(i11, interfaceC25604n, iIntValue);
            default:
                return AppleDialogKt.AppleDialogPreviewTextFields$lambda$23(i11, interfaceC25604n, iIntValue);
        }
    }
}
