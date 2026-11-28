package p519ze;

/* JADX INFO: renamed from: ze.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7107x extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7107x> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87504a;

    static {
            ze.y r0 = new ze.y
            r0.<init>()
            p519ze.C7107x.CREATOR = r0
            return
    }

    public C7107x(long r1) {
            r0 = this;
            r0.<init>()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r1 = r1.longValue()
            r0.f87504a = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof p519ze.C7107x
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ze.x r5 = (p519ze.C7107x) r5
            long r2 = r4.f87504a
            long r4 = r5.f87504a
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L12
            r4 = 1
            return r4
        L12:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f87504a
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 8
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            long r0 = r2.f87504a
            r3.writeLong(r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
