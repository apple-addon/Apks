package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends p304oe.a {
    public static final android.os.Parcelable.Creator<Le.q> CREATOR = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final java.util.List<p283ne.C5528c> f11703x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.location.LocationRequest f11704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p283ne.C5528c> f11705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f11706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f11710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11711h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f11713k;
    public long l;

    static {
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            Le.q.f11703x = r0
            Le.r r0 = new Le.r
            r0.<init>()
            Le.q.CREATOR = r0
            return
    }

    public q(com.google.android.gms.location.LocationRequest r1, java.util.List<p283ne.C5528c> r2, java.lang.String r3, boolean r4, boolean r5, boolean r6, java.lang.String r7, boolean r8, boolean r9, java.lang.String r10, long r11) {
            r0 = this;
            r0.<init>()
            r0.f11704a = r1
            r0.f11705b = r2
            r0.f11706c = r3
            r0.f11707d = r4
            r0.f11708e = r5
            r0.f11709f = r6
            r0.f11710g = r7
            r0.f11711h = r8
            r0.f11712j = r9
            r0.f11713k = r10
            r0.l = r11
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Le.q
            r1 = 0
            if (r0 == 0) goto L59
            Le.q r4 = (Le.q) r4
            com.google.android.gms.location.LocationRequest r0 = r4.f11704a
            com.google.android.gms.location.LocationRequest r2 = r3.f11704a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L59
            java.util.List<ne.c> r0 = r3.f11705b
            java.util.List<ne.c> r2 = r4.f11705b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L59
            java.lang.String r0 = r3.f11706c
            java.lang.String r2 = r4.f11706c
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L59
            boolean r0 = r3.f11707d
            boolean r2 = r4.f11707d
            if (r0 != r2) goto L59
            boolean r0 = r3.f11708e
            boolean r2 = r4.f11708e
            if (r0 != r2) goto L59
            boolean r0 = r3.f11709f
            boolean r2 = r4.f11709f
            if (r0 != r2) goto L59
            java.lang.String r0 = r3.f11710g
            java.lang.String r2 = r4.f11710g
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L59
            boolean r0 = r3.f11711h
            boolean r2 = r4.f11711h
            if (r0 != r2) goto L59
            boolean r0 = r3.f11712j
            boolean r2 = r4.f11712j
            if (r0 != r2) goto L59
            java.lang.String r3 = r3.f11713k
            java.lang.String r4 = r4.f11713k
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L59
            r3 = 1
            return r3
        L59:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            com.google.android.gms.location.LocationRequest r0 = r0.f11704a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.google.android.gms.location.LocationRequest r1 = r3.f11704a
            r0.append(r1)
            java.lang.String r1 = r3.f11706c
            if (r1 == 0) goto L16
            java.lang.String r2 = " tag="
            r0.append(r2)
            r0.append(r1)
        L16:
            java.lang.String r1 = r3.f11710g
            if (r1 == 0) goto L22
            java.lang.String r2 = " moduleId="
            r0.append(r2)
            r0.append(r1)
        L22:
            java.lang.String r1 = r3.f11713k
            if (r1 == 0) goto L30
            java.lang.String r1 = " contextAttributionTag="
            r0.append(r1)
            java.lang.String r1 = r3.f11713k
            r0.append(r1)
        L30:
            java.lang.String r1 = " hideAppOps="
            r0.append(r1)
            boolean r1 = r3.f11707d
            r0.append(r1)
            java.lang.String r1 = " clients="
            r0.append(r1)
            java.util.List<ne.c> r1 = r3.f11705b
            r0.append(r1)
            java.lang.String r1 = " forceCoarseLocation="
            r0.append(r1)
            boolean r1 = r3.f11708e
            r0.append(r1)
            boolean r1 = r3.f11709f
            if (r1 == 0) goto L57
            java.lang.String r1 = " exemptFromBackgroundThrottle"
            r0.append(r1)
        L57:
            boolean r1 = r3.f11711h
            if (r1 == 0) goto L60
            java.lang.String r1 = " locationSettingsIgnored"
            r0.append(r1)
        L60:
            boolean r3 = r3.f11712j
            if (r3 == 0) goto L69
            java.lang.String r3 = " inaccurateLocationsDelayed"
            r0.append(r3)
        L69:
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            com.google.android.gms.location.LocationRequest r2 = r4.f11704a
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r6 = 5
            java.util.List<ne.c> r1 = r4.f11705b
            com.google.android.gms.internal.measurement.C4609h0.v(r5, r6, r1)
            r6 = 6
            java.lang.String r1 = r4.f11706c
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r1)
            r6 = 7
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            boolean r6 = r4.f11707d
            r5.writeInt(r6)
            r6 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            boolean r2 = r4.f11708e
            r5.writeInt(r2)
            r2 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.f11709f
            r5.writeInt(r2)
            r2 = 10
            java.lang.String r3 = r4.f11710g
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r3)
            r2 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.f11711h
            r5.writeInt(r2)
            boolean r2 = r4.f11712j
            r3 = 12
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r3, r1)
            r5.writeInt(r2)
            r1 = 13
            java.lang.String r2 = r4.f11713k
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r2)
            long r1 = r4.l
            r4 = 14
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r4, r6)
            r5.writeLong(r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
