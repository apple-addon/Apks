package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.E> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Je.J f87446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Je.J f87447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Je.J f87448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f87449d;

    static {
            ze.F r0 = new ze.F
            r0.<init>()
            p519ze.E.CREATOR = r0
            Je.N r0 = new Je.N
            r1 = 1
            r0.<init>(r1)
            Je.N r0 = new Je.N
            r1 = 2
            r0.<init>(r1)
            Je.N r0 = new Je.N
            r1 = 3
            r0.<init>(r1)
            Je.N r0 = new Je.N
            r1 = 4
            r0.<init>(r1)
            return
    }

    public E(Je.J r1, Je.J r2, Je.J r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f87446a = r1
            r0.f87447b = r2
            r0.f87448c = r3
            r0.f87449d = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p519ze.E
            if (r0 != 0) goto L5
            goto L2d
        L5:
            ze.E r3 = (p519ze.E) r3
            Je.J r0 = r3.f87446a
            Je.J r1 = r2.f87446a
            boolean r0 = p283ne.C5537l.a(r1, r0)
            if (r0 == 0) goto L2d
            Je.J r0 = r2.f87447b
            Je.J r1 = r3.f87447b
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L2d
            Je.J r0 = r2.f87448c
            Je.J r1 = r3.f87448c
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L2d
            int r2 = r2.f87449d
            int r3 = r3.f87449d
            if (r2 != r3) goto L2d
            r2 = 1
            return r2
        L2d:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f87449d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Je.J r1 = r3.f87447b
            Je.J r2 = r3.f87448c
            Je.J r3 = r3.f87446a
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r1, r2, r0}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r6 = this;
            r0 = 0
            Je.J r1 = r6.f87446a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            byte[] r1 = r1.u()
        Lb:
            java.lang.String r1 = com.apple.android.music.library3.librarypin.j.e(r1)
            Je.J r2 = r6.f87447b
            if (r2 != 0) goto L15
            r2 = r0
            goto L19
        L15:
            byte[] r2 = r2.u()
        L19:
            java.lang.String r2 = com.apple.android.music.library3.librarypin.j.e(r2)
            Je.J r3 = r6.f87448c
            if (r3 != 0) goto L22
            goto L26
        L22:
            byte[] r0 = r3.u()
        L26:
            java.lang.String r0 = com.apple.android.music.library3.librarypin.j.e(r0)
            java.lang.String r3 = "HmacSecretExtension{coseKeyAgreement="
            java.lang.String r4 = ", saltEnc="
            java.lang.String r5 = ", saltAuth="
            java.lang.StringBuilder r1 = A6.m.b(r3, r1, r4, r2, r5)
            r1.append(r0)
            java.lang.String r0 = ", getPinUvAuthProtocol="
            r1.append(r0)
            int r6 = r6.f87449d
            java.lang.String r0 = "}"
            java.lang.String r6 = G8.m.b(r6, r0, r1)
            return r6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            r0 = 0
            Je.J r1 = r3.f87446a
            if (r1 != 0) goto Ld
            r1 = r0
            goto L11
        Ld:
            byte[] r1 = r1.u()
        L11:
            r2 = 1
            com.google.android.gms.internal.measurement.C4609h0.l(r4, r2, r1)
            Je.J r1 = r3.f87447b
            if (r1 != 0) goto L1b
            r1 = r0
            goto L1f
        L1b:
            byte[] r1 = r1.u()
        L1f:
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.l(r4, r2, r1)
            Je.J r1 = r3.f87448c
            if (r1 != 0) goto L28
            goto L2c
        L28:
            byte[] r0 = r1.u()
        L2c:
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.l(r4, r1, r0)
            r0 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r0)
            int r3 = r3.f87449d
            r4.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
