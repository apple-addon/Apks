package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4512u0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.cast.C4512u0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f53323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f53324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f53325c;

    static {
            com.google.android.gms.internal.cast.t0 r0 = new com.google.android.gms.internal.cast.t0
            r0.<init>()
            com.google.android.gms.internal.cast.C4512u0.CREATOR = r0
            return
    }

    public C4512u0(java.lang.String r1, byte[] r2, java.util.ArrayList r3) {
            r0 = this;
            r0.<init>()
            r0.f53323a = r1
            r0.f53324b = r2
            if (r3 != 0) goto L10
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 0
            r1.<init>(r2)
            goto L15
        L10:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
        L15:
            r0.f53325c = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.C4512u0
            if (r0 != 0) goto L8
            goto L2a
        L8:
            com.google.android.gms.internal.cast.u0 r3 = (com.google.android.gms.internal.cast.C4512u0) r3
            java.lang.String r0 = r3.f53323a
            java.lang.String r1 = r2.f53323a
            boolean r0 = p283ne.C5537l.a(r1, r0)
            if (r0 == 0) goto L2a
            byte[] r0 = r2.f53324b
            byte[] r1 = r3.f53324b
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L2a
            java.util.ArrayList r2 = r2.f53325c
            java.util.ArrayList r3 = r3.f53325c
            boolean r2 = p283ne.C5537l.a(r2, r3)
            if (r2 == 0) goto L2a
        L28:
            r2 = 1
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f53323a
            byte[] r1 = r2.f53324b
            java.util.ArrayList r2 = r2.f53325c
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 1
            java.lang.String r1 = r2.f53323a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 2
            byte[] r1 = r2.f53324b
            com.google.android.gms.internal.measurement.C4609h0.l(r3, r0, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r2 = r2.f53325c
            r0.<init>(r2)
            r2 = 3
            com.google.android.gms.internal.measurement.C4609h0.o(r3, r2, r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
