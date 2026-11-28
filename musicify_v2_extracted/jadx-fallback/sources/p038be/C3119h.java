package p038be;

/* JADX INFO: renamed from: be.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3119h extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3119h> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f35998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p038be.C3118g f36000d;

    static {
            be.S r0 = new be.S
            r0.<init>()
            p038be.C3119h.CREATOR = r0
            return
    }

    public C3119h() {
            r5 = this;
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.util.regex.Pattern r1 = p146ge.C4992a.f58768a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 20
            r1.<init>(r2)
            java.lang.String r2 = r0.getLanguage()
            r1.append(r2)
            java.lang.String r2 = r0.getCountry()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            r4 = 45
            if (r3 != 0) goto L26
            r1.append(r4)
            r1.append(r2)
        L26:
            java.lang.String r0 = r0.getVariant()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L36
            r1.append(r4)
            r1.append(r0)
        L36:
            java.lang.String r0 = r1.toString()
            r1 = 0
            r2 = 0
            r5.<init>(r2, r0, r2, r1)
            return
    }

    public C3119h(boolean r1, java.lang.String r2, boolean r3, p038be.C3118g r4) {
            r0 = this;
            r0.<init>()
            r0.f35997a = r1
            r0.f35998b = r2
            r0.f35999c = r3
            r0.f36000d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p038be.C3119h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.h r5 = (p038be.C3119h) r5
            boolean r1 = r5.f35997a
            boolean r3 = r4.f35997a
            if (r3 != r1) goto L2d
            java.lang.String r1 = r4.f35998b
            java.lang.String r3 = r5.f35998b
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L2d
            boolean r1 = r4.f35999c
            boolean r3 = r5.f35999c
            if (r1 != r3) goto L2d
            be.g r4 = r4.f36000d
            be.g r5 = r5.f36000d
            boolean r4 = p146ge.C4992a.d(r4, r5)
            if (r4 == 0) goto L2d
            return r0
        L2d:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f35997a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r3.f35999c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            be.g r2 = r3.f36000d
            java.lang.String r3 = r3.f35998b
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3, r1, r2}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LaunchOptions(relaunchIfRunning="
            r0.<init>(r1)
            boolean r1 = r2.f35997a
            r0.append(r1)
            java.lang.String r1 = ", language="
            r0.append(r1)
            java.lang.String r1 = r2.f35998b
            r0.append(r1)
            java.lang.String r1 = ", androidReceiverCompatible: "
            r0.append(r1)
            boolean r2 = r2.f35999c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 2
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            boolean r1 = r4.f35997a
            r5.writeInt(r1)
            r1 = 3
            java.lang.String r3 = r4.f35998b
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r2)
            boolean r1 = r4.f35999c
            r5.writeInt(r1)
            r1 = 5
            be.g r4 = r4.f36000d
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r4, r6)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
