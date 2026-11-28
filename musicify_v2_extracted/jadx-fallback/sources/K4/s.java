package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.g.j f10632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f10634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K4.g.i f10636e;

    public s(K4.g.i r1, K4.g.j r2, int r3, java.lang.String r4, int r5, android.os.Bundle r6) {
            r0 = this;
            r0.<init>()
            r0.f10636e = r1
            r0.f10632a = r2
            r0.f10633b = r3
            r0.f10634c = r4
            r0.f10635d = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            K4.g$j r5 = r10.f10632a
            android.os.Messenger r0 = r5.f10603a
            android.os.IBinder r6 = r0.getBinder()
            K4.g$i r7 = r10.f10636e
            K4.g r0 = r7.f10602a
            F.a<android.os.IBinder, K4.g$c> r0 = r0.f10569e
            r0.remove(r6)
            K4.g r8 = r7.f10602a
            java.util.ArrayList<K4.g$c> r0 = r8.f10568d
            java.util.Iterator r9 = r0.iterator()
        L19:
            boolean r0 = r9.hasNext()
            r1 = 0
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r9.next()
            K4.g$c r0 = (K4.g.c) r0
            int r2 = r0.f10582c
            int r3 = r10.f10633b
            if (r2 != r3) goto L19
            java.lang.String r2 = r10.f10634c
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L38
            int r2 = r10.f10635d
            if (r2 > 0) goto L48
        L38:
            r1 = r0
            K4.g$c r0 = new K4.g$c
            int r3 = r1.f10581b
            int r4 = r1.f10582c
            r2 = r1
            K4.g r1 = r7.f10602a
            java.lang.String r2 = r2.f10580a
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r0
        L48:
            r9.remove()
        L4b:
            if (r1 != 0) goto L5b
            K4.g$c r0 = new K4.g$c
            int r3 = r10.f10635d
            int r4 = r10.f10633b
            K4.g r1 = r7.f10602a
            java.lang.String r2 = r10.f10634c
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r0
        L5b:
            F.a<android.os.IBinder, K4.g$c> r10 = r8.f10569e
            r10.put(r6, r1)
            r10 = 0
            r6.linkToDeath(r1, r10)     // Catch: android.os.RemoteException -> L65
            return
        L65:
            java.lang.String r10 = "IBinder is already dead."
            C3.C1005x.g(r10)
            return
    }
}
