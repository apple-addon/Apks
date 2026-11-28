package p519ze;

/* JADX INFO: renamed from: ze.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7096l extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7096l> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p519ze.EnumC7098n f87492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p519ze.C7090f f87493b;

    static {
            ze.K r0 = new ze.K
            r0.<init>()
            p519ze.C7096l.CREATOR = r0
            return
    }

    public C7096l(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            ze.n r1 = p519ze.EnumC7098n.a(r1)     // Catch: p519ze.EnumC7098n.a -> L1a
            r0.f87492a = r1     // Catch: p519ze.EnumC7098n.a -> L1a
            ze.f r1 = p519ze.C7090f.a(r2)     // Catch: p519ze.C7090f.a -> L13
            r0.f87493b = r1     // Catch: p519ze.C7090f.a -> L13
            return
        L13:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L1a:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p519ze.C7096l
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ze.l r4 = (p519ze.C7096l) r4
            ze.n r0 = r4.f87492a
            ze.n r2 = r3.f87492a
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            ze.f r3 = r3.f87493b
            ze.f r4 = r4.f87493b
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L1e
            r3 = 1
            return r3
        L1e:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            ze.n r0 = r1.f87492a
            ze.f r1 = r1.f87493b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            ze.n r0 = r4.f87492a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            ze.f r4 = r4.f87493b
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "PublicKeyCredentialParameters{\n type="
            java.lang.String r2 = ", \n algorithm="
            java.lang.String r3 = "\n }"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            ze.n r0 = r2.f87492a
            java.lang.String r0 = r0.toString()
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r1, r0)
            ze.f r2 = r2.f87493b
            java.lang.Enum r2 = r2.f87473a
            int r2 = r2.a()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.p(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
