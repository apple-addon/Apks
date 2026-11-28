package p206je;

/* JADX INFO: renamed from: je.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5157d extends p304oe.a {
    public static final android.os.Parcelable.Creator<p206je.C5157d> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @java.lang.Deprecated
    public final int f61149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61151d;

    static {
            je.n r0 = new je.n
            r0.<init>()
            p206je.C5157d.CREATOR = r0
            return
    }

    public C5157d(java.lang.String r1, int r2, long r3, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f61148a = r1
            r0.f61149b = r2
            r0.f61150c = r3
            r0.f61151d = r5
            return
    }

    public C5157d(java.lang.String r7, long r8) {
            r6 = this;
            r2 = -1
            r5 = 0
            r0 = r6
            r1 = r7
            r3 = r8
            r0.<init>(r1, r2, r3, r5)
            return
    }

    public final long a0() {
            r4 = this;
            r0 = -1
            long r2 = r4.f61150c
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Lc
            int r4 = r4.f61149b
            long r0 = (long) r4
            return r0
        Lc:
            return r2
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof p206je.C5157d
            r1 = 0
            if (r0 == 0) goto L25
            je.d r7 = (p206je.C5157d) r7
            java.lang.String r0 = r7.f61148a
            java.lang.String r2 = r6.f61148a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L25
            long r2 = r6.a0()
            long r4 = r7.a0()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L25
            boolean r6 = r6.f61151d
            boolean r7 = r7.f61151d
            if (r6 != r7) goto L25
            r6 = 1
            return r6
        L25:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.a0()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r1 = r2.f61151d
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = r2.f61148a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            ne.l$a r0 = new ne.l$a
            r0.<init>(r3)
            java.lang.String r1 = "name"
            java.lang.String r2 = r3.f61148a
            r0.a(r2, r1)
            long r1 = r3.a0()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "version"
            r0.a(r1, r2)
            boolean r3 = r3.f61151d
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r1 = "is_fully_rolled_out"
            r0.a(r3, r1)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r7 = 20293(0x4f45, float:2.8437E-41)
            int r7 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r7)
            r0 = 1
            java.lang.String r1 = r5.f61148a
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r0, r1)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r1)
            int r0 = r5.f61149b
            r6.writeInt(r0)
            long r2 = r5.a0()
            r0 = 8
            r4 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r4, r0)
            r6.writeLong(r2)
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r1)
            boolean r5 = r5.f61151d
            r6.writeInt(r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r7)
            return
    }
}
