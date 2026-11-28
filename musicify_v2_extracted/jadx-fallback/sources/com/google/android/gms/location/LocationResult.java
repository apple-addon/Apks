package com.google.android.gms.location;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationResult extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationResult> CREATOR = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.List<android.location.Location> f54202b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<android.location.Location> f54203a;

    static {
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            com.google.android.gms.location.LocationResult.f54202b = r0
            Pe.w r0 = new Pe.w
            r0.<init>()
            com.google.android.gms.location.LocationResult.CREATOR = r0
            return
    }

    public LocationResult(java.util.List<android.location.Location> r1) {
            r0 = this;
            r0.<init>()
            r0.f54203a = r1
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            boolean r0 = r8 instanceof com.google.android.gms.location.LocationResult
            r1 = 0
            if (r0 == 0) goto L41
            com.google.android.gms.location.LocationResult r8 = (com.google.android.gms.location.LocationResult) r8
            java.util.List<android.location.Location> r0 = r8.f54203a
            int r0 = r0.size()
            java.util.List<android.location.Location> r7 = r7.f54203a
            int r2 = r7.size()
            if (r0 == r2) goto L16
            return r1
        L16:
            java.util.List<android.location.Location> r8 = r8.f54203a
            java.util.Iterator r8 = r8.iterator()
            java.util.Iterator r7 = r7.iterator()
        L20:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r7.next()
            android.location.Location r0 = (android.location.Location) r0
            java.lang.Object r2 = r8.next()
            android.location.Location r2 = (android.location.Location) r2
            long r3 = r0.getTime()
            long r5 = r2.getTime()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L20
            return r1
        L3f:
            r7 = 1
            return r7
        L41:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            java.util.List<android.location.Location> r5 = r5.f54203a
            java.util.Iterator r5 = r5.iterator()
            r0 = 17
        L8:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r5.next()
            android.location.Location r1 = (android.location.Location) r1
            long r1 = r1.getTime()
            int r0 = r0 * 31
            r3 = 32
            long r3 = r1 >>> r3
            long r1 = r1 ^ r3
            int r1 = (int) r1
            int r0 = r0 + r1
            goto L8
        L22:
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.util.List<android.location.Location> r3 = r3.f54203a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 27
            r1.<init>(r0)
            java.lang.String r0 = "LocationResult[locations: "
            java.lang.String r2 = "]"
            java.lang.String r3 = F9.k.c(r1, r0, r3, r2)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            r0 = 1
            java.util.List<android.location.Location> r1 = r1.f54203a
            com.google.android.gms.internal.measurement.C4609h0.v(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
