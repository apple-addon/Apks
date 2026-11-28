package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f87445a;

    static {
            ze.D r0 = new ze.D
            r0.<init>()
            p519ze.C.CREATOR = r0
            return
    }

    public C(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f87445a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p519ze.C
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            ze.C r2 = (p519ze.C) r2
            java.lang.String r1 = r1.f87445a
            java.lang.String r2 = r2.f87445a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f87445a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            r0 = 1
            java.lang.String r1 = r1.f87445a
            com.google.android.gms.internal.measurement.C4609h0.s(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
