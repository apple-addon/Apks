package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4291k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52037b;

    public /* synthetic */ C4291k(int i10, int i11) {
        this.f52036a = i11;
        this.f52037b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f52036a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f52037b;
        switch (i10) {
            case 0:
                return LoadingViewKt.LoadingViewPreview$lambda$2(i11, interfaceC6988n, iIntValue);
            default:
                return UIKitBarButtonItemKt.BarButtonItemSFSymbolWithTextPreview$lambda$5(i11, interfaceC6988n, iIntValue);
        }
    }
}
