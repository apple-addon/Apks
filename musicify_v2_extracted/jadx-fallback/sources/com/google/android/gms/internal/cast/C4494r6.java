package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4494r6 extends com.google.android.gms.internal.cast.AbstractC4487q6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f53275c;

    public C4494r6(byte[] r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f53275c = r1
            return
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public byte d(int r1) {
            r0 = this;
            byte[] r0 = r0.f53275c
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public byte e(int r1) {
            r0 = this;
            byte[] r0 = r0.f53275c
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r7 != r6) goto L3
            goto L52
        L3:
            boolean r0 = r7 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            r1 = 0
            if (r0 != 0) goto L9
            goto L4c
        L9:
            int r0 = r6.f()
            r2 = r7
            com.google.android.gms.internal.cast.s6 r2 = (com.google.android.gms.internal.cast.AbstractC4502s6) r2
            int r2 = r2.f()
            if (r0 == r2) goto L17
            goto L4c
        L17:
            int r0 = r6.f()
            if (r0 != 0) goto L1e
            goto L52
        L1e:
            boolean r0 = r7 instanceof com.google.android.gms.internal.cast.C4494r6
            if (r0 == 0) goto Lbb
            com.google.android.gms.internal.cast.r6 r7 = (com.google.android.gms.internal.cast.C4494r6) r7
            int r0 = r6.f53287a
            int r2 = r7.f53287a
            if (r0 == 0) goto L2e
            if (r2 == 0) goto L2e
            if (r0 != r2) goto L4c
        L2e:
            int r0 = r6.f()
            int r2 = r7.f()
            if (r0 > r2) goto L8a
            int r2 = r7.f()
            if (r0 > r2) goto L54
            r2 = r1
            r3 = r2
        L40:
            if (r2 >= r0) goto L52
            byte[] r4 = r6.f53275c
            r4 = r4[r2]
            byte[] r5 = r7.f53275c
            r5 = r5[r3]
            if (r4 == r5) goto L4d
        L4c:
            return r1
        L4d:
            int r2 = r2 + 1
            int r3 = r3 + 1
            goto L40
        L52:
            r6 = 1
            return r6
        L54:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            int r7 = r7.f()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.String r2 = java.lang.String.valueOf(r7)
            int r1 = r1 + 27
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = r1 + r2
            r3.<init>(r1)
            java.lang.String r1 = "Ran off end of other: 0, "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = ", "
            r3.append(r0)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r6.<init>(r7)
            throw r6
        L8a:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            int r6 = r6.f()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.String r2 = java.lang.String.valueOf(r6)
            int r1 = r1 + 18
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = r1 + r2
            r3.<init>(r1)
            java.lang.String r1 = "Length too large: "
            r3.append(r1)
            r3.append(r0)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            r7.<init>(r6)
            throw r7
        Lbb:
            boolean r6 = r7.equals(r6)
            return r6
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public int f() {
            r0 = this;
            byte[] r0 = r0.f53275c
            int r0 = r0.length
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final com.google.android.gms.internal.cast.C4494r6 g() {
            r1 = this;
            int r0 = r1.f()
            com.google.android.gms.internal.cast.AbstractC4502s6.r(r0)
            com.google.android.gms.internal.cast.p6 r0 = new com.google.android.gms.internal.cast.p6
            byte[] r1 = r1.f53275c
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final void n(com.google.android.gms.internal.cast.C4510t6 r2) throws java.io.IOException {
            r1 = this;
            int r0 = r1.f()
            byte[] r1 = r1.f53275c
            r2.t(r0, r1)
            return
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4502s6
    public final int q(int r3, int r4) {
            r2 = this;
            java.nio.charset.Charset r0 = com.google.android.gms.internal.cast.Q6.f52973a
            r0 = 0
        L3:
            if (r0 >= r4) goto Lf
            int r3 = r3 * 31
            byte[] r1 = r2.f53275c
            r1 = r1[r0]
            int r3 = r3 + r1
            int r0 = r0 + 1
            goto L3
        Lf:
            return r3
    }
}
