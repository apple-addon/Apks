package Re;

/* JADX INFO: renamed from: Re.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1995w extends Re.O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1093a f18170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.C1093a f18171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18172d;

    public C1995w(Re.R0 r1) {
            r0 = this;
            r0.<init>(r1)
            F.a r1 = new F.a
            r1.<init>()
            r0.f18171c = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f18170b = r1
            return
    }

    public final void m(long r7) {
            r6 = this;
            Re.F2 r0 = r6.i()
            r1 = 0
            Re.D2 r0 = r0.p(r1)
            F.a r1 = r6.f18170b
            java.util.Set r2 = r1.keySet()
            F.a$c r2 = (F.C1093a.c) r2
            java.util.Iterator r2 = r2.iterator()
        L15:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r1.get(r3)
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            long r4 = r7 - r4
            r6.p(r3, r4, r0)
            goto L15
        L31:
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L3e
            long r1 = r6.f18172d
            long r1 = r7 - r1
            r6.n(r1, r0)
        L3e:
            r6.q(r7)
            return
    }

    public final void n(long r3, Re.D2 r5) {
            r2 = this;
            if (r5 != 0) goto Le
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Not logging ad exposure. No active activity"
            Re.o0 r2 = r2.f17987H
            r2.b(r3)
            return
        Le:
            r0 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L24
            Re.m0 r2 = r2.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            Re.o0 r2 = r2.f17987H
            java.lang.String r4 = "Not logging ad exposure. Less than 1000 ms. exposure"
            r2.a(r3, r4)
            return
        L24:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "_xt"
            r0.putLong(r1, r3)
            r3 = 1
            Re.o4.z(r5, r0, r3)
            Re.I1 r2 = r2.h()
            java.lang.String r3 = "am"
            java.lang.String r4 = "_xa"
            r2.K(r3, r4, r0)
            return
    }

    public final void o(long r3, java.lang.String r5) {
            r2 = this;
            if (r5 == 0) goto L16
            int r0 = r5.length()
            if (r0 != 0) goto L9
            goto L16
        L9:
            Re.O0 r0 = r2.k()
            Re.a r1 = new Re.a
            r1.<init>(r2, r5, r3)
            r0.r(r1)
            return
        L16:
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Ad unit id must be a non-empty string"
            Re.o0 r2 = r2.f17991f
            r2.b(r3)
            return
    }

    public final void p(java.lang.String r3, long r4, Re.D2 r6) {
            r2 = this;
            if (r6 != 0) goto Le
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Not logging ad unit exposure. No active activity"
            Re.o0 r2 = r2.f17987H
            r2.b(r3)
            return
        Le:
            r0 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L24
            Re.m0 r2 = r2.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r4)
            Re.o0 r2 = r2.f17987H
            java.lang.String r4 = "Not logging ad unit exposure. Less than 1000 ms. exposure"
            r2.a(r3, r4)
            return
        L24:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "_ai"
            r0.putString(r1, r3)
            java.lang.String r3 = "_xt"
            r0.putLong(r3, r4)
            r3 = 1
            Re.o4.z(r6, r0, r3)
            Re.I1 r2 = r2.h()
            java.lang.String r3 = "am"
            java.lang.String r4 = "_xu"
            r2.K(r3, r4, r0)
            return
    }

    public final void q(long r5) {
            r4 = this;
            F.a r0 = r4.f18170b
            java.util.Set r1 = r0.keySet()
            F.a$c r1 = (F.C1093a.c) r1
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r0.put(r2, r3)
            goto Lc
        L20:
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L28
            r4.f18172d = r5
        L28:
            return
    }

    public final void r(long r3, java.lang.String r5) {
            r2 = this;
            if (r5 == 0) goto L16
            int r0 = r5.length()
            if (r0 != 0) goto L9
            goto L16
        L9:
            Re.O0 r0 = r2.k()
            Re.N r1 = new Re.N
            r1.<init>(r2, r5, r3)
            r0.r(r1)
            return
        L16:
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Ad unit id must be a non-empty string"
            Re.o0 r2 = r2.f17991f
            r2.b(r3)
            return
    }
}
