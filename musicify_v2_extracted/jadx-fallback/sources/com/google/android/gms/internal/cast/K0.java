package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.cast.K0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f52939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f52941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52942f;

    static {
            com.google.android.gms.internal.cast.L0 r0 = new com.google.android.gms.internal.cast.L0
            r0.<init>()
            com.google.android.gms.internal.cast.K0.CREATOR = r0
            return
    }

    public K0(int r2, boolean r3, java.util.ArrayList r4, int r5, java.lang.String r6, boolean r7) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f52939c = r0
            r1.f52937a = r2
            r1.f52938b = r3
            if (r4 == 0) goto L13
            r0.addAll(r4)
        L13:
            r1.f52940d = r5
            r1.f52941e = r6
            r1.f52942f = r7
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            int r0 = r3.f52937a
            r4.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f52938b
            r4.writeInt(r0)
            java.util.ArrayList r0 = r3.f52939c
            com.google.android.gms.internal.measurement.C4609h0.t(r4, r1, r0)
            r0 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            int r0 = r3.f52940d
            r4.writeInt(r0)
            r0 = 6
            java.lang.String r2 = r3.f52941e
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
            r0 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r3 = r3.f52942f
            r4.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
