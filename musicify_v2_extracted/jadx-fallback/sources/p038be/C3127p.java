package p038be;

/* JADX INFO: renamed from: be.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3127p extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3127p> CREATOR = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f36054H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public org.json.JSONObject f36055L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f36056M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final java.util.ArrayList f36057Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f36058T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p038be.C3114c f36059U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p038be.C3130t f36060V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p038be.C3120i f36061W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public p038be.C3124m f36062X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f36063Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final android.util.SparseArray f36064Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.cast.MediaInfo f36065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f36068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36072h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f36073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f36074k;
    public long[] l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f36075x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f36076y;

    static {
            java.lang.String r0 = "The log tag cannot be null or empty."
            java.lang.String r1 = "MediaStatus"
            p283ne.C5538m.f(r1, r0)
            be.b0 r0 = new be.b0
            r0.<init>()
            p038be.C3127p.CREATOR = r0
            return
    }

    @android.annotation.SuppressLint({"NonSdkVisibleApi"})
    public C3127p(com.google.android.gms.cast.MediaInfo r5, long r6, int r8, double r9, int r11, int r12, long r13, long r15, double r17, boolean r19, long[] r20, int r21, int r22, java.lang.String r23, int r24, java.util.ArrayList r25, boolean r26, p038be.C3114c r27, p038be.C3130t r28, p038be.C3120i r29, p038be.C3124m r30) {
            r4 = this;
            r0 = r23
            r1 = r25
            r2 = r30
            r4.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4.f36057Q = r3
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            r4.f36064Z = r3
            r4.f36065a = r5
            r4.f36066b = r6
            r4.f36067c = r8
            r4.f36068d = r9
            r4.f36069e = r11
            r4.f36070f = r12
            r4.f36071g = r13
            r5 = r15
            r4.f36072h = r5
            r5 = r17
            r4.f36073j = r5
            r5 = r19
            r4.f36074k = r5
            r5 = r20
            r4.l = r5
            r5 = r21
            r4.f36075x = r5
            r5 = r22
            r4.f36076y = r5
            r4.f36054H = r0
            r5 = 0
            if (r0 == 0) goto L52
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L4d
            java.lang.String r7 = r4.f36054H     // Catch: org.json.JSONException -> L4d
            r6.<init>(r7)     // Catch: org.json.JSONException -> L4d
            r4.f36055L = r6     // Catch: org.json.JSONException -> L4d
        L4a:
            r5 = r24
            goto L55
        L4d:
            r4.f36055L = r5
            r4.f36054H = r5
            goto L4a
        L52:
            r4.f36055L = r5
            goto L4a
        L55:
            r4.f36056M = r5
            if (r1 == 0) goto L62
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L62
            r4.d0(r1)
        L62:
            r5 = r26
            r4.f36058T = r5
            r5 = r27
            r4.f36059U = r5
            r5 = r28
            r4.f36060V = r5
            r5 = r29
            r4.f36061W = r5
            r4.f36062X = r2
            r5 = 0
            if (r2 == 0) goto L7c
            boolean r6 = r2.f36038k
            if (r6 == 0) goto L7c
            r5 = 1
        L7c:
            r4.f36063Y = r5
            return
    }

    public final p038be.C3125n a0(int r2) {
            r1 = this;
            android.util.SparseArray r0 = r1.f36064Z
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.util.ArrayList r1 = r1.f36057Q
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.get(r2)
            be.n r1 = (p038be.C3125n) r1
            return r1
    }

    public final int b0(int r33, org.json.JSONObject r34) throws org.json.JSONException {
            r32 = this;
            r0 = r32
            r1 = r34
            r2 = 4
            r4 = 1
            r5 = 2
            java.lang.String r6 = "extendedStatus"
            org.json.JSONObject r7 = r1.optJSONObject(r6)
            r8 = 0
            if (r7 == 0) goto L52
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: org.json.JSONException -> L52
            r9.<init>()     // Catch: org.json.JSONException -> L52
            java.util.Iterator r10 = r1.keys()     // Catch: org.json.JSONException -> L52
        L19:
            boolean r11 = r10.hasNext()     // Catch: org.json.JSONException -> L52
            if (r11 == 0) goto L29
            java.lang.Object r11 = r10.next()     // Catch: org.json.JSONException -> L52
            java.lang.String r11 = (java.lang.String) r11     // Catch: org.json.JSONException -> L52
            r9.add(r11)     // Catch: org.json.JSONException -> L52
            goto L19
        L29:
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: org.json.JSONException -> L52
            java.lang.String[] r11 = new java.lang.String[r8]     // Catch: org.json.JSONException -> L52
            java.lang.Object[] r9 = r9.toArray(r11)     // Catch: org.json.JSONException -> L52
            java.lang.String[] r9 = (java.lang.String[]) r9     // Catch: org.json.JSONException -> L52
            r10.<init>(r1, r9)     // Catch: org.json.JSONException -> L52
            java.util.Iterator r9 = r7.keys()     // Catch: org.json.JSONException -> L52
        L3a:
            boolean r11 = r9.hasNext()     // Catch: org.json.JSONException -> L52
            if (r11 == 0) goto L4e
            java.lang.Object r11 = r9.next()     // Catch: org.json.JSONException -> L52
            java.lang.String r11 = (java.lang.String) r11     // Catch: org.json.JSONException -> L52
            java.lang.Object r12 = r7.get(r11)     // Catch: org.json.JSONException -> L52
            r10.put(r11, r12)     // Catch: org.json.JSONException -> L52
            goto L3a
        L4e:
            r10.remove(r6)     // Catch: org.json.JSONException -> L52
            r1 = r10
        L52:
            java.lang.String r6 = "mediaSessionId"
            long r6 = r1.getLong(r6)
            long r9 = r0.f36066b
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 == 0) goto L62
            r0.f36066b = r6
            r6 = r4
            goto L63
        L62:
            r6 = r8
        L63:
            java.lang.String r7 = "playerState"
            boolean r9 = r1.has(r7)
            r10 = 3
            if (r9 == 0) goto Le8
            java.lang.String r7 = r1.getString(r7)
            java.lang.String r9 = "IDLE"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L7a
            r7 = r4
            goto La3
        L7a:
            java.lang.String r9 = "PLAYING"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L84
            r7 = r5
            goto La3
        L84:
            java.lang.String r9 = "PAUSED"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L8e
            r7 = r10
            goto La3
        L8e:
            java.lang.String r9 = "BUFFERING"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L98
            r7 = r2
            goto La3
        L98:
            java.lang.String r9 = "LOADING"
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto La2
            r7 = 5
            goto La3
        La2:
            r7 = r8
        La3:
            int r9 = r0.f36069e
            if (r7 == r9) goto Laa
            r0.f36069e = r7
            r6 = r6 | r5
        Laa:
            if (r7 != r4) goto Le8
            java.lang.String r7 = "idleReason"
            boolean r9 = r1.has(r7)
            if (r9 == 0) goto Le8
            java.lang.String r7 = r1.getString(r7)
            java.lang.String r9 = "CANCELLED"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto Lc2
            r7 = r5
            goto Le1
        Lc2:
            java.lang.String r9 = "INTERRUPTED"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto Lcc
            r7 = r10
            goto Le1
        Lcc:
            java.lang.String r9 = "FINISHED"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto Ld6
            r7 = r4
            goto Le1
        Ld6:
            java.lang.String r9 = "ERROR"
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto Le0
            r7 = r2
            goto Le1
        Le0:
            r7 = r8
        Le1:
            int r9 = r0.f36070f
            if (r7 == r9) goto Le8
            r0.f36070f = r7
            r6 = r6 | r5
        Le8:
            java.lang.String r7 = "playbackRate"
            boolean r9 = r1.has(r7)
            if (r9 == 0) goto Lfd
            double r12 = r1.getDouble(r7)
            double r14 = r0.f36068d
            int r7 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r7 == 0) goto Lfd
            r0.f36068d = r12
            r6 = r6 | r5
        Lfd:
            java.lang.String r7 = "currentTime"
            boolean r9 = r1.has(r7)
            r12 = 4652007308841189376(0x408f400000000000, double:1000.0)
            if (r9 == 0) goto L120
            double r14 = r1.getDouble(r7)
            java.util.regex.Pattern r7 = p146ge.C4992a.f58768a
            double r14 = r14 * r12
            long r14 = (long) r14
            r16 = r12
            long r12 = r0.f36071g
            int r7 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r7 == 0) goto L11d
            r0.f36071g = r14
            r6 = r6 | r5
        L11d:
            r6 = r6 | 128(0x80, float:1.8E-43)
            goto L122
        L120:
            r16 = r12
        L122:
            java.lang.String r7 = "supportedMediaCommands"
            boolean r9 = r1.has(r7)
            if (r9 == 0) goto L137
            long r12 = r1.getLong(r7)
            long r14 = r0.f36072h
            int r7 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r7 == 0) goto L137
            r0.f36072h = r12
            r6 = r6 | r5
        L137:
            java.lang.String r7 = "volume"
            boolean r9 = r1.has(r7)
            if (r9 == 0) goto L161
            if (r33 != 0) goto L161
            org.json.JSONObject r7 = r1.getJSONObject(r7)
            java.lang.String r9 = "level"
            double r12 = r7.getDouble(r9)
            double r14 = r0.f36073j
            int r9 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r9 == 0) goto L154
            r0.f36073j = r12
            r6 = r6 | r5
        L154:
            java.lang.String r9 = "muted"
            boolean r7 = r7.getBoolean(r9)
            boolean r9 = r0.f36074k
            if (r7 == r9) goto L161
            r0.f36074k = r7
            r6 = r6 | r5
        L161:
            java.lang.String r7 = "activeTrackIds"
            boolean r9 = r1.has(r7)
            r12 = 0
            if (r9 == 0) goto L16f
            org.json.JSONArray r7 = r1.getJSONArray(r7)
            goto L170
        L16f:
            r7 = r12
        L170:
            java.util.regex.Pattern r9 = p146ge.C4992a.f58768a
            if (r7 != 0) goto L176
            r9 = r12
            goto L18b
        L176:
            int r9 = r7.length()
            long[] r9 = new long[r9]
            r13 = r8
        L17d:
            int r14 = r7.length()
            if (r13 >= r14) goto L18b
            long r14 = r7.getLong(r13)
            r9[r13] = r14
            int r13 = r13 + r4
            goto L17d
        L18b:
            if (r9 == 0) goto L1a6
            long[] r7 = r0.l
            if (r7 != 0) goto L192
            goto L1aa
        L192:
            int r13 = r9.length
            int r7 = r7.length
            if (r7 != r13) goto L1aa
            r7 = r8
        L197:
            int r13 = r9.length
            if (r7 >= r13) goto L1ad
            long[] r13 = r0.l
            r13 = r13[r7]
            r18 = r9[r7]
            int r13 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r13 != 0) goto L1aa
            int r7 = r7 + r4
            goto L197
        L1a6:
            long[] r7 = r0.l
            if (r7 == 0) goto L1ad
        L1aa:
            r0.l = r9
            r6 = r6 | r5
        L1ad:
            java.lang.String r7 = "customData"
            boolean r9 = r1.has(r7)
            if (r9 == 0) goto L1be
            org.json.JSONObject r7 = r1.getJSONObject(r7)
            r0.f36055L = r7
            r0.f36054H = r12
            r6 = r6 | r5
        L1be:
            java.lang.String r7 = "media"
            boolean r9 = r1.has(r7)
            if (r9 == 0) goto L1e5
            org.json.JSONObject r7 = r1.getJSONObject(r7)
            com.google.android.gms.cast.MediaInfo r9 = new com.google.android.gms.cast.MediaInfo
            r9.<init>(r7)
            com.google.android.gms.cast.MediaInfo r13 = r0.f36065a
            if (r13 == 0) goto L1d9
            boolean r13 = r13.equals(r9)
            if (r13 != 0) goto L1dc
        L1d9:
            r0.f36065a = r9
            r6 = r6 | r5
        L1dc:
            java.lang.String r9 = "metadata"
            boolean r7 = r7.has(r9)
            if (r7 == 0) goto L1e5
            r6 = r6 | r2
        L1e5:
            java.lang.String r7 = "currentItemId"
            boolean r9 = r1.has(r7)
            if (r9 == 0) goto L1f8
            int r7 = r1.getInt(r7)
            int r9 = r0.f36067c
            if (r9 == r7) goto L1f8
            r0.f36067c = r7
            r6 = r6 | r5
        L1f8:
            java.lang.String r7 = "preloadedItemId"
            int r7 = r1.optInt(r7, r8)
            int r9 = r0.f36076y
            if (r9 == r7) goto L206
            r0.f36076y = r7
            r6 = r6 | 16
        L206:
            java.lang.String r7 = "loadingItemId"
            int r7 = r1.optInt(r7, r8)
            int r9 = r0.f36075x
            if (r9 == r7) goto L213
            r0.f36075x = r7
            r6 = r6 | r5
        L213:
            com.google.android.gms.cast.MediaInfo r7 = r0.f36065a
            if (r7 != 0) goto L219
            r7 = -1
            goto L21b
        L219:
            int r7 = r7.f52773b
        L21b:
            int r13 = r0.f36069e
            int r14 = r0.f36070f
            int r15 = r0.f36075x
            if (r13 == r4) goto L225
        L223:
            r7 = r8
            goto L233
        L225:
            if (r14 == r4) goto L230
            if (r14 == r5) goto L22d
            if (r14 == r10) goto L230
        L22b:
            r7 = r4
            goto L233
        L22d:
            if (r7 != r5) goto L22b
            goto L223
        L230:
            if (r15 == 0) goto L22b
            goto L223
        L233:
            java.util.ArrayList r13 = r0.f36057Q
            android.util.SparseArray r14 = r0.f36064Z
            java.lang.String r15 = "items"
            java.lang.String r9 = "repeatMode"
            if (r7 != 0) goto L30c
            boolean r7 = r1.has(r9)
            if (r7 == 0) goto L25c
            java.lang.String r7 = r1.getString(r9)
            java.lang.Integer r7 = E0.x.p(r7)
            if (r7 != 0) goto L250
            int r7 = r0.f36056M
            goto L254
        L250:
            int r7 = r7.intValue()
        L254:
            int r12 = r0.f36056M
            if (r12 == r7) goto L25c
            r0.f36056M = r7
            r7 = r4
            goto L25d
        L25c:
            r7 = r8
        L25d:
            boolean r12 = r1.has(r15)
            if (r12 == 0) goto L303
            org.json.JSONArray r12 = r1.getJSONArray(r15)
            int r2 = r12.length()
            android.util.SparseArray r11 = new android.util.SparseArray
            r11.<init>()
            r3 = r8
            r20 = 8
        L273:
            if (r3 >= r2) goto L28a
            org.json.JSONObject r10 = r12.getJSONObject(r3)
            java.lang.String r5 = "itemId"
            int r5 = r10.getInt(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r11.put(r3, r5)
            int r3 = r3 + r4
            r5 = 2
            r10 = 3
            goto L273
        L28a:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5 = r8
        L290:
            if (r5 >= r2) goto L2f0
            java.lang.Object r10 = r11.get(r5)
            java.lang.Integer r10 = (java.lang.Integer) r10
            r22 = r4
            org.json.JSONObject r4 = r12.getJSONObject(r5)
            int r8 = r10.intValue()
            be.n r8 = r0.a0(r8)
            if (r8 == 0) goto L2c5
            boolean r4 = r8.a0(r4)
            r4 = r4 | r7
            r3.add(r8)
            int r7 = r10.intValue()
            java.lang.Object r7 = r14.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            if (r5 == r7) goto L2c3
        L2c0:
            r7 = r22
            goto L2ea
        L2c3:
            r7 = r4
            goto L2ea
        L2c5:
            int r7 = r10.intValue()
            int r8 = r0.f36067c
            if (r7 != r8) goto L2e1
            com.google.android.gms.cast.MediaInfo r7 = r0.f36065a
            if (r7 == 0) goto L2e1
            be.n$a r8 = new be.n$a
            r8.<init>(r7)
            be.n r7 = r8.a()
            r7.a0(r4)
            r3.add(r7)
            goto L2c0
        L2e1:
            be.n r7 = new be.n
            r7.<init>(r4)
            r3.add(r7)
            goto L2c0
        L2ea:
            int r5 = r5 + 1
            r4 = r22
            r8 = 0
            goto L290
        L2f0:
            r22 = r4
            int r4 = r13.size()
            if (r4 == r2) goto L2fa
            r2 = 0
            goto L2fc
        L2fa:
            r2 = r22
        L2fc:
            r2 = r2 ^ 1
            r7 = r7 | r2
            r0.d0(r3)
            goto L307
        L303:
            r22 = r4
            r20 = 8
        L307:
            if (r7 == 0) goto L327
            r6 = r6 | 8
            goto L327
        L30c:
            r22 = r4
            r2 = r8
            r20 = 8
            r0.f36067c = r2
            r0.f36075x = r2
            r0.f36076y = r2
            boolean r3 = r13.isEmpty()
            if (r3 != 0) goto L327
            r6 = r6 | 8
            r0.f36056M = r2
            r13.clear()
            r14.clear()
        L327:
            java.lang.String r2 = "breakStatus"
            org.json.JSONObject r2 = r1.optJSONObject(r2)
            android.os.Parcelable$Creator<be.c> r3 = p038be.C3114c.CREATOR
            if (r2 != 0) goto L333
        L331:
            r2 = 0
            goto L382
        L333:
            java.lang.String r3 = "currentBreakTime"
            boolean r4 = r2.has(r3)
            if (r4 == 0) goto L331
            java.lang.String r4 = "currentBreakClipTime"
            boolean r5 = r2.has(r4)
            if (r5 != 0) goto L344
            goto L331
        L344:
            long r7 = r2.getLong(r3)     // Catch: org.json.JSONException -> L377
            java.util.regex.Pattern r3 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L377
            r10 = 1000(0x3e8, double:4.94E-321)
            long r24 = r7 * r10
            long r3 = r2.getLong(r4)     // Catch: org.json.JSONException -> L377
            long r26 = r3 * r10
            java.lang.String r3 = "breakId"
            java.lang.String r28 = p146ge.C4992a.b(r2, r3)     // Catch: org.json.JSONException -> L377
            java.lang.String r3 = "breakClipId"
            java.lang.String r29 = p146ge.C4992a.b(r2, r3)     // Catch: org.json.JSONException -> L377
            java.lang.String r3 = "whenSkippable"
            r4 = -1
            long r2 = r2.optLong(r3, r4)     // Catch: org.json.JSONException -> L377
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L36d
            long r2 = r2 * r10
        L36d:
            r30 = r2
            be.c r23 = new be.c     // Catch: org.json.JSONException -> L377
            r23.<init>(r24, r26, r28, r29, r30)     // Catch: org.json.JSONException -> L377
            r2 = r23
            goto L382
        L377:
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            ge.b r2 = p038be.C3114c.f35971f
            java.lang.String r4 = "Error while creating an AdBreakClipInfo from JSON"
            r2.c(r4, r3)
            goto L331
        L382:
            be.c r3 = r0.f36059U
            if (r3 != 0) goto L388
            if (r2 != 0) goto L390
        L388:
            if (r3 == 0) goto L3a4
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L3a4
        L390:
            if (r2 == 0) goto L39d
            java.lang.String r3 = r2.f35974c
            if (r3 != 0) goto L39a
            java.lang.String r3 = r2.f35975d
            if (r3 == 0) goto L39d
        L39a:
            r3 = r22
            goto L39e
        L39d:
            r3 = 0
        L39e:
            r0.f36058T = r3
            r0.f36059U = r2
            r6 = r6 | 32
        L3a4:
            java.lang.String r2 = "videoInfo"
            org.json.JSONObject r2 = r1.optJSONObject(r2)
            ge.b r3 = p038be.C3130t.f36094d
            if (r2 != 0) goto L3b1
        L3ae:
            r5 = 0
            goto L434
        L3b1:
            java.lang.String r4 = "hdrType"
            java.lang.String r4 = r2.getString(r4)     // Catch: org.json.JSONException -> L410
            int r5 = r4.hashCode()     // Catch: org.json.JSONException -> L410
            r7 = 3218(0xc92, float:4.51E-42)
            if (r5 == r7) goto L3ee
            r7 = 103158(0x192f6, float:1.44555E-40)
            if (r5 == r7) goto L3e4
            r7 = 113729(0x1bc41, float:1.59368E-40)
            if (r5 == r7) goto L3da
            r7 = 99136405(0x5e8b395, float:2.1883143E-35)
            if (r5 == r7) goto L3cf
            goto L3f8
        L3cf:
            java.lang.String r5 = "hdr10"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L3f8
            r5 = r22
            goto L3f9
        L3da:
            java.lang.String r5 = "sdr"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L3f8
            r5 = 3
            goto L3f9
        L3e4:
            java.lang.String r5 = "hdr"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L3f8
            r5 = 2
            goto L3f9
        L3ee:
            java.lang.String r5 = "dv"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L3f8
            r5 = 0
            goto L3f9
        L3f8:
            r5 = -1
        L3f9:
            if (r5 == 0) goto L418
            r7 = r22
            if (r5 == r7) goto L416
            r7 = 2
            if (r5 == r7) goto L414
            r7 = 3
            if (r5 == r7) goto L412
            java.lang.String r5 = "Unknown HDR type: %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: org.json.JSONException -> L410
            r3.a(r5, r4)     // Catch: org.json.JSONException -> L410
            r4 = 0
            goto L419
        L410:
            r2 = 0
            goto L42b
        L412:
            r4 = 1
            goto L419
        L414:
            r4 = 4
            goto L419
        L416:
            r4 = 2
            goto L419
        L418:
            r4 = 3
        L419:
            be.t r5 = new be.t     // Catch: org.json.JSONException -> L410
            java.lang.String r7 = "width"
            int r7 = r2.getInt(r7)     // Catch: org.json.JSONException -> L410
            java.lang.String r8 = "height"
            int r2 = r2.getInt(r8)     // Catch: org.json.JSONException -> L410
            r5.<init>(r7, r2, r4)     // Catch: org.json.JSONException -> L410
            goto L434
        L42b:
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r2 = "Error while creating a VideoInfo instance from JSON"
            r3.b(r2, r4)
            goto L3ae
        L434:
            be.t r2 = r0.f36060V
            if (r2 != 0) goto L43a
            if (r5 != 0) goto L442
        L43a:
            if (r2 == 0) goto L446
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L446
        L442:
            r0.f36060V = r5
            r6 = r6 | 64
        L446:
            java.lang.String r2 = "breakInfo"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L45d
            com.google.android.gms.cast.MediaInfo r3 = r0.f36065a
            if (r3 == 0) goto L45d
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            r3.a0(r2)
            r21 = 2
            r6 = r6 | 2
        L45d:
            java.lang.String r2 = "queueData"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L674
            be.m r3 = new be.m
            r3.<init>()
            r3.b0()
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            r3.b0()
            if (r2 != 0) goto L478
            goto L63b
        L478:
            java.lang.String r4 = "id"
            java.lang.String r4 = p146ge.C4992a.b(r2, r4)
            r3.f36029a = r4
            java.lang.String r4 = "entity"
            java.lang.String r4 = p146ge.C4992a.b(r2, r4)
            r3.f36030b = r4
            java.lang.String r4 = "queueType"
            java.lang.String r4 = r2.optString(r4)
            int r5 = r4.hashCode()
            r7 = 6
            r8 = 7
            switch(r5) {
                case -1803151310: goto L4e9;
                case -1758903120: goto L4df;
                case -1632865838: goto L4d5;
                case -1319760993: goto L4cb;
                case -1088524588: goto L4c1;
                case 62359119: goto L4b7;
                case 73549584: goto L4ac;
                case 393100598: goto L4a2;
                case 902303413: goto L498;
                default: goto L497;
            }
        L497:
            goto L4f3
        L498:
            java.lang.String r5 = "LIVE_TV"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = r8
            goto L4f4
        L4a2:
            java.lang.String r5 = "VIDEO_PLAYLIST"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = r7
            goto L4f4
        L4ac:
            java.lang.String r5 = "MOVIE"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = r20
            goto L4f4
        L4b7:
            java.lang.String r5 = "ALBUM"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = 0
            goto L4f4
        L4c1:
            java.lang.String r5 = "TV_SERIES"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = 5
            goto L4f4
        L4cb:
            java.lang.String r5 = "AUDIOBOOK"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = 2
            goto L4f4
        L4d5:
            java.lang.String r5 = "PLAYLIST"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = 1
            goto L4f4
        L4df:
            java.lang.String r5 = "RADIO_STATION"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = 3
            goto L4f4
        L4e9:
            java.lang.String r5 = "PODCAST_SERIES"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4f3
            r4 = 4
            goto L4f4
        L4f3:
            r4 = -1
        L4f4:
            switch(r4) {
                case 0: goto L50e;
                case 1: goto L50c;
                case 2: goto L50a;
                case 3: goto L508;
                case 4: goto L506;
                case 5: goto L503;
                case 6: goto L500;
                case 7: goto L4fd;
                case 8: goto L4f8;
                default: goto L4f7;
            }
        L4f7:
            goto L510
        L4f8:
            r4 = 9
        L4fa:
            r3.f36031c = r4
            goto L510
        L4fd:
            r4 = r20
            goto L4fa
        L500:
            r3.f36031c = r8
            goto L510
        L503:
            r3.f36031c = r7
            goto L510
        L506:
            r4 = 5
            goto L4fa
        L508:
            r4 = 4
            goto L4fa
        L50a:
            r7 = 3
            goto L503
        L50c:
            r7 = 2
            goto L503
        L50e:
            r7 = 1
            goto L503
        L510:
            java.lang.String r4 = "name"
            java.lang.String r4 = p146ge.C4992a.b(r2, r4)
            r3.f36032d = r4
            java.lang.String r4 = "containerMetadata"
            boolean r5 = r2.has(r4)
            if (r5 == 0) goto L525
            org.json.JSONObject r4 = r2.optJSONObject(r4)
            goto L526
        L525:
            r4 = 0
        L526:
            if (r4 == 0) goto L5de
            be.l r5 = new be.l
            r5.<init>()
            r7 = 0
            r5.f36024a = r7
            r7 = 0
            r5.f36025b = r7
            r5.f36026c = r7
            r5.f36027d = r7
            r7 = 0
            r5.f36028e = r7
            java.lang.String r7 = "containerType"
            java.lang.String r8 = ""
            java.lang.String r7 = r4.optString(r7, r8)
            int r8 = r7.hashCode()
            r10 = 6924225(0x69a7c1, float:9.702906E-39)
            if (r8 == r10) goto L55c
            r10 = 828666841(0x316473d9, float:3.3244218E-9)
            if (r8 == r10) goto L552
            goto L566
        L552:
            java.lang.String r8 = "GENERIC_CONTAINER"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L566
            r7 = 0
            goto L567
        L55c:
            java.lang.String r8 = "AUDIOBOOK_CONTAINER"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L566
            r7 = 1
            goto L567
        L566:
            r7 = -1
        L567:
            if (r7 == 0) goto L570
            r8 = 1
            if (r7 == r8) goto L56d
            goto L573
        L56d:
            r5.f36024a = r8
            goto L573
        L570:
            r7 = 0
            r5.f36024a = r7
        L573:
            java.lang.String r7 = "title"
            java.lang.String r7 = p146ge.C4992a.b(r4, r7)
            r5.f36025b = r7
            java.lang.String r7 = "sections"
            org.json.JSONArray r7 = r4.optJSONArray(r7)
            if (r7 == 0) goto L5a7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r5.f36026c = r8
            r10 = 0
        L58b:
            int r11 = r7.length()
            if (r10 >= r11) goto L5a7
            org.json.JSONObject r11 = r7.optJSONObject(r10)
            if (r11 == 0) goto L5a2
            be.k r12 = new be.k
            r12.<init>()
            r12.f0(r11)
            r8.add(r12)
        L5a2:
            r22 = 1
            int r10 = r10 + 1
            goto L58b
        L5a7:
            java.lang.String r7 = "containerImages"
            org.json.JSONArray r7 = r4.optJSONArray(r7)
            if (r7 == 0) goto L5b9
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r5.f36027d = r8
            p165he.a.a(r8, r7)
        L5b9:
            double r7 = r5.f36028e
            java.lang.String r10 = "containerDuration"
            double r7 = r4.optDouble(r10, r7)
            r5.f36028e = r7
            be.l r4 = new be.l
            r4.<init>()
            int r7 = r5.f36024a
            r4.f36024a = r7
            java.lang.String r7 = r5.f36025b
            r4.f36025b = r7
            java.util.ArrayList r7 = r5.f36026c
            r4.f36026c = r7
            java.util.ArrayList r7 = r5.f36027d
            r4.f36027d = r7
            double r7 = r5.f36028e
            r4.f36028e = r7
            r3.f36033e = r4
        L5de:
            java.lang.String r4 = r2.optString(r9)
            java.lang.Integer r4 = E0.x.p(r4)
            if (r4 == 0) goto L5ee
            int r4 = r4.intValue()
            r3.f36034f = r4
        L5ee:
            org.json.JSONArray r4 = r2.optJSONArray(r15)
            if (r4 == 0) goto L615
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r3.f36035g = r5
            r7 = 0
        L5fc:
            int r8 = r4.length()
            if (r7 >= r8) goto L615
            org.json.JSONObject r8 = r4.optJSONObject(r7)
            if (r8 == 0) goto L610
            be.n r9 = new be.n     // Catch: org.json.JSONException -> L610
            r9.<init>(r8)     // Catch: org.json.JSONException -> L610
            r5.add(r9)     // Catch: org.json.JSONException -> L610
        L610:
            r22 = 1
            int r7 = r7 + 1
            goto L5fc
        L615:
            int r4 = r3.f36036h
            java.lang.String r5 = "startIndex"
            int r4 = r2.optInt(r5, r4)
            r3.f36036h = r4
            java.lang.String r4 = "startTime"
            boolean r5 = r2.has(r4)
            if (r5 == 0) goto L633
            long r7 = r3.f36037j
            double r7 = (double) r7
            double r4 = r2.optDouble(r4, r7)
            double r4 = r4 * r16
            long r4 = (long) r4
            r3.f36037j = r4
        L633:
            java.lang.String r4 = "shuffle"
            boolean r2 = r2.optBoolean(r4)
            r3.f36038k = r2
        L63b:
            be.m r2 = new be.m
            r2.<init>()
            java.lang.String r4 = r3.f36029a
            r2.f36029a = r4
            java.lang.String r4 = r3.f36030b
            r2.f36030b = r4
            int r4 = r3.f36031c
            r2.f36031c = r4
            java.lang.String r4 = r3.f36032d
            r2.f36032d = r4
            be.l r4 = r3.f36033e
            r2.f36033e = r4
            int r4 = r3.f36034f
            r2.f36034f = r4
            java.util.ArrayList r4 = r3.f36035g
            r2.f36035g = r4
            int r4 = r3.f36036h
            r2.f36036h = r4
            long r4 = r3.f36037j
            r2.f36037j = r4
            boolean r3 = r3.f36038k
            r2.f36038k = r3
            r0.f36062X = r2
            boolean r2 = r0.f36063Y
            if (r2 == r3) goto L674
            r0.f36063Y = r3
            r20 = 8
            r6 = r6 | 8
        L674:
            java.lang.String r2 = "liveSeekableRange"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L6d4
            r21 = 2
            r3 = r6 | 2
            org.json.JSONObject r1 = r1.optJSONObject(r2)
            android.os.Parcelable$Creator<be.i> r2 = p038be.C3120i.CREATOR
            if (r1 != 0) goto L68a
        L688:
            r12 = 0
            goto L6d1
        L68a:
            java.lang.String r2 = "start"
            boolean r4 = r1.has(r2)
            if (r4 == 0) goto L688
            java.lang.String r4 = "end"
            boolean r5 = r1.has(r4)
            if (r5 != 0) goto L69b
            goto L688
        L69b:
            double r5 = r1.getDouble(r2)     // Catch: org.json.JSONException -> L6be
            java.util.regex.Pattern r2 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L6be
            double r5 = r5 * r16
            long r8 = (long) r5     // Catch: org.json.JSONException -> L6be
            double r4 = r1.getDouble(r4)     // Catch: org.json.JSONException -> L6be
            double r4 = r4 * r16
            long r10 = (long) r4     // Catch: org.json.JSONException -> L6be
            java.lang.String r2 = "isMovingWindow"
            boolean r12 = r1.optBoolean(r2)     // Catch: org.json.JSONException -> L6be
            java.lang.String r2 = "isLiveDone"
            boolean r13 = r1.optBoolean(r2)     // Catch: org.json.JSONException -> L6be
            be.i r7 = new be.i     // Catch: org.json.JSONException -> L6be
            r7.<init>(r8, r10, r12, r13)     // Catch: org.json.JSONException -> L6be
            r12 = r7
            goto L6d1
        L6be:
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Ignoring Malformed MediaLiveSeekableRange: "
            java.lang.String r1 = r2.concat(r1)
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            ge.b r4 = p038be.C3120i.f36001e
            r4.c(r1, r2)
            goto L688
        L6d1:
            r0.f36061W = r12
            goto L6e0
        L6d4:
            be.i r1 = r0.f36061W
            if (r1 == 0) goto L6dc
            r21 = 2
            r6 = r6 | 2
        L6dc:
            r7 = 0
            r0.f36061W = r7
            r3 = r6
        L6e0:
            return r3
    }

    public final void d0(java.util.ArrayList r5) {
            r4 = this;
            java.util.ArrayList r0 = r4.f36057Q
            r0.clear()
            android.util.SparseArray r4 = r4.f36064Z
            r4.clear()
            if (r5 == 0) goto L28
            r1 = 0
        Ld:
            int r2 = r5.size()
            if (r1 >= r2) goto L28
            java.lang.Object r2 = r5.get(r1)
            be.n r2 = (p038be.C3125n) r2
            r0.add(r2)
            int r2 = r2.f36042b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r4.put(r2, r3)
            int r1 = r1 + 1
            goto Ld
        L28:
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L5
            goto Ldc
        L5:
            boolean r1 = r8 instanceof p038be.C3127p
            r2 = 0
            if (r1 != 0) goto Lc
            goto Ldd
        Lc:
            be.p r8 = (p038be.C3127p) r8
            org.json.JSONObject r1 = r7.f36055L
            if (r1 == 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = r0
        L15:
            org.json.JSONObject r3 = r8.f36055L
            if (r3 == 0) goto L1b
            r3 = r2
            goto L1c
        L1b:
            r3 = r0
        L1c:
            if (r1 == r3) goto L20
            goto Ldd
        L20:
            long r3 = r7.f36066b
            long r5 = r8.f36066b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto Ldd
            int r1 = r7.f36067c
            int r3 = r8.f36067c
            if (r1 != r3) goto Ldd
            double r3 = r7.f36068d
            double r5 = r8.f36068d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto Ldd
            int r1 = r7.f36069e
            int r3 = r8.f36069e
            if (r1 != r3) goto Ldd
            int r1 = r7.f36070f
            int r3 = r8.f36070f
            if (r1 != r3) goto Ldd
            long r3 = r7.f36071g
            long r5 = r8.f36071g
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto Ldd
            double r3 = r7.f36073j
            double r5 = r8.f36073j
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto Ldd
            boolean r1 = r7.f36074k
            boolean r3 = r8.f36074k
            if (r1 != r3) goto Ldd
            int r1 = r7.f36075x
            int r3 = r8.f36075x
            if (r1 != r3) goto Ldd
            int r1 = r7.f36076y
            int r3 = r8.f36076y
            if (r1 != r3) goto Ldd
            int r1 = r7.f36056M
            int r3 = r8.f36056M
            if (r1 != r3) goto Ldd
            long[] r1 = r7.l
            long[] r3 = r8.l
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto Ldd
            long r3 = r7.f36072h
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            long r3 = r8.f36072h
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Ldd
            java.util.ArrayList r1 = r7.f36057Q
            java.util.ArrayList r3 = r8.f36057Q
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Ldd
            com.google.android.gms.cast.MediaInfo r1 = r7.f36065a
            com.google.android.gms.cast.MediaInfo r3 = r8.f36065a
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Ldd
            org.json.JSONObject r1 = r7.f36055L
            if (r1 == 0) goto La8
            org.json.JSONObject r3 = r8.f36055L
            if (r3 == 0) goto La8
            boolean r1 = p384se.d.a(r1, r3)
            if (r1 == 0) goto Ldd
        La8:
            boolean r1 = r7.f36058T
            boolean r3 = r8.f36058T
            if (r1 != r3) goto Ldd
            be.c r1 = r7.f36059U
            be.c r3 = r8.f36059U
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Ldd
            be.t r1 = r7.f36060V
            be.t r3 = r8.f36060V
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Ldd
            be.i r1 = r7.f36061W
            be.i r3 = r8.f36061W
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Ldd
            be.m r1 = r7.f36062X
            be.m r3 = r8.f36062X
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto Ldd
            boolean r7 = r7.f36063Y
            boolean r8 = r8.f36063Y
            if (r7 != r8) goto Ldd
        Ldc:
            return r0
        Ldd:
            return r2
    }

    public final int hashCode() {
            r22 = this;
            r0 = r22
            com.google.android.gms.cast.MediaInfo r1 = r0.f36065a
            long r2 = r0.f36066b
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            int r3 = r0.f36067c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            double r4 = r0.f36068d
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            int r5 = r0.f36069e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r6 = r0.f36070f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            long r7 = r0.f36071g
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            long r8 = r0.f36072h
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            double r9 = r0.f36073j
            java.lang.Double r9 = java.lang.Double.valueOf(r9)
            boolean r10 = r0.f36074k
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            long[] r11 = r0.l
            int r11 = java.util.Arrays.hashCode(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            int r12 = r0.f36075x
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            int r13 = r0.f36076y
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            org.json.JSONObject r14 = r0.f36055L
            java.lang.String r14 = java.lang.String.valueOf(r14)
            int r15 = r0.f36056M
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r16 = r1
            java.util.ArrayList r1 = r0.f36057Q
            r17 = r1
            boolean r1 = r0.f36058T
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r18 = r1
            be.c r1 = r0.f36059U
            r19 = r1
            be.t r1 = r0.f36060V
            r20 = r1
            be.i r1 = r0.f36061W
            be.m r0 = r0.f36062X
            r21 = r20
            r20 = r1
            r1 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r21
            r21 = r0
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r8, int r9) {
            r7 = this;
            org.json.JSONObject r0 = r7.f36055L
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            java.lang.String r0 = r0.toString()
        La:
            r7.f36054H = r0
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r8, r0)
            com.google.android.gms.cast.MediaInfo r1 = r7.f36065a
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.r(r8, r2, r1, r9)
            long r1 = r7.f36066b
            r3 = 3
            r4 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r4)
            r8.writeLong(r1)
            int r1 = r7.f36067c
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r2, r2)
            r8.writeInt(r1)
            double r5 = r7.f36068d
            r1 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r1, r4)
            r8.writeDouble(r5)
            int r1 = r7.f36069e
            r3 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r2)
            r8.writeInt(r1)
            int r1 = r7.f36070f
            r3 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r2)
            r8.writeInt(r1)
            long r5 = r7.f36071g
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r4, r4)
            r8.writeLong(r5)
            long r5 = r7.f36072h
            r1 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r1, r4)
            r8.writeLong(r5)
            double r5 = r7.f36073j
            r1 = 10
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r1, r4)
            r8.writeDouble(r5)
            boolean r1 = r7.f36074k
            r3 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r2)
            r8.writeInt(r1)
            long[] r1 = r7.l
            r3 = 12
            com.google.android.gms.internal.measurement.C4609h0.q(r8, r3, r1)
            int r1 = r7.f36075x
            r3 = 13
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r2)
            r8.writeInt(r1)
            int r1 = r7.f36076y
            r3 = 14
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r2)
            r8.writeInt(r1)
            r1 = 15
            java.lang.String r3 = r7.f36054H
            com.google.android.gms.internal.measurement.C4609h0.s(r8, r1, r3)
            int r1 = r7.f36056M
            r3 = 16
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r2)
            r8.writeInt(r1)
            java.util.ArrayList r1 = r7.f36057Q
            r3 = 17
            com.google.android.gms.internal.measurement.C4609h0.v(r8, r3, r1)
            boolean r1 = r7.f36058T
            r3 = 18
            com.google.android.gms.internal.measurement.C4609h0.w(r8, r3, r2)
            r8.writeInt(r1)
            be.c r1 = r7.f36059U
            r2 = 19
            com.google.android.gms.internal.measurement.C4609h0.r(r8, r2, r1, r9)
            be.t r1 = r7.f36060V
            r2 = 20
            com.google.android.gms.internal.measurement.C4609h0.r(r8, r2, r1, r9)
            be.i r1 = r7.f36061W
            r2 = 21
            com.google.android.gms.internal.measurement.C4609h0.r(r8, r2, r1, r9)
            be.m r7 = r7.f36062X
            r1 = 22
            com.google.android.gms.internal.measurement.C4609h0.r(r8, r1, r7, r9)
            com.google.android.gms.internal.measurement.C4609h0.y(r8, r0)
            return
    }
}
