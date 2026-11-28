package com.apple.applemediaservices.onboardingkit;

import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51746b;

    public /* synthetic */ e(int i10, int i11) {
        this.f51745a = i11;
        this.f51746b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f51745a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f51746b;
        switch (i10) {
            case 0:
                return PrivacyLinkKt.PrivacyLinkPreview$lambda$6(i11, interfaceC6988n, iIntValue);
            default:
                return LargeButtonKt.LargeButtonDisabledPreview$lambda$6(i11, interfaceC6988n, iIntValue);
        }
    }
}
