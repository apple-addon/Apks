package p146ge;

/* JADX INFO: renamed from: ge.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4997f extends p304oe.a {
    public static final android.os.Parcelable.Creator<p146ge.C4997f> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f58784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p038be.C3115d f58787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p038be.C3135y f58789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f58790g;

    static {
            ge.g r0 = new ge.g
            r0.<init>()
            p146ge.C4997f.CREATOR = r0
            return
    }

    public C4997f() {
            r10 = this;
            r7 = 0
            r8 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r3 = 0
            r4 = -1
            r5 = 0
            r6 = -1
            r0 = r10
            r0.<init>(r1, r3, r4, r5, r6, r7, r8)
            return
    }

    public C4997f(double r1, boolean r3, int r4, p038be.C3115d r5, int r6, p038be.C3135y r7, double r8) {
            r0 = this;
            r0.<init>()
            r0.f58784a = r1
            r0.f58785b = r3
            r0.f58786c = r4
            r0.f58787d = r5
            r0.f58788e = r6
            r0.f58789f = r7
            r0.f58790g = r8
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r8 != r7) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p146ge.C4997f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ge.f r8 = (p146ge.C4997f) r8
            double r3 = r8.f58784a
            double r5 = r7.f58784a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L41
            boolean r1 = r7.f58785b
            boolean r3 = r8.f58785b
            if (r1 != r3) goto L41
            int r1 = r7.f58786c
            int r3 = r8.f58786c
            if (r1 != r3) goto L41
            be.d r1 = r7.f58787d
            be.d r3 = r8.f58787d
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L41
            int r1 = r7.f58788e
            int r3 = r8.f58788e
            if (r1 != r3) goto L41
            be.y r1 = r7.f58789f
            boolean r1 = p146ge.C4992a.d(r1, r1)
            if (r1 == 0) goto L41
            double r3 = r7.f58790g
            double r7 = r8.f58790g
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L41
            return r0
        L41:
            return r2
    }

    public final int hashCode() {
            r9 = this;
            double r0 = r9.f58784a
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            boolean r0 = r9.f58785b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            int r0 = r9.f58786c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r0 = r9.f58788e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            double r0 = r9.f58790g
            java.lang.Double r8 = java.lang.Double.valueOf(r0)
            be.d r5 = r9.f58787d
            be.y r7 = r9.f58789f
            java.lang.Object[] r9 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8}
            int r9 = java.util.Arrays.hashCode(r9)
            return r9
    }

    public final java.lang.String toString() {
            r3 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            double r1 = r3.f58784a
            java.lang.Double r3 = java.lang.Double.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r1 = "volume=%f"
            java.lang.String r3 = java.lang.String.format(r0, r1, r3)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r0)
            r1 = 2
            r2 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            double r3 = r5.f58784a
            r6.writeDouble(r3)
            r1 = 3
            r3 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r3)
            boolean r1 = r5.f58785b
            r6.writeInt(r1)
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r3, r3)
            int r1 = r5.f58786c
            r6.writeInt(r1)
            r1 = 5
            be.d r4 = r5.f58787d
            com.google.android.gms.internal.measurement.C4609h0.r(r6, r1, r4, r7)
            r1 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r3)
            int r1 = r5.f58788e
            r6.writeInt(r1)
            r1 = 7
            be.y r3 = r5.f58789f
            com.google.android.gms.internal.measurement.C4609h0.r(r6, r1, r3, r7)
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r2, r2)
            double r1 = r5.f58790g
            r6.writeDouble(r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r0)
            return
    }
}
