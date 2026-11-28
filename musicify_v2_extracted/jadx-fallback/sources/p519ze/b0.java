package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.b0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Je.J f87454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Je.J f87455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Je.J f87456d;

    static {
            ze.c0 r0 = new ze.c0
            r0.<init>()
            p519ze.b0.CREATOR = r0
            return
    }

    public b0(long r2, byte[] r4, byte[] r5, byte[] r6) {
            r1 = this;
            p283ne.C5538m.h(r4)
            int r0 = r4.length
            Je.J r4 = Je.K.s(r0, r4)
            p283ne.C5538m.h(r5)
            int r0 = r5.length
            Je.J r5 = Je.K.s(r0, r5)
            p283ne.C5538m.h(r6)
            int r0 = r6.length
            Je.J r6 = Je.K.s(r0, r6)
            r1.<init>()
            r1.f87453a = r2
            r1.f87454b = r4
            r1.f87455c = r5
            r1.f87456d = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof p519ze.b0
            if (r0 != 0) goto L5
            goto L2f
        L5:
            ze.b0 r5 = (p519ze.b0) r5
            long r0 = r5.f87453a
            long r2 = r4.f87453a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L2f
            Je.J r0 = r4.f87454b
            Je.J r1 = r5.f87454b
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L2f
            Je.J r0 = r4.f87455c
            Je.J r1 = r5.f87455c
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L2f
            Je.J r4 = r4.f87456d
            Je.J r5 = r5.f87456d
            boolean r4 = p283ne.C5537l.a(r4, r5)
            if (r4 == 0) goto L2f
            r4 = 1
            return r4
        L2f:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f87453a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            Je.J r1 = r3.f87454b
            Je.J r2 = r3.f87455c
            Je.J r3 = r3.f87456d
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 8
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            long r0 = r2.f87453a
            r3.writeLong(r0)
            Je.J r0 = r2.f87454b
            byte[] r0 = r0.u()
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.l(r3, r1, r0)
            Je.J r0 = r2.f87455c
            byte[] r0 = r0.u()
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.l(r3, r1, r0)
            Je.J r2 = r2.f87456d
            byte[] r2 = r2.u()
            r0 = 4
            com.google.android.gms.internal.measurement.C4609h0.l(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
