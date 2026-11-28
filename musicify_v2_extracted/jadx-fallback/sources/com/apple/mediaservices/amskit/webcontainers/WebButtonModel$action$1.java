package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class WebButtonModel$action$1 extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    public WebButtonModel$action$1(java.lang.Object r8) {
            r7 = this;
            java.lang.String r5 = "run()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.mediaservices.amskit.bindings.ViewAction> r3 = com.apple.mediaservices.amskit.bindings.ViewAction.class
            java.lang.String r4 = "run"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // p308oi.a
    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
            r0 = this;
            r0.invoke2()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
            r0 = this;
            java.lang.Object r0 = r0.receiver
            com.apple.mediaservices.amskit.bindings.ViewAction r0 = (com.apple.mediaservices.amskit.bindings.ViewAction) r0
            r0.run()
            return
    }
}
