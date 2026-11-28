package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f8365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8367d;

    public /* synthetic */ Z1(J4.C1377b2 r2, J4.C1452q2.e r3, java.lang.String r4) {
            r1 = this;
            r0 = 0
            r1.f8364a = r0
            r1.<init>()
            r1.f8366c = r2
            r1.f8367d = r3
            r1.f8365b = r4
            return
    }

    public /* synthetic */ Z1(androidx.car.app.IOnDoneCallback r2, java.lang.String r3, androidx.car.app.utils.RemoteUtils.a r4) {
            r1 = this;
            r0 = 1
            r1.f8364a = r0
            r1.<init>()
            r1.f8366c = r2
            r1.f8365b = r3
            r1.f8367d = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8364a
            switch(r0) {
                case 0: goto L28;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8366c
            androidx.car.app.IOnDoneCallback r0 = (androidx.car.app.IOnDoneCallback) r0
            java.lang.String r1 = r2.f8365b
            java.lang.Object r2 = r2.f8367d
            androidx.car.app.utils.RemoteUtils$a r2 = (androidx.car.app.utils.RemoteUtils.a) r2
            java.lang.Object r2 = r2.a()     // Catch: A.f -> L17 java.lang.RuntimeException -> L19
            androidx.car.app.utils.RemoteUtils.f(r0, r1, r2)     // Catch: A.f -> L17 java.lang.RuntimeException -> L19
            goto L1e
        L17:
            r2 = move-exception
            goto L1b
        L19:
            r2 = move-exception
            goto L1f
        L1b:
            androidx.car.app.utils.RemoteUtils.e(r0, r2, r1)
        L1e:
            return
        L1f:
            androidx.car.app.utils.RemoteUtils.e(r0, r2, r1)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        L28:
            java.lang.Object r0 = r2.f8366c
            J4.b2 r0 = (J4.C1377b2) r0
            java.lang.Object r1 = r2.f8367d
            J4.q2$e r1 = (J4.C1452q2.e) r1
            java.lang.String r2 = r2.f8365b
            r0.I(r1, r2)
            return
    }
}
