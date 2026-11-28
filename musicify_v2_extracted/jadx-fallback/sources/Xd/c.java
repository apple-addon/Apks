package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p304oe.a {
    public static final android.os.Parcelable.Creator<Xd.c> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26342a;

    static {
            Xd.k r0 = new Xd.k
            r0.<init>()
            Xd.c.CREATOR = r0
            return
    }

    public c(int r1) {
            r0 = this;
            r0.<init>()
            r0.f26342a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Xd.c
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            Xd.c r2 = (Xd.c) r2
            int r1 = r1.f26342a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r2.f26342a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r1 = p283ne.C5537l.a(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f26342a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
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
            int r2 = r2.f26342a
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
