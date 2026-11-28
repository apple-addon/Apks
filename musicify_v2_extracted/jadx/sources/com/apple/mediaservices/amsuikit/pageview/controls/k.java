package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51935b;

    public /* synthetic */ k(int i10, int i11) {
        this.f51934a = i11;
        this.f51935b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f51934a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f51935b;
        switch (i10) {
            case 0:
                return UpsellInformationLockupKt.UpsellInformationLockupTitlePreview$lambda$1(i11, interfaceC6988n, iIntValue);
            default:
                return UIKitViewFactoryKt.ViewNavigationPreview$lambda$3(i11, interfaceC6988n, iIntValue);
        }
    }
}
