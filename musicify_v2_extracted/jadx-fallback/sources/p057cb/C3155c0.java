package p057cb;

/* JADX INFO: renamed from: cb.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3155c0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36944a;

    public /* synthetic */ C3155c0(int r1) {
            r0 = this;
            r0.f36944a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f36944a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r1
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r2 = (com.apple.mediaservices.amskit.webcontainers.WebClientContext) r2
            com.apple.mediaservices.amskit.bindings.Expected r0 = com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction.Companion.a(r1, r2)
            return r0
        Le:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.booleanValue()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
