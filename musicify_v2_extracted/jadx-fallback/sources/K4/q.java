package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.g.j f10624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f10625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.IBinder f10626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K4.g.i f10627d;

    public q(K4.g.i r1, K4.g.j r2, java.lang.String r3, android.os.IBinder r4) {
            r0 = this;
            r0.<init>()
            r0.f10627d = r1
            r0.f10624a = r2
            r0.f10625b = r3
            r0.f10626c = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            K4.g$j r0 = r10.f10624a
            android.os.Messenger r0 = r0.f10603a
            android.os.IBinder r0 = r0.getBinder()
            K4.g$i r1 = r10.f10627d
            K4.g r2 = r1.f10602a
            F.a<android.os.IBinder, K4.g$c> r2 = r2.f10569e
            java.lang.Object r0 = r2.get(r0)
            K4.g$c r0 = (K4.g.c) r0
            java.lang.String r2 = r10.f10625b
            if (r0 != 0) goto L1e
            java.lang.String r10 = "removeSubscription for callback that isn't registered id="
            C3.C0993k.g(r10, r2)
            return
        L1e:
            K4.g r1 = r1.f10602a
            r1.getClass()
            java.util.HashMap<java.lang.String, java.util.List<w2.b<android.os.IBinder, android.os.Bundle>>> r3 = r0.f10585f
            android.os.IBinder r10 = r10.f10626c
            r4 = 0
            r5 = 1
            r6 = 0
            if (r10 != 0) goto L3d
            java.lang.Object r10 = r3.remove(r2)     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L33
            r4 = r5
        L33:
            r1.f10570f = r0
            r1.i(r2)
            r1.f10570f = r6
            goto L68
        L3b:
            r10 = move-exception
            goto L81
        L3d:
            java.lang.Object r7 = r3.get(r2)     // Catch: java.lang.Throwable -> L3b
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L3b
            if (r7 == 0) goto L33
            java.util.Iterator r8 = r7.iterator()     // Catch: java.lang.Throwable -> L3b
        L49:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L5e
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L3b
            w2.b r9 = (p448w2.b) r9     // Catch: java.lang.Throwable -> L3b
            F r9 = r9.f80194a     // Catch: java.lang.Throwable -> L3b
            if (r10 != r9) goto L49
            r8.remove()     // Catch: java.lang.Throwable -> L3b
            r4 = r5
            goto L49
        L5e:
            boolean r10 = r7.isEmpty()     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L33
            r3.remove(r2)     // Catch: java.lang.Throwable -> L3b
            goto L33
        L68:
            if (r4 != 0) goto L80
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "removeSubscription called for "
            r10.<init>(r0)
            r10.append(r2)
            java.lang.String r0 = " which is not subscribed"
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            C3.C1005x.g(r10)
        L80:
            return
        L81:
            r1.f10570f = r0
            r1.i(r2)
            r1.f10570f = r6
            throw r10
    }
}
