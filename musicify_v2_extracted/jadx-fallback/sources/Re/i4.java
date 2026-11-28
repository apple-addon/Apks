package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i4 extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.i4> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f17890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Long f17892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f17893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f17894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Double f17895g;

    static {
            Re.m4 r0 = new Re.m4
            r0.<init>()
            Re.i4.CREATOR = r0
            return
    }

    public i4(int r1, java.lang.String r2, long r3, java.lang.Long r5, java.lang.Float r6, java.lang.String r7, java.lang.String r8, java.lang.Double r9) {
            r0 = this;
            r0.<init>()
            r0.f17889a = r1
            r0.f17890b = r2
            r0.f17891c = r3
            r0.f17892d = r5
            r2 = 1
            if (r1 != r2) goto L1d
            if (r6 == 0) goto L19
            double r1 = r6.doubleValue()
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            goto L1a
        L19:
            r1 = 0
        L1a:
            r0.f17895g = r1
            goto L1f
        L1d:
            r0.f17895g = r9
        L1f:
            r0.f17893e = r7
            r0.f17894f = r8
            return
    }

    public i4(long r2, java.lang.Object r4, java.lang.String r5, java.lang.String r6) {
            r1 = this;
            r1.<init>()
            p283ne.C5538m.e(r5)
            r0 = 2
            r1.f17889a = r0
            r1.f17890b = r5
            r1.f17891c = r2
            r1.f17894f = r6
            r2 = 0
            if (r4 != 0) goto L19
            r1.f17892d = r2
            r1.f17895g = r2
            r1.f17893e = r2
            return
        L19:
            boolean r3 = r4 instanceof java.lang.Long
            if (r3 == 0) goto L26
            java.lang.Long r4 = (java.lang.Long) r4
            r1.f17892d = r4
            r1.f17895g = r2
            r1.f17893e = r2
            return
        L26:
            boolean r3 = r4 instanceof java.lang.String
            if (r3 == 0) goto L33
            r1.f17892d = r2
            r1.f17895g = r2
            java.lang.String r4 = (java.lang.String) r4
            r1.f17893e = r4
            return
        L33:
            boolean r3 = r4 instanceof java.lang.Double
            if (r3 == 0) goto L40
            r1.f17892d = r2
            java.lang.Double r4 = (java.lang.Double) r4
            r1.f17895g = r4
            r1.f17893e = r2
            return
        L40:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "User attribute given of un-supported type"
            r1.<init>(r2)
            throw r1
    }

    public i4(Re.l4 r7) {
            r6 = this;
            java.lang.String r4 = r7.f17983c
            java.lang.Object r3 = r7.f17985e
            java.lang.String r5 = r7.f17982b
            long r1 = r7.f17984d
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            return
    }

    public final java.lang.Object a() {
            r1 = this;
            java.lang.Long r0 = r1.f17892d
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.Double r0 = r1.f17895g
            if (r0 == 0) goto La
            return r0
        La:
            java.lang.String r1 = r1.f17893e
            if (r1 == 0) goto Lf
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r7 = 20293(0x4f45, float:2.8437E-41)
            int r7 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r7)
            r0 = 1
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r1)
            int r0 = r5.f17889a
            r6.writeInt(r0)
            r0 = 2
            java.lang.String r2 = r5.f17890b
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r0, r2)
            r0 = 3
            r2 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r0, r2)
            long r3 = r5.f17891c
            r6.writeLong(r3)
            java.lang.Long r0 = r5.f17892d
            if (r0 != 0) goto L26
            goto L30
        L26:
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            long r0 = r0.longValue()
            r6.writeLong(r0)
        L30:
            r0 = 6
            java.lang.String r1 = r5.f17893e
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r0, r1)
            r0 = 7
            java.lang.String r1 = r5.f17894f
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r0, r1)
            java.lang.Double r5 = r5.f17895g
            if (r5 != 0) goto L41
            goto L4b
        L41:
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r2, r2)
            double r0 = r5.doubleValue()
            r6.writeDouble(r0)
        L4b:
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r7)
            return
    }
}
