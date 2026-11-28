package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f18144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.Q1 f18146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.BitSet f18147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.BitSet f18148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.C1093a f18149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.C1093a f18150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Re.s4 f18151h;

    public u4() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public u4(Re.s4 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f18151h = r1
            r0.f18144a = r2
            r1 = 1
            r0.f18145b = r1
            java.util.BitSet r1 = new java.util.BitSet
            r1.<init>()
            r0.f18147d = r1
            java.util.BitSet r1 = new java.util.BitSet
            r1.<init>()
            r0.f18148e = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f18149f = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f18150g = r1
            return
    }

    public u4(Re.s4 r1, java.lang.String r2, com.google.android.gms.internal.measurement.Q1 r3, java.util.BitSet r4, java.util.BitSet r5, F.C1093a r6, F.C1093a r7) {
            r0 = this;
            r0.<init>()
            r0.f18151h = r1
            r0.f18144a = r2
            r0.f18147d = r4
            r0.f18148e = r5
            r0.f18149f = r6
            F.a r1 = new F.a
            r1.<init>()
            r0.f18150g = r1
            java.util.Set r1 = r7.keySet()
            F.a$c r1 = (F.C1093a.c) r1
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r5 = r7.get(r2)
            java.lang.Long r5 = (java.lang.Long) r5
            r4.add(r5)
            F.a r5 = r0.f18150g
            r5.put(r2, r4)
            goto L1e
        L3e:
            r1 = 0
            r0.f18145b = r1
            r0.f18146c = r3
            return
    }

    public final void a(Re.AbstractC1901d r10) {
            r9 = this;
            int r0 = r10.a()
            java.lang.Boolean r1 = r10.f17792c
            if (r1 == 0) goto L11
            java.util.BitSet r2 = r9.f18148e
            boolean r1 = r1.booleanValue()
            r2.set(r0, r1)
        L11:
            java.lang.Boolean r1 = r10.f17793d
            if (r1 == 0) goto L1e
            java.util.BitSet r2 = r9.f18147d
            boolean r1 = r1.booleanValue()
            r2.set(r0, r1)
        L1e:
            java.lang.Long r1 = r10.f17794e
            r2 = 1000(0x3e8, double:4.94E-321)
            if (r1 == 0) goto L4c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            F.a r4 = r9.f18149f
            java.lang.Object r1 = r4.get(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            java.lang.Long r5 = r10.f17794e
            long r5 = r5.longValue()
            long r5 = r5 / r2
            if (r1 == 0) goto L41
            long r7 = r1.longValue()
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 <= 0) goto L4c
        L41:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r4.put(r1, r5)
        L4c:
            java.lang.Long r1 = r10.f17795f
            if (r1 == 0) goto Lc3
            F.a r1 = r9.f18150g
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r1.get(r4)
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L6a
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r0, r4)
        L6a:
            boolean r0 = r10.g()
            if (r0 == 0) goto L73
            r4.clear()
        L73:
            com.google.android.gms.internal.measurement.Z4.a()
            java.lang.String r0 = r9.f18144a
            Re.s4 r9 = r9.f18151h
            Re.R0 r1 = r9.f18141a
            Re.j r1 = r1.f17595g
            Re.S<java.lang.Boolean> r5 = Re.I.f17303D0
            boolean r1 = r1.r(r0, r5)
            if (r1 == 0) goto L8f
            boolean r1 = r10.f()
            if (r1 == 0) goto L8f
            r4.clear()
        L8f:
            com.google.android.gms.internal.measurement.Z4.a()
            Re.R0 r9 = r9.f18141a
            Re.j r9 = r9.f17595g
            boolean r9 = r9.r(r0, r5)
            if (r9 == 0) goto Lb5
            java.lang.Long r9 = r10.f17795f
            long r9 = r9.longValue()
            long r9 = r9 / r2
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            boolean r0 = r4.contains(r0)
            if (r0 != 0) goto Lc3
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            r4.add(r9)
            return
        Lb5:
            java.lang.Long r9 = r10.f17795f
            long r9 = r9.longValue()
            long r9 = r9 / r2
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            r4.add(r9)
        Lc3:
            return
    }
}
