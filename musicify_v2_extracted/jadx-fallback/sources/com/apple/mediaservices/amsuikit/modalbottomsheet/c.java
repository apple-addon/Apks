package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51833a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f51833a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f51833a
            switch(r1) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "CompositionLocal LocalSavedStateRegistryOwner not present"
            r1.<init>(r0)
            throw r1
        Ld:
            boolean r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.a()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
