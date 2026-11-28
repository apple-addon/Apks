package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3957o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47038b;

    public /* synthetic */ C3957o(com.apple.android.music.ui.modal.C4091c0 r1, int r2) {
            r0 = this;
            r2 = 1
            r0.f47037a = r2
            r0.<init>()
            r0.f47038b = r1
            return
    }

    public /* synthetic */ C3957o(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f47037a = r2
            r0.f47038b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f47037a
            switch(r0) {
                case 0: goto L28;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r4 = r4.f47038b
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r4 = (com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec) r4
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.e(r4, r5, r6)
            return r4
        L12:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r6 = 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            java.lang.Object r4 = r4.f47038b
            com.apple.android.music.ui.modal.c0 r4 = (com.apple.android.music.ui.modal.C4091c0) r4
            com.apple.android.music.ui.modal.C4089b0.a(r4, r5, r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L28:
            java.util.List r5 = (java.util.List) r5
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            java.lang.String r0 = "maskSet"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L3b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r5.next()
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r0 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r0
            if (r6 == 0) goto L4c
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L4d
        L4c:
            r1 = 0
        L4d:
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2 = 0
            java.lang.Object r3 = r4.f47038b
            int[] r3 = (int[]) r3
            r0.b(r3, r2, r1)
            goto L3b
        L5a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
