package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ed.h f75267b;

    public final void a(com.google.android.gms.internal.play_billing.X2 r6) {
            r5 = this;
            boolean r0 = r5.f75266a
            r1 = 5
            java.lang.String r2 = "BillingLogger"
            if (r0 == 0) goto Ld
            int r5 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r2, r1)
            return
        Ld:
            Ed.h r5 = r5.f75267b     // Catch: java.lang.Throwable -> L23
            Ed.a r0 = new Ed.a     // Catch: java.lang.Throwable -> L23
            Ed.e r3 = Ed.e.DEFAULT     // Catch: java.lang.Throwable -> L23
            r4 = 0
            r0.<init>(r4, r6, r3, r4)     // Catch: java.lang.Throwable -> L23
            Hd.x r5 = (Hd.x) r5     // Catch: java.lang.Throwable -> L23
            Hd.w r6 = new Hd.w     // Catch: java.lang.Throwable -> L23
            r3 = 0
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L23
            r5.a(r0, r6)     // Catch: java.lang.Throwable -> L23
            return
        L23:
            int r5 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r2, r1)
            return
    }
}
