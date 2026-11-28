package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends I3.AbstractC1278a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f7170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f7171k;
    public final p509z3.M[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.lang.Object[] f7172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Object, java.lang.Integer> f7173n;

    public v0(java.util.ArrayList r7, R3.L r8) {
            r6 = this;
            int r0 = r7.size()
            z3.M[] r0 = new p509z3.M[r0]
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = r2
        Lc:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L22
            java.lang.Object r4 = r1.next()
            I3.g0 r4 = (I3.g0) r4
            int r5 = r3 + 1
            z3.M r4 = r4.a()
            r0[r3] = r4
            r3 = r5
            goto Lc
        L22:
            int r1 = r7.size()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r7.next()
            I3.g0 r3 = (I3.g0) r3
            int r4 = r2 + 1
            java.lang.Object r3 = r3.getUid()
            r1[r2] = r3
            r2 = r4
            goto L2c
        L42:
            r6.<init>(r0, r1, r8)
            return
    }

    public v0(p509z3.M[] r8, java.lang.Object[] r9, R3.L r10) {
            r7 = this;
            r7.<init>(r10)
            int r10 = r8.length
            r7.l = r8
            int[] r0 = new int[r10]
            r7.f7170j = r0
            int[] r10 = new int[r10]
            r7.f7171k = r10
            r7.f7172m = r9
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            r7.f7173n = r10
            int r10 = r8.length
            r0 = 0
            r1 = r0
            r2 = r1
            r3 = r2
        L1c:
            if (r0 >= r10) goto L4b
            r4 = r8[r0]
            z3.M[] r5 = r7.l
            r5[r3] = r4
            int[] r5 = r7.f7171k
            r5[r3] = r1
            int[] r5 = r7.f7170j
            r5[r3] = r2
            int r4 = r4.o()
            int r1 = r1 + r4
            z3.M[] r4 = r7.l
            r4 = r4[r3]
            int r4 = r4.h()
            int r2 = r2 + r4
            java.util.HashMap<java.lang.Object, java.lang.Integer> r4 = r7.f7173n
            r5 = r9[r3]
            int r6 = r3 + 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.put(r5, r3)
            int r0 = r0 + 1
            r3 = r6
            goto L1c
        L4b:
            r7.f7168h = r1
            r7.f7169i = r2
            return
    }

    @Override // p509z3.M
    public final int h() {
            r0 = this;
            int r0 = r0.f7169i
            return r0
    }

    @Override // p509z3.M
    public final int o() {
            r0 = this;
            int r0 = r0.f7168h
            return r0
    }
}
