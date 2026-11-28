package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X1 implements Zf.l<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.O3 f17672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17673b;

    public X1(Re.I1 r1, Re.O3 r2) {
            r0 = this;
            r0.<init>()
            r0.f17672a = r2
            r0.f17673b = r1
            return
    }

    @Override // Zf.l
    public final void a(java.lang.Throwable r9) {
            r8 = this;
            Re.I1 r0 = r8.f17673b
            r0.g()
            r1 = 0
            r0.f17431j = r1
            Re.R0 r2 = r0.f18141a
            Re.j r3 = r2.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17345Y0
            r5 = 0
            boolean r3 = r3.r(r5, r4)
            r4 = 2
            r6 = 1
            if (r3 == 0) goto L56
            java.lang.String r3 = r9.getMessage()
            r0.f17415H = r1
            if (r3 == 0) goto L56
            boolean r1 = r9 instanceof java.lang.IllegalStateException
            if (r1 != 0) goto L4a
            java.lang.String r1 = "garbage collected"
            boolean r1 = r3.contains(r1)
            if (r1 != 0) goto L4a
            java.lang.Class r1 = r9.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r7 = "ServiceUnavailableException"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L3c
            goto L4a
        L3c:
            boolean r1 = r9 instanceof java.lang.SecurityException
            if (r1 == 0) goto L56
            java.lang.String r1 = "READ_DEVICE_CONFIG"
            boolean r1 = r3.endsWith(r1)
            if (r1 != 0) goto L56
            r1 = 3
            goto L57
        L4a:
            java.lang.String r1 = "Background"
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L54
            r0.f17415H = r6
        L54:
            r1 = r6
            goto L57
        L56:
            r1 = r4
        L57:
            int r1 = r1 - r6
            Re.O3 r3 = r8.f17672a
            if (r1 == 0) goto Lff
            if (r1 == r6) goto L81
            if (r1 == r4) goto L61
            return
        L61:
            Re.m0 r1 = r0.j()
            Re.b0 r2 = r2.o()
            java.lang.String r2 = r2.p()
            Re.n0 r2 = Re.C1947m0.m(r2)
            Re.o0 r1 = r1.f17991f
            java.lang.String r3 = "registerTriggerAsync failed. Dropping URI. App ID, Throwable"
            r1.c(r3, r2, r9)
            r8.b()
            r0.f17432k = r6
            r0.H()
            return
        L81:
            java.util.PriorityQueue r8 = r0.C()
            r8.add(r3)
            int r8 = r0.f17432k
            Re.S<java.lang.Integer> r1 = Re.I.f17403u0
            java.lang.Object r1 = r1.a(r5)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r8 <= r1) goto Lba
            r0.f17432k = r6
            Re.m0 r8 = r0.j()
            Re.b0 r0 = r2.o()
            java.lang.String r0 = r0.p()
            Re.n0 r0 = Re.C1947m0.m(r0)
            java.lang.String r9 = r9.toString()
            Re.n0 r9 = Re.C1947m0.m(r9)
            Re.o0 r8 = r8.f17994j
            java.lang.String r1 = "registerTriggerAsync failed. May try later. App ID, throwable"
            r8.c(r1, r0, r9)
            return
        Lba:
            Re.m0 r8 = r0.j()
            Re.b0 r1 = r2.o()
            java.lang.String r1 = r1.p()
            Re.n0 r1 = Re.C1947m0.m(r1)
            int r3 = r0.f17432k
            java.lang.String r3 = java.lang.String.valueOf(r3)
            Re.n0 r3 = Re.C1947m0.m(r3)
            java.lang.String r9 = r9.toString()
            Re.n0 r9 = Re.C1947m0.m(r9)
            Re.o0 r8 = r8.f17994j
            java.lang.String r4 = "registerTriggerAsync failed. App ID, delay in seconds, throwable"
            r8.d(r4, r1, r3, r9)
            int r8 = r0.f17432k
            Re.a2 r9 = r0.l
            if (r9 != 0) goto Lf0
            Re.a2 r9 = new Re.a2
            r9.<init>(r0, r2)
            r0.l = r9
        Lf0:
            Re.a2 r9 = r0.l
            long r1 = (long) r8
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            r9.b(r1)
            int r8 = r0.f17432k
            int r8 = r8 << r6
            r0.f17432k = r8
            return
        Lff:
            Re.m0 r8 = r0.j()
            Re.b0 r1 = r2.o()
            java.lang.String r1 = r1.p()
            Re.n0 r1 = Re.C1947m0.m(r1)
            java.lang.String r9 = r9.toString()
            Re.n0 r9 = Re.C1947m0.m(r9)
            Re.o0 r8 = r8.f17994j
            java.lang.String r2 = "registerTriggerAsync failed with retriable error. Will try later. App ID, throwable"
            r8.c(r2, r1, r9)
            r0.f17432k = r6
            java.util.PriorityQueue r8 = r0.C()
            r8.add(r3)
            return
    }

    public final void b() {
            r6 = this;
            Re.I1 r0 = r6.f17673b
            Re.x0 r1 = r0.d()
            android.util.SparseArray r1 = r1.r()
            Re.O3 r6 = r6.f17672a
            int r2 = r6.f17506c
            long r3 = r6.f17505b
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            r1.put(r2, r6)
            Re.x0 r6 = r0.d()
            int r0 = r1.size()
            int[] r0 = new int[r0]
            int r2 = r1.size()
            long[] r2 = new long[r2]
            r3 = 0
        L28:
            int r4 = r1.size()
            if (r3 >= r4) goto L43
            int r4 = r1.keyAt(r3)
            r0[r3] = r4
            java.lang.Object r4 = r1.valueAt(r3)
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            r2[r3] = r4
            int r3 = r3 + 1
            goto L28
        L43:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r3 = "uriSources"
            r1.putIntArray(r3, r0)
            java.lang.String r0 = "uriTimestamps"
            r1.putLongArray(r0, r2)
            Re.z0 r6 = r6.f18185L
            r6.b(r1)
            return
    }

    @Override // Zf.l
    public final void onSuccess(java.lang.Object r3) {
            r2 = this;
            Re.I1 r3 = r2.f17673b
            r3.g()
            r2.b()
            r0 = 0
            r3.f17431j = r0
            r0 = 1
            r3.f17432k = r0
            Re.m0 r0 = r3.j()
            Re.O3 r2 = r2.f17672a
            java.lang.String r2 = r2.f17504a
            Re.o0 r0 = r0.f17997y
            java.lang.String r1 = "Successfully registered trigger URI"
            r0.a(r2, r1)
            r3.H()
            return
    }
}
