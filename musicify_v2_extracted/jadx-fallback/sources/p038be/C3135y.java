package p038be;

/* JADX INFO: renamed from: be.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3135y extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3135y> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p038be.C3133w f36101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p038be.C3133w f36102b;

    static {
            be.z r0 = new be.z
            r0.<init>()
            p038be.C3135y.CREATOR = r0
            return
    }

    public C3135y(p038be.C3133w r1, p038be.C3133w r2) {
            r0 = this;
            r0.<init>()
            r0.f36101a = r1
            r0.f36102b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p038be.C3135y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.y r5 = (p038be.C3135y) r5
            be.w r1 = r5.f36101a
            be.w r3 = r4.f36101a
            boolean r1 = p146ge.C4992a.d(r3, r1)
            if (r1 == 0) goto L21
            be.w r4 = r4.f36102b
            be.w r5 = r5.f36102b
            boolean r4 = p146ge.C4992a.d(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            be.w r0 = r1.f36101a
            be.w r1 = r1.f36102b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 2
            be.w r2 = r3.f36101a
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r1 = 3
            be.w r3 = r3.f36102b
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r3, r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
