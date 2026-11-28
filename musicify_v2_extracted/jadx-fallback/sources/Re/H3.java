package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.G3 f17294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.B3 f17295d;

    public H3(Re.B3 r3) {
            r2 = this;
            r2.<init>()
            r2.f17295d = r3
            Re.G3 r0 = new Re.G3
            Re.R0 r1 = r3.f18141a
            r0.<init>(r2, r1)
            r2.f17294c = r0
            Re.R0 r3 = r3.f18141a
            se.a r3 = r3.f17572H
            r3.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2.f17292a = r0
            r2.f17293b = r0
            return
    }

    public final boolean a(long r7, boolean r9, boolean r10) {
            r6 = this;
            Re.B3 r0 = r6.f17295d
            r0.g()
            r0.n()
            Re.R0 r1 = r0.f18141a
            boolean r2 = r1.i()
            if (r2 == 0) goto L22
            Re.x0 r2 = r0.d()
            se.a r3 = r1.f17572H
            r3.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            Re.y0 r2 = r2.f18187Q
            r2.b(r3)
        L22:
            long r2 = r6.f17292a
            long r2 = r7 - r2
            if (r9 != 0) goto L3f
            r4 = 1000(0x3e8, double:4.94E-321)
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 >= 0) goto L3f
            Re.m0 r6 = r0.j()
            java.lang.Long r7 = java.lang.Long.valueOf(r2)
            Re.o0 r6 = r6.f17987H
            java.lang.String r8 = "Screen exposed for less than 1000 ms. Event not sent. time"
            r6.a(r7, r8)
            r6 = 0
            return r6
        L3f:
            if (r10 != 0) goto L47
            long r2 = r6.f17293b
            long r2 = r7 - r2
            r6.f17293b = r7
        L47:
            Re.m0 r9 = r0.j()
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            Re.o0 r9 = r9.f17987H
            java.lang.String r5 = "Recording user engagement, ms"
            r9.a(r4, r5)
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r4 = "_et"
            r9.putLong(r4, r2)
            Re.j r1 = r1.f17595g
            boolean r1 = r1.t()
            r2 = 1
            r1 = r1 ^ r2
            Re.F2 r3 = r0.i()
            Re.D2 r1 = r3.p(r1)
            Re.o4.z(r1, r9, r2)
            if (r10 != 0) goto L80
            Re.I1 r10 = r0.h()
            java.lang.String r0 = "auto"
            java.lang.String r1 = "_e"
            r10.K(r0, r1, r9)
        L80:
            r6.f17292a = r7
            Re.G3 r6 = r6.f17294c
            r6.a()
            Re.S<java.lang.Long> r7 = Re.I.f17390o0
            r8 = 0
            java.lang.Object r7 = r7.a(r8)
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            r6.b(r7)
            return r2
    }
}
