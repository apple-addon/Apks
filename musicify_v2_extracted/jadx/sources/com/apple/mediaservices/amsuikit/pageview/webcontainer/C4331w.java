package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4331w implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52235b;

    public /* synthetic */ C4331w(int i10, int i11) {
        this.f52234a = i11;
        this.f52235b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f52234a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i11 = this.f52235b;
        switch (i10) {
            case 0:
                return UIKitLabelPreviewKt.LabelTextAlignmentsPreview$lambda$0(i11, interfaceC6988n, iIntValue);
            default:
                return AppleDialogKt.AppleDialogPreviewTextFields$lambda$23(i11, interfaceC6988n, iIntValue);
        }
    }
}
