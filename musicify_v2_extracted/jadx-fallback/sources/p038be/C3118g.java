package p038be;

/* JADX INFO: renamed from: be.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3118g extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3118g> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f35995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f35996b;

    static {
            be.v r0 = new be.v
            r0.<init>()
            p038be.C3118g.CREATOR = r0
            return
    }

    public C3118g(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f35995a = r1
            r0.f35996b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p038be.C3118g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.g r5 = (p038be.C3118g) r5
            java.lang.String r1 = r5.f35995a
            java.lang.String r3 = r4.f35995a
            boolean r1 = p283ne.C5537l.a(r3, r1)
            if (r1 == 0) goto L21
            java.lang.String r4 = r4.f35996b
            java.lang.String r5 = r5.f35996b
            boolean r4 = p283ne.C5537l.a(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f35995a
            java.lang.String r1 = r1.f35996b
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
            java.lang.String r1 = r2.f35995a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 2
            java.lang.String r2 = r2.f35996b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
