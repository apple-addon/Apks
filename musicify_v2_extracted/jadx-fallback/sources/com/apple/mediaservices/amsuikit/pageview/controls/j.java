package com.apple.mediaservices.amsuikit.pageview.controls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51933b;

    public /* synthetic */ j(int r1, int r2) {
            r0 = this;
            r0.f51932a = r2
            r0.f51933b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f51933b
            int r1 = r1.f51932a
            switch(r1) {
                case 0: goto L2c;
                default: goto L7;
            }
        L7:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            Sa.Q r3 = (Sa.Q) r3
            java.lang.String r1 = "option"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "section_"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r2 = "_"
            r1.append(r2)
            java.io.Serializable r2 = r3.f19232a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L2c:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r1 = r3.intValue()
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.controls.UpsellInformationLockupKt.b(r0, r2, r1)
            return r1
    }
}
