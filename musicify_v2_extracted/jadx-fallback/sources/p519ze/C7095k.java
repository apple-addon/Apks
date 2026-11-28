package p519ze;

/* JADX INFO: renamed from: ze.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7095k extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7095k> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p519ze.EnumC7098n f87489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Je.J f87490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f87491c;

    static {
            Je.O r0 = Je.L.f9341a
            Je.O r1 = Je.L.f9342b
            r2 = 2
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            Je.AbstractC1515s.q(r2, r0)
            ze.J r0 = new ze.J
            r0.<init>()
            p519ze.C7095k.CREATOR = r0
            return
    }

    public C7095k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C7095k(java.lang.String r2, byte[] r3, java.util.ArrayList r4) {
            r1 = this;
            Je.J r0 = Je.K.f9339b
            int r0 = r3.length
            Je.J r3 = Je.K.s(r0, r3)
            r1.<init>()
            p283ne.C5538m.h(r2)
            ze.n r2 = p519ze.EnumC7098n.a(r2)     // Catch: p519ze.EnumC7098n.a -> L18
            r1.f87489a = r2     // Catch: p519ze.EnumC7098n.a -> L18
            r1.f87490b = r3
            r1.f87491c = r4
            return
        L18:
            r1 = move-exception
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r1)
            throw r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p519ze.C7095k
            if (r0 != 0) goto L5
            goto L38
        L5:
            ze.k r3 = (p519ze.C7095k) r3
            ze.n r0 = r3.f87489a
            ze.n r1 = r2.f87489a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L12
            goto L38
        L12:
            Je.J r0 = r2.f87490b
            Je.J r1 = r3.f87490b
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 != 0) goto L1d
            goto L38
        L1d:
            java.util.ArrayList r2 = r2.f87491c
            java.util.ArrayList r3 = r3.f87491c
            if (r2 != 0) goto L25
            if (r3 == 0) goto L36
        L25:
            if (r2 == 0) goto L38
            if (r3 != 0) goto L2a
            goto L38
        L2a:
            boolean r0 = r2.containsAll(r3)
            if (r0 == 0) goto L38
            boolean r2 = r3.containsAll(r2)
            if (r2 == 0) goto L38
        L36:
            r2 = 1
            return r2
        L38:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            Je.J r0 = r2.f87490b
            java.util.ArrayList r1 = r2.f87491c
            ze.n r2 = r2.f87489a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    public final java.lang.String toString() {
            r5 = this;
            ze.n r0 = r5.f87489a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            Je.J r1 = r5.f87490b
            byte[] r1 = r1.u()
            java.lang.String r1 = com.apple.android.music.library3.librarypin.j.e(r1)
            java.util.ArrayList r5 = r5.f87491c
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r2 = "PublicKeyCredentialDescriptor{\n type="
            java.lang.String r3 = ", \n id="
            java.lang.String r4 = ", \n transports="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = "}"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            ze.n r0 = r2.f87489a
            java.lang.String r0 = r0.toString()
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r1, r0)
            Je.J r0 = r2.f87490b
            byte[] r0 = r0.u()
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.l(r3, r1, r0)
            r0 = 4
            java.util.ArrayList r2 = r2.f87491c
            com.google.android.gms.internal.measurement.C4609h0.v(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
