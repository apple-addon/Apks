package com.apple.mediaservices.amsuikit.pageview.controls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51915b;

    public /* synthetic */ f(int r1, p308oi.a r2) {
            r0 = this;
            r0.f51914a = r1
            r0.f51915b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f51914a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            oi.a r1 = r1.f51915b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Ld:
            oi.a r1 = r1.f51915b
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.controls.SMSScaffoldKt.b(r1)
            return r1
    }
}
