package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.h f75261a;

    public /* synthetic */ N(com.android.billingclient.api.h r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f75261a = r1
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r3, android.os.IBinder r4) {
            r2 = this;
            java.lang.String r3 = "BillingClientTesting"
            java.lang.String r0 = "Billing Override Service connected."
            com.google.android.gms.internal.play_billing.C.g(r3, r0)
            com.android.billingclient.api.h r2 = r2.f75261a
            int r3 = com.google.android.gms.internal.play_billing.AbstractBinderC4784l.f54125f
            if (r4 != 0) goto Lf
            r3 = 0
            goto L23
        Lf:
            java.lang.String r3 = "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService"
            android.os.IInterface r0 = r4.queryLocalInterface(r3)
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.InterfaceC4792n
            if (r1 == 0) goto L1d
            r3 = r0
            com.google.android.gms.internal.play_billing.n r3 = (com.google.android.gms.internal.play_billing.InterfaceC4792n) r3
            goto L23
        L1d:
            com.google.android.gms.internal.play_billing.k r0 = new com.google.android.gms.internal.play_billing.k
            r0.<init>(r4, r3)
            r3 = r0
        L23:
            r2.f37719K = r3
            r3 = 2
            r2.f37718J = r3
            r3 = 26
            r2.Q(r3)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r2) {
            r1 = this;
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            r2 = 5
            java.lang.String r0 = "BillingClientTesting"
            android.util.Log.isLoggable(r0, r2)
            com.android.billingclient.api.h r1 = r1.f75261a
            r2 = 0
            r1.f37719K = r2
            r2 = 0
            r1.f37718J = r2
            return
    }
}
