package p038be;

/* JADX INFO: renamed from: be.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3114c extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3114c> CREATOR = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p146ge.C4993b f35971f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f35974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f35975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35976e;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "AdBreakStatus"
            r0.<init>(r2, r1)
            p038be.C3114c.f35971f = r0
            be.c0 r0 = new be.c0
            r0.<init>()
            p038be.C3114c.CREATOR = r0
            return
    }

    public C3114c(long r1, long r3, java.lang.String r5, java.lang.String r6, long r7) {
            r0 = this;
            r0.<init>()
            r0.f35972a = r1
            r0.f35973b = r3
            r0.f35974c = r5
            r0.f35975d = r6
            r0.f35976e = r7
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p038be.C3114c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.c r8 = (p038be.C3114c) r8
            long r3 = r8.f35972a
            long r5 = r7.f35972a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L39
            long r3 = r7.f35973b
            long r5 = r8.f35973b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L39
            java.lang.String r1 = r7.f35974c
            java.lang.String r3 = r8.f35974c
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L39
            java.lang.String r1 = r7.f35975d
            java.lang.String r3 = r8.f35975d
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L39
            long r3 = r7.f35976e
            long r7 = r8.f35976e
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L39
            return r0
        L39:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            long r0 = r4.f35972a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r1 = r4.f35973b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r2 = r4.f35976e
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = r4.f35974c
            java.lang.String r4 = r4.f35975d
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r3, r4, r2}
            int r4 = java.util.Arrays.hashCode(r4)
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            r0 = 2
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f35972a
            r5.writeLong(r2)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f35973b
            r5.writeLong(r2)
            r0 = 4
            java.lang.String r2 = r4.f35974c
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r2)
            r0 = 5
            java.lang.String r2 = r4.f35975d
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r2)
            r0 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r0 = r4.f35976e
            r5.writeLong(r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
