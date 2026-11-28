package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4720x0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.measurement.C4720x0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f53918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f53920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f53921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f53922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.Bundle f53923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f53924h;

    static {
            com.google.android.gms.internal.measurement.B0 r0 = new com.google.android.gms.internal.measurement.B0
            r0.<init>()
            com.google.android.gms.internal.measurement.C4720x0.CREATOR = r0
            return
    }

    public C4720x0(long r1, long r3, boolean r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, android.os.Bundle r9, java.lang.String r10) {
            r0 = this;
            r0.<init>()
            r0.f53917a = r1
            r0.f53918b = r3
            r0.f53919c = r5
            r0.f53920d = r6
            r0.f53921e = r7
            r0.f53922f = r8
            r0.f53923g = r9
            r0.f53924h = r10
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            r0 = 1
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f53917a
            r5.writeLong(r2)
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f53918b
            r5.writeLong(r2)
            r0 = 3
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r2)
            boolean r0 = r4.f53919c
            r5.writeInt(r0)
            java.lang.String r0 = r4.f53920d
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r0)
            r0 = 5
            java.lang.String r2 = r4.f53921e
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r2)
            r0 = 6
            java.lang.String r2 = r4.f53922f
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r2)
            r0 = 7
            android.os.Bundle r2 = r4.f53923g
            com.google.android.gms.internal.measurement.C4609h0.k(r5, r0, r2)
            java.lang.String r4 = r4.f53924h
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
