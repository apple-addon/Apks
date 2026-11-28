package com.apple.mediaservices.amsuikit.pageview.controls;

import kotlin.jvm.internal.C19981l;
import p388Sa.C5780Q;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.controls.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16020j implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53345a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53346b;

    public /* synthetic */ C16020j(int i10, int i11) {
        this.f53345a = i11;
        this.f53346b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f53346b;
        switch (this.f53345a) {
            case 0:
                return UpsellInformationLockupKt.UpsellInformationLockupLongTitlePreview$lambda$2(i10, (InterfaceC25604n) obj, ((Integer) obj2).intValue());
            default:
                ((Integer) obj).intValue();
                C5780Q option = (C5780Q) obj2;
                C19981l.m26525g(option, "option");
                return "section_" + i10 + "_" + option.f19479a;
        }
    }
}
