package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<R> implements Kc.h.a, java.lang.Runnable, java.lang.Comparable<Kc.j<?>>, fd.a.d {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Kc.l f10800H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Ic.i f10801L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Kc.n f10802M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f10803Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Kc.j.f f10804T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Kc.j.e f10805U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f10806V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public java.lang.Object f10807W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public java.lang.Thread f10808X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Ic.f f10809Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Ic.f f10810Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kc.i<R> f10811a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public java.lang.Object f10812a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f10813b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Ic.a f10814b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.d.a f10815c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.bumptech.glide.load.data.d<?> f10816c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Kc.m.c f10817d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public volatile Kc.h f10818d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final fd.a.c f10819e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public volatile boolean f10820e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Kc.j.c<?> f10821f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public volatile boolean f10822f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Kc.j.d f10823g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f10824g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.e f10825h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ic.f f10826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.bumptech.glide.g f10827k;
    public Kc.o l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10828x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f10829y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10830a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10831b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f10832c = null;

        static {
                Ic.c[] r0 = Ic.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Kc.j.a.f10832c = r0
                r1 = 1
                Ic.c r2 = Ic.c.SOURCE     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = Kc.j.a.f10832c     // Catch: java.lang.NoSuchFieldError -> L1d
                Ic.c r3 = Ic.c.TRANSFORMED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                Kc.j$f[] r2 = Kc.j.f.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                Kc.j.a.f10831b = r2
                Kc.j$f r3 = Kc.j.f.RESOURCE_CACHE     // Catch: java.lang.NoSuchFieldError -> L2e
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2e
                r2[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2e
            L2e:
                int[] r2 = Kc.j.a.f10831b     // Catch: java.lang.NoSuchFieldError -> L38
                Kc.j$f r3 = Kc.j.f.DATA_CACHE     // Catch: java.lang.NoSuchFieldError -> L38
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                r2 = 3
                int[] r3 = Kc.j.a.f10831b     // Catch: java.lang.NoSuchFieldError -> L43
                Kc.j$f r4 = Kc.j.f.SOURCE     // Catch: java.lang.NoSuchFieldError -> L43
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r3 = Kc.j.a.f10831b     // Catch: java.lang.NoSuchFieldError -> L4e
                Kc.j$f r4 = Kc.j.f.FINISHED     // Catch: java.lang.NoSuchFieldError -> L4e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r5 = 4
                r3[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r3 = Kc.j.a.f10831b     // Catch: java.lang.NoSuchFieldError -> L59
                Kc.j$f r4 = Kc.j.f.INITIALIZE     // Catch: java.lang.NoSuchFieldError -> L59
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r5 = 5
                r3[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                Kc.j$e[] r3 = Kc.j.e.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                Kc.j.a.f10830a = r3
                Kc.j$e r4 = Kc.j.e.INITIALIZE     // Catch: java.lang.NoSuchFieldError -> L6a
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6a
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L6a
            L6a:
                int[] r1 = Kc.j.a.f10830a     // Catch: java.lang.NoSuchFieldError -> L74
                Kc.j$e r3 = Kc.j.e.SWITCH_TO_SOURCE_SERVICE     // Catch: java.lang.NoSuchFieldError -> L74
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L74
                r1[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L74
            L74:
                int[] r0 = Kc.j.a.f10830a     // Catch: java.lang.NoSuchFieldError -> L7e
                Kc.j$e r1 = Kc.j.e.DECODE_DATA     // Catch: java.lang.NoSuchFieldError -> L7e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7e
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L7e
            L7e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.a f10833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Kc.j f10834b;

        public b(Kc.j r1, Ic.a r2) {
                r0 = this;
                r0.<init>()
                r0.f10834b = r1
                r0.f10833a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ic.f f10835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ic.l<Z> f10836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Kc.u<Z> f10837c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10840c;

        public final boolean a() {
                r1 = this;
                boolean r0 = r1.f10840c
                if (r0 != 0) goto L8
                boolean r0 = r1.f10839b
                if (r0 == 0) goto Le
            L8:
                boolean r1 = r1.f10838a
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<Kc.j.e> {
        private static final /* synthetic */ Kc.j.e[] $VALUES = null;
        public static final Kc.j.e DECODE_DATA = null;
        public static final Kc.j.e INITIALIZE = null;
        public static final Kc.j.e SWITCH_TO_SOURCE_SERVICE = null;

        static {
                Kc.j$e r0 = new Kc.j$e
                java.lang.String r1 = "INITIALIZE"
                r2 = 0
                r0.<init>(r1, r2)
                Kc.j.e.INITIALIZE = r0
                Kc.j$e r1 = new Kc.j$e
                java.lang.String r2 = "SWITCH_TO_SOURCE_SERVICE"
                r3 = 1
                r1.<init>(r2, r3)
                Kc.j.e.SWITCH_TO_SOURCE_SERVICE = r1
                Kc.j$e r2 = new Kc.j$e
                java.lang.String r3 = "DECODE_DATA"
                r4 = 2
                r2.<init>(r3, r4)
                Kc.j.e.DECODE_DATA = r2
                Kc.j$e[] r0 = new Kc.j.e[]{r0, r1, r2}
                Kc.j.e.$VALUES = r0
                return
        }

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Kc.j.e valueOf(java.lang.String r1) {
                java.lang.Class<Kc.j$e> r0 = Kc.j.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Kc.j$e r1 = (Kc.j.e) r1
                return r1
        }

        public static Kc.j.e[] values() {
                Kc.j$e[] r0 = Kc.j.e.$VALUES
                java.lang.Object r0 = r0.clone()
                Kc.j$e[] r0 = (Kc.j.e[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum f extends java.lang.Enum<Kc.j.f> {
        private static final /* synthetic */ Kc.j.f[] $VALUES = null;
        public static final Kc.j.f DATA_CACHE = null;
        public static final Kc.j.f ENCODE = null;
        public static final Kc.j.f FINISHED = null;
        public static final Kc.j.f INITIALIZE = null;
        public static final Kc.j.f RESOURCE_CACHE = null;
        public static final Kc.j.f SOURCE = null;

        static {
                Kc.j$f r0 = new Kc.j$f
                java.lang.String r1 = "INITIALIZE"
                r2 = 0
                r0.<init>(r1, r2)
                Kc.j.f.INITIALIZE = r0
                Kc.j$f r1 = new Kc.j$f
                java.lang.String r2 = "RESOURCE_CACHE"
                r3 = 1
                r1.<init>(r2, r3)
                Kc.j.f.RESOURCE_CACHE = r1
                Kc.j$f r2 = new Kc.j$f
                java.lang.String r3 = "DATA_CACHE"
                r4 = 2
                r2.<init>(r3, r4)
                Kc.j.f.DATA_CACHE = r2
                Kc.j$f r3 = new Kc.j$f
                java.lang.String r4 = "SOURCE"
                r5 = 3
                r3.<init>(r4, r5)
                Kc.j.f.SOURCE = r3
                Kc.j$f r4 = new Kc.j$f
                java.lang.String r5 = "ENCODE"
                r6 = 4
                r4.<init>(r5, r6)
                Kc.j.f.ENCODE = r4
                Kc.j$f r5 = new Kc.j$f
                java.lang.String r6 = "FINISHED"
                r7 = 5
                r5.<init>(r6, r7)
                Kc.j.f.FINISHED = r5
                Kc.j$f[] r0 = new Kc.j.f[]{r0, r1, r2, r3, r4, r5}
                Kc.j.f.$VALUES = r0
                return
        }

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Kc.j.f valueOf(java.lang.String r1) {
                java.lang.Class<Kc.j$f> r0 = Kc.j.f.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Kc.j$f r1 = (Kc.j.f) r1
                return r1
        }

        public static Kc.j.f[] values() {
                Kc.j$f[] r0 = Kc.j.f.$VALUES
                java.lang.Object r0 = r0.clone()
                Kc.j$f[] r0 = (Kc.j.f[]) r0
                return r0
        }
    }

    public j(Kc.m.c r2, fd.a.c r3) {
            r1 = this;
            r1.<init>()
            Kc.i r0 = new Kc.i
            r0.<init>()
            r1.f10811a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f10813b = r0
            fd.d$a r0 = new fd.d$a
            r0.<init>()
            r1.f10815c = r0
            Kc.j$c r0 = new Kc.j$c
            r0.<init>()
            r1.f10821f = r0
            Kc.j$d r0 = new Kc.j$d
            r0.<init>()
            r1.f10823g = r0
            r1.f10817d = r2
            r1.f10819e = r3
            return
    }

    @Override // Kc.h.a
    public final void a(Ic.f r1, java.lang.Object r2, com.bumptech.glide.load.data.d<?> r3, Ic.a r4, Ic.f r5) {
            r0 = this;
            r0.f10809Y = r1
            r0.f10812a0 = r2
            r0.f10816c0 = r3
            r0.f10814b0 = r4
            r0.f10810Z = r5
            Kc.i<R> r2 = r0.f10811a
            java.util.ArrayList r2 = r2.a()
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            if (r1 == r2) goto L18
            r3 = 1
        L18:
            r0.f10824g0 = r3
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Thread r2 = r0.f10808X
            if (r1 == r2) goto L28
            Kc.j$e r1 = Kc.j.e.DECODE_DATA
            r0.u(r1)
            return
        L28:
            r0.p()
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(Kc.j<?> r3) {
            r2 = this;
            Kc.j r3 = (Kc.j) r3
            com.bumptech.glide.g r0 = r2.f10827k
            int r0 = r0.ordinal()
            com.bumptech.glide.g r1 = r3.f10827k
            int r1 = r1.ordinal()
            int r0 = r0 - r1
            if (r0 != 0) goto L17
            int r2 = r2.f10803Q
            int r3 = r3.f10803Q
            int r2 = r2 - r3
            return r2
        L17:
            return r0
    }

    @Override // fd.a.d
    public final fd.d.a e() {
            r0 = this;
            fd.d$a r0 = r0.f10815c
            return r0
    }

    @Override // Kc.h.a
    public final void g(Ic.f r3, java.lang.Exception r4, com.bumptech.glide.load.data.d<?> r5, Ic.a r6) {
            r2 = this;
            r5.b()
            Kc.q r0 = new Kc.q
            java.util.List r4 = java.util.Collections.singletonList(r4)
            java.lang.String r1 = "Fetching data failed"
            r0.<init>(r1, r4)
            java.lang.Class r4 = r5.a()
            r0.f10922b = r3
            r0.f10923c = r6
            r0.f10924d = r4
            java.util.ArrayList r3 = r2.f10813b
            r3.add(r0)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread r4 = r2.f10808X
            if (r3 == r4) goto L2b
            Kc.j$e r3 = Kc.j.e.SWITCH_TO_SOURCE_SERVICE
            r2.u(r3)
            return
        L2b:
            r2.v()
            return
    }

    public final <Data> Kc.v<R> n(com.bumptech.glide.load.data.d<?> r2, Data r3, Ic.a r4) throws Kc.q {
            r1 = this;
            if (r3 != 0) goto L7
            r2.b()
            r1 = 0
            return r1
        L7:
            int r0 = p103ed.h.f57232a     // Catch: java.lang.Throwable -> L2c
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L2c
            Kc.v r3 = r1.o(r3, r4)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = "DecodeJob"
            r0 = 2
            boolean r4 = android.util.Log.isLoggable(r4, r0)     // Catch: java.lang.Throwable -> L2c
            if (r4 == 0) goto L2e
            r3.toString()     // Catch: java.lang.Throwable -> L2c
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L2c
            Kc.o r1 = r1.l     // Catch: java.lang.Throwable -> L2c
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2c
            r1.getName()     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r1 = move-exception
            goto L32
        L2e:
            r2.b()
            return r3
        L32:
            r2.b()
            throw r1
    }

    public final <Data> Kc.v<R> o(Data r9, Ic.a r10) throws Kc.q {
            r8 = this;
            java.lang.Class r0 = r9.getClass()
            Kc.i<R> r1 = r8.f10811a
            Kc.t r2 = r1.c(r0)
            Ic.i r0 = r8.f10801L
            Ic.a r3 = Ic.a.RESOURCE_DISK_CACHE
            if (r10 == r3) goto L17
            boolean r1 = r1.f10799r
            if (r1 == 0) goto L15
            goto L17
        L15:
            r1 = 0
            goto L18
        L17:
            r1 = 1
        L18:
            Ic.h<java.lang.Boolean> r3 = Rc.n.f17128i
            java.lang.Object r4 = r0.c(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto L2c
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L2a
            if (r1 == 0) goto L2c
        L2a:
            r5 = r0
            goto L42
        L2c:
            Ic.i r0 = new Ic.i
            r0.<init>()
            Ic.i r4 = r8.f10801L
            ed.b r4 = r4.f7594b
            ed.b r5 = r0.f7594b
            r5.i(r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.put(r3, r1)
            goto L2a
        L42:
            com.bumptech.glide.e r0 = r8.f10825h
            com.bumptech.glide.h r0 = r0.a()
            com.bumptech.glide.load.data.e r7 = r0.g(r9)
            int r3 = r8.f10828x     // Catch: java.lang.Throwable -> L5d
            int r4 = r8.f10829y     // Catch: java.lang.Throwable -> L5d
            Kc.j$b r6 = new Kc.j$b     // Catch: java.lang.Throwable -> L5d
            r6.<init>(r8, r10)     // Catch: java.lang.Throwable -> L5d
            Kc.v r8 = r2.a(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L5d
            r7.b()
            return r8
        L5d:
            r0 = move-exception
            r8 = r0
            r7.b()
            throw r8
    }

    public final void p() {
            r13 = this;
            java.lang.String r0 = "DecodeJob"
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L45
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "data: "
            r0.<init>(r1)
            java.lang.Object r1 = r13.f10812a0
            r0.append(r1)
            java.lang.String r1 = ", cache key: "
            r0.append(r1)
            Ic.f r1 = r13.f10809Y
            r0.append(r1)
            java.lang.String r1 = ", fetcher: "
            r0.append(r1)
            com.bumptech.glide.load.data.d<?> r1 = r13.f10816c0
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            Kc.o r1 = r13.l
            java.util.Objects.toString(r1)
            if (r0 == 0) goto L3e
            java.lang.String r1 = ", "
            r1.concat(r0)
        L3e:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
        L45:
            r1 = 0
            com.bumptech.glide.load.data.d<?> r0 = r13.f10816c0     // Catch: Kc.q -> L51
            java.lang.Object r2 = r13.f10812a0     // Catch: Kc.q -> L51
            Ic.a r3 = r13.f10814b0     // Catch: Kc.q -> L51
            Kc.v r0 = r13.n(r0, r2, r3)     // Catch: Kc.q -> L51
            goto L62
        L51:
            r0 = move-exception
            Ic.f r2 = r13.f10810Z
            Ic.a r3 = r13.f10814b0
            r0.f10922b = r2
            r0.f10923c = r3
            r0.f10924d = r1
            java.util.ArrayList r2 = r13.f10813b
            r2.add(r0)
            r0 = r1
        L62:
            if (r0 == 0) goto L17d
            Ic.a r2 = r13.f10814b0
            boolean r3 = r13.f10824g0
            boolean r4 = r0 instanceof Kc.r
            if (r4 == 0) goto L72
            r4 = r0
            Kc.r r4 = (Kc.r) r4
            r4.a()
        L72:
            Kc.j$c<?> r4 = r13.f10821f
            Kc.u<Z> r4 = r4.f10837c
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L89
            fd.a$c r1 = Kc.u.f10933e
            java.lang.Object r1 = r1.a()
            Kc.u r1 = (Kc.u) r1
            r1.f10937d = r5
            r1.f10936c = r6
            r1.f10935b = r0
            r0 = r1
        L89:
            r13.x()
            Kc.n r4 = r13.f10802M
            monitor-enter(r4)
            r4.f10876L = r0     // Catch: java.lang.Throwable -> L179
            r4.f10877M = r2     // Catch: java.lang.Throwable -> L179
            r4.f10884Y = r3     // Catch: java.lang.Throwable -> L179
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L179
            monitor-enter(r4)
            fd.d$a r0 = r4.f10886b     // Catch: java.lang.Throwable -> Laa
            r0.a()     // Catch: java.lang.Throwable -> Laa
            boolean r0 = r4.f10883X     // Catch: java.lang.Throwable -> Laa
            if (r0 == 0) goto Lae
            Kc.v<?> r0 = r4.f10876L     // Catch: java.lang.Throwable -> Laa
            r0.b()     // Catch: java.lang.Throwable -> Laa
            r4.g()     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Laa
            goto L111
        Laa:
            r0 = move-exception
            r13 = r0
            goto L177
        Lae:
            Kc.n$e r0 = r4.f10885a     // Catch: java.lang.Throwable -> Laa
            java.util.ArrayList r0 = r0.f10903a     // Catch: java.lang.Throwable -> Laa
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Laa
            if (r0 != 0) goto L16f
            boolean r0 = r4.f10878Q     // Catch: java.lang.Throwable -> Laa
            if (r0 != 0) goto L167
            Kc.n$c r0 = r4.f10889e     // Catch: java.lang.Throwable -> Laa
            Kc.v<?> r8 = r4.f10876L     // Catch: java.lang.Throwable -> Laa
            boolean r9 = r4.f10895x     // Catch: java.lang.Throwable -> Laa
            Kc.o r11 = r4.l     // Catch: java.lang.Throwable -> Laa
            Kc.m r12 = r4.f10887c     // Catch: java.lang.Throwable -> Laa
            r0.getClass()     // Catch: java.lang.Throwable -> Laa
            Kc.p r7 = new Kc.p     // Catch: java.lang.Throwable -> Laa
            r10 = 1
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Laa
            r4.f10881V = r7     // Catch: java.lang.Throwable -> Laa
            r4.f10878Q = r6     // Catch: java.lang.Throwable -> Laa
            Kc.n$e r0 = r4.f10885a     // Catch: java.lang.Throwable -> Laa
            r0.getClass()     // Catch: java.lang.Throwable -> Laa
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Laa
            java.util.ArrayList r0 = r0.f10903a     // Catch: java.lang.Throwable -> Laa
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Laa
            int r0 = r2.size()     // Catch: java.lang.Throwable -> Laa
            int r0 = r0 + r6
            r4.d(r0)     // Catch: java.lang.Throwable -> Laa
            Kc.o r0 = r4.l     // Catch: java.lang.Throwable -> Laa
            Kc.p<?> r3 = r4.f10881V     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Laa
            Kc.m r7 = r4.f10890f
            r7.c(r4, r0, r3)
            java.util.Iterator r0 = r2.iterator()
        Lf5:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L10e
            java.lang.Object r2 = r0.next()
            Kc.n$d r2 = (Kc.n.d) r2
            java.util.concurrent.Executor r3 = r2.f10902b
            Kc.n$b r7 = new Kc.n$b
            ad.i r2 = r2.f10901a
            r7.<init>(r4, r2)
            r3.execute(r7)
            goto Lf5
        L10e:
            r4.c()
        L111:
            Kc.j$f r0 = Kc.j.f.ENCODE
            r13.f10804T = r0
            Kc.j$c<?> r2 = r13.f10821f     // Catch: java.lang.Throwable -> L145
            Kc.u<Z> r0 = r2.f10837c     // Catch: java.lang.Throwable -> L145
            if (r0 == 0) goto L11c
            r5 = r6
        L11c:
            if (r5 == 0) goto L148
            Kc.m$c r0 = r13.f10817d     // Catch: java.lang.Throwable -> L145
            Ic.i r3 = r13.f10801L     // Catch: java.lang.Throwable -> L145
            r2.getClass()     // Catch: java.lang.Throwable -> L145
            Mc.a r0 = r0.a()     // Catch: java.lang.Throwable -> L13d
            Ic.f r4 = r2.f10835a     // Catch: java.lang.Throwable -> L13d
            Kc.g r5 = new Kc.g     // Catch: java.lang.Throwable -> L13d
            Ic.l<Z> r7 = r2.f10836b     // Catch: java.lang.Throwable -> L13d
            Kc.u<Z> r8 = r2.f10837c     // Catch: java.lang.Throwable -> L13d
            r5.<init>(r7, r8, r3)     // Catch: java.lang.Throwable -> L13d
            r0.c(r4, r5)     // Catch: java.lang.Throwable -> L13d
            Kc.u<Z> r0 = r2.f10837c     // Catch: java.lang.Throwable -> L145
            r0.a()     // Catch: java.lang.Throwable -> L145
            goto L148
        L13d:
            r0 = move-exception
            r13 = r0
            Kc.u<Z> r0 = r2.f10837c     // Catch: java.lang.Throwable -> L145
            r0.a()     // Catch: java.lang.Throwable -> L145
            throw r13     // Catch: java.lang.Throwable -> L145
        L145:
            r0 = move-exception
            r13 = r0
            goto L161
        L148:
            if (r1 == 0) goto L14d
            r1.a()
        L14d:
            Kc.j$d r2 = r13.f10823g
            monitor-enter(r2)
            r2.f10839b = r6     // Catch: java.lang.Throwable -> L15d
            boolean r0 = r2.a()     // Catch: java.lang.Throwable -> L15d
            monitor-exit(r2)
            if (r0 == 0) goto L180
            r13.t()
            goto L180
        L15d:
            r0 = move-exception
            r13 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15d
            throw r13
        L161:
            if (r1 == 0) goto L166
            r1.a()
        L166:
            throw r13
        L167:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Laa
            java.lang.String r0 = "Already have resource"
            r13.<init>(r0)     // Catch: java.lang.Throwable -> Laa
            throw r13     // Catch: java.lang.Throwable -> Laa
        L16f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Laa
            java.lang.String r0 = "Received a resource without any callbacks to notify"
            r13.<init>(r0)     // Catch: java.lang.Throwable -> Laa
            throw r13     // Catch: java.lang.Throwable -> Laa
        L177:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Laa
            throw r13
        L179:
            r0 = move-exception
            r13 = r0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L179
            throw r13
        L17d:
            r13.v()
        L180:
            return
    }

    public final Kc.h q() {
            r3 = this;
            int[] r0 = Kc.j.a.f10831b
            Kc.j$f r1 = r3.f10804T
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            Kc.i<R> r2 = r3.f10811a
            if (r0 == r1) goto L40
            r1 = 2
            if (r0 == r1) goto L36
            r1 = 3
            if (r0 == r1) goto L30
            r1 = 4
            if (r0 != r1) goto L1a
            r3 = 0
            return r3
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unrecognized stage: "
            r1.<init>(r2)
            Kc.j$f r3 = r3.f10804T
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L30:
            Kc.A r0 = new Kc.A
            r0.<init>(r2, r3)
            return r0
        L36:
            Kc.e r0 = new Kc.e
            java.util.ArrayList r1 = r2.a()
            r0.<init>(r1, r2, r3)
            return r0
        L40:
            Kc.w r0 = new Kc.w
            r0.<init>(r2, r3)
            return r0
    }

    public final Kc.j.f r(Kc.j.f r3) {
            r2 = this;
            int[] r0 = Kc.j.a.f10831b
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L4a
            r1 = 2
            if (r0 == r1) goto L40
            r1 = 3
            if (r0 == r1) goto L3d
            r1 = 4
            if (r0 == r1) goto L3d
            r1 = 5
            if (r0 != r1) goto L29
            Kc.l r3 = r2.f10800H
            boolean r3 = r3.b()
            if (r3 == 0) goto L22
            Kc.j$f r2 = Kc.j.f.RESOURCE_CACHE
            return r2
        L22:
            Kc.j$f r3 = Kc.j.f.RESOURCE_CACHE
            Kc.j$f r2 = r2.r(r3)
            return r2
        L29:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unrecognized stage: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L3d:
            Kc.j$f r2 = Kc.j.f.FINISHED
            return r2
        L40:
            boolean r2 = r2.f10806V
            if (r2 == 0) goto L47
            Kc.j$f r2 = Kc.j.f.FINISHED
            return r2
        L47:
            Kc.j$f r2 = Kc.j.f.SOURCE
            return r2
        L4a:
            Kc.l r3 = r2.f10800H
            boolean r3 = r3.a()
            if (r3 == 0) goto L55
            Kc.j$f r2 = Kc.j.f.DATA_CACHE
            return r2
        L55:
            Kc.j$f r3 = Kc.j.f.DATA_CACHE
            Kc.j$f r2 = r2.r(r3)
            return r2
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            com.bumptech.glide.load.data.d<?> r0 = r4.f10816c0
            boolean r1 = r4.f10822f0     // Catch: java.lang.Throwable -> Lf Kc.d -> L11
            if (r1 == 0) goto L13
            r4.s()     // Catch: java.lang.Throwable -> Lf Kc.d -> L11
            if (r0 == 0) goto L1b
            r0.b()
            return
        Lf:
            r1 = move-exception
            goto L1c
        L11:
            r4 = move-exception
            goto L41
        L13:
            r4.w()     // Catch: java.lang.Throwable -> Lf Kc.d -> L11
            if (r0 == 0) goto L1b
            r0.b()
        L1b:
            return
        L1c:
            java.lang.String r2 = "DecodeJob"
            r3 = 3
            boolean r2 = android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L2d
            Kc.j$f r2 = r4.f10804T     // Catch: java.lang.Throwable -> L2b
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L2b
            goto L2d
        L2b:
            r4 = move-exception
            goto L42
        L2d:
            Kc.j$f r2 = r4.f10804T     // Catch: java.lang.Throwable -> L2b
            Kc.j$f r3 = Kc.j.f.ENCODE     // Catch: java.lang.Throwable -> L2b
            if (r2 == r3) goto L3b
            java.util.ArrayList r2 = r4.f10813b     // Catch: java.lang.Throwable -> L2b
            r2.add(r1)     // Catch: java.lang.Throwable -> L2b
            r4.s()     // Catch: java.lang.Throwable -> L2b
        L3b:
            boolean r4 = r4.f10822f0     // Catch: java.lang.Throwable -> L2b
            if (r4 != 0) goto L40
            throw r1     // Catch: java.lang.Throwable -> L2b
        L40:
            throw r1     // Catch: java.lang.Throwable -> L2b
        L41:
            throw r4     // Catch: java.lang.Throwable -> L2b
        L42:
            if (r0 == 0) goto L47
            r0.b()
        L47:
            throw r4
    }

    public final void s() {
            r6 = this;
            r6.x()
            Kc.q r0 = new Kc.q
            java.lang.String r1 = "Failed to load resource"
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.ArrayList r3 = r6.f10813b
            r2.<init>(r3)
            r0.<init>(r1, r2)
            Kc.n r1 = r6.f10802M
            monitor-enter(r1)
            r1.f10879T = r0     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9b
            monitor-enter(r1)
            fd.d$a r0 = r1.f10886b     // Catch: java.lang.Throwable -> L27
            r0.a()     // Catch: java.lang.Throwable -> L27
            boolean r0 = r1.f10883X     // Catch: java.lang.Throwable -> L27
            r2 = 1
            if (r0 == 0) goto L29
            r1.g()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L27
            goto L76
        L27:
            r6 = move-exception
            goto L99
        L29:
            Kc.n$e r0 = r1.f10885a     // Catch: java.lang.Throwable -> L27
            java.util.ArrayList r0 = r0.f10903a     // Catch: java.lang.Throwable -> L27
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L91
            boolean r0 = r1.f10880U     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L89
            r1.f10880U = r2     // Catch: java.lang.Throwable -> L27
            Kc.o r0 = r1.l     // Catch: java.lang.Throwable -> L27
            Kc.n$e r3 = r1.f10885a     // Catch: java.lang.Throwable -> L27
            r3.getClass()     // Catch: java.lang.Throwable -> L27
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L27
            java.util.ArrayList r3 = r3.f10903a     // Catch: java.lang.Throwable -> L27
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L27
            int r3 = r4.size()     // Catch: java.lang.Throwable -> L27
            int r3 = r3 + r2
            r1.d(r3)     // Catch: java.lang.Throwable -> L27
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L27
            Kc.m r3 = r1.f10890f
            r5 = 0
            r3.c(r1, r0, r5)
            java.util.Iterator r0 = r4.iterator()
        L5a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L73
            java.lang.Object r3 = r0.next()
            Kc.n$d r3 = (Kc.n.d) r3
            java.util.concurrent.Executor r4 = r3.f10902b
            Kc.n$a r5 = new Kc.n$a
            ad.i r3 = r3.f10901a
            r5.<init>(r1, r3)
            r4.execute(r5)
            goto L5a
        L73:
            r1.c()
        L76:
            Kc.j$d r0 = r6.f10823g
            monitor-enter(r0)
            r0.f10840c = r2     // Catch: java.lang.Throwable -> L86
            boolean r1 = r0.a()     // Catch: java.lang.Throwable -> L86
            monitor-exit(r0)
            if (r1 == 0) goto L85
            r6.t()
        L85:
            return
        L86:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L86
            throw r6
        L89:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = "Already failed once"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L27
            throw r6     // Catch: java.lang.Throwable -> L27
        L91:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = "Received an exception without any callbacks to notify"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L27
            throw r6     // Catch: java.lang.Throwable -> L27
        L99:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L27
            throw r6
        L9b:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9b
            throw r6
    }

    public final void t() {
            r4 = this;
            Kc.j$d r0 = r4.f10823g
            monitor-enter(r0)
            r1 = 0
            r0.f10839b = r1     // Catch: java.lang.Throwable -> L61
            r0.f10838a = r1     // Catch: java.lang.Throwable -> L61
            r0.f10840c = r1     // Catch: java.lang.Throwable -> L61
            monitor-exit(r0)
            Kc.j$c<?> r0 = r4.f10821f
            r2 = 0
            r0.f10835a = r2
            r0.f10836b = r2
            r0.f10837c = r2
            Kc.i<R> r0 = r4.f10811a
            r0.f10785c = r2
            r0.f10786d = r2
            r0.f10795n = r2
            r0.f10789g = r2
            r0.f10793k = r2
            r0.f10791i = r2
            r0.f10796o = r2
            r0.f10792j = r2
            r0.f10797p = r2
            java.util.ArrayList r3 = r0.f10783a
            r3.clear()
            r0.l = r1
            java.util.ArrayList r3 = r0.f10784b
            r3.clear()
            r0.f10794m = r1
            r4.f10820e0 = r1
            r4.f10825h = r2
            r4.f10826j = r2
            r4.f10801L = r2
            r4.f10827k = r2
            r4.l = r2
            r4.f10802M = r2
            r4.f10804T = r2
            r4.f10818d0 = r2
            r4.f10808X = r2
            r4.f10809Y = r2
            r4.f10812a0 = r2
            r4.f10814b0 = r2
            r4.f10816c0 = r2
            r4.f10822f0 = r1
            r4.f10807W = r2
            java.util.ArrayList r0 = r4.f10813b
            r0.clear()
            fd.a$c r0 = r4.f10819e
            r0.b(r4)
            return
        L61:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            throw r4
    }

    public final void u(Kc.j.e r2) {
            r1 = this;
            r1.f10805U = r2
            Kc.n r2 = r1.f10802M
            boolean r0 = r2.f10896y
            if (r0 == 0) goto Lb
            Nc.a r2 = r2.f10893j
            goto Ld
        Lb:
            Nc.a r2 = r2.f10892h
        Ld:
            r2.execute(r1)
            return
    }

    public final void v() {
            r3 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r3.f10808X = r0
            int r0 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            r0 = 0
        Lc:
            boolean r1 = r3.f10822f0
            if (r1 != 0) goto L36
            Kc.h r1 = r3.f10818d0
            if (r1 == 0) goto L36
            Kc.h r0 = r3.f10818d0
            boolean r0 = r0.b()
            if (r0 != 0) goto L36
            Kc.j$f r1 = r3.f10804T
            Kc.j$f r1 = r3.r(r1)
            r3.f10804T = r1
            Kc.h r1 = r3.q()
            r3.f10818d0 = r1
            Kc.j$f r1 = r3.f10804T
            Kc.j$f r2 = Kc.j.f.SOURCE
            if (r1 != r2) goto Lc
            Kc.j$e r0 = Kc.j.e.SWITCH_TO_SOURCE_SERVICE
            r3.u(r0)
            return
        L36:
            Kc.j$f r1 = r3.f10804T
            Kc.j$f r2 = Kc.j.f.FINISHED
            if (r1 == r2) goto L40
            boolean r1 = r3.f10822f0
            if (r1 == 0) goto L45
        L40:
            if (r0 != 0) goto L45
            r3.s()
        L45:
            return
    }

    public final void w() {
            r3 = this;
            int[] r0 = Kc.j.a.f10830a
            Kc.j$e r1 = r3.f10805U
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L31
            r1 = 2
            if (r0 == r1) goto L2d
            r1 = 3
            if (r0 != r1) goto L17
            r3.p()
            return
        L17:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unrecognized run reason: "
            r1.<init>(r2)
            Kc.j$e r3 = r3.f10805U
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L2d:
            r3.v()
            return
        L31:
            Kc.j$f r0 = Kc.j.f.INITIALIZE
            Kc.j$f r0 = r3.r(r0)
            r3.f10804T = r0
            Kc.h r0 = r3.q()
            r3.f10818d0 = r0
            r3.v()
            return
    }

    public final void x() {
            r2 = this;
            fd.d$a r0 = r2.f10815c
            r0.a()
            boolean r0 = r2.f10820e0
            r1 = 1
            if (r0 == 0) goto L24
            java.util.ArrayList r0 = r2.f10813b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            r2 = 0
            goto L1c
        L14:
            java.util.ArrayList r2 = r2.f10813b
            java.lang.Object r2 = J3.C1330c.b(r1, r2)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Already notified"
            r0.<init>(r1, r2)
            throw r0
        L24:
            r2.f10820e0 = r1
            return
    }
}
