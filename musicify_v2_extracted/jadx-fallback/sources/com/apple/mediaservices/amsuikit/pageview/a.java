package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f51886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f51888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51889f;

    public /* synthetic */ a(java.lang.Object r1, p308oi.a r2, O0.i r3, int r4, int r5, int r6) {
            r0 = this;
            r0.f51884a = r6
            r0.f51889f = r1
            r0.f51885b = r2
            r0.f51886c = r3
            r0.f51887d = r4
            r0.f51888e = r5
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f51884a
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r7 = r10.intValue()
            java.lang.Object r9 = r8.f51889f
            r1 = r9
            java.lang.String r1 = (java.lang.String) r1
            oi.a r2 = r8.f51885b
            int r4 = r8.f51887d
            int r5 = r8.f51888e
            O0.i r3 = r8.f51886c
            kotlin.Unit r8 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.i(r1, r2, r3, r4, r5, r6, r7)
            return r8
        L20:
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r6 = r10.intValue()
            java.lang.Object r9 = r8.f51889f
            r0 = r9
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r0
            oi.a r1 = r8.f51885b
            int r3 = r8.f51887d
            int r4 = r8.f51888e
            O0.i r2 = r8.f51886c
            kotlin.Unit r8 = com.apple.mediaservices.amsuikit.pageview.PageViewKt.h(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }
}
