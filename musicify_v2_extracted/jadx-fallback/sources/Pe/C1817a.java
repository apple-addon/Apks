package Pe;

/* JADX INFO: renamed from: Pe.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1817a extends p227ke.f<ke.a.d.c> {
    public final Ve.F e(E5.b r15) {
            r14 = this;
            com.google.android.gms.location.LocationRequest r1 = new com.google.android.gms.location.LocationRequest
            r1.<init>()
            r13 = 1
            r1.f54201j = r13
            r0 = 102(0x66, float:1.43E-43)
            r1.f54193a = r0
            r2 = 0
            r1.f54194b = r2
            boolean r0 = r1.f54196d
            if (r0 != 0) goto L1b
            double r4 = (double) r2
            r6 = 4618441417868443648(0x4018000000000000, double:6.0)
            double r4 = r4 / r6
            long r4 = (long) r4
            r1.f54195c = r4
        L1b:
            r1.f54196d = r13
            r1.f54195c = r2
            long r4 = android.os.SystemClock.elapsedRealtime()
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r8 = r6 - r4
            r10 = 30000(0x7530, double:1.4822E-319)
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 <= 0) goto L33
        L30:
            r1.f54197e = r6
            goto L36
        L33:
            long r6 = r10 + r4
            goto L30
        L36:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 >= 0) goto L3c
            r1.f54197e = r2
        L3c:
            Le.q r0 = new Le.q
            java.util.List<ne.c> r2 = Le.q.f11703x
            r10 = 0
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0.f11712j = r13
            com.google.android.gms.location.LocationRequest r1 = r0.f11704a
            long r2 = r1.f54194b
            long r4 = r1.f54200h
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 >= 0) goto L5d
            r4 = r2
        L5d:
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L9c
            r1 = 10000(0x2710, double:4.9407E-320)
            r0.l = r1
            Pe.e r1 = new Pe.e
            r1.<init>(r14, r15, r0)
            le.p$a r0 = p245le.AbstractC5411p.a()
            r0.f64446a = r1
            je.d r1 = Pe.C.f15401b
            je.d[] r1 = new p206je.C5157d[]{r1}
            r0.f64448c = r1
            r1 = 2415(0x96f, float:3.384E-42)
            r0.f64449d = r1
            le.P r0 = r0.a()
            r1 = 0
            Ve.F r14 = r14.d(r1, r0)
            if (r15 == 0) goto L9b
            Ve.l r0 = new Ve.l
            r0.<init>(r15)
            Ck.q0 r15 = new Ck.q0
            r15.<init>(r0)
            r14.getClass()
            Ve.E r1 = Ve.m.f24188a
            r14.i(r1, r15)
            Ve.F r14 = r0.f24187a
        L9b:
            return r14
        L9c:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            long r2 = r1.f54194b
            long r0 = r1.f54200h
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r15 >= 0) goto La7
            r0 = r2
        La7:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r4 = 120(0x78, float:1.68E-43)
            r15.<init>(r4)
            java.lang.String r4 = "could not set max age when location batching is requested, interval="
            r15.append(r4)
            r15.append(r2)
            java.lang.String r2 = "maxWaitTime="
            r15.append(r2)
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
    }

    public final void f(Pe.g r3) {
            r2 = this;
            java.lang.Class<Pe.b> r0 = Pe.AbstractC1818b.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "Listener type must not be empty"
            p283ne.C5538m.f(r0, r1)
            le.h$a r1 = new le.h$a
            r1.<init>(r3, r0)
            r3 = 0
            Ve.F r2 = r2.c(r1, r3)
            le.Q r3 = new le.Q
            r3.<init>()
            r2.getClass()
            Ve.E r0 = Ve.m.f24188a
            r2.h(r0, r3)
            return
    }
}
