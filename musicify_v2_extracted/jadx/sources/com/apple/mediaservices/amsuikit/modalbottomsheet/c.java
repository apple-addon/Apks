package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51833a;

    public /* synthetic */ c(int i10) {
        this.f51833a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f51833a) {
            case 0:
                return Boolean.valueOf(ModalDialogForBottomSheetKt.LocalHasScrim$lambda$0());
            default:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
        }
    }
}
