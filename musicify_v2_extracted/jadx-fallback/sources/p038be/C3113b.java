package p038be;

/* JADX INFO: renamed from: be.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3113b extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3113b> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f35965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String[] f35968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35970g;

    static {
            be.G r0 = new be.G
            r0.<init>()
            p038be.C3113b.CREATOR = r0
            return
    }

    public C3113b(long r1, java.lang.String r3, long r4, boolean r6, java.lang.String[] r7, boolean r8, boolean r9) {
            r0 = this;
            r0.<init>()
            r0.f35964a = r1
            r0.f35965b = r3
            r0.f35966c = r4
            r0.f35967d = r6
            r0.f35968e = r7
            r0.f35969f = r8
            r0.f35970g = r9
            return
    }

    public final org.json.JSONObject a0() {
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "id"
            java.lang.String r2 = r6.f35965b     // Catch: org.json.JSONException -> L54
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L54
            java.lang.String r1 = "position"
            long r2 = r6.f35964a     // Catch: org.json.JSONException -> L54
            java.util.regex.Pattern r4 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L54
            double r2 = (double) r2     // Catch: org.json.JSONException -> L54
            r4 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r2 = r2 / r4
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L54
            java.lang.String r1 = "isWatched"
            boolean r2 = r6.f35967d     // Catch: org.json.JSONException -> L54
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L54
            java.lang.String r1 = "isEmbedded"
            boolean r2 = r6.f35969f     // Catch: org.json.JSONException -> L54
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L54
            java.lang.String r1 = "duration"
            long r2 = r6.f35966c     // Catch: org.json.JSONException -> L54
            double r2 = (double) r2     // Catch: org.json.JSONException -> L54
            double r2 = r2 / r4
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L54
            java.lang.String r1 = "expanded"
            boolean r2 = r6.f35970g     // Catch: org.json.JSONException -> L54
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L54
            java.lang.String[] r6 = r6.f35968e     // Catch: org.json.JSONException -> L54
            if (r6 == 0) goto L54
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> L54
            r1.<init>()     // Catch: org.json.JSONException -> L54
            int r2 = r6.length     // Catch: org.json.JSONException -> L54
            r3 = 0
        L45:
            if (r3 >= r2) goto L4f
            r4 = r6[r3]     // Catch: org.json.JSONException -> L54
            r1.put(r4)     // Catch: org.json.JSONException -> L54
            int r3 = r3 + 1
            goto L45
        L4f:
            java.lang.String r6 = "breakClipIds"
            r0.put(r6, r1)     // Catch: org.json.JSONException -> L54
        L54:
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p038be.C3113b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.b r8 = (p038be.C3113b) r8
            java.lang.String r1 = r8.f35965b
            java.lang.String r3 = r7.f35965b
            boolean r1 = p146ge.C4992a.d(r3, r1)
            if (r1 == 0) goto L43
            long r3 = r7.f35964a
            long r5 = r8.f35964a
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L43
            long r3 = r7.f35966c
            long r5 = r8.f35966c
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L43
            boolean r1 = r7.f35967d
            boolean r3 = r8.f35967d
            if (r1 != r3) goto L43
            java.lang.String[] r1 = r7.f35968e
            java.lang.String[] r3 = r8.f35968e
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L43
            boolean r1 = r7.f35969f
            boolean r3 = r8.f35969f
            if (r1 != r3) goto L43
            boolean r7 = r7.f35970g
            boolean r8 = r8.f35970g
            if (r7 != r8) goto L43
            return r0
        L43:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f35965b
            int r0 = r0.hashCode()
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            r0 = 2
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f35964a
            r5.writeLong(r2)
            r0 = 3
            java.lang.String r2 = r4.f35965b
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r2)
            r0 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f35966c
            r5.writeLong(r2)
            r2 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r0)
            boolean r2 = r4.f35967d
            r5.writeInt(r2)
            java.lang.String[] r2 = r4.f35968e
            if (r2 != 0) goto L2e
            goto L39
        L2e:
            r3 = 6
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r3)
            r5.writeStringArray(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r3)
        L39:
            r2 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r0)
            boolean r2 = r4.f35969f
            r5.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            boolean r4 = r4.f35970g
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
