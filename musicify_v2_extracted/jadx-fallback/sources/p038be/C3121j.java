package p038be;

/* JADX INFO: renamed from: be.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3121j extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3121j> CREATOR = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p146ge.C4993b f36006H = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.cast.MediaInfo f36007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p038be.C3124m f36008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Boolean f36009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f36010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f36011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f36012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f36013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final org.json.JSONObject f36014h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f36015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.String f36016k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.String f36017x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f36018y;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaLoadRequestData"
            r0.<init>(r2, r1)
            p038be.C3121j.f36006H = r0
            be.W r0 = new be.W
            r0.<init>()
            p038be.C3121j.CREATOR = r0
            return
    }

    public C3121j(com.google.android.gms.cast.MediaInfo r1, p038be.C3124m r2, java.lang.Boolean r3, long r4, double r6, long[] r8, org.json.JSONObject r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, long r14) {
            r0 = this;
            r0.<init>()
            r0.f36007a = r1
            r0.f36008b = r2
            r0.f36009c = r3
            r0.f36010d = r4
            r0.f36011e = r6
            r0.f36012f = r8
            r0.f36014h = r9
            r0.f36015j = r10
            r0.f36016k = r11
            r0.l = r12
            r0.f36017x = r13
            r0.f36018y = r14
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p038be.C3121j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.j r8 = (p038be.C3121j) r8
            org.json.JSONObject r1 = r8.f36014h
            org.json.JSONObject r3 = r7.f36014h
            boolean r1 = p384se.d.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.google.android.gms.cast.MediaInfo r1 = r7.f36007a
            com.google.android.gms.cast.MediaInfo r3 = r8.f36007a
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L80
            be.m r1 = r7.f36008b
            be.m r3 = r8.f36008b
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L80
            java.lang.Boolean r1 = r7.f36009c
            java.lang.Boolean r3 = r8.f36009c
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L80
            long r3 = r7.f36010d
            long r5 = r8.f36010d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L80
            double r3 = r7.f36011e
            double r5 = r8.f36011e
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L80
            long[] r1 = r7.f36012f
            long[] r3 = r8.f36012f
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L80
            java.lang.String r1 = r7.f36015j
            java.lang.String r3 = r8.f36015j
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L80
            java.lang.String r1 = r7.f36016k
            java.lang.String r3 = r8.f36016k
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L80
            java.lang.String r1 = r7.l
            java.lang.String r3 = r8.l
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L80
            java.lang.String r1 = r7.f36017x
            java.lang.String r3 = r8.f36017x
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L80
            long r3 = r7.f36018y
            long r7 = r8.f36018y
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L80
            return r0
        L80:
            return r2
    }

    public final int hashCode() {
            r14 = this;
            long r0 = r14.f36010d
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            double r0 = r14.f36011e
            java.lang.Double r6 = java.lang.Double.valueOf(r0)
            org.json.JSONObject r0 = r14.f36014h
            java.lang.String r8 = java.lang.String.valueOf(r0)
            long r0 = r14.f36018y
            java.lang.Long r13 = java.lang.Long.valueOf(r0)
            com.google.android.gms.cast.MediaInfo r2 = r14.f36007a
            be.m r3 = r14.f36008b
            java.lang.Boolean r4 = r14.f36009c
            long[] r7 = r14.f36012f
            java.lang.String r9 = r14.f36015j
            java.lang.String r10 = r14.f36016k
            java.lang.String r11 = r14.l
            java.lang.String r12 = r14.f36017x
            java.lang.Object[] r14 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            int r14 = java.util.Arrays.hashCode(r14)
            return r14
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            org.json.JSONObject r0 = r4.f36014h
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            java.lang.String r0 = r0.toString()
        La:
            r4.f36013g = r0
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 2
            com.google.android.gms.cast.MediaInfo r2 = r4.f36007a
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 3
            be.m r2 = r4.f36008b
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r6 = 4
            java.lang.Boolean r1 = r4.f36009c
            com.google.android.gms.internal.measurement.C4609h0.j(r5, r6, r1)
            r6 = 5
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            long r2 = r4.f36010d
            r5.writeLong(r2)
            r6 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            double r2 = r4.f36011e
            r5.writeDouble(r2)
            r6 = 7
            long[] r2 = r4.f36012f
            com.google.android.gms.internal.measurement.C4609h0.q(r5, r6, r2)
            java.lang.String r6 = r4.f36013g
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r6)
            r6 = 9
            java.lang.String r2 = r4.f36015j
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r2)
            r6 = 10
            java.lang.String r2 = r4.f36016k
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r2)
            r6 = 11
            java.lang.String r2 = r4.l
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r2)
            r6 = 12
            java.lang.String r2 = r4.f36017x
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r2)
            r6 = 13
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            long r1 = r4.f36018y
            r5.writeLong(r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
