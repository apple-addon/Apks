package Bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1235a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f1235a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f1235a
            switch(r0) {
                case 0: goto L16;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            com.apple.mediaservices.amskit.bindings.Session r1 = (com.apple.mediaservices.amskit.bindings.Session) r1
            com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider r0 = com.apple.mediaservices.amskit.AMSKit.k(r1)
            return r0
        Lc:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            int r0 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L16:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl) r1
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion.b(r1)
            return r0
    }
}
