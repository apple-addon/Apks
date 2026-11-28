package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends p304oe.a {
    public static final android.os.Parcelable.Creator<Le.x> CREATOR = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @com.google.android.gms.common.util.VisibleForTesting
    public static final java.util.List<p283ne.C5528c> f11724d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pe.A f11725e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pe.A f11726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p283ne.C5528c> f11727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f11728c;

    static {
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            Le.x.f11724d = r0
            Pe.A r0 = new Pe.A
            r0.<init>()
            Le.x.f11725e = r0
            Le.y r0 = new Le.y
            r0.<init>()
            Le.x.CREATOR = r0
            return
    }

    public x(Pe.A r1, java.util.List<p283ne.C5528c> r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f11726a = r1
            r0.f11727b = r2
            r0.f11728c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Le.x
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Le.x r4 = (Le.x) r4
            Pe.A r0 = r4.f11726a
            Pe.A r2 = r3.f11726a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L28
            java.util.List<ne.c> r0 = r3.f11727b
            java.util.List<ne.c> r2 = r4.f11727b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L28
            java.lang.String r3 = r3.f11728c
            java.lang.String r4 = r4.f11728c
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L28
            r3 = 1
            return r3
        L28:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            Pe.A r0 = r0.f11726a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            Pe.A r0 = r6.f11726a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.util.List<ne.c> r1 = r6.f11727b
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r2 = r0.length()
            int r3 = r1.length()
            java.lang.String r6 = r6.f11728c
            java.lang.String r4 = java.lang.String.valueOf(r6)
            int r4 = r4.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r2 = r2 + 77
            int r2 = r2 + r3
            int r2 = r2 + r4
            r5.<init>(r2)
            java.lang.String r2 = "DeviceOrientationRequestInternal{deviceOrientationRequest="
            java.lang.String r3 = ", clients="
            G4.A.c(r5, r2, r0, r3, r1)
            java.lang.String r0 = ", tag='"
            java.lang.String r1 = "'}"
            java.lang.String r6 = F9.k.c(r5, r0, r6, r1)
            return r6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 1
            Pe.A r2 = r3.f11726a
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r5 = 2
            java.util.List<ne.c> r1 = r3.f11727b
            com.google.android.gms.internal.measurement.C4609h0.v(r4, r5, r1)
            r5 = 3
            java.lang.String r3 = r3.f11728c
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
