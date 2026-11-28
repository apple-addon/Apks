package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4577c3 extends com.google.android.gms.internal.measurement.AbstractC4570b3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f53700d;

    public C4577c3(byte[] r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f53700d = r1
            return
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public byte d(int r1) {
            r0 = this;
            byte[] r0 = r0.f53700d
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            if (r6 != r5) goto L3
            goto L5e
        L3:
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.X2
            if (r0 != 0) goto L8
            goto L57
        L8:
            int r0 = r5.r()
            r1 = r6
            com.google.android.gms.internal.measurement.X2 r1 = (com.google.android.gms.internal.measurement.X2) r1
            int r1 = r1.r()
            if (r0 == r1) goto L16
            goto L57
        L16:
            int r0 = r5.r()
            if (r0 != 0) goto L1d
            goto L5e
        L1d:
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.C4577c3
            if (r0 == 0) goto L8d
            com.google.android.gms.internal.measurement.c3 r6 = (com.google.android.gms.internal.measurement.C4577c3) r6
            int r0 = r5.f53654a
            int r1 = r6.f53654a
            if (r0 == 0) goto L2e
            if (r1 == 0) goto L2e
            if (r0 == r1) goto L2e
            goto L57
        L2e:
            int r0 = r5.r()
            int r1 = r6.r()
            if (r0 > r1) goto L72
            int r1 = r6.r()
            if (r0 > r1) goto L60
            int r1 = r5.u()
            int r1 = r1 + r0
            int r0 = r5.u()
            int r2 = r6.u()
        L4b:
            if (r0 >= r1) goto L5e
            byte[] r3 = r5.f53700d
            r3 = r3[r0]
            byte[] r4 = r6.f53700d
            r4 = r4[r2]
            if (r3 == r4) goto L59
        L57:
            r5 = 0
            return r5
        L59:
            int r0 = r0 + 1
            int r2 = r2 + 1
            goto L4b
        L5e:
            r5 = 1
            return r5
        L60:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            int r6 = r6.r()
            java.lang.String r1 = "Ran off end of other: 0, "
            java.lang.String r2 = ", "
            java.lang.String r6 = J3.r.d(r0, r6, r1, r2)
            r5.<init>(r6)
            throw r5
        L72:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            int r5 = r5.r()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Length too large: "
            r1.<init>(r2)
            r1.append(r0)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r6.<init>(r5)
            throw r6
        L8d:
            boolean r5 = r6.equals(r5)
            return r5
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final com.google.android.gms.internal.measurement.C4577c3 f() {
            r3 = this;
            r0 = 0
            int r1 = r3.r()
            r2 = 47
            int r0 = com.google.android.gms.internal.measurement.X2.e(r0, r2, r1)
            if (r0 != 0) goto L10
            com.google.android.gms.internal.measurement.c3 r3 = com.google.android.gms.internal.measurement.X2.f53652b
            return r3
        L10:
            com.google.android.gms.internal.measurement.a3 r1 = new com.google.android.gms.internal.measurement.a3
            byte[] r2 = r3.f53700d
            int r3 = r3.u()
            r1.<init>(r2, r3, r0)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final void n(com.google.android.gms.internal.measurement.AbstractC4591e3.a r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.u()
            int r1 = r2.r()
            byte[] r2 = r2.f53700d
            r3.z1(r2, r0, r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public byte q(int r1) {
            r0 = this;
            byte[] r0 = r0.f53700d
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public int r() {
            r0 = this;
            byte[] r0 = r0.f53700d
            int r0 = r0.length
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.X2
    public final int s(int r4, int r5) {
            r3 = this;
            int r0 = r3.u()
            java.nio.charset.Charset r1 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r1 = r0
        L7:
            int r2 = r0 + r5
            if (r1 >= r2) goto L15
            int r4 = r4 * 31
            byte[] r2 = r3.f53700d
            r2 = r2[r1]
            int r4 = r4 + r2
            int r1 = r1 + 1
            goto L7
        L15:
            return r4
    }

    public int u() {
            r0 = this;
            r0 = 0
            return r0
    }
}
