package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52008b;

    public /* synthetic */ K(int i10, int i11) {
        this.f52007a = i11;
        this.f52008b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f52007a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f52008b;
        switch (i10) {
            case 0:
                return VerifySMSViewKt.VerifySMSPreview$lambda$18(i11, interfaceC6988n, iIntValue);
            default:
                return ModalTopBarKt.TopBarPreview$lambda$4(i11, interfaceC6988n, iIntValue);
        }
    }
}
