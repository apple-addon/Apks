package p038be;

/* JADX INFO: renamed from: be.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3120i extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3120i> CREATOR = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p146ge.C4993b f36001e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36005d;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaLiveSeekableRange"
            r0.<init>(r2, r1)
            p038be.C3120i.f36001e = r0
            be.V r0 = new be.V
            r0.<init>()
            p038be.C3120i.CREATOR = r0
            return
    }

    public C3120i(long r3, long r5, boolean r7, boolean r8) {
            r2 = this;
            r2.<init>()
            r0 = 0
            long r3 = java.lang.Math.max(r3, r0)
            r2.f36002a = r3
            long r3 = java.lang.Math.max(r5, r0)
            r2.f36003b = r3
            r2.f36004c = r7
            r2.f36005d = r8
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p038be.C3120i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.i r8 = (p038be.C3120i) r8
            long r3 = r8.f36002a
            long r5 = r7.f36002a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L29
            long r3 = r7.f36003b
            long r5 = r8.f36003b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L29
            boolean r1 = r7.f36004c
            boolean r3 = r8.f36004c
            if (r1 != r3) goto L29
            boolean r7 = r7.f36005d
            boolean r8 = r8.f36005d
            if (r7 != r8) goto L29
            return r0
        L29:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f36002a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r1 = r3.f36003b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            boolean r2 = r3.f36004c
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r3 = r3.f36005d
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            r0 = 2
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f36002a
            r5.writeLong(r2)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r0 = r4.f36003b
            r5.writeLong(r0)
            r0 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r0)
            boolean r1 = r4.f36004c
            r5.writeInt(r1)
            r1 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            boolean r4 = r4.f36005d
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
