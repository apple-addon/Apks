package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.g.j f10619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f10620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.IBinder f10621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f10622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K4.g.i f10623e;

    public p(K4.g.i r1, K4.g.j r2, java.lang.String r3, android.os.IBinder r4, android.os.Bundle r5) {
            r0 = this;
            r0.<init>()
            r0.f10623e = r1
            r0.f10619a = r2
            r0.f10620b = r3
            r0.f10621c = r4
            r0.f10622d = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            K4.g$j r0 = r10.f10619a
            android.os.Messenger r0 = r0.f10603a
            android.os.IBinder r0 = r0.getBinder()
            K4.g$i r1 = r10.f10623e
            K4.g r2 = r1.f10602a
            F.a<android.os.IBinder, K4.g$c> r2 = r2.f10569e
            java.lang.Object r0 = r2.get(r0)
            K4.g$c r0 = (K4.g.c) r0
            java.lang.String r2 = r10.f10620b
            if (r0 != 0) goto L1e
            java.lang.String r10 = "addSubscription for callback that isn't registered id="
            C3.C0993k.g(r10, r2)
            return
        L1e:
            K4.g r1 = r1.f10602a
            r1.getClass()
            java.util.HashMap<java.lang.String, java.util.List<w2.b<android.os.IBinder, android.os.Bundle>>> r3 = r0.f10585f
            java.lang.Object r4 = r3.get(r2)
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L32
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L32:
            java.util.Iterator r5 = r4.iterator()
        L36:
            boolean r6 = r5.hasNext()
            android.os.IBinder r7 = r10.f10621c
            android.os.Bundle r8 = r10.f10622d
            if (r6 == 0) goto L55
            java.lang.Object r6 = r5.next()
            w2.b r6 = (p448w2.b) r6
            F r9 = r6.f80194a
            if (r7 != r9) goto L36
            S r6 = r6.f80195b
            android.os.Bundle r6 = (android.os.Bundle) r6
            boolean r6 = Ei.k0.e(r8, r6)
            if (r6 == 0) goto L36
            return
        L55:
            w2.b r10 = new w2.b
            r10.<init>(r7, r8)
            r4.add(r10)
            r3.put(r2, r4)
            r10 = 0
            r1.j(r2, r0, r8, r10)
            r1.f10570f = r0
            r1.h(r2, r8)
            r1.f10570f = r10
            return
    }
}
