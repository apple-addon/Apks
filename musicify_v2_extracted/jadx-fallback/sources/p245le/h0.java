package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map f64428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f64429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Bundle f64430c;

    public h0() {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>()
            java.util.Map r0 = java.util.Collections.synchronizedMap(r0)
            r1.f64428a = r0
            r0 = 0
            r1.f64429b = r0
            return
    }

    public final void a(p245le.C5413s r4) {
            r3 = this;
            java.util.Map r0 = r3.f64428a
            java.lang.String r1 = "ConnectionlessLifecycleHelper"
            boolean r2 = r0.containsKey(r1)
            if (r2 != 0) goto L23
            r0.put(r1, r4)
            int r0 = r3.f64429b
            if (r0 <= 0) goto L22
            Ie.k r0 = new Ie.k
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            N5.x r1 = new N5.x
            r1.<init>(r3, r4)
            r0.post(r1)
        L22:
            return
        L23:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            int r4 = r1.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r4 = r4 + 59
            r0.<init>(r4)
            java.lang.String r4 = "LifecycleCallback with tag ConnectionlessLifecycleHelper already added to this fragment."
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
    }

    public final void b(android.os.Bundle r3) {
            r2 = this;
            r0 = 1
            r2.f64429b = r0
            r2.f64430c = r3
            java.util.Map r2 = r2.f64428a
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            le.f r1 = (p245le.C5401f) r1
            if (r3 == 0) goto L2e
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            android.os.Bundle r0 = r3.getBundle(r0)
            goto L2f
        L2e:
            r0 = 0
        L2f:
            r1.c(r0)
            goto Lf
        L33:
            return
    }

    public final void c(android.os.Bundle r4) {
            r3 = this;
            if (r4 != 0) goto L3
            goto L31
        L3:
            java.util.Map r3 = r3.f64428a
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.Object r2 = r0.getValue()
            le.f r2 = (p245le.C5401f) r2
            r2.e(r1)
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r4.putBundle(r0, r1)
            goto Ld
        L31:
            return
    }
}
