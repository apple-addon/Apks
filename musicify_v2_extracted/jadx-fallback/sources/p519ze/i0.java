package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.i0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87476a;

    static {
            ze.w r0 = new ze.w
            r0.<init>()
            p519ze.i0.CREATOR = r0
            return
    }

    public i0(boolean r1) {
            r0 = this;
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r1 = r1.booleanValue()
            r0.f87476a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p519ze.i0
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ze.i0 r3 = (p519ze.i0) r3
            boolean r2 = r2.f87476a
            boolean r3 = r3.f87476a
            if (r2 != r3) goto L10
            r2 = 1
            return r2
        L10:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            boolean r0 = r0.f87476a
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
            boolean r2 = r2.f87476a
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
