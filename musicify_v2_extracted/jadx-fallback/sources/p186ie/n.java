package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f59810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f59811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f59812d;

    public /* synthetic */ n(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f59809a = r4
            r0.f59810b = r1
            r0.f59811c = r2
            r0.f59812d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f59809a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f59811c
            s6.b r0 = (p377s6.C6258b) r0
            java.lang.Object r1 = r5.f59812d
            s6.c r1 = (p377s6.InterfaceC6259c) r1
            java.lang.Object r5 = r5.f59810b
            com.android.billingclient.api.h r5 = (com.android.billingclient.api.h) r5
            com.android.billingclient.api.h.L(r5, r0, r1)
            return
        L15:
            java.lang.Object r0 = r5.f59811c
            ie.a r0 = (p186ie.C5063a) r0
            java.lang.String r1 = "google.message_id"
            android.content.Intent r2 = r0.f59787a
            java.lang.String r1 = r2.getStringExtra(r1)
            if (r1 != 0) goto L29
            java.lang.String r1 = "message_id"
            java.lang.String r1 = r2.getStringExtra(r1)
        L29:
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            r2 = 0
            if (r1 == 0) goto L35
            Ve.F r0 = Ve.n.e(r2)
            goto L8d
        L35:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r3 = "google.message_id"
            android.content.Intent r4 = r0.f59787a
            java.lang.String r3 = r4.getStringExtra(r3)
            if (r3 != 0) goto L4a
            java.lang.String r3 = "message_id"
            java.lang.String r3 = r4.getStringExtra(r3)
        L4a:
            java.lang.String r4 = "google.message_id"
            r1.putString(r4, r3)
            android.content.Intent r0 = r0.f59787a
            java.lang.String r3 = "google.product_id"
            boolean r4 = r0.hasExtra(r3)
            if (r4 == 0) goto L62
            r2 = 0
            int r0 = r0.getIntExtra(r3, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L62:
            if (r2 == 0) goto L6d
            java.lang.String r0 = "google.product_id"
            int r2 = r2.intValue()
            r1.putInt(r0, r2)
        L6d:
            java.lang.String r0 = "supports_message_handled"
            r2 = 1
            r1.putBoolean(r0, r2)
            java.lang.Object r0 = r5.f59810b
            android.content.Context r0 = (android.content.Context) r0
            ie.z r0 = p186ie.z.a(r0)
            ie.v r2 = new ie.v
            monitor-enter(r0)
            int r3 = r0.f59839d     // Catch: java.lang.Throwable -> L9d
            int r4 = r3 + 1
            r0.f59839d = r4     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r0)
            r4 = 2
            r2.<init>(r3, r4, r1)
            Ve.F r0 = r0.b(r2)
        L8d:
            ie.m r1 = p186ie.m.f59808a
            Hi.K r2 = new Hi.K
            java.lang.Object r5 = r5.f59812d
            java.util.concurrent.CountDownLatch r5 = (java.util.concurrent.CountDownLatch) r5
            r3 = 3
            r2.<init>(r5, r3)
            r0.c(r1, r2)
            return
        L9d:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9d
            throw r5
    }
}
