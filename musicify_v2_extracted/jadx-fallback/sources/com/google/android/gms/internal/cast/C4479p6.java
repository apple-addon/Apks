package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.p6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4479p6 extends com.google.android.gms.internal.cast.C4494r6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53243d;

    public C4479p6(byte[] r1) {
            r0 = this;
            r0.<init>(r1)
            int r1 = r1.length
            com.google.android.gms.internal.cast.AbstractC4502s6.r(r1)
            r1 = 47
            r0.f53243d = r1
            return
    }

    @Override // com.google.android.gms.internal.cast.C4494r6, com.google.android.gms.internal.cast.AbstractC4502s6
    public final byte d(int r5) {
            r4 = this;
            int r0 = r5 + 1
            int r1 = r4.f53243d
            int r0 = r1 - r0
            r0 = r0 | r5
            if (r0 >= 0) goto L56
            java.lang.ArrayIndexOutOfBoundsException r4 = new java.lang.ArrayIndexOutOfBoundsException
            if (r5 >= 0) goto L26
            java.lang.String r0 = java.lang.String.valueOf(r5)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 11
            r1.<init>(r0)
            java.lang.String r0 = "Index < 0: "
            java.lang.String r5 = C3.c0.a(r5, r0, r1)
            r4.<init>(r5)
            throw r4
        L26:
            java.lang.String r0 = java.lang.String.valueOf(r5)
            int r0 = r0.length()
            java.lang.String r2 = java.lang.String.valueOf(r1)
            int r0 = r0 + 18
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r0 = r0 + r2
            r3.<init>(r0)
            java.lang.String r0 = "Index > length: "
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ", "
            r3.append(r5)
            r3.append(r1)
            java.lang.String r5 = r3.toString()
            r4.<init>(r5)
            throw r4
        L56:
            byte[] r4 = r4.f53275c
            r4 = r4[r5]
            return r4
    }

    @Override // com.google.android.gms.internal.cast.C4494r6, com.google.android.gms.internal.cast.AbstractC4502s6
    public final byte e(int r1) {
            r0 = this;
            byte[] r0 = r0.f53275c
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.cast.C4494r6, com.google.android.gms.internal.cast.AbstractC4502s6
    public final int f() {
            r0 = this;
            int r0 = r0.f53243d
            return r0
    }
}
