package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4344a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52265d;

    public /* synthetic */ C4344a(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f52262a = r2
            r0.f52264c = r3
            r0.f52265d = r4
            r0.f52263b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f52262a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r0) {
                case 0: goto L22;
                default: goto L9;
            }
        L9:
            r4.intValue()
            int r4 = r2.f52263b
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f52264c
            mh.w r0 = (p268mh.C5525w) r0
            java.lang.Object r2 = r2.f52265d
            la.c r2 = (p242la.C5325c) r2
            p242la.C5365p0.b(r0, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L22:
            int r4 = r4.intValue()
            java.lang.Object r0 = r2.f52265d
            oi.a r0 = (p308oi.a) r0
            int r1 = r2.f52263b
            java.lang.Object r2 = r2.f52264c
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r2 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r2
            kotlin.Unit r2 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.g(r2, r0, r1, r3, r4)
            return r2
    }
}
