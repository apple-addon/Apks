package com.apple.applemediaservices.onboardingkit;

import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.applemediaservices.onboardingkit.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15696e implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53154a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53155b;

    public /* synthetic */ C15696e(int i10, int i11) {
        this.f53154a = i11;
        this.f53155b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f53154a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f53155b;
        switch (i10) {
            case 0:
                return PrivacyLinkKt.PrivacyLinkPreview$lambda$6(i11, interfaceC25604n, iIntValue);
            default:
                return LargeButtonKt.LargeButtonDisabledPreview$lambda$6(i11, interfaceC25604n, iIntValue);
        }
    }
}
