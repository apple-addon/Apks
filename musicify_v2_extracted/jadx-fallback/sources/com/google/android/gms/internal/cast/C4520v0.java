package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4520v0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.cast.C4520v0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f53331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53333c;

    static {
            com.google.android.gms.internal.cast.v0 r0 = new com.google.android.gms.internal.cast.v0
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.google.android.gms.internal.cast.w0 r0 = new com.google.android.gms.internal.cast.w0
            r0.<init>()
            com.google.android.gms.internal.cast.C4520v0.CREATOR = r0
            return
    }

    public C4520v0(java.util.ArrayList r2, boolean r3, boolean r4) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto Lc
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 0
            r2.<init>(r0)
            goto L12
        Lc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r2 = r0
        L12:
            r1.f53331a = r2
            r1.f53332b = r3
            r1.f53333c = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L26
        L3:
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.C4520v0
            if (r0 != 0) goto L8
            goto L28
        L8:
            com.google.android.gms.internal.cast.v0 r3 = (com.google.android.gms.internal.cast.C4520v0) r3
            java.util.ArrayList r0 = r3.f53331a
            java.util.ArrayList r1 = r2.f53331a
            boolean r0 = p283ne.C5537l.a(r1, r0)
            if (r0 == 0) goto L28
            boolean r2 = r2.f53332b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r3 = r3.f53332b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r2 = p283ne.C5537l.a(r2, r3)
            if (r2 == 0) goto L28
        L26:
            r2 = 1
            return r2
        L28:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f53332b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.util.ArrayList r1 = r1.f53331a
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r0}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r1 = r2.f53331a
            r0.<init>(r1)
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.v(r3, r1, r0)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            boolean r0 = r2.f53332b
            r3.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            boolean r2 = r2.f53333c
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
