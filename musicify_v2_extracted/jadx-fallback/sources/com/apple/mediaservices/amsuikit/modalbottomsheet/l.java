package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51871d;

    public /* synthetic */ l(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f51868a = r2
            r0.f51870c = r3
            r0.f51871d = r4
            r0.f51869b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f51868a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r0) {
                case 0: goto L22;
                default: goto L9;
            }
        L9:
            r4.intValue()
            int r4 = r2.f51869b
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f51870c
            O0.i r0 = (O0.i) r0
            java.lang.Object r2 = r2.f51871d
            java.util.List r2 = (java.util.List) r2
            p453w7.Z.b(r4, r0, r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L22:
            int r4 = r4.intValue()
            java.lang.Object r0 = r2.f51870c
            java.lang.Comparable r0 = (java.lang.Comparable) r0
            java.lang.Object r1 = r2.f51871d
            oi.q r1 = (p308oi.q) r1
            int r2 = r2.f51869b
            kotlin.Unit r2 = com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.c(r0, r1, r2, r3, r4)
            return r2
    }
}
