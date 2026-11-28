package com.google.android.gms.location;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationRequest extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationRequest> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f54194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f54197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f54199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f54200h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f54201j;

    static {
            Pe.v r0 = new Pe.v
            r0.<init>()
            com.google.android.gms.location.LocationRequest.CREATOR = r0
            return
    }

    @java.lang.Deprecated
    public LocationRequest() {
            r3 = this;
            r3.<init>()
            r0 = 102(0x66, float:1.43E-43)
            r3.f54193a = r0
            r0 = 3600000(0x36ee80, double:1.7786363E-317)
            r3.f54194b = r0
            r0 = 600000(0x927c0, double:2.964394E-318)
            r3.f54195c = r0
            r0 = 0
            r3.f54196d = r0
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.f54197e = r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r3.f54198f = r1
            r1 = 0
            r3.f54199g = r1
            r1 = 0
            r3.f54200h = r1
            r3.f54201j = r0
            return
    }

    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.google.android.gms.location.LocationRequest
            if (r0 == 0) goto L54
            com.google.android.gms.location.LocationRequest r9 = (com.google.android.gms.location.LocationRequest) r9
            int r0 = r8.f54193a
            int r1 = r9.f54193a
            if (r0 != r1) goto L54
            long r0 = r8.f54194b
            long r2 = r9.f54194b
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L54
            long r4 = r8.f54195c
            long r6 = r9.f54195c
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L54
            boolean r4 = r8.f54196d
            boolean r5 = r9.f54196d
            if (r4 != r5) goto L54
            long r4 = r8.f54197e
            long r6 = r9.f54197e
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L54
            int r4 = r8.f54198f
            int r5 = r9.f54198f
            if (r4 != r5) goto L54
            float r4 = r8.f54199g
            float r5 = r9.f54199g
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L54
            long r4 = r8.f54200h
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 >= 0) goto L3f
            goto L40
        L3f:
            r0 = r4
        L40:
            long r4 = r9.f54200h
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 >= 0) goto L47
            goto L48
        L47:
            r2 = r4
        L48:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L54
            boolean r8 = r8.f54201j
            boolean r9 = r9.f54201j
            if (r8 != r9) goto L54
            r8 = 1
            return r8
        L54:
            r8 = 0
            return r8
    }

    public final int hashCode() {
            r5 = this;
            int r0 = r5.f54193a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            long r1 = r5.f54194b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            float r2 = r5.f54199g
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            long r3 = r5.f54200h
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r5}
            int r5 = java.util.Arrays.hashCode(r5)
            return r5
    }

    public final java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Request["
            r0.<init>(r1)
            int r1 = r7.f54193a
            r2 = 100
            r3 = 105(0x69, float:1.47E-43)
            if (r1 == r2) goto L25
            r2 = 102(0x66, float:1.43E-43)
            if (r1 == r2) goto L22
            r2 = 104(0x68, float:1.46E-43)
            if (r1 == r2) goto L1f
            if (r1 == r3) goto L1c
            java.lang.String r1 = "???"
            goto L27
        L1c:
            java.lang.String r1 = "PRIORITY_NO_POWER"
            goto L27
        L1f:
            java.lang.String r1 = "PRIORITY_LOW_POWER"
            goto L27
        L22:
            java.lang.String r1 = "PRIORITY_BALANCED_POWER_ACCURACY"
            goto L27
        L25:
            java.lang.String r1 = "PRIORITY_HIGH_ACCURACY"
        L27:
            r0.append(r1)
            int r1 = r7.f54193a
            java.lang.String r2 = "ms"
            if (r1 == r3) goto L3d
            java.lang.String r1 = " requested="
            r0.append(r1)
            long r3 = r7.f54194b
            r0.append(r3)
            r0.append(r2)
        L3d:
            java.lang.String r1 = " fastest="
            r0.append(r1)
            long r3 = r7.f54195c
            r0.append(r3)
            r0.append(r2)
            long r3 = r7.f54194b
            long r5 = r7.f54200h
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto L5d
            java.lang.String r1 = " maxWait="
            r0.append(r1)
            r0.append(r5)
            r0.append(r2)
        L5d:
            r1 = 0
            float r3 = r7.f54199g
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto L71
            java.lang.String r1 = " smallestDisplacement="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = "m"
            r0.append(r1)
        L71:
            long r3 = r7.f54197e
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L8c
            long r5 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r1 = " expireIn="
            r0.append(r1)
            long r3 = r3 - r5
            r0.append(r3)
            r0.append(r2)
        L8c:
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r7 = r7.f54198f
            if (r7 == r1) goto L9b
            java.lang.String r1 = " num="
            r0.append(r1)
            r0.append(r7)
        L9b:
            r7 = 93
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r7 = 20293(0x4f45, float:2.8437E-41)
            int r7 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r7)
            int r0 = r5.f54193a
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            r6.writeInt(r0)
            long r0 = r5.f54194b
            r3 = 2
            r4 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r3, r4)
            r6.writeLong(r0)
            long r0 = r5.f54195c
            r3 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r3, r4)
            r6.writeLong(r0)
            boolean r0 = r5.f54196d
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r2, r2)
            r6.writeInt(r0)
            long r0 = r5.f54197e
            r3 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r3, r4)
            r6.writeLong(r0)
            r0 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r2)
            int r0 = r5.f54198f
            r6.writeInt(r0)
            r0 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r2)
            float r0 = r5.f54199g
            r6.writeFloat(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r4, r4)
            long r0 = r5.f54200h
            r6.writeLong(r0)
            boolean r5 = r5.f54201j
            r0 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r2)
            r6.writeInt(r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r7)
            return
    }
}
