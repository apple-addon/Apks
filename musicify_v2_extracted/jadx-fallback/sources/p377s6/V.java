package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V extends com.google.android.gms.internal.play_billing.AbstractBinderC4740a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p377s6.InterfaceC6262f f75268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p377s6.T f75269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f75270h;

    public V(p377s6.InterfaceC6262f r2, p377s6.T r3, int r4) {
            r1 = this;
            java.lang.String r0 = "com.android.vending.billing.IInAppBillingDelegateToBackendCallback"
            r1.<init>(r0)
            r1.f75268f = r2
            r1.f75269g = r3
            r1.f75270h = r4
            return
    }

    public final void j1(com.android.billingclient.api.d r4) {
            r3 = this;
            s6.f r0 = r3.f75268f
            if (r0 != 0) goto L14
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzaR
            s6.Q r1 = p377s6.Q.zza
            int r1 = r1.e()
            int r2 = r3.f75270h
            s6.T r3 = r3.f75269g
            Ji.e.j(r0, r4, r3, r1, r2)
            return
        L14:
            r3 = 0
            r0.onBillingConfigResponse(r4, r3)
            return
    }
}
