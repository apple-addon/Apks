package p038be;

/* JADX INFO: renamed from: be.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3133w extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3133w> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f36098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f36099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f36100c;

    static {
            be.x r0 = new be.x
            r0.<init>()
            p038be.C3133w.CREATOR = r0
            return
    }

    public C3133w(float r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.f36098a = r1
            r0.f36099b = r2
            r0.f36100c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p038be.C3133w
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.w r5 = (p038be.C3133w) r5
            float r1 = r5.f36098a
            float r3 = r4.f36098a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L25
            float r1 = r4.f36099b
            float r3 = r5.f36099b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L25
            float r4 = r4.f36100c
            float r5 = r5.f36100c
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L25
            return r0
        L25:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f36098a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r1 = r2.f36099b
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            float r2 = r2.f36100c
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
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
            float r0 = r2.f36098a
            r3.writeFloat(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            float r0 = r2.f36099b
            r3.writeFloat(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r1)
            float r2 = r2.f36100c
            r3.writeFloat(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
