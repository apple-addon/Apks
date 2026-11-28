package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f51837d;

    public /* synthetic */ d(int r1, p308oi.a r2, p308oi.a r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f51834a = r4
            r0.<init>()
            r0.f51835b = r1
            r0.f51836c = r2
            r0.f51837d = r3
            return
    }

    public /* synthetic */ d(java.lang.Object r1, p308oi.p r2, int r3, int r4) {
            r0 = this;
            r0.f51834a = r4
            r0.f51836c = r1
            r0.f51837d = r2
            r0.f51835b = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f51834a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r0) {
                case 0: goto L3b;
                case 1: goto L22;
                default: goto L9;
            }
        L9:
            r4.intValue()
            int r4 = r2.f51835b
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f51836c
            z0.P0[] r0 = (p506z0.P0[]) r0
            ai.f r2 = r2.f51837d
            oi.p r2 = (p308oi.p) r2
            p506z0.F.b(r0, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L22:
            r4.getClass()
            r4 = 433(0x1b1, float:6.07E-43)
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f51836c
            oi.a r0 = (p308oi.a) r0
            ai.f r1 = r2.f51837d
            oi.a r1 = (p308oi.a) r1
            int r2 = r2.f51835b
            p456wa.C6693n0.b(r2, r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3b:
            int r4 = r4.intValue()
            java.lang.Object r0 = r2.f51836c
            I.b0 r0 = (I.C1230b0) r0
            ai.f r1 = r2.f51837d
            oi.p r1 = (p308oi.p) r1
            int r2 = r2.f51835b
            kotlin.Unit r2 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.f(r0, r1, r2, r3, r4)
            return r2
    }
}
