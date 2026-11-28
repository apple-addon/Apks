package p038be;

/* JADX INFO: renamed from: be.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3112a extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3112a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f35952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f35953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f35955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f35956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f35957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f35958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f35959h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f35960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f35961k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p038be.C3129s f35962x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final org.json.JSONObject f35963y;

    static {
            be.u r0 = new be.u
            r0.<init>()
            p038be.C3112a.CREATOR = r0
            return
    }

    public C3112a(java.lang.String r1, java.lang.String r2, long r3, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, long r11, java.lang.String r13, p038be.C3129s r14) {
            r0 = this;
            r0.<init>()
            r0.f35952a = r1
            r0.f35953b = r2
            r0.f35954c = r3
            r0.f35955d = r5
            r0.f35956e = r6
            r0.f35957f = r7
            r0.f35958g = r8
            r0.f35959h = r9
            r0.f35960j = r10
            r0.f35961k = r11
            r0.l = r13
            r0.f35962x = r14
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 != 0) goto L45
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L29
            r1.<init>(r8)     // Catch: org.json.JSONException -> L29
            r0.f35963y = r1     // Catch: org.json.JSONException -> L29
            return
        L29:
            r1 = move-exception
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error creating AdBreakClipInfo: "
            r2.<init>(r3)
            r2.append(r1)
            r1 = 0
            r0.f35958g = r1
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r0.f35963y = r1
            return
        L45:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r0.f35963y = r1
            return
    }

    public final org.json.JSONObject a0() {
            r8 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "id"
            java.lang.String r2 = r8.f35952a     // Catch: org.json.JSONException -> L80
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L80
            java.lang.String r1 = "duration"
            long r2 = r8.f35954c     // Catch: org.json.JSONException -> L80
            java.util.regex.Pattern r4 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L80
            double r2 = (double) r2     // Catch: org.json.JSONException -> L80
            r4 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r2 = r2 / r4
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L80
            long r1 = r8.f35961k     // Catch: org.json.JSONException -> L80
            r6 = -1
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 == 0) goto L2b
            java.lang.String r3 = "whenSkippable"
            double r1 = (double) r1     // Catch: org.json.JSONException -> L80
            double r1 = r1 / r4
            r0.put(r3, r1)     // Catch: org.json.JSONException -> L80
        L2b:
            java.lang.String r1 = r8.f35959h     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L34
            java.lang.String r2 = "contentId"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L34:
            java.lang.String r1 = r8.f35956e     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L3d
            java.lang.String r2 = "contentType"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L3d:
            java.lang.String r1 = r8.f35953b     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L46
            java.lang.String r2 = "title"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L46:
            java.lang.String r1 = r8.f35955d     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L4f
            java.lang.String r2 = "contentUrl"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L4f:
            java.lang.String r1 = r8.f35957f     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L58
            java.lang.String r2 = "clickThroughUrl"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L58:
            org.json.JSONObject r1 = r8.f35963y     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L61
            java.lang.String r2 = "customData"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L61:
            java.lang.String r1 = r8.f35960j     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L6a
            java.lang.String r2 = "posterUrl"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L6a:
            java.lang.String r1 = r8.l     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto L73
            java.lang.String r2 = "hlsSegmentFormat"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L80
        L73:
            be.s r8 = r8.f35962x     // Catch: org.json.JSONException -> L80
            if (r8 == 0) goto L80
            java.lang.String r1 = "vastAdsRequest"
            org.json.JSONObject r8 = r8.a0()     // Catch: org.json.JSONException -> L80
            r0.put(r1, r8)     // Catch: org.json.JSONException -> L80
        L80:
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p038be.C3112a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.a r8 = (p038be.C3112a) r8
            java.lang.String r1 = r8.f35952a
            java.lang.String r3 = r7.f35952a
            boolean r1 = p146ge.C4992a.d(r3, r1)
            if (r1 == 0) goto L81
            java.lang.String r1 = r7.f35953b
            java.lang.String r3 = r8.f35953b
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            long r3 = r7.f35954c
            long r5 = r8.f35954c
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r1 = r7.f35955d
            java.lang.String r3 = r8.f35955d
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            java.lang.String r1 = r7.f35956e
            java.lang.String r3 = r8.f35956e
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            java.lang.String r1 = r7.f35957f
            java.lang.String r3 = r8.f35957f
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            java.lang.String r1 = r7.f35958g
            java.lang.String r3 = r8.f35958g
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            java.lang.String r1 = r7.f35959h
            java.lang.String r3 = r8.f35959h
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            java.lang.String r1 = r7.f35960j
            java.lang.String r3 = r8.f35960j
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            long r3 = r7.f35961k
            long r5 = r8.f35961k
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r1 = r7.l
            java.lang.String r3 = r8.l
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L81
            be.s r7 = r7.f35962x
            be.s r8 = r8.f35962x
            boolean r7 = p146ge.C4992a.d(r7, r8)
            if (r7 == 0) goto L81
            return r0
        L81:
            return r2
    }

    public final int hashCode() {
            r14 = this;
            long r0 = r14.f35954c
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            long r0 = r14.f35961k
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
            java.lang.String r12 = r14.l
            be.s r13 = r14.f35962x
            java.lang.String r2 = r14.f35952a
            java.lang.String r3 = r14.f35953b
            java.lang.String r5 = r14.f35955d
            java.lang.String r6 = r14.f35956e
            java.lang.String r7 = r14.f35957f
            java.lang.String r8 = r14.f35958g
            java.lang.String r9 = r14.f35959h
            java.lang.String r10 = r14.f35960j
            java.lang.Object[] r14 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            int r14 = java.util.Arrays.hashCode(r14)
            return r14
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r0)
            r1 = 2
            java.lang.String r2 = r5.f35952a
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r2)
            r1 = 3
            java.lang.String r2 = r5.f35953b
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r2)
            r1 = 4
            r2 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            long r3 = r5.f35954c
            r6.writeLong(r3)
            r1 = 5
            java.lang.String r3 = r5.f35955d
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r3)
            r1 = 6
            java.lang.String r3 = r5.f35956e
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r3)
            r1 = 7
            java.lang.String r3 = r5.f35957f
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r3)
            java.lang.String r1 = r5.f35958g
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r2, r1)
            r1 = 9
            java.lang.String r3 = r5.f35959h
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r3)
            r1 = 10
            java.lang.String r3 = r5.f35960j
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r3)
            r1 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            long r1 = r5.f35961k
            r6.writeLong(r1)
            r1 = 12
            java.lang.String r2 = r5.l
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r1, r2)
            r1 = 13
            be.s r5 = r5.f35962x
            com.google.android.gms.internal.measurement.C4609h0.r(r6, r1, r5, r7)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r0)
            return
    }
}
