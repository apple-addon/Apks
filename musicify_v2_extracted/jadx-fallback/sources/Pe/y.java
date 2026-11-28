package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends p304oe.a {
    public static final android.os.Parcelable.Creator<Pe.y> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f15430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15431d;

    static {
            Pe.z r0 = new Pe.z
            r0.<init>()
            Pe.y.CREATOR = r0
            return
    }

    public y(long r1, int r3, int r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.f15428a = r3
            r0.f15429b = r4
            r0.f15430c = r1
            r0.f15431d = r5
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof Pe.y
            r1 = 0
            if (r0 == 0) goto L25
            Pe.y r7 = (Pe.y) r7
            int r0 = r7.f15428a
            int r2 = r6.f15428a
            if (r2 != r0) goto L25
            int r0 = r6.f15429b
            int r2 = r7.f15429b
            if (r0 != r2) goto L25
            long r2 = r6.f15430c
            long r4 = r7.f15430c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L25
            long r2 = r6.f15431d
            long r6 = r7.f15431d
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L25
            r6 = 1
            return r6
        L25:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            int r0 = r5.f15429b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r5.f15428a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            long r2 = r5.f15431d
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            long r3 = r5.f15430c
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r5}
            int r5 = java.util.Arrays.hashCode(r5)
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NetworkLocationStatus: Wifi status: "
            r0.<init>(r1)
            int r1 = r3.f15428a
            r0.append(r1)
            java.lang.String r1 = " Cell status: "
            r0.append(r1)
            int r1 = r3.f15429b
            r0.append(r1)
            java.lang.String r1 = " elapsed time NS: "
            r0.append(r1)
            long r1 = r3.f15431d
            r0.append(r1)
            java.lang.String r1 = " system time ms: "
            r0.append(r1)
            long r1 = r3.f15430c
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r7 = 20293(0x4f45, float:2.8437E-41)
            int r7 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r7)
            r0 = 1
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r1)
            int r0 = r5.f15428a
            r6.writeInt(r0)
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r1)
            int r0 = r5.f15429b
            r6.writeInt(r0)
            r0 = 3
            r2 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r2)
            long r3 = r5.f15430c
            r6.writeLong(r3)
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            long r0 = r5.f15431d
            r6.writeLong(r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r7)
            return
    }
}
