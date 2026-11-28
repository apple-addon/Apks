package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.f0> CREATOR = null;

    static {
            ze.g0 r0 = new ze.g0
            r0.<init>()
            p519ze.f0.CREATOR = r0
            return
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof p519ze.f0
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            r0 = 1
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "DevicePublicKeyExtension{devicePublicKey=false}"
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r1 = 20293(0x4f45, float:2.8437E-41)
            int r1 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r1)
            r3 = 4
            r0 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r2, r0, r3)
            r3 = 0
            r2.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r1)
            return
    }
}
