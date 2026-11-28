package com.apple.mediaservices.amsuikit.modalbottomsheet;

import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C15967c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53245a;

    public /* synthetic */ C15967c(int i10) {
        this.f53245a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f53245a) {
            case 0:
                return Boolean.valueOf(ModalDialogForBottomSheetKt.LocalHasScrim$lambda$0());
            default:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
        }
    }
}
