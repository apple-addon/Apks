package com.apple.mediaservices.amsuikit.pageview.controls;

import Sa.Q;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51933b;

    public /* synthetic */ j(int i10, int i11) {
        this.f51932a = i11;
        this.f51933b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f51933b;
        switch (this.f51932a) {
            case 0:
                return UpsellInformationLockupKt.UpsellInformationLockupLongTitlePreview$lambda$2(i10, (InterfaceC6988n) obj, ((Integer) obj2).intValue());
            default:
                ((Integer) obj).intValue();
                Q option = (Q) obj2;
                l.g(option, "option");
                return "section_" + i10 + "_" + option.f19232a;
        }
    }
}
