package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4347d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52276d;

    public /* synthetic */ C4347d(O0.i r1, int r2, java.util.List r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f52273a = r4
            r0.<init>()
            r0.f52275c = r1
            r0.f52274b = r2
            r0.f52276d = r3
            return
    }

    public /* synthetic */ C4347d(com.apple.mediaservices.amskit.dialoghandling.DialogAction r2, p308oi.a r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f52273a = r0
            r1.<init>()
            r1.f52275c = r2
            r1.f52276d = r3
            r1.f52274b = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f52273a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r0) {
                case 0: goto L21;
                default: goto L9;
            }
        L9:
            r4.getClass()
            r4 = 7
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f52276d
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r2.f52275c
            O0.i r1 = (O0.i) r1
            int r2 = r2.f52274b
            p456wa.J0.a(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L21:
            int r4 = r4.intValue()
            java.lang.Object r0 = r2.f52276d
            oi.a r0 = (p308oi.a) r0
            int r1 = r2.f52274b
            java.lang.Object r2 = r2.f52275c
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r2 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r2
            kotlin.Unit r2 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.d(r2, r0, r1, r3, r4)
            return r2
    }
}
