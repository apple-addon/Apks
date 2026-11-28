package p519ze;

/* JADX INFO: renamed from: ze.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7109z extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7109z> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87505a;

    static {
            ze.A r0 = new ze.A
            r0.<init>()
            p519ze.C7109z.CREATOR = r0
            return
    }

    public C7109z(boolean r1) {
            r0 = this;
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r1 = r1.booleanValue()
            r0.f87505a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p519ze.C7109z
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ze.z r3 = (p519ze.C7109z) r3
            boolean r2 = r2.f87505a
            boolean r3 = r3.f87505a
            if (r2 != r3) goto L10
            r2 = 1
            return r2
        L10:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            boolean r0 = r0.f87505a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 4
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            boolean r2 = r2.f87505a
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
