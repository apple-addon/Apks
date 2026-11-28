package p519ze;

/* JADX INFO: renamed from: ze.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7089e extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7089e> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p519ze.EnumC7086b f87469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Boolean f87470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p519ze.EnumC7104u f87471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p519ze.r f87472d;

    static {
            ze.Z r0 = new ze.Z
            r0.<init>()
            p519ze.C7089e.CREATOR = r0
            return
    }

    public C7089e(java.lang.String r2, java.lang.Boolean r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            r1.<init>()
            r0 = 0
            if (r2 != 0) goto L8
            r2 = r0
            goto Lc
        L8:
            ze.b r2 = p519ze.EnumC7086b.a(r2)     // Catch: java.lang.Throwable -> L24
        Lc:
            r1.f87469a = r2     // Catch: java.lang.Throwable -> L24
            r1.f87470b = r3     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L14
            r2 = r0
            goto L18
        L14:
            ze.u r2 = p519ze.EnumC7104u.a(r4)     // Catch: java.lang.Throwable -> L24
        L18:
            r1.f87471c = r2     // Catch: java.lang.Throwable -> L24
            if (r5 != 0) goto L1d
            goto L21
        L1d:
            ze.r r0 = p519ze.r.a(r5)     // Catch: java.lang.Throwable -> L24
        L21:
            r1.f87472d = r0     // Catch: java.lang.Throwable -> L24
            return
        L24:
            r1 = move-exception
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r1)
            throw r2
    }

    public final p519ze.r a0() {
            r1 = this;
            ze.r r0 = r1.f87472d
            if (r0 != 0) goto L13
            r0 = 0
            java.lang.Boolean r1 = r1.f87470b
            if (r1 == 0) goto L13
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L10
            return r0
        L10:
            ze.r r1 = p519ze.r.RESIDENT_KEY_REQUIRED
            return r1
        L13:
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p519ze.C7089e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ze.e r4 = (p519ze.C7089e) r4
            ze.b r0 = r4.f87469a
            ze.b r2 = r3.f87469a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L36
            java.lang.Boolean r0 = r3.f87470b
            java.lang.Boolean r2 = r4.f87470b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L36
            ze.u r0 = r3.f87471c
            ze.u r2 = r4.f87471c
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L36
            ze.r r3 = r3.a0()
            ze.r r4 = r4.a0()
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L36
            r3 = 1
            return r3
        L36:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            ze.u r0 = r3.f87471c
            ze.r r1 = r3.a0()
            ze.b r2 = r3.f87469a
            java.lang.Boolean r3 = r3.f87470b
            java.lang.Object[] r3 = new java.lang.Object[]{r2, r3, r0, r1}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            ze.b r0 = r5.f87469a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            ze.u r1 = r5.f87471c
            java.lang.String r1 = java.lang.String.valueOf(r1)
            ze.r r2 = r5.f87472d
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "AuthenticatorSelectionCriteria{\n attachment="
            java.lang.String r4 = ", \n requireResidentKey="
            java.lang.StringBuilder r0 = H.C1151a.h(r3, r0, r4)
            java.lang.Boolean r5 = r5.f87470b
            r0.append(r5)
            java.lang.String r5 = ", \n requireUserVerification="
            r0.append(r5)
            r0.append(r1)
            java.lang.String r5 = ", \n residentKeyRequirement="
            r0.append(r5)
            java.lang.String r5 = "\n }"
            java.lang.String r5 = J3.B.a(r0, r2, r5)
            return r5
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            r0 = 0
            ze.b r1 = r3.f87469a
            if (r1 != 0) goto Ld
            r1 = r0
            goto L11
        Ld:
            java.lang.String r1 = r1.toString()
        L11:
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r2, r1)
            r1 = 3
            java.lang.Boolean r2 = r3.f87470b
            com.google.android.gms.internal.measurement.C4609h0.j(r4, r1, r2)
            ze.u r1 = r3.f87471c
            if (r1 != 0) goto L21
            r1 = r0
            goto L25
        L21:
            java.lang.String r1 = r1.toString()
        L25:
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r2, r1)
            ze.r r3 = r3.a0()
            if (r3 != 0) goto L30
            goto L34
        L30:
            java.lang.String r0 = r3.toString()
        L34:
            r3 = 5
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r3, r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
