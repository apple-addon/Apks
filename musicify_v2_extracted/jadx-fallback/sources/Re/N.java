package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.C1995w f17482c;

    public N(Re.C1995w r1, java.lang.String r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f17480a = r2
            r0.f17481b = r3
            r0.f17482c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            Re.w r0 = r10.f17482c
            r0.g()
            java.lang.String r1 = r10.f17480a
            p283ne.C5538m.e(r1)
            F.a r2 = r0.f18171c
            java.lang.Object r3 = r2.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L75
            Re.F2 r4 = r0.i()
            r5 = 0
            Re.D2 r4 = r4.p(r5)
            int r3 = r3.intValue()
            int r3 = r3 + (-1)
            if (r3 != 0) goto L6d
            r2.remove(r1)
            F.a r3 = r0.f18170b
            java.lang.Object r5 = r3.get(r1)
            java.lang.Long r5 = (java.lang.Long) r5
            long r6 = r10.f17481b
            if (r5 != 0) goto L40
            Re.m0 r10 = r0.j()
            java.lang.String r1 = "First ad unit exposure time was never set"
            Re.o0 r10 = r10.f17991f
            r10.b(r1)
            goto L4c
        L40:
            long r8 = r5.longValue()
            long r8 = r6 - r8
            r3.remove(r1)
            r0.p(r1, r8, r4)
        L4c:
            boolean r10 = r2.isEmpty()
            if (r10 == 0) goto L6c
            long r1 = r0.f18172d
            r8 = 0
            int r10 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r10 != 0) goto L66
            Re.m0 r10 = r0.j()
            java.lang.String r0 = "First ad exposure time was never set"
            Re.o0 r10 = r10.f17991f
            r10.b(r0)
            return
        L66:
            long r6 = r6 - r1
            r0.n(r6, r4)
            r0.f18172d = r8
        L6c:
            return
        L6d:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r10)
            return
        L75:
            Re.m0 r10 = r0.j()
            java.lang.String r0 = "Call to endAdUnitExposure for unknown ad unit id"
            Re.o0 r10 = r10.f17991f
            r10.a(r1, r0)
            return
    }
}
