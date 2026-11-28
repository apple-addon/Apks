package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class g extends p304oe.a {
    public static final android.os.Parcelable.Creator<Xd.g> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f26354b;

    static {
            Xd.t r0 = new Xd.t
            r0.<init>()
            Xd.g.CREATOR = r0
            return
    }

    public g(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Account identifier cannot be null"
            p283ne.C5538m.i(r2, r0)
            java.lang.String r2 = r2.trim()
            java.lang.String r0 = "Account identifier cannot be empty"
            p283ne.C5538m.f(r2, r0)
            r1.f26353a = r2
            p283ne.C5538m.e(r3)
            r1.f26354b = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Xd.g
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Xd.g r4 = (Xd.g) r4
            java.lang.String r0 = r4.f26353a
            java.lang.String r2 = r3.f26353a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L1e
            java.lang.String r3 = r3.f26354b
            java.lang.String r4 = r4.f26354b
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L1e
            r3 = 1
            return r3
        L1e:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f26353a
            java.lang.String r1 = r1.f26354b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 1
            java.lang.String r1 = r2.f26353a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 2
            java.lang.String r2 = r2.f26354b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
