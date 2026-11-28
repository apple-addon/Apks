package p038be;

/* JADX INFO: renamed from: be.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3124m extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3124m> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f36029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f36030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f36032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p038be.C3123l f36033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f36035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36036h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f36037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f36038k;

    static {
            be.Z r0 = new be.Z
            r0.<init>()
            p038be.C3124m.CREATOR = r0
            return
    }

    public C3124m() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final org.json.JSONObject a0() {
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = r6.f36029a     // Catch: org.json.JSONException -> Ldf
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Ldf
            if (r1 != 0) goto L14
            java.lang.String r1 = "id"
            java.lang.String r2 = r6.f36029a     // Catch: org.json.JSONException -> Ldf
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Ldf
        L14:
            java.lang.String r1 = r6.f36030b     // Catch: org.json.JSONException -> Ldf
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Ldf
            if (r1 != 0) goto L23
            java.lang.String r1 = "entity"
            java.lang.String r2 = r6.f36030b     // Catch: org.json.JSONException -> Ldf
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Ldf
        L23:
            int r1 = r6.f36031c     // Catch: org.json.JSONException -> Ldf
            java.lang.String r2 = "queueType"
            switch(r1) {
                case 1: goto L5b;
                case 2: goto L55;
                case 3: goto L4f;
                case 4: goto L49;
                case 5: goto L43;
                case 6: goto L3d;
                case 7: goto L37;
                case 8: goto L31;
                case 9: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L60
        L2b:
            java.lang.String r1 = "MOVIE"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L31:
            java.lang.String r1 = "LIVE_TV"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L37:
            java.lang.String r1 = "VIDEO_PLAYLIST"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L3d:
            java.lang.String r1 = "TV_SERIES"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L43:
            java.lang.String r1 = "PODCAST_SERIES"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L49:
            java.lang.String r1 = "RADIO_STATION"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L4f:
            java.lang.String r1 = "AUDIOBOOK"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L55:
            java.lang.String r1 = "PLAYLIST"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
            goto L60
        L5b:
            java.lang.String r1 = "ALBUM"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
        L60:
            java.lang.String r1 = r6.f36032d     // Catch: org.json.JSONException -> Ldf
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Ldf
            if (r1 != 0) goto L6f
            java.lang.String r1 = "name"
            java.lang.String r2 = r6.f36032d     // Catch: org.json.JSONException -> Ldf
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Ldf
        L6f:
            be.l r1 = r6.f36033e     // Catch: org.json.JSONException -> Ldf
            if (r1 == 0) goto L7c
            java.lang.String r2 = "containerMetadata"
            org.json.JSONObject r1 = r1.a0()     // Catch: org.json.JSONException -> Ldf
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
        L7c:
            int r1 = r6.f36034f     // Catch: org.json.JSONException -> Ldf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: org.json.JSONException -> Ldf
            java.lang.String r1 = E0.x.q(r1)     // Catch: org.json.JSONException -> Ldf
            if (r1 == 0) goto L8d
            java.lang.String r2 = "repeatMode"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
        L8d:
            java.util.ArrayList r1 = r6.f36035g     // Catch: org.json.JSONException -> Ldf
            if (r1 == 0) goto Lbb
            boolean r1 = r1.isEmpty()     // Catch: org.json.JSONException -> Ldf
            if (r1 != 0) goto Lbb
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> Ldf
            r1.<init>()     // Catch: org.json.JSONException -> Ldf
            java.util.ArrayList r2 = r6.f36035g     // Catch: org.json.JSONException -> Ldf
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> Ldf
        La2:
            boolean r3 = r2.hasNext()     // Catch: org.json.JSONException -> Ldf
            if (r3 == 0) goto Lb6
            java.lang.Object r3 = r2.next()     // Catch: org.json.JSONException -> Ldf
            be.n r3 = (p038be.C3125n) r3     // Catch: org.json.JSONException -> Ldf
            org.json.JSONObject r3 = r3.b0()     // Catch: org.json.JSONException -> Ldf
            r1.put(r3)     // Catch: org.json.JSONException -> Ldf
            goto La2
        Lb6:
            java.lang.String r2 = "items"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Ldf
        Lbb:
            java.lang.String r1 = "startIndex"
            int r2 = r6.f36036h     // Catch: org.json.JSONException -> Ldf
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Ldf
            long r1 = r6.f36037j     // Catch: org.json.JSONException -> Ldf
            r3 = -1
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto Ld8
            java.lang.String r3 = "startTime"
            java.util.regex.Pattern r4 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> Ldf
            double r1 = (double) r1     // Catch: org.json.JSONException -> Ldf
            r4 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r1 = r1 / r4
            r0.put(r3, r1)     // Catch: org.json.JSONException -> Ldf
        Ld8:
            java.lang.String r1 = "shuffle"
            boolean r6 = r6.f36038k     // Catch: org.json.JSONException -> Ldf
            r0.put(r1, r6)     // Catch: org.json.JSONException -> Ldf
        Ldf:
            return r0
    }

    public final void b0() {
            r4 = this;
            r0 = 0
            r4.f36029a = r0
            r4.f36030b = r0
            r1 = 0
            r4.f36031c = r1
            r4.f36032d = r0
            r4.f36034f = r1
            r4.f36035g = r0
            r4.f36036h = r1
            r2 = -1
            r4.f36037j = r2
            r4.f36038k = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L5c
        L3:
            boolean r0 = r5 instanceof p038be.C3124m
            if (r0 != 0) goto L8
            goto L5e
        L8:
            be.m r5 = (p038be.C3124m) r5
            java.lang.String r0 = r4.f36029a
            java.lang.String r1 = r5.f36029a
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L5e
            java.lang.String r0 = r4.f36030b
            java.lang.String r1 = r5.f36030b
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L5e
            int r0 = r4.f36031c
            int r1 = r5.f36031c
            if (r0 != r1) goto L5e
            java.lang.String r0 = r4.f36032d
            java.lang.String r1 = r5.f36032d
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L5e
            be.l r0 = r4.f36033e
            be.l r1 = r5.f36033e
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L5e
            int r0 = r4.f36034f
            int r1 = r5.f36034f
            if (r0 != r1) goto L5e
            java.util.ArrayList r0 = r4.f36035g
            java.util.ArrayList r1 = r5.f36035g
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L5e
            int r0 = r4.f36036h
            int r1 = r5.f36036h
            if (r0 != r1) goto L5e
            long r0 = r4.f36037j
            long r2 = r5.f36037j
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L5e
            boolean r4 = r4.f36038k
            boolean r5 = r5.f36038k
            if (r4 != r5) goto L5e
        L5c:
            r4 = 1
            return r4
        L5e:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r10 = this;
            java.lang.String r0 = r10.f36029a
            java.lang.String r1 = r10.f36030b
            int r2 = r10.f36031c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = r10.f36032d
            be.l r4 = r10.f36033e
            int r5 = r10.f36034f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.util.ArrayList r6 = r10.f36035g
            int r7 = r10.f36036h
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            long r8 = r10.f36037j
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            boolean r10 = r10.f36038k
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            int r10 = java.util.Arrays.hashCode(r10)
            return r10
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r0)
            java.lang.String r1 = r5.f36029a
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r2, r1)
            java.lang.String r1 = r5.f36030b
            r2 = 3
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r2, r1)
            int r1 = r5.f36031c
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r2, r2)
            r6.writeInt(r1)
            java.lang.String r1 = r5.f36032d
            r3 = 5
            com.google.android.gms.internal.measurement.C4609h0.s(r6, r3, r1)
            be.l r1 = r5.f36033e
            r3 = 6
            com.google.android.gms.internal.measurement.C4609h0.r(r6, r3, r1, r7)
            int r7 = r5.f36034f
            r1 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            r6.writeInt(r7)
            java.util.ArrayList r7 = r5.f36035g
            if (r7 != 0) goto L36
            r7 = 0
            goto L3a
        L36:
            java.util.List r7 = java.util.Collections.unmodifiableList(r7)
        L3a:
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.v(r6, r1, r7)
            int r7 = r5.f36036h
            r3 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r3, r2)
            r6.writeInt(r7)
            long r3 = r5.f36037j
            r7 = 10
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r7, r1)
            r6.writeLong(r3)
            boolean r5 = r5.f36038k
            r7 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r7, r2)
            r6.writeInt(r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r0)
            return
    }
}
