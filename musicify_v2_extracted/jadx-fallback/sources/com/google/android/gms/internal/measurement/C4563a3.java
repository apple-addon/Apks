package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4563a3 extends com.google.android.gms.internal.measurement.C4577c3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f53682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f53683f;

    public C4563a3(byte[] r2, int r3, int r4) {
            r1 = this;
            r1.<init>(r2)
            int r0 = r3 + r4
            int r2 = r2.length
            com.google.android.gms.internal.measurement.X2.e(r3, r0, r2)
            r1.f53682e = r3
            r1.f53683f = r4
            return
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3, com.google.android.gms.internal.measurement.X2
    public final byte d(int r4) {
            r3 = this;
            int r0 = r4 + 1
            int r1 = r3.f53683f
            int r0 = r1 - r0
            r0 = r0 | r4
            if (r0 >= 0) goto L25
            if (r4 >= 0) goto L17
            java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.String r0 = "Index < 0: "
            java.lang.String r4 = F9.c.a(r4, r0)
            r3.<init>(r4)
            throw r3
        L17:
            java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.String r0 = "Index > length: "
            java.lang.String r2 = ", "
            java.lang.String r4 = J3.r.d(r4, r1, r0, r2)
            r3.<init>(r4)
            throw r3
        L25:
            int r0 = r3.f53682e
            int r0 = r0 + r4
            byte[] r3 = r3.f53700d
            r3 = r3[r0]
            return r3
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3, com.google.android.gms.internal.measurement.X2
    public final byte q(int r2) {
            r1 = this;
            int r0 = r1.f53682e
            int r0 = r0 + r2
            byte[] r1 = r1.f53700d
            r1 = r1[r0]
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3, com.google.android.gms.internal.measurement.X2
    public final int r() {
            r0 = this;
            int r0 = r0.f53683f
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.C4577c3
    public final int u() {
            r0 = this;
            int r0 = r0.f53682e
            return r0
    }
}
