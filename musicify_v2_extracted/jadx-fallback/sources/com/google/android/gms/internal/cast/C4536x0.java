package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4536x0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.cast.C4536x0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53361b;

    static {
            com.google.android.gms.internal.cast.y0 r0 = new com.google.android.gms.internal.cast.y0
            r0.<init>()
            com.google.android.gms.internal.cast.C4536x0.CREATOR = r0
            return
    }

    public C4536x0(boolean r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f53360a = r1
            r0.f53361b = r2
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            boolean r0 = r2.f53360a
            r3.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r2 = r2.f53361b
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
