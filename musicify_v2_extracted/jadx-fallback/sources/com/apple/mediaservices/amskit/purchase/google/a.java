package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51812d;

    public /* synthetic */ a(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f51809a = r4
            r0.f51810b = r1
            r0.f51811c = r2
            r0.f51812d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f51809a
            switch(r0) {
                case 0: goto L2f;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "newVal"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f51811c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L25
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r1 = r2.f51812d
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r0)
        L25:
            java.lang.Object r2 = r2.f51810b
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2f:
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r3 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder) r3
            java.lang.Object r0 = r2.f51811c
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask) r0
            java.lang.Object r1 = r2.f51810b
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r1 = (com.apple.mediaservices.amskit.network.FinanceRequestHandler) r1
            java.lang.Object r2 = r2.f51812d
            com.apple.mediaservices.amskit.authentication.AuthContext r2 = (com.apple.mediaservices.amskit.authentication.AuthContext) r2
            kotlin.Unit r2 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.b(r1, r0, r2, r3)
            return r2
    }
}
