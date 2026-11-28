package p038be;

/* JADX INFO: renamed from: be.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3129s extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3129s> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f36092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f36093b;

    static {
            be.h0 r0 = new be.h0
            r0.<init>()
            p038be.C3129s.CREATOR = r0
            return
    }

    public C3129s(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f36092a = r1
            r0.f36093b = r2
            return
    }

    public final org.json.JSONObject a0() {
            r3 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = r3.f36092a     // Catch: org.json.JSONException -> L17
            if (r1 == 0) goto Le
            java.lang.String r2 = "adTagUrl"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L17
        Le:
            java.lang.String r3 = r3.f36093b     // Catch: org.json.JSONException -> L17
            if (r3 == 0) goto L17
            java.lang.String r1 = "adsResponse"
            r0.put(r1, r3)     // Catch: org.json.JSONException -> L17
        L17:
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p038be.C3129s
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.s r5 = (p038be.C3129s) r5
            java.lang.String r1 = r5.f36092a
            java.lang.String r3 = r4.f36092a
            boolean r1 = p146ge.C4992a.d(r3, r1)
            if (r1 == 0) goto L21
            java.lang.String r4 = r4.f36093b
            java.lang.String r5 = r5.f36093b
            boolean r4 = p146ge.C4992a.d(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f36092a
            java.lang.String r1 = r1.f36093b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            java.lang.String r1 = r2.f36092a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 3
            java.lang.String r2 = r2.f36093b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
