package p283ne;

/* JADX INFO: renamed from: ne.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5528c extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.C5528c> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65963b;

    static {
            ne.r r0 = new ne.r
            r0.<init>()
            p283ne.C5528c.CREATOR = r0
            return
    }

    public C5528c(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f65962a = r1
            r0.f65963b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p283ne.C5528c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ne.c r5 = (p283ne.C5528c) r5
            int r1 = r5.f65962a
            int r3 = r4.f65962a
            if (r1 != r3) goto L1d
            java.lang.String r5 = r5.f65963b
            java.lang.String r4 = r4.f65963b
            boolean r4 = p283ne.C5537l.a(r5, r4)
            if (r4 == 0) goto L1d
            return r0
        L1d:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f65962a
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            int r0 = r4.f65962a
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.String r4 = r4.f65963b
            java.lang.String r2 = java.lang.String.valueOf(r4)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = r1 + 1
            int r1 = r1 + r2
            r3.<init>(r1)
            r3.append(r0)
            java.lang.String r0 = ":"
            r3.append(r0)
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 4
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            int r0 = r2.f65962a
            r3.writeInt(r0)
            java.lang.String r2 = r2.f65963b
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
