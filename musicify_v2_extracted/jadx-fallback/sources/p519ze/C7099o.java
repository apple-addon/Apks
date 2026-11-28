package p519ze;

/* JADX INFO: renamed from: ze.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7099o extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7099o> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Je.J f87497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f87498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f87499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f87500d;

    static {
            ze.N r0 = new ze.N
            r0.<init>()
            p519ze.C7099o.CREATOR = r0
            return
    }

    public C7099o(java.lang.String r2, java.lang.String r3, java.lang.String r4, byte[] r5) {
            r1 = this;
            p283ne.C5538m.h(r5)
            int r0 = r5.length
            Je.J r5 = Je.K.s(r0, r5)
            r1.<init>()
            r1.f87497a = r5
            p283ne.C5538m.h(r2)
            r1.f87498b = r2
            r1.f87499c = r3
            p283ne.C5538m.h(r4)
            r1.f87500d = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p519ze.C7099o
            if (r0 != 0) goto L5
            goto L31
        L5:
            ze.o r3 = (p519ze.C7099o) r3
            Je.J r0 = r3.f87497a
            Je.J r1 = r2.f87497a
            boolean r0 = p283ne.C5537l.a(r1, r0)
            if (r0 == 0) goto L31
            java.lang.String r0 = r2.f87498b
            java.lang.String r1 = r3.f87498b
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L31
            java.lang.String r0 = r2.f87499c
            java.lang.String r1 = r3.f87499c
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L31
            java.lang.String r2 = r2.f87500d
            java.lang.String r3 = r3.f87500d
            boolean r2 = p283ne.C5537l.a(r2, r3)
            if (r2 == 0) goto L31
            r2 = 1
            return r2
        L31:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            Je.J r0 = r3.f87497a
            java.lang.String r1 = r3.f87498b
            java.lang.String r2 = r3.f87499c
            java.lang.String r3 = r3.f87500d
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            Je.J r0 = r3.f87497a
            byte[] r0 = r0.u()
            java.lang.String r0 = com.apple.android.music.library3.librarypin.j.e(r0)
            java.lang.String r1 = "PublicKeyCredentialUserEntity{\n id="
            java.lang.String r2 = ", \n name='"
            java.lang.StringBuilder r0 = H.C1151a.h(r1, r0, r2)
            java.lang.String r1 = r3.f87498b
            r0.append(r1)
            java.lang.String r1 = "', \n icon='"
            r0.append(r1)
            java.lang.String r1 = r3.f87499c
            r0.append(r1)
            java.lang.String r1 = "', \n displayName='"
            r0.append(r1)
            java.lang.String r3 = r3.f87500d
            java.lang.String r1 = "'}"
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            Je.J r0 = r2.f87497a
            byte[] r0 = r0.u()
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.l(r3, r1, r0)
            r0 = 3
            java.lang.String r1 = r2.f87498b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 4
            java.lang.String r1 = r2.f87499c
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 5
            java.lang.String r2 = r2.f87500d
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
