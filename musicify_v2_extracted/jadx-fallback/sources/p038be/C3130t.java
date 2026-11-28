package p038be;

/* JADX INFO: renamed from: be.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3130t extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3130t> CREATOR = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p146ge.C4993b f36094d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36097c;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "VideoInfo"
            r0.<init>(r2, r1)
            p038be.C3130t.f36094d = r0
            be.i0 r0 = new be.i0
            r0.<init>()
            p038be.C3130t.CREATOR = r0
            return
    }

    public C3130t(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f36095a = r1
            r0.f36096b = r2
            r0.f36097c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p038be.C3130t
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.t r5 = (p038be.C3130t) r5
            int r1 = r5.f36096b
            int r3 = r4.f36096b
            if (r3 != r1) goto L1f
            int r1 = r4.f36095a
            int r3 = r5.f36095a
            if (r1 != r3) goto L1f
            int r4 = r4.f36097c
            int r5 = r5.f36097c
            if (r4 != r5) goto L1f
            return r0
        L1f:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f36096b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r2.f36095a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r2.f36097c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f36095a
            r3.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f36096b
            r3.writeInt(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r1)
            int r2 = r2.f36097c
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
