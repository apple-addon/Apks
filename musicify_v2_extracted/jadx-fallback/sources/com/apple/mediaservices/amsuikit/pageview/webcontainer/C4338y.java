package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4338y implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f52241e;

    public /* synthetic */ C4338y(java.lang.Object r1, java.lang.Object r2, p020ai.InterfaceC2826f r3, int r4, int r5) {
            r0 = this;
            r0.f52237a = r5
            r0.f52239c = r1
            r0.f52240d = r2
            r0.f52241e = r3
            r0.f52238b = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r6.f52237a
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.intValue()
            int r8 = r6.f52238b
            r8 = r8 | 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r0 = r6.f52239c
            e0.g r0 = (p090e0.g) r0
            java.lang.Object r1 = r6.f52240d
            i0.h r1 = (p172i0.h) r1
            ai.f r6 = r6.f52241e
            oi.a r6 = (p308oi.a) r6
            p132g0.o.c(r0, r1, r6, r7, r8)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L26:
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r5 = r8.intValue()
            java.lang.Object r7 = r6.f52239c
            r0 = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r0
            java.lang.Object r7 = r6.f52240d
            r1 = r7
            z0.W r1 = (p506z0.W) r1
            ai.f r7 = r6.f52241e
            r2 = r7
            oi.l r2 = (p308oi.l) r2
            int r3 = r6.f52238b
            kotlin.Unit r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.m(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
