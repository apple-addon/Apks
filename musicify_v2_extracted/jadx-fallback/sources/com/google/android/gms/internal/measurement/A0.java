package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.measurement.A0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f53384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Intent f53385c;

    static {
            com.google.android.gms.internal.measurement.D0 r0 = new com.google.android.gms.internal.measurement.D0
            r0.<init>()
            com.google.android.gms.internal.measurement.A0.CREATOR = r0
            return
    }

    public A0(int r1, java.lang.String r2, android.content.Intent r3) {
            r0 = this;
            r0.<init>()
            r0.f53383a = r1
            r0.f53384b = r2
            r0.f53385c = r3
            return
    }

    public static com.google.android.gms.internal.measurement.A0 a0(android.app.Activity r3) {
            com.google.android.gms.internal.measurement.A0 r0 = new com.google.android.gms.internal.measurement.A0
            int r1 = r3.hashCode()
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getCanonicalName()
            android.content.Intent r3 = r3.getIntent()
            r0.<init>(r1, r2, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.A0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.internal.measurement.A0 r5 = (com.google.android.gms.internal.measurement.A0) r5
            int r1 = r5.f53383a
            int r3 = r4.f53383a
            if (r3 != r1) goto L27
            java.lang.String r1 = r4.f53384b
            java.lang.String r3 = r5.f53384b
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L27
            android.content.Intent r4 = r4.f53385c
            android.content.Intent r5 = r5.f53385c
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f53383a
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 4
            r2 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r2, r1)
            int r1 = r3.f53383a
            r4.writeInt(r1)
            r1 = 2
            java.lang.String r2 = r3.f53384b
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 3
            android.content.Intent r3 = r3.f53385c
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r3, r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
