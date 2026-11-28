package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4560a0 extends com.google.android.gms.internal.measurement.AbstractC4574c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f53675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.EnumC4588e0 f53676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.EnumC4581d0 f53677d;

    public C4560a0(com.google.android.gms.internal.measurement.EnumC4588e0 r2, com.google.android.gms.internal.measurement.EnumC4581d0 r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.f53675b = r0
            r1.f53676c = r2
            r1.f53677d = r3
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final com.google.android.gms.internal.measurement.EnumC4588e0 a() {
            r0 = this;
            com.google.android.gms.internal.measurement.e0 r0 = r0.f53676c
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final com.google.android.gms.internal.measurement.EnumC4581d0 b() {
            r0 = this;
            com.google.android.gms.internal.measurement.d0 r0 = r0.f53677d
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f53675b
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4574c0
    public final boolean d() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L33
        L3:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.AbstractC4574c0
            if (r0 == 0) goto L35
            com.google.android.gms.internal.measurement.c0 r3 = (com.google.android.gms.internal.measurement.AbstractC4574c0) r3
            java.lang.String r0 = r3.c()
            java.lang.String r1 = r2.f53675b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L35
            boolean r0 = r3.d()
            if (r0 != 0) goto L35
            com.google.android.gms.internal.measurement.e0 r0 = r2.f53676c
            com.google.android.gms.internal.measurement.e0 r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L35
            com.google.android.gms.internal.measurement.d0 r2 = r2.f53677d
            com.google.android.gms.internal.measurement.d0 r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L35
        L33:
            r2 = 1
            return r2
        L35:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f53675b
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            r0 = r0 ^ 1237(0x4d5, float:1.733E-42)
            int r0 = r0 * r1
            com.google.android.gms.internal.measurement.e0 r1 = r2.f53676c
            int r1 = r1.hashCode()
            r0 = r0 ^ r1
            r1 = 583896283(0x22cd8cdb, float:5.5714498E-18)
            int r0 = r0 * r1
            com.google.android.gms.internal.measurement.d0 r2 = r2.f53677d
            int r2 = r2.hashCode()
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r5 = this;
            com.google.android.gms.internal.measurement.e0 r0 = r5.f53676c
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.google.android.gms.internal.measurement.d0 r1 = r5.f53677d
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "FileComplianceOptions{fileOwner="
            r2.<init>(r3)
            java.lang.String r5 = r5.f53675b
            java.lang.String r3 = ", hasDifferentDmaOwner=false, fileChecks="
            java.lang.String r4 = ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose="
            G4.A.c(r2, r5, r3, r0, r4)
            java.lang.String r5 = "}"
            java.lang.String r5 = J3.B.a(r2, r1, r5)
            return r5
    }
}
