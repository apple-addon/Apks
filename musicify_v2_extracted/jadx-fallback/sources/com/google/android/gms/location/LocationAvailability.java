package com.google.android.gms.location;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationAvailability extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationAvailability> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @java.lang.Deprecated
    public int f54188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @java.lang.Deprecated
    public int f54189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Pe.y[] f54192e;

    static {
            Pe.u r0 = new Pe.u
            r0.<init>()
            com.google.android.gms.location.LocationAvailability.CREATOR = r0
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.google.android.gms.location.LocationAvailability
            r1 = 0
            if (r0 == 0) goto L2d
            com.google.android.gms.location.LocationAvailability r7 = (com.google.android.gms.location.LocationAvailability) r7
            int r0 = r7.f54188a
            int r2 = r6.f54188a
            if (r2 != r0) goto L2d
            int r0 = r6.f54189b
            int r2 = r7.f54189b
            if (r0 != r2) goto L2d
            long r2 = r6.f54190c
            long r4 = r7.f54190c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L2d
            int r0 = r6.f54191d
            int r2 = r7.f54191d
            if (r0 != r2) goto L2d
            Pe.y[] r6 = r6.f54192e
            Pe.y[] r7 = r7.f54192e
            boolean r6 = java.util.Arrays.equals(r6, r7)
            if (r6 == 0) goto L2d
            r6 = 1
            return r6
        L2d:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            int r0 = r5.f54191d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r5.f54188a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r5.f54189b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            long r3 = r5.f54190c
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            Pe.y[] r5 = r5.f54192e
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r3, r5}
            int r5 = java.util.Arrays.hashCode(r5)
            return r5
    }

    public final java.lang.String toString() {
            r2 = this;
            int r2 = r2.f54191d
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r2 >= r0) goto L8
            r2 = 1
            goto L9
        L8:
            r2 = 0
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 48
            r0.<init>(r1)
            java.lang.String r1 = "LocationAvailability[isLocationAvailable: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            int r1 = r5.f54188a
            r6.writeInt(r1)
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            int r1 = r5.f54189b
            r6.writeInt(r1)
            r1 = 8
            r3 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r3, r1)
            long r3 = r5.f54190c
            r6.writeLong(r3)
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r2, r2)
            int r1 = r5.f54191d
            r6.writeInt(r1)
            Pe.y[] r5 = r5.f54192e
            r1 = 5
            com.google.android.gms.internal.measurement.C4609h0.u(r6, r1, r5, r7)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r0)
            return
    }
}
