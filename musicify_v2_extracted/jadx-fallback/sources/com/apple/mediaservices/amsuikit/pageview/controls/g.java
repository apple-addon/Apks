package com.apple.mediaservices.amsuikit.pageview.controls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51917b;

    public /* synthetic */ g(int r1, p308oi.a r2) {
            r0 = this;
            r0.f51916a = r1
            r0.f51917b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f51916a
            switch(r0) {
                case 0: goto L14;
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            oi.a r1 = r1.f51917b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Ld:
            oi.a r1 = r1.f51917b
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.h(r1)
            return r1
        L14:
            oi.a r1 = r1.f51917b
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.controls.SMSScaffoldKt.a(r1)
            return r1
    }
}
