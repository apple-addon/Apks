package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p448w2.a f75256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f75257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.h f75258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75259d;

    public L(com.android.billingclient.api.h r1, int r2, p448w2.a r3, java.lang.Runnable r4) {
            r0 = this;
            r0.<init>()
            r0.f75259d = r2
            r0.f75256a = r3
            r0.f75257b = r4
            java.util.Objects.requireNonNull(r1)
            r0.f75258c = r1
            return
    }

    public final void a(java.lang.Throwable r5) {
            r4 = this;
            boolean r5 = r5 instanceof java.util.concurrent.TimeoutException
            r0 = 28
            java.lang.String r1 = "BillingClientTesting"
            com.android.billingclient.api.h r2 = r4.f75258c
            if (r5 == 0) goto L15
            com.google.android.gms.internal.play_billing.A2 r5 = com.google.android.gms.internal.play_billing.A2.zzaX
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37727F
            r2.P(r0, r3, r5)
            com.google.android.gms.internal.play_billing.C.h(r1)
            goto L1f
        L15:
            com.google.android.gms.internal.play_billing.A2 r5 = com.google.android.gms.internal.play_billing.A2.zzaQ
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37727F
            r2.P(r0, r3, r5)
            com.google.android.gms.internal.play_billing.C.h(r1)
        L1f:
            java.lang.Runnable r4 = r4.f75257b
            r4.run()
            return
    }
}
