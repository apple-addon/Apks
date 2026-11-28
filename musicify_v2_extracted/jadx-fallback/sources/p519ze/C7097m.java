package p519ze;

/* JADX INFO: renamed from: ze.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7097m extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7097m> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f87494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f87495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f87496c;

    static {
            ze.L r0 = new ze.L
            r0.<init>()
            p519ze.C7097m.CREATOR = r0
            return
    }

    public C7097m(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f87494a = r1
            p283ne.C5538m.h(r2)
            r0.f87495b = r2
            r0.f87496c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p519ze.C7097m
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ze.m r4 = (p519ze.C7097m) r4
            java.lang.String r0 = r4.f87494a
            java.lang.String r2 = r3.f87494a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L28
            java.lang.String r0 = r3.f87495b
            java.lang.String r2 = r4.f87495b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L28
            java.lang.String r3 = r3.f87496c
            java.lang.String r4 = r4.f87496c
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L28
            r3 = 1
            return r3
        L28:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f87495b
            java.lang.String r1 = r2.f87496c
            java.lang.String r2 = r2.f87494a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PublicKeyCredentialRpEntity{\n id='"
            r0.<init>(r1)
            java.lang.String r1 = r2.f87494a
            r0.append(r1)
            java.lang.String r1 = "', \n name='"
            r0.append(r1)
            java.lang.String r1 = r2.f87495b
            r0.append(r1)
            java.lang.String r1 = "', \n icon='"
            r0.append(r1)
            java.lang.String r2 = r2.f87496c
            java.lang.String r1 = "'}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            java.lang.String r1 = r2.f87494a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 3
            java.lang.String r1 = r2.f87495b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 4
            java.lang.String r2 = r2.f87496c
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
