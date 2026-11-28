package p227ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p304oe.a {
    public static final android.os.Parcelable.Creator<p227ke.e> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f62866d;

    static {
            ke.e r0 = new ke.e
            r1 = 1
            r2 = -1
            r3 = 0
            r0.<init>(r2, r2, r3, r1)
            ke.q r0 = new ke.q
            r0.<init>()
            p227ke.e.CREATOR = r0
            return
    }

    public e(int r1, int r2, int r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f62863a = r1
            r0.f62864b = r2
            r0.f62865c = r3
            r0.f62866d = r4
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p227ke.e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ke.e r4 = (p227ke.e) r4
            int r0 = r4.f62863a
            int r2 = r3.f62863a
            if (r2 != r0) goto L22
            int r0 = r3.f62864b
            int r2 = r4.f62864b
            if (r0 != r2) goto L22
            int r0 = r3.f62865c
            int r2 = r4.f62865c
            if (r0 != r2) goto L22
            boolean r3 = r3.f62866d
            boolean r4 = r4.f62866d
            if (r3 != r4) goto L22
            r3 = 1
            return r3
        L22:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f62863a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r3.f62864b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r3.f62865c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r3 = r3.f62866d
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r7 = this;
            int r0 = r7.f62863a
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            int r2 = r7.f62864b
            java.lang.String r3 = java.lang.String.valueOf(r2)
            int r3 = r3.length()
            int r4 = r7.f62865c
            java.lang.String r5 = java.lang.String.valueOf(r4)
            int r5 = r5.length()
            boolean r7 = r7.f62866d
            java.lang.String r6 = java.lang.String.valueOf(r7)
            int r6 = r6.length()
            int r1 = r1 + 55
            int r1 = r1 + r3
            int r1 = r1 + 19
            int r1 = r1 + r5
            int r1 = r1 + 13
            int r1 = r1 + r6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = r1 + 1
            r3.<init>(r1)
            java.lang.String r1 = "ComplianceOptions{callerProductId="
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = ", dataOwnerProductId="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", processingReason="
            r3.append(r0)
            r3.append(r4)
            java.lang.String r0 = ", isUserData="
            r3.append(r0)
            r3.append(r7)
            java.lang.String r7 = "}"
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            return r7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 1
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f62863a
            r3.writeInt(r0)
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f62864b
            r3.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f62865c
            r3.writeInt(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r1)
            boolean r2 = r2.f62866d
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
