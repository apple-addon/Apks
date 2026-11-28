package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends p304oe.a {
    public static final android.os.Parcelable.Creator<Pe.A> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15399e;

    static {
            Pe.B r0 = new Pe.B
            r0.<init>()
            Pe.A.CREATOR = r0
            return
    }

    public A() {
            r8 = this;
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r7 = 2147483647(0x7fffffff, float:NaN)
            r1 = 1
            r2 = 50
            r4 = 0
            r0 = r8
            r0.<init>(r1, r2, r4, r5, r7)
            return
    }

    public A(boolean r1, long r2, float r4, long r5, int r7) {
            r0 = this;
            r0.<init>()
            r0.f15395a = r1
            r0.f15396b = r2
            r0.f15397c = r4
            r0.f15398d = r5
            r0.f15399e = r7
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Pe.A
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Pe.A r8 = (Pe.A) r8
            boolean r1 = r8.f15395a
            boolean r3 = r7.f15395a
            if (r3 != r1) goto L33
            long r3 = r7.f15396b
            long r5 = r8.f15396b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L33
            float r1 = r7.f15397c
            float r3 = r8.f15397c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 != 0) goto L33
            long r3 = r7.f15398d
            long r5 = r8.f15398d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L33
            int r7 = r7.f15399e
            int r8 = r8.f15399e
            if (r7 != r8) goto L33
            return r0
        L33:
            return r2
    }

    public final int hashCode() {
            r5 = this;
            boolean r0 = r5.f15395a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            long r1 = r5.f15396b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            float r2 = r5.f15397c
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            long r3 = r5.f15398d
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            int r5 = r5.f15399e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r3, r5}
            int r5 = java.util.Arrays.hashCode(r5)
            return r5
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeviceOrientationRequest[mShouldUseMag="
            r0.<init>(r1)
            boolean r1 = r6.f15395a
            r0.append(r1)
            java.lang.String r1 = " mMinimumSamplingPeriodMs="
            r0.append(r1)
            long r1 = r6.f15396b
            r0.append(r1)
            java.lang.String r1 = " mSmallestAngleChangeRadians="
            r0.append(r1)
            float r1 = r6.f15397c
            r0.append(r1)
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r3 = r6.f15398d
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 == 0) goto L3d
            long r1 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r5 = " expireIn="
            r0.append(r5)
            long r3 = r3 - r1
            r0.append(r3)
            java.lang.String r1 = "ms"
            r0.append(r1)
        L3d:
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r6 = r6.f15399e
            if (r6 == r1) goto L4c
            java.lang.String r1 = " num="
            r0.append(r1)
            r0.append(r6)
        L4c:
            r6 = 93
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r7 = 20293(0x4f45, float:2.8437E-41)
            int r7 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r7)
            r0 = 1
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r1)
            boolean r0 = r5.f15395a
            r6.writeInt(r0)
            r0 = 2
            r2 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r2)
            long r3 = r5.f15396b
            r6.writeLong(r3)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r1)
            float r0 = r5.f15397c
            r6.writeFloat(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            long r2 = r5.f15398d
            r6.writeLong(r2)
            r0 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r1)
            int r5 = r5.f15399e
            r6.writeInt(r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r7)
            return
    }
}
