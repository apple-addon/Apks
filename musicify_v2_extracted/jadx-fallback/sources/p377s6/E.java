package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends com.google.android.gms.internal.play_billing.AbstractBinderC4748c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p377s6.D f75239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Boolean f75240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f75241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.b f75242i;

    public E(com.android.billingclient.api.b r1, p377s6.D r2, java.lang.Boolean r3, int r4) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f75242i = r1
            java.lang.String r1 = "com.android.vending.billing.IInAppBillingInitializeCallback"
            r0.<init>(r1)
            r0.f75239f = r2
            r0.f75240g = r3
            r0.f75241h = r4
            return
    }

    public final void j1(p377s6.D r3, com.android.billingclient.api.d r4, com.google.android.gms.internal.play_billing.A2 r5, boolean r6, java.lang.String r7, int r8) {
            r2 = this;
            r0 = 0
            com.android.billingclient.api.b r2 = r2.f75242i
            r2.E(r0)
            r1 = r7
            r7 = r6
            r6 = r1
            r3.b(r4, r5, r6, r7, r8)
            r3.d(r4)
            return
    }
}
