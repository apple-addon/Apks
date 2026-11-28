package p227ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p304oe.a {
    public static final android.os.Parcelable.Creator<p227ke.c> CREATOR = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p227ke.c f62859d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p227ke.e f62860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f62861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f62862c;

    static {
            ke.o r0 = p227ke.o.f62884a
            p227ke.c.CREATOR = r0
            ke.c r0 = new ke.c
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            r0.f62862c = r2
            p227ke.c.f62859d = r0
            ke.c r0 = new ke.c
            r0.<init>(r1, r2)
            r1 = 1
            r0.f62862c = r1
            return
    }

    public c(p227ke.e r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f62860a = r1
            r0.f62861b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p227ke.c
            if (r0 != 0) goto L5
            goto L1f
        L5:
            ke.c r3 = (p227ke.c) r3
            ke.e r0 = r3.f62860a
            ke.e r1 = r2.f62860a
            boolean r0 = p283ne.C5537l.a(r1, r0)
            if (r0 == 0) goto L1f
            boolean r0 = r2.f62862c
            boolean r1 = r3.f62862c
            if (r0 != r1) goto L1f
            boolean r2 = r2.f62861b
            boolean r3 = r3.f62861b
            if (r2 != r3) goto L1f
            r2 = 1
            return r2
        L1f:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.f62862c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r2.f62861b
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            ke.e r2 = r2.f62860a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            ke.e r3 = r3.f62860a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 31
            r1.<init>(r0)
            java.lang.String r0 = "ApiMetadata(complianceOptions="
            java.lang.String r2 = ")"
            java.lang.String r3 = F9.k.c(r1, r0, r3, r2)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            boolean r0 = r3.f62862c
            if (r0 == 0) goto L17
            int r3 = r4.dataPosition()
            int r3 = r3 + (-4)
            r4.setDataPosition(r3)
            int r3 = r4.dataSize()
            int r3 = r3 + (-4)
            r4.setDataSize(r3)
            return
        L17:
            r0 = -204102970(0xfffffffff3d5a2c6, float:-3.385195E31)
            r4.writeInt(r0)
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            ke.e r1 = r3.f62860a
            r2 = 1
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r2, r1, r5)
            r5 = 4
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r5)
            boolean r3 = r3.f62861b
            r4.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
