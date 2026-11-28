package p082de;

/* JADX INFO: renamed from: de.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4929h implements p038be.C3116e.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p146ge.C4993b f56831x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f56832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f56833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p146ge.q f56834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p082de.C4944x f56835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p082de.C4925d f56836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p038be.Q f56837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ve.l f56838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f56839h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f56840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f56841k;
    public final java.util.concurrent.ConcurrentHashMap l;

    /* JADX INFO: renamed from: de.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public void onAdBreakStatusUpdated() {
                r0 = this;
                return
        }

        public void onMediaError(com.google.android.gms.cast.MediaError r1) {
                r0 = this;
                return
        }

        public void onMetadataUpdated() {
                r0 = this;
                return
        }

        public void onPreloadStatusUpdated() {
                r0 = this;
                return
        }

        public void onQueueStatusUpdated() {
                r0 = this;
                return
        }

        public void onSendingRemoteMediaRequest() {
                r0 = this;
                return
        }

        public void onStatusUpdated() {
                r0 = this;
                return
        }

        public void zza(java.lang.String r1, long r2, int r4, long r5, long r7) {
                r0 = this;
                return
        }

        public void zzb(int[] r1) {
                r0 = this;
                return
        }

        public void zzc(int[] r1, int r2) {
                r0 = this;
                return
        }

        public void zzd(int[] r1) {
                r0 = this;
                return
        }

        public void zze(int[] r1) {
                r0 = this;
                return
        }

        public void zzf(p038be.C3125n[] r1) {
                r0 = this;
                return
        }

        public void zzg(java.util.List r1, java.util.List r2, int r3) {
                r0 = this;
                return
        }

        public void zzh() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: de.h$b */
    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface b {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();
    }

    /* JADX INFO: renamed from: de.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c extends p227ke.k {
    }

    /* JADX INFO: renamed from: de.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(long r1, long r3);
    }

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "RemoteMediaClient"
            r0.<init>(r2, r1)
            p082de.C4929h.f56831x = r0
            java.lang.String r0 = p146ge.q.f58794y
            return
    }

    public C4929h(p146ge.q r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r2.f56839h = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r2.f56840j = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r2.f56841k = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r2.l = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f56832a = r0
            com.google.android.gms.internal.cast.s0 r0 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f56833b = r0
            de.x r0 = new de.x
            r0.<init>(r2)
            r2.f56835d = r0
            r2.f56834c = r3
            de.F r1 = new de.F
            r1.<init>(r2)
            r3.f58798h = r1
            r3.f58825c = r0
            de.d r3 = new de.d
            r3.<init>(r2)
            r2.f56836e = r3
            return
    }

    public static p082de.z A() {
            de.z r0 = new de.z
            r1 = 0
            r0.<init>(r1)
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            r3 = 17
            r2.<init>(r3, r1, r1, r1)
            de.y r1 = new de.y
            r1.<init>(r0, r2)
            r0.g(r1)
            return r0
    }

    public static final void D(p082de.D r3) {
            r3.n()     // Catch: java.lang.Throwable -> L4 java.lang.IllegalArgumentException -> L15
            return
        L4:
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 0
            r2 = 2100(0x834, float:2.943E-42)
            r0.<init>(r2, r1, r1, r1)
            de.C r1 = new de.C
            r1.<init>(r3, r0)
            r3.g(r1)
            return
        L15:
            r3 = move-exception
            throw r3
    }

    public final boolean B() {
            r0 = this;
            be.Q r0 = r0.f56837f
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void C(java.util.HashSet r6) {
            r5 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r6)
            boolean r6 = r5.o()
            if (r6 != 0) goto L5a
            boolean r6 = r5.n()
            if (r6 != 0) goto L5a
            boolean r6 = r5.k()
            if (r6 != 0) goto L5a
            boolean r6 = r5.y()
            if (r6 == 0) goto L1e
            goto L5a
        L1e:
            boolean r6 = r5.m()
            r1 = 0
            if (r6 == 0) goto L46
            be.n r5 = r5.d()
            if (r5 == 0) goto L76
            com.google.android.gms.cast.MediaInfo r5 = r5.f36041a
            if (r5 == 0) goto L76
            java.util.Iterator r6 = r0.iterator()
        L34:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r6.next()
            de.h$d r0 = (p082de.C4929h.d) r0
            long r3 = r5.f52776e
            r0.a(r1, r3)
            goto L34
        L46:
            java.util.Iterator r5 = r0.iterator()
        L4a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L76
            java.lang.Object r6 = r5.next()
            de.h$d r6 = (p082de.C4929h.d) r6
            r6.a(r1, r1)
            goto L4a
        L5a:
            java.util.Iterator r6 = r0.iterator()
        L5e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r6.next()
            de.h$d r0 = (p082de.C4929h.d) r0
            long r1 = r5.b()
            long r3 = r5.i()
            r0.a(r1, r3)
            goto L5e
        L76:
            return
    }

    public final void a(p082de.C4929h.d r5) {
            r4 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            if (r5 == 0) goto L49
            java.util.concurrent.ConcurrentHashMap r0 = r4.f56841k
            boolean r1 = r0.containsKey(r5)
            if (r1 == 0) goto L10
            goto L49
        L10:
            java.util.concurrent.ConcurrentHashMap r1 = r4.l
            r2 = 500(0x1f4, double:2.47E-321)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r3 = r1.get(r2)
            de.H r3 = (p082de.H) r3
            if (r3 != 0) goto L28
            de.H r3 = new de.H
            r3.<init>(r4)
            r1.put(r2, r3)
        L28:
            java.util.HashSet r1 = r3.f56753a
            r1.add(r5)
            r0.put(r5, r3)
            boolean r4 = r4.j()
            if (r4 == 0) goto L49
            de.h r4 = r3.f56757e
            com.google.android.gms.internal.cast.s0 r5 = r4.f56833b
            de.G r0 = r3.f56755c
            r5.removeCallbacks(r0)
            r5 = 1
            r3.f56756d = r5
            long r1 = r3.f56754b
            com.google.android.gms.internal.cast.s0 r4 = r4.f56833b
            r4.postDelayed(r0, r1)
        L49:
            return
    }

    public final long b() {
            r3 = this;
            java.lang.Object r0 = r3.f56832a
            monitor-enter(r0)
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Throwable -> L10
            ge.q r3 = r3.f56834c     // Catch: java.lang.Throwable -> L10
            long r1 = r3.o()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r3
    }

    public final p038be.C3125n c() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r1 = r1.g()
            if (r1 != 0) goto Ld
            r1 = 0
            return r1
        Ld:
            int r0 = r1.f36067c
            be.n r1 = r1.a0(r0)
            return r1
    }

    public final p038be.C3125n d() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r1 = r1.g()
            if (r1 != 0) goto Ld
            r1 = 0
            return r1
        Ld:
            int r0 = r1.f36075x
            be.n r1 = r1.a0(r0)
            return r1
    }

    public final com.google.android.gms.cast.MediaInfo e() {
            r2 = this;
            java.lang.Object r0 = r2.f56832a
            monitor-enter(r0)
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Throwable -> L14
            ge.q r2 = r2.f56834c     // Catch: java.lang.Throwable -> L14
            be.p r2 = r2.f58796f     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto L10
            r2 = 0
            goto L12
        L10:
            com.google.android.gms.cast.MediaInfo r2 = r2.f36065a     // Catch: java.lang.Throwable -> L14
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return r2
        L14:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r2
    }

    public final p082de.C4925d f() {
            r2 = this;
            java.lang.Object r0 = r2.f56832a
            monitor-enter(r0)
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Throwable -> Lc
            de.d r2 = r2.f56836e     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r2
        Lc:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }

    public final p038be.C3127p g() {
            r2 = this;
            java.lang.Object r0 = r2.f56832a
            monitor-enter(r0)
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Throwable -> Le
            ge.q r2 = r2.f56834c     // Catch: java.lang.Throwable -> Le
            be.p r2 = r2.f58796f     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    public final int h() {
            r2 = this;
            java.lang.Object r0 = r2.f56832a
            monitor-enter(r0)
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Throwable -> L14
            be.p r2 = r2.g()     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L11
            int r2 = r2.f36069e     // Catch: java.lang.Throwable -> L14
            goto L12
        L11:
            r2 = 1
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return r2
        L14:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r2
    }

    public final long i() {
            r3 = this;
            java.lang.Object r0 = r3.f56832a
            monitor-enter(r0)
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Throwable -> L1b
            ge.q r3 = r3.f56834c     // Catch: java.lang.Throwable -> L1b
            be.p r3 = r3.f58796f     // Catch: java.lang.Throwable -> L1b
            if (r3 != 0) goto L10
            r3 = 0
            goto L12
        L10:
            com.google.android.gms.cast.MediaInfo r3 = r3.f36065a     // Catch: java.lang.Throwable -> L1b
        L12:
            if (r3 == 0) goto L17
            long r1 = r3.f52776e     // Catch: java.lang.Throwable -> L1b
            goto L19
        L17:
            r1 = 0
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return r1
        L1b:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }

    public final boolean j() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            boolean r0 = r1.k()
            if (r0 != 0) goto L26
            boolean r0 = r1.y()
            if (r0 != 0) goto L26
            boolean r0 = r1.o()
            if (r0 != 0) goto L26
            boolean r0 = r1.n()
            if (r0 != 0) goto L26
            boolean r1 = r1.m()
            if (r1 == 0) goto L24
            goto L26
        L24:
            r1 = 0
            return r1
        L26:
            r1 = 1
            return r1
    }

    public final boolean k() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r1 = r1.g()
            if (r1 == 0) goto L12
            int r1 = r1.f36069e
            r0 = 4
            if (r1 != r0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean l() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            com.google.android.gms.cast.MediaInfo r1 = r1.e()
            if (r1 == 0) goto L12
            r0 = 2
            int r1 = r1.f52773b
            if (r1 != r0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean m() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r1 = r1.g()
            if (r1 == 0) goto L11
            int r1 = r1.f36075x
            if (r1 == 0) goto L11
            r1 = 1
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final boolean n() {
            r4 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r0 = r4.g()
            r1 = 0
            if (r0 == 0) goto L35
            int r0 = r0.f36069e
            r2 = 3
            r3 = 1
            if (r0 == r2) goto L34
            boolean r0 = r4.l()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r4.f56832a
            monitor-enter(r0)
            java.lang.String r2 = "Must be called from the main thread."
            p283ne.C5538m.d(r2)     // Catch: java.lang.Throwable -> L30
            be.p r4 = r4.g()     // Catch: java.lang.Throwable -> L30
            if (r4 == 0) goto L29
            int r4 = r4.f36070f     // Catch: java.lang.Throwable -> L30
            goto L2a
        L29:
            r4 = r1
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            r0 = 2
            if (r4 == r0) goto L2f
            return r1
        L2f:
            return r3
        L30:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r4
        L33:
            return r1
        L34:
            return r3
        L35:
            return r1
    }

    public final boolean o() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r1 = r1.g()
            if (r1 == 0) goto L12
            int r1 = r1.f36069e
            r0 = 2
            if (r1 != r0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // p038be.C3116e.d
    public final void onMessageReceived(com.google.android.gms.cast.CastDevice r43, java.lang.String r44, java.lang.String r45) {
            r42 = this;
            r1 = r45
            java.lang.String r0 = "insertBefore"
            java.lang.Object[] r2 = new java.lang.Object[]{r1}
            r3 = r42
            ge.q r3 = r3.f56834c
            ge.b r4 = r3.f58823a
            java.lang.String r5 = "message received: %s"
            r4.a(r5, r2)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lc9
            r2.<init>(r1)     // Catch: org.json.JSONException -> Lc9
            java.lang.String r5 = "type"
            java.lang.String r5 = r2.getString(r5)     // Catch: org.json.JSONException -> Lc9
            java.lang.String r6 = "requestId"
            r7 = -1
            long r6 = r2.optLong(r6, r7)     // Catch: org.json.JSONException -> Lc9
            int r8 = r5.hashCode()     // Catch: org.json.JSONException -> Lc9
            java.lang.String r11 = "QUEUE_ITEMS"
            java.lang.String r12 = "QUEUE_CHANGE"
            java.lang.String r13 = "QUEUE_ITEM_IDS"
            r14 = 0
            switch(r8) {
                case -1830647528: goto L80;
                case -1790231854: goto L77;
                case -1125000185: goto L6d;
                case -262628938: goto L63;
                case 66247144: goto L59;
                case 154411710: goto L51;
                case 431600379: goto L47;
                case 823510221: goto L3d;
                case 2107149050: goto L35;
                default: goto L34;
            }
        L34:
            goto L8a
        L35:
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L8a
            r5 = 6
            goto L8b
        L3d:
            java.lang.String r8 = "MEDIA_STATUS"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L8a
            r5 = r14
            goto L8b
        L47:
            java.lang.String r8 = "INVALID_PLAYER_STATE"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L8a
            r5 = 1
            goto L8b
        L51:
            boolean r5 = r5.equals(r12)
            if (r5 == 0) goto L8a
            r5 = 7
            goto L8b
        L59:
            java.lang.String r8 = "ERROR"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L8a
            r5 = 5
            goto L8b
        L63:
            java.lang.String r8 = "LOAD_FAILED"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L8a
            r5 = 2
            goto L8b
        L6d:
            java.lang.String r8 = "INVALID_REQUEST"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L8a
            r5 = 4
            goto L8b
        L77:
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L8a
            r5 = 8
            goto L8b
        L80:
            java.lang.String r8 = "LOAD_CANCELLED"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L8a
            r5 = 3
            goto L8b
        L8a:
            r5 = -1
        L8b:
            ge.t r8 = r3.f58800j
            java.lang.String r15 = "itemIds"
            java.util.List r9 = r3.f58826d
            r10 = 0
            switch(r5) {
                case 0: goto L2b0;
                case 1: goto L28f;
                case 2: goto L285;
                case 3: goto L27b;
                case 4: goto L25a;
                case 5: goto L21e;
                case 6: goto L1ee;
                case 7: goto Le6;
                case 8: goto L97;
                default: goto L95;
            }
        L95:
            goto L3e4
        L97:
            ge.t r0 = r3.w     // Catch: org.json.JSONException -> Lc9
            r0.d(r6, r14, r10)     // Catch: org.json.JSONException -> Lc9
            r3.g(r2, r11)     // Catch: org.json.JSONException -> Lc9
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            if (r0 != 0) goto La5
            goto L3e4
        La5:
            java.lang.String r0 = "items"
            org.json.JSONArray r0 = r2.getJSONArray(r0)     // Catch: org.json.JSONException -> Lc9
            int r2 = r0.length()     // Catch: org.json.JSONException -> Lc9
            be.n[] r2 = new p038be.C3125n[r2]     // Catch: org.json.JSONException -> Lc9
        Lb1:
            int r5 = r0.length()     // Catch: org.json.JSONException -> Lc9
            if (r14 >= r5) goto Lcc
            be.n$a r5 = new be.n$a     // Catch: org.json.JSONException -> Lc9
            org.json.JSONObject r6 = r0.getJSONObject(r14)     // Catch: org.json.JSONException -> Lc9
            r5.<init>(r6)     // Catch: org.json.JSONException -> Lc9
            be.n r5 = r5.a()     // Catch: org.json.JSONException -> Lc9
            r2[r14] = r5     // Catch: org.json.JSONException -> Lc9
            int r14 = r14 + 1
            goto Lb1
        Lc9:
            r0 = move-exception
            goto L3d7
        Lcc:
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r0 = r0.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r0 = r0.iterator()     // Catch: org.json.JSONException -> Lc9
        Ld6:
            boolean r3 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r3 == 0) goto L3e4
            java.lang.Object r3 = r0.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r3 = (p082de.C4929h.a) r3     // Catch: org.json.JSONException -> Lc9
            r3.zzf(r2)     // Catch: org.json.JSONException -> Lc9
            goto Ld6
        Le6:
            ge.t r5 = r3.f58812x     // Catch: org.json.JSONException -> Lc9
            r5.d(r6, r14, r10)     // Catch: org.json.JSONException -> Lc9
            r3.g(r2, r12)     // Catch: org.json.JSONException -> Lc9
            de.F r5 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            if (r5 == 0) goto L3e4
            java.lang.String r5 = "changeType"
            java.lang.String r5 = r2.getString(r5)     // Catch: org.json.JSONException -> Lc9
            org.json.JSONArray r6 = r2.getJSONArray(r15)     // Catch: org.json.JSONException -> Lc9
            int[] r6 = p146ge.q.h(r6)     // Catch: org.json.JSONException -> Lc9
            int r7 = r2.optInt(r0, r14)     // Catch: org.json.JSONException -> Lc9
            if (r6 == 0) goto L3e4
            int r8 = r5.hashCode()     // Catch: org.json.JSONException -> Lc9
            switch(r8) {
                case -2130463047: goto L12c;
                case -1881281404: goto L122;
                case -1785516855: goto L118;
                case 1122976047: goto L10e;
                default: goto L10d;
            }
        L10d:
            goto L136
        L10e:
            java.lang.String r8 = "ITEMS_CHANGE"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L136
            r5 = 1
            goto L137
        L118:
            java.lang.String r8 = "UPDATE"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L136
            r5 = 3
            goto L137
        L122:
            java.lang.String r8 = "REMOVE"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L136
            r5 = 2
            goto L137
        L12c:
            java.lang.String r8 = "INSERT"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L136
            r5 = r14
            goto L137
        L136:
            r5 = -1
        L137:
            if (r5 == 0) goto L1d4
            r11 = 1
            if (r5 == r11) goto L1ba
            r7 = 2
            if (r5 == r7) goto L1a0
            r7 = 3
            if (r5 == r7) goto L144
            goto L3e4
        L144:
            org.json.JSONArray r5 = r2.getJSONArray(r15)     // Catch: org.json.JSONException -> Lc9
            int[] r5 = p146ge.q.h(r5)     // Catch: org.json.JSONException -> Lc9
            java.lang.String r6 = "A list of item IDs is expected in a QUEUE UPDATE message."
            p283ne.C5538m.i(r5, r6)     // Catch: org.json.JSONException -> Lc9
            java.lang.String r6 = "reorderItemIds"
            org.json.JSONArray r6 = r2.optJSONArray(r6)     // Catch: org.json.JSONException -> Lc9
            if (r6 == 0) goto L186
            java.util.ArrayList r5 = p146ge.C4992a.f(r5)     // Catch: org.json.JSONException -> Lc9
            int r0 = r2.optInt(r0, r14)     // Catch: org.json.JSONException -> Lc9
            int[] r2 = p146ge.q.h(r6)     // Catch: org.json.JSONException -> Lc9
            p283ne.C5538m.h(r2)     // Catch: org.json.JSONException -> Lc9
            java.util.ArrayList r2 = p146ge.C4992a.f(r2)     // Catch: org.json.JSONException -> Lc9
            de.F r3 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r3 = r3.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r3 = r3.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r3 = r3.iterator()     // Catch: org.json.JSONException -> Lc9
        L176:
            boolean r6 = r3.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r6 == 0) goto L3e4
            java.lang.Object r6 = r3.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r6 = (p082de.C4929h.a) r6     // Catch: org.json.JSONException -> Lc9
            r6.zzg(r5, r2, r0)     // Catch: org.json.JSONException -> Lc9
            goto L176
        L186:
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r0 = r0.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r0 = r0.iterator()     // Catch: org.json.JSONException -> Lc9
        L190:
            boolean r2 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r2 == 0) goto L3e4
            java.lang.Object r2 = r0.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r2 = (p082de.C4929h.a) r2     // Catch: org.json.JSONException -> Lc9
            r2.zzb(r5)     // Catch: org.json.JSONException -> Lc9
            goto L190
        L1a0:
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r0 = r0.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r0 = r0.iterator()     // Catch: org.json.JSONException -> Lc9
        L1aa:
            boolean r2 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r2 == 0) goto L3e4
            java.lang.Object r2 = r0.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r2 = (p082de.C4929h.a) r2     // Catch: org.json.JSONException -> Lc9
            r2.zze(r6)     // Catch: org.json.JSONException -> Lc9
            goto L1aa
        L1ba:
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r0 = r0.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r0 = r0.iterator()     // Catch: org.json.JSONException -> Lc9
        L1c4:
            boolean r2 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r2 == 0) goto L3e4
            java.lang.Object r2 = r0.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r2 = (p082de.C4929h.a) r2     // Catch: org.json.JSONException -> Lc9
            r2.zzd(r6)     // Catch: org.json.JSONException -> Lc9
            goto L1c4
        L1d4:
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r0 = r0.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r0 = r0.iterator()     // Catch: org.json.JSONException -> Lc9
        L1de:
            boolean r2 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r2 == 0) goto L3e4
            java.lang.Object r2 = r0.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r2 = (p082de.C4929h.a) r2     // Catch: org.json.JSONException -> Lc9
            r2.zzc(r6, r7)     // Catch: org.json.JSONException -> Lc9
            goto L1de
        L1ee:
            ge.t r0 = r3.f58811v     // Catch: org.json.JSONException -> Lc9
            r0.d(r6, r14, r10)     // Catch: org.json.JSONException -> Lc9
            r3.g(r2, r13)     // Catch: org.json.JSONException -> Lc9
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            if (r0 == 0) goto L3e4
            org.json.JSONArray r0 = r2.getJSONArray(r15)     // Catch: org.json.JSONException -> Lc9
            int[] r0 = p146ge.q.h(r0)     // Catch: org.json.JSONException -> Lc9
            if (r0 == 0) goto L3e4
            de.F r2 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r2 = r2.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> Lc9
        L20e:
            boolean r3 = r2.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r3 == 0) goto L3e4
            java.lang.Object r3 = r2.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r3 = (p082de.C4929h.a) r3     // Catch: org.json.JSONException -> Lc9
            r3.zzb(r0)     // Catch: org.json.JSONException -> Lc9
            goto L20e
        L21e:
            java.util.Iterator r0 = r9.iterator()     // Catch: org.json.JSONException -> Lc9
        L222:
            boolean r5 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r5 == 0) goto L238
            java.lang.Object r5 = r0.next()     // Catch: org.json.JSONException -> Lc9
            ge.t r5 = (p146ge.t) r5     // Catch: org.json.JSONException -> Lc9
            G.b r8 = p146ge.q.n(r2)     // Catch: org.json.JSONException -> Lc9
            r9 = 2100(0x834, float:2.943E-42)
            r5.d(r6, r9, r8)     // Catch: org.json.JSONException -> Lc9
            goto L222
        L238:
            de.F r0 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            if (r0 == 0) goto L3e4
            com.google.android.gms.cast.MediaError r0 = com.google.android.gms.cast.MediaError.a0(r2)     // Catch: org.json.JSONException -> Lc9
            de.F r2 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            de.h r2 = r2.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> Lc9
        L24a:
            boolean r3 = r2.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r3 == 0) goto L3e4
            java.lang.Object r3 = r2.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r3 = (p082de.C4929h.a) r3     // Catch: org.json.JSONException -> Lc9
            r3.onMediaError(r0)     // Catch: org.json.JSONException -> Lc9
            goto L24a
        L25a:
            java.lang.String r0 = "received unexpected error: Invalid Request."
            java.lang.Object[] r3 = new java.lang.Object[r14]     // Catch: org.json.JSONException -> Lc9
            r4.c(r0, r3)     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r0 = r9.iterator()     // Catch: org.json.JSONException -> Lc9
        L265:
            boolean r3 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r3 == 0) goto L3e4
            java.lang.Object r3 = r0.next()     // Catch: org.json.JSONException -> Lc9
            ge.t r3 = (p146ge.t) r3     // Catch: org.json.JSONException -> Lc9
            G.b r5 = p146ge.q.n(r2)     // Catch: org.json.JSONException -> Lc9
            r8 = 2001(0x7d1, float:2.804E-42)
            r3.d(r6, r8, r5)     // Catch: org.json.JSONException -> Lc9
            goto L265
        L27b:
            G.b r0 = p146ge.q.n(r2)     // Catch: org.json.JSONException -> Lc9
            r2 = 2101(0x835, float:2.944E-42)
            r8.d(r6, r2, r0)     // Catch: org.json.JSONException -> Lc9
            return
        L285:
            G.b r0 = p146ge.q.n(r2)     // Catch: org.json.JSONException -> Lc9
            r9 = 2100(0x834, float:2.943E-42)
            r8.d(r6, r9, r0)     // Catch: org.json.JSONException -> Lc9
            return
        L28f:
            java.lang.String r0 = "received unexpected error: Invalid Player State."
            java.lang.Object[] r3 = new java.lang.Object[r14]     // Catch: org.json.JSONException -> Lc9
            r4.c(r0, r3)     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r0 = r9.iterator()     // Catch: org.json.JSONException -> Lc9
        L29a:
            boolean r3 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r3 == 0) goto L3e4
            java.lang.Object r3 = r0.next()     // Catch: org.json.JSONException -> Lc9
            ge.t r3 = (p146ge.t) r3     // Catch: org.json.JSONException -> Lc9
            G.b r5 = p146ge.q.n(r2)     // Catch: org.json.JSONException -> Lc9
            r9 = 2100(0x834, float:2.943E-42)
            r3.d(r6, r9, r5)     // Catch: org.json.JSONException -> Lc9
            goto L29a
        L2b0:
            r11 = 1
            java.lang.String r0 = "status"
            org.json.JSONArray r0 = r2.getJSONArray(r0)     // Catch: org.json.JSONException -> Lc9
            int r2 = r0.length()     // Catch: org.json.JSONException -> Lc9
            if (r2 <= 0) goto L3b5
            org.json.JSONObject r0 = r0.getJSONObject(r14)     // Catch: org.json.JSONException -> Lc9
            boolean r2 = r8.c(r6)     // Catch: org.json.JSONException -> Lc9
            ge.t r5 = r3.f58804o     // Catch: org.json.JSONException -> Lc9
            boolean r8 = r5.b()     // Catch: org.json.JSONException -> Lc9
            if (r8 == 0) goto L2d6
            boolean r5 = r5.c(r6)     // Catch: org.json.JSONException -> Lc9
            if (r5 == 0) goto L2d4
            goto L2d6
        L2d4:
            r5 = r11
            goto L2e6
        L2d6:
            ge.t r5 = r3.f58805p     // Catch: org.json.JSONException -> Lc9
            boolean r8 = r5.b()     // Catch: org.json.JSONException -> Lc9
            if (r8 == 0) goto L2e5
            boolean r5 = r5.c(r6)     // Catch: org.json.JSONException -> Lc9
            if (r5 != 0) goto L2e5
            goto L2d4
        L2e5:
            r5 = r14
        L2e6:
            if (r2 != 0) goto L2f2
            be.p r2 = r3.f58796f     // Catch: org.json.JSONException -> Lc9
            if (r2 != 0) goto L2ed
            goto L2f2
        L2ed:
            int r0 = r2.b0(r5, r0)     // Catch: org.json.JSONException -> Lc9
            goto L32e
        L2f2:
            be.p r15 = new be.p     // Catch: org.json.JSONException -> Lc9
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r15.<init>(r16, r17, r19, r20, r22, r23, r24, r26, r28, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41)     // Catch: org.json.JSONException -> Lc9
            r15.b0(r14, r0)     // Catch: org.json.JSONException -> Lc9
            r3.f58796f = r15     // Catch: org.json.JSONException -> Lc9
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch: org.json.JSONException -> Lc9
            r3.f58795e = r12     // Catch: org.json.JSONException -> Lc9
            r0 = 127(0x7f, float:1.78E-43)
        L32e:
            r2 = r0 & 1
            if (r2 == 0) goto L33d
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch: org.json.JSONException -> Lc9
            r3.f58795e = r12     // Catch: org.json.JSONException -> Lc9
            r2 = -1
            r3.f58799i = r2     // Catch: org.json.JSONException -> Lc9
            r2 = r11
            goto L33e
        L33d:
            r2 = r14
        L33e:
            r5 = r0 & 2
            if (r5 == 0) goto L349
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch: org.json.JSONException -> Lc9
            r3.f58795e = r12     // Catch: org.json.JSONException -> Lc9
            r2 = r11
        L349:
            r5 = r0 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L353
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch: org.json.JSONException -> Lc9
            r3.f58795e = r11     // Catch: org.json.JSONException -> Lc9
        L353:
            r5 = r0 & 4
            if (r5 == 0) goto L35a
            r3.j()     // Catch: org.json.JSONException -> Lc9
        L35a:
            r5 = r0 & 8
            if (r5 == 0) goto L361
            r3.k()     // Catch: org.json.JSONException -> Lc9
        L361:
            r5 = r0 & 16
            if (r5 == 0) goto L368
            r3.l()     // Catch: org.json.JSONException -> Lc9
        L368:
            r5 = r0 & 32
            if (r5 == 0) goto L3a4
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch: org.json.JSONException -> Lc9
            r3.f58795e = r11     // Catch: org.json.JSONException -> Lc9
            de.F r5 = r3.f58798h     // Catch: org.json.JSONException -> Lc9
            if (r5 == 0) goto L3a4
            de.h r5 = r5.f56751a     // Catch: org.json.JSONException -> Lc9
            java.util.concurrent.CopyOnWriteArrayList r8 = r5.f56839h     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r8 = r8.iterator()     // Catch: org.json.JSONException -> Lc9
        L37e:
            boolean r11 = r8.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r11 == 0) goto L38e
            java.lang.Object r11 = r8.next()     // Catch: org.json.JSONException -> Lc9
            de.h$b r11 = (p082de.C4929h.b) r11     // Catch: org.json.JSONException -> Lc9
            r11.a()     // Catch: org.json.JSONException -> Lc9
            goto L37e
        L38e:
            java.util.concurrent.CopyOnWriteArrayList r5 = r5.f56840j     // Catch: org.json.JSONException -> Lc9
            java.util.Iterator r5 = r5.iterator()     // Catch: org.json.JSONException -> Lc9
        L394:
            boolean r8 = r5.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r8 == 0) goto L3a4
            java.lang.Object r8 = r5.next()     // Catch: org.json.JSONException -> Lc9
            de.h$a r8 = (p082de.C4929h.a) r8     // Catch: org.json.JSONException -> Lc9
            r8.onAdBreakStatusUpdated()     // Catch: org.json.JSONException -> Lc9
            goto L394
        L3a4:
            r0 = r0 & 64
            if (r0 == 0) goto L3af
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch: org.json.JSONException -> Lc9
            r3.f58795e = r11     // Catch: org.json.JSONException -> Lc9
            goto L3b1
        L3af:
            if (r2 == 0) goto L3c3
        L3b1:
            r3.i()     // Catch: org.json.JSONException -> Lc9
            goto L3c3
        L3b5:
            r3.f58796f = r10     // Catch: org.json.JSONException -> Lc9
            r3.i()     // Catch: org.json.JSONException -> Lc9
            r3.j()     // Catch: org.json.JSONException -> Lc9
            r3.k()     // Catch: org.json.JSONException -> Lc9
            r3.l()     // Catch: org.json.JSONException -> Lc9
        L3c3:
            java.util.Iterator r0 = r9.iterator()     // Catch: org.json.JSONException -> Lc9
        L3c7:
            boolean r2 = r0.hasNext()     // Catch: org.json.JSONException -> Lc9
            if (r2 == 0) goto L3e4
            java.lang.Object r2 = r0.next()     // Catch: org.json.JSONException -> Lc9
            ge.t r2 = (p146ge.t) r2     // Catch: org.json.JSONException -> Lc9
            r2.d(r6, r14, r10)     // Catch: org.json.JSONException -> Lc9
            goto L3c7
        L3d7:
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "Message is malformed (%s); ignoring: %s"
            r4.c(r1, r0)
        L3e4:
            return
    }

    public final boolean p() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r1 = r1.g()
            if (r1 == 0) goto L11
            boolean r1 = r1.f36058T
            if (r1 == 0) goto L11
            r1 = 1
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final com.google.android.gms.common.api.internal.BasePendingResult q(p038be.C3121j r2) {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            boolean r0 = r1.B()
            if (r0 != 0) goto L10
            de.z r1 = A()
            return r1
        L10:
            de.r r0 = new de.r
            r0.<init>(r1, r2)
            D(r0)
            return r0
    }

    public final void r() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            boolean r0 = r1.B()
            if (r0 != 0) goto Lf
            A()
            return
        Lf:
            de.k r0 = new de.k
            r0.<init>(r1)
            D(r0)
            return
    }

    public final void s() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            boolean r0 = r1.B()
            if (r0 != 0) goto Lf
            A()
            return
        Lf:
            de.j r0 = new de.j
            r0.<init>(r1)
            D(r0)
            return
    }

    public final void t(p082de.C4929h.a r2) {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            if (r2 == 0) goto Lc
            java.util.concurrent.CopyOnWriteArrayList r1 = r1.f56840j
            r1.add(r2)
        Lc:
            return
    }

    public final com.google.android.gms.common.api.internal.BasePendingResult u(p038be.C3126o r2) {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            boolean r0 = r1.B()
            if (r0 != 0) goto L10
            de.z r1 = A()
            return r1
        L10:
            de.v r0 = new de.v
            r0.<init>(r1, r2)
            D(r0)
            return r0
    }

    public final void v() {
            r3 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            int r1 = r3.h()
            r2 = 4
            if (r1 == r2) goto L26
            r2 = 2
            if (r1 != r2) goto L10
            goto L26
        L10:
            p283ne.C5538m.d(r0)
            boolean r0 = r3.B()
            if (r0 != 0) goto L1d
            A()
            return
        L1d:
            de.u r0 = new de.u
            r0.<init>(r3)
            D(r0)
            return
        L26:
            p283ne.C5538m.d(r0)
            boolean r0 = r3.B()
            if (r0 != 0) goto L33
            A()
            return
        L33:
            de.s r0 = new de.s
            r0.<init>(r3)
            D(r0)
            return
    }

    public final void w(p038be.Q r7) {
            r6 = this;
            be.Q r0 = r6.f56837f
            if (r0 != r7) goto L6
            goto L7f
        L6:
            if (r0 == 0) goto L77
            ge.q r1 = r6.f56834c
            java.util.List r2 = r1.f58826d
            monitor-enter(r2)
            java.util.Iterator r3 = r2.iterator()     // Catch: java.lang.Throwable -> L23
        L11:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L25
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L23
            ge.t r4 = (p146ge.t) r4     // Catch: java.lang.Throwable -> L23
            r5 = 2002(0x7d2, float:2.805E-42)
            r4.e(r5)     // Catch: java.lang.Throwable -> L23
            goto L11
        L23:
            r6 = move-exception
            goto L75
        L25:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            r1.m()
            de.d r1 = r6.f56836e
            r1.e()
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            ge.q r1 = r6.f56834c
            java.lang.String r1 = r1.f58824b
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L6d
            java.util.HashMap r2 = r0.f35935D
            monitor-enter(r2)
            java.lang.Object r3 = r2.remove(r1)     // Catch: java.lang.Throwable -> L6a
            be.e$d r3 = (p038be.C3116e.d) r3     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6a
            le.p$a r2 = p245le.AbstractC5411p.a()
            Ei.S r4 = new Ei.S
            r5 = 3
            r4.<init>(r0, r3, r1, r5)
            r2.f64446a = r4
            r1 = 8414(0x20de, float:1.179E-41)
            r2.f64449d = r1
            le.P r1 = r2.a()
            r2 = 1
            r0.d(r2, r1)
            de.x r0 = r6.f56835d
            r1 = 0
            r0.f56865a = r1
            com.google.android.gms.internal.cast.s0 r0 = r6.f56833b
            r0.removeCallbacksAndMessages(r1)
            goto L77
        L6a:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6a
            throw r6
        L6d:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Channel namespace cannot be null or empty"
            r6.<init>(r7)
            throw r6
        L75:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r6
        L77:
            r6.f56837f = r7
            if (r7 == 0) goto L7f
            de.x r6 = r6.f56835d
            r6.f56865a = r7
        L7f:
            return
    }

    public final void x() {
            r3 = this;
            be.Q r0 = r3.f56837f
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            ge.q r2 = r3.f56834c
            java.lang.String r2 = r2.f58824b
            r0.m(r2, r3)
            p283ne.C5538m.d(r1)
            boolean r0 = r3.B()
            if (r0 != 0) goto L1e
            A()
            return
        L1e:
            de.W r0 = new de.W
            r0.<init>(r3)
            D(r0)
            return
    }

    public final boolean y() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.p r1 = r1.g()
            if (r1 == 0) goto L12
            int r1 = r1.f36069e
            r0 = 5
            if (r1 != r0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int z() {
            r3 = this;
            com.google.android.gms.cast.MediaInfo r0 = r3.e()
            r1 = 0
            if (r0 == 0) goto L37
            boolean r0 = r3.j()
            if (r0 != 0) goto Le
            goto L37
        Le:
            boolean r0 = r3.k()
            r2 = 6
            if (r0 == 0) goto L16
            return r2
        L16:
            boolean r0 = r3.o()
            if (r0 == 0) goto L1e
            r3 = 3
            return r3
        L1e:
            boolean r0 = r3.n()
            if (r0 == 0) goto L26
            r3 = 2
            return r3
        L26:
            boolean r0 = r3.m()
            if (r0 == 0) goto L37
            be.n r3 = r3.d()
            if (r3 == 0) goto L37
            com.google.android.gms.cast.MediaInfo r3 = r3.f36041a
            if (r3 == 0) goto L37
            return r2
        L37:
            return r1
    }
}
