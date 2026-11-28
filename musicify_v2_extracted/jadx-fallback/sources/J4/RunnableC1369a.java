package J4;

/* JADX INFO: renamed from: J4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1369a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8376b;

    public /* synthetic */ RunnableC1369a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8375a = r2
            r0.f8376b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f8375a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f8376b
            com.google.firebase.messaging.FirebaseMessaging r1 = (com.google.firebase.messaging.FirebaseMessaging) r1
            com.google.firebase.messaging.FirebaseMessaging.h(r1)
            return
        Ld:
            java.lang.Object r1 = r1.f8376b
            J4.d r1 = (J4.C1384d) r1
            android.content.Context r0 = r1.f8467a
            J4.d$a r1 = r1.f8470d
            r0.unregisterReceiver(r1)
            return
    }
}
