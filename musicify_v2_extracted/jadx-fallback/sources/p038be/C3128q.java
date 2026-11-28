package p038be;

/* JADX INFO: renamed from: be.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3128q extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3128q> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p038be.C3121j f36077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f36078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.json.JSONObject f36079c;

    static {
            be.f0 r0 = new be.f0
            r0.<init>()
            p038be.C3128q.CREATOR = r0
            return
    }

    public C3128q(p038be.C3121j r1, org.json.JSONObject r2) {
            r0 = this;
            r0.<init>()
            r0.f36077a = r1
            r0.f36079c = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r3 = 1
            return r3
        L4:
            boolean r0 = r4 instanceof p038be.C3128q
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            be.q r4 = (p038be.C3128q) r4
            org.json.JSONObject r0 = r4.f36079c
            org.json.JSONObject r2 = r3.f36079c
            boolean r0 = p384se.d.a(r2, r0)
            if (r0 != 0) goto L17
            return r1
        L17:
            be.j r3 = r3.f36077a
            be.j r4 = r4.f36077a
            boolean r3 = p283ne.C5537l.a(r3, r4)
            return r3
    }

    public final int hashCode() {
            r1 = this;
            org.json.JSONObject r0 = r1.f36079c
            java.lang.String r0 = java.lang.String.valueOf(r0)
            be.j r1 = r1.f36077a
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r0}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            org.json.JSONObject r0 = r3.f36079c
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            java.lang.String r0 = r0.toString()
        La:
            r3.f36078b = r0
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 2
            be.j r2 = r3.f36077a
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r5 = 3
            java.lang.String r3 = r3.f36078b
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
