package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends p146ge.v {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final java.lang.String f58794y = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f58795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p038be.C3127p f58796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Long f58797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p082de.F f58798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p146ge.t f58800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p146ge.t f58801k;
    public final p146ge.t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p146ge.t f58802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p146ge.t f58803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p146ge.t f58804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p146ge.t f58805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p146ge.t f58806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p146ge.t f58807r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p146ge.t f58808s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p146ge.t f58809t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p146ge.t f58810u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p146ge.t f58811v;
    public final p146ge.t w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p146ge.t f58812x;

    static {
            java.util.regex.Pattern r0 = p146ge.C4992a.f58768a
            java.lang.String r0 = "urn:x-cast:com.google.cast.media"
            p146ge.q.f58794y = r0
            return
    }

    public q() {
            r22 = this;
            r0 = r22
            java.lang.String r1 = p146ge.q.f58794y
            r0.<init>(r1)
            r1 = -1
            r0.f58799i = r1
            ge.t r1 = new ge.t
            java.lang.String r2 = "load"
            r3 = 86400000(0x5265c00, double:4.2687272E-316)
            r1.<init>(r3, r2)
            r0.f58800j = r1
            ge.t r2 = new ge.t
            java.lang.String r5 = "pause"
            r2.<init>(r3, r5)
            r0.f58801k = r2
            ge.t r5 = new ge.t
            java.lang.String r6 = "play"
            r5.<init>(r3, r6)
            r0.l = r5
            ge.t r6 = new ge.t
            java.lang.String r7 = "stop"
            r6.<init>(r3, r7)
            r0.f58802m = r6
            ge.t r7 = new ge.t
            r8 = 10000(0x2710, double:4.9407E-320)
            java.lang.String r10 = "seek"
            r7.<init>(r8, r10)
            r0.f58803n = r7
            ge.t r8 = new ge.t
            java.lang.String r9 = "volume"
            r8.<init>(r3, r9)
            r0.f58804o = r8
            ge.t r9 = new ge.t
            java.lang.String r10 = "mute"
            r9.<init>(r3, r10)
            r0.f58805p = r9
            ge.t r10 = new ge.t
            java.lang.String r11 = "status"
            r10.<init>(r3, r11)
            r0.f58806q = r10
            ge.t r11 = new ge.t
            java.lang.String r12 = "activeTracks"
            r11.<init>(r3, r12)
            ge.t r12 = new ge.t
            java.lang.String r13 = "trackStyle"
            r12.<init>(r3, r13)
            ge.t r13 = new ge.t
            java.lang.String r14 = "queueInsert"
            r13.<init>(r3, r14)
            r0.f58807r = r13
            ge.t r14 = new ge.t
            java.lang.String r15 = "queueUpdate"
            r14.<init>(r3, r15)
            r0.f58808s = r14
            ge.t r15 = new ge.t
            r16 = r14
            java.lang.String r14 = "queueRemove"
            r15.<init>(r3, r14)
            r0.f58809t = r15
            ge.t r14 = new ge.t
            r17 = r15
            java.lang.String r15 = "queueReorder"
            r14.<init>(r3, r15)
            r0.f58810u = r14
            ge.t r15 = new ge.t
            r18 = r14
            java.lang.String r14 = "queueFetchItemIds"
            r15.<init>(r3, r14)
            r0.f58811v = r15
            ge.t r14 = new ge.t
            r19 = r15
            java.lang.String r15 = "queueFetchItemRange"
            r14.<init>(r3, r15)
            r0.f58812x = r14
            ge.t r15 = new ge.t
            r20 = r14
            java.lang.String r14 = "queueFetchItems"
            r15.<init>(r3, r14)
            r0.w = r15
            ge.t r14 = new ge.t
            java.lang.String r15 = "setPlaybackRate"
            r14.<init>(r3, r15)
            ge.t r15 = new ge.t
            r21 = r14
            java.lang.String r14 = "skipAd"
            r15.<init>(r3, r14)
            r0.a(r1)
            r0.a(r2)
            r0.a(r5)
            r0.a(r6)
            r0.a(r7)
            r0.a(r8)
            r0.a(r9)
            r0.a(r10)
            r0.a(r11)
            r0.a(r12)
            r0.a(r13)
            r1 = r16
            r0.a(r1)
            r1 = r17
            r0.a(r1)
            r1 = r18
            r0.a(r1)
            r1 = r19
            r0.a(r1)
            r1 = r20
            r0.a(r1)
            r0.a(r1)
            r1 = r21
            r0.a(r1)
            r0.a(r15)
            r0.m()
            return
    }

    public static int[] h(org.json.JSONArray r3) throws org.json.JSONException {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            int r0 = r3.length()
            int[] r0 = new int[r0]
            r1 = 0
        Lb:
            int r2 = r3.length()
            if (r1 >= r2) goto L1a
            int r2 = r3.getInt(r1)
            r0[r1] = r2
            int r1 = r1 + 1
            goto Lb
        L1a:
            return r0
    }

    public static G.b n(org.json.JSONObject r3) {
            com.google.android.gms.cast.MediaError.a0(r3)
            G.b r0 = new G.b
            r0.<init>()
            java.util.regex.Pattern r1 = p146ge.C4992a.f58768a
            java.lang.String r1 = "customData"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L15
            r3.optJSONObject(r1)
        L15:
            return r0
    }

    public final void d(p146ge.r r7, int r8, int r9, java.lang.Integer r10) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, p146ge.p {
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            long r1 = r6.c()
            java.lang.String r3 = "requestId"
            r0.put(r3, r1)     // Catch: org.json.JSONException -> L46
            java.lang.String r3 = "type"
            java.lang.String r4 = "QUEUE_UPDATE"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L46
            java.lang.String r3 = "mediaSessionId"
            long r4 = r6.e()     // Catch: org.json.JSONException -> L46
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L46
            if (r8 == 0) goto L25
            java.lang.String r3 = "currentItemId"
            r0.put(r3, r8)     // Catch: org.json.JSONException -> L46
        L25:
            if (r9 == 0) goto L2c
            java.lang.String r8 = "jump"
            r0.put(r8, r9)     // Catch: org.json.JSONException -> L46
        L2c:
            java.lang.String r8 = E0.x.q(r10)     // Catch: org.json.JSONException -> L46
            if (r8 == 0) goto L37
            java.lang.String r9 = "repeatMode"
            r0.put(r9, r8)     // Catch: org.json.JSONException -> L46
        L37:
            int r8 = r6.f58799i     // Catch: org.json.JSONException -> L46
            r9 = -1
            if (r8 == r9) goto L3e
            r9 = 1
            goto L3f
        L3e:
            r9 = 0
        L3f:
            if (r9 == 0) goto L46
            java.lang.String r9 = "sequenceNumber"
            r0.put(r9, r8)     // Catch: org.json.JSONException -> L46
        L46:
            java.lang.String r8 = r0.toString()
            r6.b(r1, r8)
            ge.o r8 = new ge.o
            r8.<init>(r6, r7)
            ge.t r6 = r6.f58808s
            r6.a(r1, r8)
            return
    }

    public final long e() throws p146ge.p {
            r2 = this;
            be.p r2 = r2.f58796f
            if (r2 == 0) goto L7
            long r0 = r2.f36066b
            return r0
        L7:
            ge.p r2 = new ge.p
            r2.<init>()
            throw r2
    }

    public final long f(long r5, long r7, double r9) {
            r4 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r4.f58795e
            long r0 = r0 - r2
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto Le
            r0 = r2
        Le:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L13
            return r5
        L13:
            double r0 = (double) r0
            double r0 = r0 * r9
            long r9 = (long) r0
            long r5 = r5 + r9
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r4 <= 0) goto L20
            int r4 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r4 <= 0) goto L20
            return r7
        L20:
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 < 0) goto L25
            return r5
        L25:
            return r2
    }

    public final void g(org.json.JSONObject r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "sequenceNumber"
            boolean r1 = r3.has(r0)
            if (r1 == 0) goto L10
            r4 = -1
            int r3 = r3.optInt(r0, r4)
            r2.f58799i = r3
            return
        L10:
            java.lang.String r3 = " message is missing a sequence number."
            java.lang.String r3 = r4.concat(r3)
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            ge.b r2 = r2.f58823a
            r2.c(r3, r4)
            return
    }

    public final void i() {
            r7 = this;
            de.F r7 = r7.f58798h
            if (r7 == 0) goto La1
            de.h r7 = r7.f56751a
            r7.getClass()
            java.util.concurrent.ConcurrentHashMap r0 = r7.l
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L75
            java.lang.Object r1 = r0.next()
            de.H r1 = (p082de.H) r1
            boolean r2 = r7.j()
            if (r2 == 0) goto L3d
            boolean r2 = r1.f56756d
            if (r2 != 0) goto L3d
            de.h r2 = r1.f56757e
            com.google.android.gms.internal.cast.s0 r3 = r2.f56833b
            de.G r4 = r1.f56755c
            r3.removeCallbacks(r4)
            r3 = 1
            r1.f56756d = r3
            long r5 = r1.f56754b
            com.google.android.gms.internal.cast.s0 r2 = r2.f56833b
            r2.postDelayed(r4, r5)
            goto L53
        L3d:
            boolean r2 = r7.j()
            if (r2 != 0) goto L53
            boolean r2 = r1.f56756d
            if (r2 == 0) goto L53
            de.h r2 = r1.f56757e
            com.google.android.gms.internal.cast.s0 r2 = r2.f56833b
            de.G r3 = r1.f56755c
            r2.removeCallbacks(r3)
            r2 = 0
            r1.f56756d = r2
        L53:
            boolean r2 = r1.f56756d
            if (r2 == 0) goto L13
            boolean r2 = r7.k()
            if (r2 != 0) goto L6f
            boolean r2 = r7.y()
            if (r2 != 0) goto L6f
            boolean r2 = r7.n()
            if (r2 != 0) goto L6f
            boolean r2 = r7.m()
            if (r2 == 0) goto L13
        L6f:
            java.util.HashSet r1 = r1.f56753a
            r7.C(r1)
            goto L13
        L75:
            java.util.concurrent.CopyOnWriteArrayList r0 = r7.f56839h
            java.util.Iterator r0 = r0.iterator()
        L7b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8b
            java.lang.Object r1 = r0.next()
            de.h$b r1 = (p082de.C4929h.b) r1
            r1.f()
            goto L7b
        L8b:
            java.util.concurrent.CopyOnWriteArrayList r7 = r7.f56840j
            java.util.Iterator r7 = r7.iterator()
        L91:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r7.next()
            de.h$a r0 = (p082de.C4929h.a) r0
            r0.onStatusUpdated()
            goto L91
        La1:
            return
    }

    public final void j() {
            r2 = this;
            de.F r2 = r2.f58798h
            if (r2 == 0) goto L35
            de.h r2 = r2.f56751a
            r2.getClass()
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f56839h
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            de.h$b r1 = (p082de.C4929h.b) r1
            r1.b()
            goto Lf
        L1f:
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f56840j
            java.util.Iterator r2 = r2.iterator()
        L25:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r2.next()
            de.h$a r0 = (p082de.C4929h.a) r0
            r0.onMetadataUpdated()
            goto L25
        L35:
            return
    }

    public final void k() {
            r2 = this;
            de.F r2 = r2.f58798h
            if (r2 == 0) goto L32
            de.h r2 = r2.f56751a
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f56839h
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            de.h$b r1 = (p082de.C4929h.b) r1
            r1.c()
            goto Lc
        L1c:
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f56840j
            java.util.Iterator r2 = r2.iterator()
        L22:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r2.next()
            de.h$a r0 = (p082de.C4929h.a) r0
            r0.onQueueStatusUpdated()
            goto L22
        L32:
            return
    }

    public final void l() {
            r2 = this;
            de.F r2 = r2.f58798h
            if (r2 == 0) goto L32
            de.h r2 = r2.f56751a
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f56839h
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            de.h$b r1 = (p082de.C4929h.b) r1
            r1.e()
            goto Lc
        L1c:
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f56840j
            java.util.Iterator r2 = r2.iterator()
        L22:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r2.next()
            de.h$a r0 = (p082de.C4929h.a) r0
            r0.onPreloadStatusUpdated()
            goto L22
        L32:
            return
    }

    public final void m() {
            r2 = this;
            r0 = 0
            r2.f58795e = r0
            r0 = 0
            r2.f58796f = r0
            java.util.List r2 = r2.f58826d
            java.util.Iterator r2 = r2.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r2.next()
            ge.t r0 = (p146ge.t) r0
            r1 = 2002(0x7d2, float:2.805E-42)
            r0.e(r1)
            goto Ld
        L1f:
            return
    }

    public final long o() {
            r11 = this;
            be.p r0 = r11.f58796f
            r1 = 0
            if (r0 != 0) goto L7
            r2 = r1
            goto L9
        L7:
            com.google.android.gms.cast.MediaInfo r2 = r0.f36065a
        L9:
            r3 = 0
            if (r2 == 0) goto L96
            if (r0 != 0) goto L11
            goto L96
        L11:
            java.lang.Long r5 = r11.f58797g
            if (r5 == 0) goto L77
            r6 = 4294967296000(0x3e800000000, double:2.1219957909653E-311)
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L72
            be.p r0 = r11.f58796f
            be.i r2 = r0.f36061W
            if (r2 == 0) goto L4e
            long r0 = r5.longValue()
            be.p r2 = r11.f58796f
            if (r2 != 0) goto L33
            goto L49
        L33:
            be.i r2 = r2.f36061W
            if (r2 != 0) goto L38
            goto L49
        L38:
            boolean r3 = r2.f36005d
            long r5 = r2.f36003b
            if (r3 != 0) goto L48
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r7 = -1
            r4 = r11
            long r3 = r4.f(r5, r7, r9)
            goto L49
        L48:
            r3 = r5
        L49:
            long r0 = java.lang.Math.min(r0, r3)
            return r0
        L4e:
            if (r0 != 0) goto L52
            r0 = r1
            goto L54
        L52:
            com.google.android.gms.cast.MediaInfo r0 = r0.f36065a
        L54:
            if (r0 == 0) goto L59
            long r6 = r0.f52776e
            goto L5a
        L59:
            r6 = r3
        L5a:
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 < 0) goto L72
            long r5 = r5.longValue()
            be.p r11 = r11.f58796f
            if (r11 != 0) goto L67
            goto L69
        L67:
            com.google.android.gms.cast.MediaInfo r1 = r11.f36065a
        L69:
            if (r1 == 0) goto L6d
            long r3 = r1.f52776e
        L6d:
            long r0 = java.lang.Math.min(r5, r3)
            return r0
        L72:
            long r0 = r5.longValue()
            return r0
        L77:
            long r5 = r11.f58795e
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L7e
            goto L96
        L7e:
            double r7 = r0.f36068d
            long r3 = r0.f36071g
            int r0 = r0.f36069e
            r5 = 0
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 == 0) goto L96
            r1 = 2
            if (r0 == r1) goto L8e
            goto L96
        L8e:
            long r5 = r2.f52776e
            r2 = r11
            long r0 = r2.f(r3, r5, r7)
            return r0
        L96:
            return r3
    }
}
