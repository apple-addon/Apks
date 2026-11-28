package p038be;

/* JADX INFO: renamed from: be.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3125n extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3125n> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.cast.MediaInfo f36041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f36044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f36045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f36046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f36047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f36048h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public org.json.JSONObject f36049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p038be.C3125n.b f36050k;

    /* JADX INFO: renamed from: be.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p038be.C3125n f36051a;

        public a(com.google.android.gms.cast.MediaInfo r13) throws java.lang.IllegalArgumentException {
                r12 = this;
                r12.<init>()
                be.n r0 = new be.n
                r6 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
                r8 = 0
                r2 = 0
                r3 = 1
                r4 = 9221120237041090560(0x7ff8000000000000, double:NaN)
                r10 = 0
                r11 = 0
                r1 = r13
                r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11)
                if (r1 == 0) goto L18
                r12.f36051a = r0
                return
            L18:
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.String r13 = "media cannot be null."
                r12.<init>(r13)
                throw r12
        }

        public a(org.json.JSONObject r2) throws org.json.JSONException {
                r1 = this;
                r1.<init>()
                be.n r0 = new be.n
                r0.<init>(r2)
                r1.f36051a = r0
                return
        }

        public final p038be.C3125n a() {
                r5 = this;
                be.n r5 = r5.f36051a
                com.google.android.gms.cast.MediaInfo r0 = r5.f36041a
                if (r0 == 0) goto L46
                double r0 = r5.f36044d
                boolean r0 = java.lang.Double.isNaN(r0)
                r1 = 0
                if (r0 != 0) goto L1f
                double r3 = r5.f36044d
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 < 0) goto L17
                goto L1f
            L17:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "startTime cannot be negative or NaN."
                r5.<init>(r0)
                throw r5
            L1f:
                double r3 = r5.f36045e
                boolean r0 = java.lang.Double.isNaN(r3)
                if (r0 != 0) goto L3e
                double r3 = r5.f36046f
                boolean r0 = java.lang.Double.isNaN(r3)
                if (r0 != 0) goto L36
                double r3 = r5.f36046f
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 < 0) goto L36
                return r5
            L36:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "preloadTime cannot be negative or Nan."
                r5.<init>(r0)
                throw r5
            L3e:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "playbackDuration cannot be NaN."
                r5.<init>(r0)
                throw r5
            L46:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "media cannot be null."
                r5.<init>(r0)
                throw r5
        }
    }

    /* JADX INFO: renamed from: be.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p038be.C3125n f36052a;

        public b(p038be.C3125n r1) {
                r0 = this;
                r0.<init>()
                java.util.Objects.requireNonNull(r1)
                r0.f36052a = r1
                return
        }
    }

    static {
            be.a0 r0 = new be.a0
            r0.<init>()
            p038be.C3125n.CREATOR = r0
            return
    }

    public C3125n(com.google.android.gms.cast.MediaInfo r3, int r4, boolean r5, double r6, double r8, double r10, long[] r12, java.lang.String r13) {
            r2 = this;
            r2.<init>()
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r2.f36044d = r0
            be.n$b r0 = new be.n$b
            r0.<init>(r2)
            r2.f36050k = r0
            r2.f36041a = r3
            r2.f36042b = r4
            r2.f36043c = r5
            r2.f36044d = r6
            r2.f36045e = r8
            r2.f36046f = r10
            r2.f36047g = r12
            r2.f36048h = r13
            r3 = 0
            if (r13 == 0) goto L30
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L2b
            java.lang.String r5 = r2.f36048h     // Catch: org.json.JSONException -> L2b
            r4.<init>(r5)     // Catch: org.json.JSONException -> L2b
            r2.f36049j = r4     // Catch: org.json.JSONException -> L2b
            return
        L2b:
            r2.f36049j = r3
            r2.f36048h = r3
            return
        L30:
            r2.f36049j = r3
            return
    }

    public C3125n(org.json.JSONObject r13) throws org.json.JSONException {
            r12 = this;
            r10 = 0
            r11 = 0
            r1 = 0
            r2 = 0
            r3 = 1
            r4 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r6 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            r8 = 0
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11)
            r0.a0(r13)
            return
    }

    public final boolean a0(org.json.JSONObject r12) throws org.json.JSONException {
            r11 = this;
            java.lang.String r0 = "media"
            boolean r1 = r12.has(r0)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L17
            com.google.android.gms.cast.MediaInfo r1 = new com.google.android.gms.cast.MediaInfo
            org.json.JSONObject r0 = r12.getJSONObject(r0)
            r1.<init>(r0)
            r11.f36041a = r1
            r0 = r3
            goto L18
        L17:
            r0 = r2
        L18:
            java.lang.String r1 = "itemId"
            boolean r4 = r12.has(r1)
            if (r4 == 0) goto L2b
            int r1 = r12.getInt(r1)
            int r4 = r11.f36042b
            if (r4 == r1) goto L2b
            r11.f36042b = r1
            r0 = r3
        L2b:
            java.lang.String r1 = "autoplay"
            boolean r4 = r12.has(r1)
            if (r4 == 0) goto L3e
            boolean r1 = r12.getBoolean(r1)
            boolean r4 = r11.f36043c
            if (r4 == r1) goto L3e
            r11.f36043c = r1
            r0 = r3
        L3e:
            java.lang.String r1 = "startTime"
            double r4 = r12.optDouble(r1)
            boolean r1 = java.lang.Double.isNaN(r4)
            double r6 = r11.f36044d
            boolean r6 = java.lang.Double.isNaN(r6)
            r7 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            if (r1 == r6) goto L56
            goto L68
        L56:
            boolean r1 = java.lang.Double.isNaN(r4)
            if (r1 != 0) goto L6b
            double r9 = r11.f36044d
            double r9 = r4 - r9
            double r9 = java.lang.Math.abs(r9)
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 <= 0) goto L6b
        L68:
            r11.f36044d = r4
            r0 = r3
        L6b:
            java.lang.String r1 = "playbackDuration"
            boolean r4 = r12.has(r1)
            if (r4 == 0) goto L86
            double r4 = r12.getDouble(r1)
            double r9 = r11.f36045e
            double r9 = r4 - r9
            double r9 = java.lang.Math.abs(r9)
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 <= 0) goto L86
            r11.f36045e = r4
            r0 = r3
        L86:
            java.lang.String r1 = "preloadTime"
            boolean r4 = r12.has(r1)
            if (r4 == 0) goto La1
            double r4 = r12.getDouble(r1)
            double r9 = r11.f36046f
            double r9 = r4 - r9
            double r9 = java.lang.Math.abs(r9)
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 <= 0) goto La1
            r11.f36046f = r4
            r0 = r3
        La1:
            java.lang.String r1 = "activeTrackIds"
            boolean r4 = r12.has(r1)
            if (r4 == 0) goto Lda
            org.json.JSONArray r1 = r12.getJSONArray(r1)
            int r4 = r1.length()
            long[] r5 = new long[r4]
            r6 = r2
        Lb4:
            if (r6 >= r4) goto Lbf
            long r7 = r1.getLong(r6)
            r5[r6] = r7
            int r6 = r6 + 1
            goto Lb4
        Lbf:
            long[] r1 = r11.f36047g
            if (r1 != 0) goto Lc5
        Lc3:
            r2 = r3
            goto Ldb
        Lc5:
            int r1 = r1.length
            if (r1 == r4) goto Lc9
            goto Lc3
        Lc9:
            r1 = r2
        Lca:
            if (r1 >= r4) goto Ldb
            long[] r6 = r11.f36047g
            r6 = r6[r1]
            r8 = r5[r1]
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto Ld7
            goto Lc3
        Ld7:
            int r1 = r1 + 1
            goto Lca
        Lda:
            r5 = 0
        Ldb:
            if (r2 == 0) goto Le0
            r11.f36047g = r5
            r0 = r3
        Le0:
            java.lang.String r1 = "customData"
            boolean r2 = r12.has(r1)
            if (r2 == 0) goto Lef
            org.json.JSONObject r12 = r12.getJSONObject(r1)
            r11.f36049j = r12
            return r3
        Lef:
            return r0
    }

    public final org.json.JSONObject b0() {
            r7 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.google.android.gms.cast.MediaInfo r1 = r7.f36041a     // Catch: org.json.JSONException -> L6a
            if (r1 == 0) goto L12
            java.lang.String r2 = "media"
            org.json.JSONObject r1 = r1.b0()     // Catch: org.json.JSONException -> L6a
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L6a
        L12:
            int r1 = r7.f36042b     // Catch: org.json.JSONException -> L6a
            if (r1 == 0) goto L1b
            java.lang.String r2 = "itemId"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L6a
        L1b:
            java.lang.String r1 = "autoplay"
            boolean r2 = r7.f36043c     // Catch: org.json.JSONException -> L6a
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L6a
            double r1 = r7.f36044d     // Catch: org.json.JSONException -> L6a
            boolean r1 = java.lang.Double.isNaN(r1)     // Catch: org.json.JSONException -> L6a
            if (r1 != 0) goto L31
            java.lang.String r1 = "startTime"
            double r2 = r7.f36044d     // Catch: org.json.JSONException -> L6a
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L6a
        L31:
            double r1 = r7.f36045e     // Catch: org.json.JSONException -> L6a
            r3 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L3e
            java.lang.String r3 = "playbackDuration"
            r0.put(r3, r1)     // Catch: org.json.JSONException -> L6a
        L3e:
            java.lang.String r1 = "preloadTime"
            double r2 = r7.f36046f     // Catch: org.json.JSONException -> L6a
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L6a
            long[] r1 = r7.f36047g     // Catch: org.json.JSONException -> L6a
            if (r1 == 0) goto L61
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> L6a
            r1.<init>()     // Catch: org.json.JSONException -> L6a
            long[] r2 = r7.f36047g     // Catch: org.json.JSONException -> L6a
            int r3 = r2.length     // Catch: org.json.JSONException -> L6a
            r4 = 0
        L52:
            if (r4 >= r3) goto L5c
            r5 = r2[r4]     // Catch: org.json.JSONException -> L6a
            r1.put(r5)     // Catch: org.json.JSONException -> L6a
            int r4 = r4 + 1
            goto L52
        L5c:
            java.lang.String r2 = "activeTrackIds"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L6a
        L61:
            org.json.JSONObject r7 = r7.f36049j     // Catch: org.json.JSONException -> L6a
            if (r7 == 0) goto L6a
            java.lang.String r1 = "customData"
            r0.put(r1, r7)     // Catch: org.json.JSONException -> L6a
        L6a:
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p038be.C3125n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.n r8 = (p038be.C3125n) r8
            org.json.JSONObject r1 = r7.f36049j
            if (r1 == 0) goto L12
            r3 = r2
            goto L13
        L12:
            r3 = r0
        L13:
            org.json.JSONObject r4 = r8.f36049j
            if (r4 == 0) goto L19
            r5 = r2
            goto L1a
        L19:
            r5 = r0
        L1a:
            if (r3 == r5) goto L1d
            return r2
        L1d:
            if (r1 == 0) goto L29
            if (r4 == 0) goto L29
            boolean r1 = p384se.d.a(r1, r4)
            if (r1 == 0) goto L28
            goto L29
        L28:
            return r2
        L29:
            com.google.android.gms.cast.MediaInfo r1 = r7.f36041a
            com.google.android.gms.cast.MediaInfo r3 = r8.f36041a
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L72
            int r1 = r7.f36042b
            int r3 = r8.f36042b
            if (r1 != r3) goto L72
            boolean r1 = r7.f36043c
            boolean r3 = r8.f36043c
            if (r1 != r3) goto L72
            double r3 = r7.f36044d
            boolean r1 = java.lang.Double.isNaN(r3)
            if (r1 == 0) goto L4f
            double r3 = r8.f36044d
            boolean r1 = java.lang.Double.isNaN(r3)
            if (r1 != 0) goto L57
        L4f:
            double r3 = r7.f36044d
            double r5 = r8.f36044d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L72
        L57:
            double r3 = r7.f36045e
            double r5 = r8.f36045e
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L72
            double r3 = r7.f36046f
            double r5 = r8.f36046f
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L72
            long[] r7 = r7.f36047g
            long[] r8 = r8.f36047g
            boolean r7 = java.util.Arrays.equals(r7, r8)
            if (r7 == 0) goto L72
            return r0
        L72:
            return r2
    }

    public final int hashCode() {
            r8 = this;
            com.google.android.gms.cast.MediaInfo r0 = r8.f36041a
            int r1 = r8.f36042b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r2 = r8.f36043c
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            double r3 = r8.f36044d
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            double r4 = r8.f36045e
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            double r5 = r8.f36046f
            java.lang.Double r5 = java.lang.Double.valueOf(r5)
            long[] r6 = r8.f36047g
            int r6 = java.util.Arrays.hashCode(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            org.json.JSONObject r8 = r8.f36049j
            java.lang.String r7 = java.lang.String.valueOf(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
            int r8 = java.util.Arrays.hashCode(r8)
            return r8
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            org.json.JSONObject r0 = r4.f36049j
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            java.lang.String r0 = r0.toString()
        La:
            r4.f36048h = r0
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            com.google.android.gms.cast.MediaInfo r1 = r4.f36041a
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r1, r6)
            int r6 = r4.f36042b
            r1 = 3
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            r5.writeInt(r6)
            boolean r6 = r4.f36043c
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r2)
            r5.writeInt(r6)
            double r1 = r4.f36044d
            r6 = 5
            r3 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r3)
            r5.writeDouble(r1)
            double r1 = r4.f36045e
            r6 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r3)
            r5.writeDouble(r1)
            double r1 = r4.f36046f
            r6 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r3)
            r5.writeDouble(r1)
            long[] r6 = r4.f36047g
            com.google.android.gms.internal.measurement.C4609h0.q(r5, r3, r6)
            r6 = 9
            java.lang.String r4 = r4.f36048h
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
