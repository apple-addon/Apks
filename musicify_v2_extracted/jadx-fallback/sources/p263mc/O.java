package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p263mc.O f65263a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f65264b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Nj.J0 f65265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uj.C2505d f65266d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f65267e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Uj.C2505d f65268f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Nj.J0 f65269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Nj.J0 f65270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Uj.C2505d f65271i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Qj.y0 f65272j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Qj.l0 f65273k = null;
    public static final Qj.y0 l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Qj.l0 f65274m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Qj.y0 f65275n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Qj.l0 f65276o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final android.os.Handler f65277p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static p509z3.C7059w f65278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final mc.O.e f65279r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Uj.C2505d f65280s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Uj.C2505d f65281t = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$1", f = "WidgetHelper.kt", l = {179}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65282a;

        /* JADX INFO: renamed from: mc.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0772a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final mc.O.a.C0772a<T> f65283a = null;

            static {
                    mc.O$a$a r0 = new mc.O$a$a
                    r0.<init>()
                    mc.O.a.C0772a.f65283a = r0
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.getClass()
                    Qj.y0 r0 = p263mc.O.f65275n
                    r0.getClass()
                    r2 = 0
                    r0.j(r2, r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                mc.O$a r0 = new mc.O$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                mc.O$a r0 = (mc.O.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f65282a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2f
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                ja.E0 r5 = p202ja.h1.c()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r3 = p202ja.h1.f60827b
                Qj.g r5 = r5.c(r3, r1)
                mc.O$a$a<T> r1 = mc.O.a.C0772a.f65283a
                r4.f65282a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p182ia.a.InterfaceC0705a {
        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(J4.C1483x r1) {
                r0 = this;
                java.lang.String r0 = "mediaBrowser"
                kotlin.jvm.internal.l.g(r1, r0)
                mc.O r0 = p263mc.O.f65263a
                mc.O$e r0 = p263mc.O.f65279r
                r1.Y(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<mc.O.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ mc.O.c[] $VALUES = null;
        public static final mc.O.c DEFAULT = null;
        public static final mc.O.c LIVE = null;
        public static final mc.O.c SEEKABLE = null;

        static {
                mc.O$c r0 = new mc.O$c
                java.lang.String r1 = "DEFAULT"
                r2 = 0
                r0.<init>(r1, r2)
                mc.O.c.DEFAULT = r0
                mc.O$c r1 = new mc.O$c
                java.lang.String r2 = "SEEKABLE"
                r3 = 1
                r1.<init>(r2, r3)
                mc.O.c.SEEKABLE = r1
                mc.O$c r2 = new mc.O$c
                java.lang.String r3 = "LIVE"
                r4 = 2
                r2.<init>(r3, r4)
                mc.O.c.LIVE = r2
                mc.O$c[] r0 = new mc.O.c[]{r0, r1, r2}
                mc.O.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                mc.O.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static mc.O.c valueOf(java.lang.String r1) {
                java.lang.Class<mc.O$c> r0 = mc.O.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                mc.O$c r1 = (mc.O.c) r1
                return r1
        }

        public static mc.O.c[] values() {
                mc.O$c[] r0 = mc.O.c.$VALUES
                java.lang.Object r0 = r0.clone()
                mc.O$c[] r0 = (mc.O.c[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f65284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f65285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f65286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f65287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f65288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f65289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.graphics.Bitmap f65290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public android.graphics.Bitmap f65291h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f65292i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f65293j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final mc.O.c f65294k;
        public final boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f65295m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f65296n;

        public d() {
                r13 = this;
                r10 = 0
                r11 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r12 = 32767(0x7fff, float:4.5916E-41)
                r0 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return
        }

        public d(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10, mc.O.c r11, boolean r12, boolean r13, int r14, int r15) {
                r3 = this;
                r0 = r15 & 1
                if (r0 == 0) goto L6
                java.lang.String r4 = ""
            L6:
                r0 = r15 & 2
                r1 = 0
                if (r0 == 0) goto Lc
                r5 = r1
            Lc:
                r0 = r15 & 4
                if (r0 == 0) goto L11
                r6 = r1
            L11:
                r0 = r15 & 8
                if (r0 == 0) goto L16
                r7 = r1
            L16:
                r0 = r15 & 16
                if (r0 == 0) goto L1b
                r8 = r1
            L1b:
                r0 = r15 & 512(0x200, float:7.17E-43)
                r2 = 0
                if (r0 == 0) goto L21
                r9 = r2
            L21:
                r0 = r15 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L26
                r10 = r2
            L26:
                r0 = r15 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L2c
                mc.O$c r11 = mc.O.c.DEFAULT
            L2c:
                r0 = r15 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L31
                r12 = r2
            L31:
                r0 = r15 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L36
                r13 = r2
            L36:
                r15 = r15 & 16384(0x4000, float:2.2959E-41)
                if (r15 == 0) goto L3b
                r14 = r2
            L3b:
                java.lang.String r15 = "controlSet"
                kotlin.jvm.internal.l.g(r11, r15)
                r3.<init>()
                r3.f65284a = r4
                r3.f65285b = r5
                r3.f65286c = r6
                r3.f65287d = r7
                r3.f65288e = r8
                r4 = -12303292(0xffffffffff444444, float:-2.6088314E38)
                r3.f65289f = r4
                r3.f65290g = r1
                r3.f65291h = r1
                r3.f65292i = r9
                r3.f65293j = r10
                r3.f65294k = r11
                r3.l = r12
                r3.f65295m = r13
                r3.f65296n = r14
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                goto L8d
            L4:
                boolean r0 = r3 instanceof mc.O.d
                if (r0 != 0) goto La
                goto L8b
            La:
                mc.O$d r3 = (mc.O.d) r3
                java.lang.String r0 = r3.f65284a
                java.lang.String r1 = r2.f65284a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L18
                goto L8b
            L18:
                java.lang.String r0 = r2.f65285b
                java.lang.String r1 = r3.f65285b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L24
                goto L8b
            L24:
                java.lang.String r0 = r2.f65286c
                java.lang.String r1 = r3.f65286c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L2f
                goto L8b
            L2f:
                java.lang.String r0 = r2.f65287d
                java.lang.String r1 = r3.f65287d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L3a
                goto L8b
            L3a:
                java.lang.String r0 = r2.f65288e
                java.lang.String r1 = r3.f65288e
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L45
                goto L8b
            L45:
                int r0 = r2.f65289f
                int r1 = r3.f65289f
                if (r0 == r1) goto L4c
                goto L8b
            L4c:
                android.graphics.Bitmap r0 = r2.f65290g
                android.graphics.Bitmap r1 = r3.f65290g
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L57
                goto L8b
            L57:
                android.graphics.Bitmap r0 = r2.f65291h
                android.graphics.Bitmap r1 = r3.f65291h
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L62
                goto L8b
            L62:
                boolean r0 = r2.f65292i
                boolean r1 = r3.f65292i
                if (r0 == r1) goto L69
                goto L8b
            L69:
                boolean r0 = r2.f65293j
                boolean r1 = r3.f65293j
                if (r0 == r1) goto L70
                goto L8b
            L70:
                mc.O$c r0 = r2.f65294k
                mc.O$c r1 = r3.f65294k
                if (r0 == r1) goto L77
                goto L8b
            L77:
                boolean r0 = r2.l
                boolean r1 = r3.l
                if (r0 == r1) goto L7e
                goto L8b
            L7e:
                boolean r0 = r2.f65295m
                boolean r1 = r3.f65295m
                if (r0 == r1) goto L85
                goto L8b
            L85:
                int r2 = r2.f65296n
                int r3 = r3.f65296n
                if (r2 == r3) goto L8d
            L8b:
                r2 = 0
                return r2
            L8d:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r4 = this;
                java.lang.String r0 = r4.f65284a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r4.f65285b
                r3 = 0
                if (r2 != 0) goto L10
                r2 = r3
                goto L14
            L10:
                int r2 = r2.hashCode()
            L14:
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.lang.String r2 = r4.f65286c
                if (r2 != 0) goto L1c
                r2 = r3
                goto L20
            L1c:
                int r2 = r2.hashCode()
            L20:
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.lang.String r2 = r4.f65287d
                if (r2 != 0) goto L28
                r2 = r3
                goto L2c
            L28:
                int r2 = r2.hashCode()
            L2c:
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.lang.String r2 = r4.f65288e
                if (r2 != 0) goto L34
                r2 = r3
                goto L38
            L34:
                int r2 = r2.hashCode()
            L38:
                int r0 = r0 + r2
                int r0 = r0 * 961
                int r2 = r4.f65289f
                int r0 = I.W.a(r2, r0, r1)
                android.graphics.Bitmap r2 = r4.f65290g
                if (r2 != 0) goto L47
                r2 = r3
                goto L4b
            L47:
                int r2 = r2.hashCode()
            L4b:
                int r0 = r0 + r2
                int r0 = r0 * r1
                android.graphics.Bitmap r2 = r4.f65291h
                if (r2 != 0) goto L52
                goto L56
            L52:
                int r3 = r2.hashCode()
            L56:
                int r0 = r0 + r3
                int r0 = r0 * r1
                boolean r2 = r4.f65292i
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r4.f65293j
                int r0 = F9.j.b(r0, r1, r2)
                mc.O$c r2 = r4.f65294k
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                boolean r0 = r4.l
                int r0 = F9.j.b(r2, r1, r0)
                boolean r2 = r4.f65295m
                int r0 = F9.j.b(r0, r1, r2)
                int r4 = r4.f65296n
                int r4 = java.lang.Integer.hashCode(r4)
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r7 = this;
                int r0 = r7.f65289f
                android.graphics.Bitmap r1 = r7.f65290g
                android.graphics.Bitmap r2 = r7.f65291h
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "GlancePlaybackInfo(title="
                r3.<init>(r4)
                java.lang.String r4 = r7.f65284a
                r3.append(r4)
                java.lang.String r4 = ", subtitle="
                r3.append(r4)
                java.lang.String r4 = r7.f65285b
                r3.append(r4)
                java.lang.String r4 = ", containerId="
                r3.append(r4)
                java.lang.String r4 = r7.f65286c
                r3.append(r4)
                java.lang.String r4 = ", mediaId="
                r3.append(r4)
                java.lang.String r4 = r7.f65287d
                r3.append(r4)
                java.lang.String r4 = ", artworkUri="
                r3.append(r4)
                java.lang.String r4 = r7.f65288e
                java.lang.String r5 = ", albumArtwork=null, colorSample="
                java.lang.String r6 = ", backgroundSample="
                J3.B.e(r3, r4, r5, r0, r6)
                r3.append(r1)
                java.lang.String r0 = ", vibrantBackground="
                r3.append(r0)
                r3.append(r2)
                java.lang.String r0 = ", isPlaying="
                r3.append(r0)
                boolean r0 = r7.f65292i
                r3.append(r0)
                java.lang.String r0 = ", isExplicit="
                r3.append(r0)
                boolean r0 = r7.f65293j
                r3.append(r0)
                java.lang.String r0 = ", controlSet="
                r3.append(r0)
                mc.O$c r0 = r7.f65294k
                r3.append(r0)
                java.lang.String r0 = ", hasNext="
                r3.append(r0)
                boolean r0 = r7.l
                r3.append(r0)
                java.lang.String r0 = ", hasPrev="
                r3.append(r0)
                boolean r0 = r7.f65295m
                r3.append(r0)
                java.lang.String r0 = ", queueSize="
                r3.append(r0)
                int r7 = r7.f65296n
                java.lang.String r0 = ")"
                java.lang.String r7 = G8.m.b(r7, r0, r3)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements z3.F.c {
        @Override // z3.F.c
        public final void onEvents(p509z3.F r23, z3.F.b r24) {
                r22 = this;
                r0 = r23
                r1 = 1
                java.lang.String r2 = "player"
                kotlin.jvm.internal.l.g(r0, r2)
                r2 = r24
                z3.q r2 = r2.f86462a
                android.util.SparseBooleanArray r3 = r2.f86832a
                int r3 = r3.size()
                java.lang.String r4 = ""
                r5 = 0
                r7 = r4
                r6 = r5
            L17:
                if (r6 >= r3) goto L33
                int r8 = r2.b(r6)
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                r9.append(r7)
                r9.append(r8)
                java.lang.String r7 = ", "
                r9.append(r7)
                java.lang.String r7 = r9.toString()
                int r6 = r6 + r1
                goto L17
            L33:
                mc.O r3 = p263mc.O.f65263a
                android.util.SparseBooleanArray r3 = r2.f86832a
                r3.size()
                r3 = 14
                r6 = 5
                r7 = 4
                int[] r3 = new int[]{r6, r7, r1, r3, r5}
                boolean r2 = r2.a(r3)
                if (r2 == 0) goto L190
                mc.O r2 = p263mc.O.f65263a
                r2.getClass()
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                java.lang.Class<com.apple.android.music.widget.ChartsWidgetProvider> r8 = com.apple.android.music.widget.ChartsWidgetProvider.class
                java.lang.Class<com.apple.android.music.widget.RecommendationsWidgetProvider> r9 = com.apple.android.music.widget.RecommendationsWidgetProvider.class
                java.lang.Class<com.apple.android.music.widget.AppleMusicWidget> r6 = com.apple.android.music.widget.AppleMusicWidget.class
                java.lang.Class<com.apple.android.music.widget.RecentlyPlayedWidgetProvider> r7 = com.apple.android.music.widget.RecentlyPlayedWidgetProvider.class
                java.lang.Class<com.apple.android.music.widget.PinsWidgetReceiver> r10 = com.apple.android.music.widget.PinsWidgetReceiver.class
                java.lang.Class<com.apple.android.music.widget.RadioWidgetReceiver> r11 = com.apple.android.music.widget.RadioWidgetReceiver.class
                java.lang.Class[] r3 = new java.lang.Class[]{r6, r7, r8, r9, r10, r11}
                java.util.List r3 = p042bi.o.t(r3)
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L6d:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L190
                java.lang.Object r6 = r3.next()
                java.lang.Class r6 = (java.lang.Class) r6
                mc.O r7 = p263mc.O.f65263a
                r7.getClass()
                int[] r6 = p263mc.O.d(r2, r6)
                r7 = 0
                if (r6 == 0) goto L91
                int r6 = r6.length
                if (r6 != 0) goto L8a
                r6 = r1
                goto L8b
            L8a:
                r6 = r5
            L8b:
                r6 = r6 ^ r1
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                goto L92
            L91:
                r6 = r7
            L92:
                java.lang.Boolean r8 = java.lang.Boolean.TRUE
                boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
                if (r6 == 0) goto L6d
                z3.y r2 = r0.i0()
                if (r2 == 0) goto La3
                android.os.Bundle r3 = r2.f87167J
                goto La4
            La3:
                r3 = r7
            La4:
                z3.w r6 = r0.c()
                if (r2 == 0) goto Lb6
                java.lang.CharSequence r8 = r2.f87169a
                if (r8 == 0) goto Lb6
                java.lang.String r8 = r8.toString()
                if (r8 != 0) goto Lb5
                goto Lb6
            Lb5:
                r4 = r8
            Lb6:
                if (r3 == 0) goto Lc1
                java.lang.String r8 = "android.media.IS_EXPLICIT"
                boolean r8 = r3.getBoolean(r8)
                r16 = r8
                goto Lc3
            Lc1:
                r16 = r5
            Lc3:
                if (r16 == 0) goto Ld4
                android.text.SpannableString r8 = p263mc.O.b(r4)
                if (r8 == 0) goto Ld4
                java.lang.String r8 = r8.toString()
                if (r8 != 0) goto Ld2
                goto Ld4
            Ld2:
                r10 = r8
                goto Ld5
            Ld4:
                r10 = r4
            Ld5:
                if (r2 == 0) goto Le1
                java.lang.CharSequence r4 = r2.f87170b
                if (r4 == 0) goto Le1
                java.lang.String r4 = r4.toString()
                r11 = r4
                goto Le2
            Le1:
                r11 = r7
            Le2:
                if (r6 == 0) goto Le8
                java.lang.String r4 = r6.f86989a
                r13 = r4
                goto Le9
            Le8:
                r13 = r7
            Le9:
                if (r3 == 0) goto Lf3
                java.lang.String r4 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
                java.lang.String r3 = r3.getString(r4)
                r12 = r3
                goto Lf4
            Lf3:
                r12 = r7
            Lf4:
                if (r2 == 0) goto L100
                android.net.Uri r2 = r2.f87181n
                if (r2 == 0) goto L100
                java.lang.String r2 = r2.toString()
                r14 = r2
                goto L101
            L100:
                r14 = r7
            L101:
                int r2 = r0.getPlaybackState()
                boolean r3 = r0.getPlayWhenReady()
                r4 = 3
                if (r3 == 0) goto L113
                r3 = 2
                if (r2 == r3) goto L111
                if (r2 != r4) goto L113
            L111:
                r15 = r1
                goto L114
            L113:
                r15 = r5
            L114:
                mc.O$c r17 = p263mc.O.h(r6)
                boolean r18 = r0.B()
                r2 = 6
                boolean r19 = r0.h(r2)
                int r20 = r0.f()
                mc.O$d r9 = new mc.O$d
                r21 = 480(0x1e0, float:6.73E-43)
                r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                java.lang.String r0 = r9.f65284a
                Qj.l0 r2 = p263mc.O.f65273k
                Qj.j0 r2 = r2.f16135a
                java.lang.Object r2 = r2.getValue()
                mc.O$d r2 = (mc.O.d) r2
                java.lang.String r3 = r2.f65287d
                java.lang.String r8 = r9.f65287d
                boolean r3 = kotlin.jvm.internal.l.c(r3, r8)
                java.lang.String r8 = r2.f65284a
                boolean r8 = kotlin.jvm.internal.l.c(r8, r0)
                if (r8 != 0) goto L150
                boolean r0 = Gj.A.Q(r0)
                if (r0 != 0) goto L150
                r0 = r1
                goto L151
            L150:
                r0 = r5
            L151:
                java.lang.String r8 = r9.f65288e
                java.lang.String r10 = r2.f65288e
                boolean r8 = kotlin.jvm.internal.l.c(r10, r8)
                boolean r10 = r9.f65292i
                boolean r11 = r2.f65292i
                if (r11 == r10) goto L161
                r10 = r1
                goto L162
            L161:
                r10 = r5
            L162:
                int r11 = r9.f65296n
                int r2 = r2.f65296n
                if (r2 == r11) goto L169
                goto L16a
            L169:
                r1 = r5
            L16a:
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                if (r3 == 0) goto L17a
                if (r0 != 0) goto L17a
                if (r8 == 0) goto L17a
                if (r10 != 0) goto L17a
                if (r1 == 0) goto L190
            L17a:
                p263mc.O.f65278q = r6
                Nj.J0 r0 = p263mc.O.f65269g
                if (r0 == 0) goto L183
                r0.a(r7)
            L183:
                Uj.d r0 = p263mc.O.f65268f
                mc.S r1 = new mc.S
                r1.<init>(r9, r2, r7)
                Nj.J0 r0 = Nj.C1699g.c(r0, r7, r7, r1, r4)
                p263mc.O.f65269g = r0
            L190:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$refreshWidgetUI$1", f = "WidgetHelper.kt", l = {353}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f65298b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$refreshWidgetUI$1$1", f = "WidgetHelper.kt", l = {357, 358, 359, 360, 361, 362}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f65299a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ android.content.Context f65300b;

            public a(android.content.Context r1, kotlin.coroutines.Continuation<? super mc.O.f.a> r2) {
                    r0 = this;
                    r0.f65300b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    mc.O$f$a r1 = new mc.O$f$a
                    android.content.Context r0 = r0.f65300b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    mc.O$f$a r0 = (mc.O.f.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f65299a
                    android.content.Context r2 = r3.f65300b
                    switch(r1) {
                        case 0: goto L29;
                        case 1: goto L25;
                        case 2: goto L21;
                        case 3: goto L1d;
                        case 4: goto L19;
                        case 5: goto L15;
                        case 6: goto L11;
                        default: goto L9;
                    }
                L9:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L11:
                    p020ai.r.b(r4)
                    goto L76
                L15:
                    p020ai.r.b(r4)
                    goto L6a
                L19:
                    p020ai.r.b(r4)
                    goto L5e
                L1d:
                    p020ai.r.b(r4)
                    goto L52
                L21:
                    p020ai.r.b(r4)
                    goto L46
                L25:
                    p020ai.r.b(r4)
                    goto L3a
                L29:
                    p020ai.r.b(r4)
                    mc.O r4 = p263mc.O.f65263a
                    nc.d r4 = p281nc.d.f65817c
                    r1 = 1
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L3a
                    goto L75
                L3a:
                    qc.c r4 = p341qc.c.f74166c
                    r1 = 2
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L46
                    goto L75
                L46:
                    tc.d r4 = p401tc.d.f76228c
                    r1 = 3
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L52
                    goto L75
                L52:
                    uc.e r4 = p421uc.C6297e.f76598c
                    r1 = 4
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L5e
                    goto L75
                L5e:
                    vc.g r4 = p439vc.g.f77621c
                    r1 = 5
                    r3.f65299a = r1
                    java.lang.Object r4 = Z2.C2759i0.b(r4, r2, r3)
                    if (r4 != r0) goto L6a
                    goto L75
                L6a:
                    rc.d r4 = p362rc.d.f74911c
                    r1 = 6
                    r3.f65299a = r1
                    java.lang.Object r3 = Z2.C2759i0.b(r4, r2, r3)
                    if (r3 != r0) goto L76
                L75:
                    return r0
                L76:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public f(android.content.Context r1, kotlin.coroutines.Continuation<? super mc.O.f> r2) {
                r0 = this;
                r0.f65298b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                mc.O$f r1 = new mc.O$f
                android.content.Context r0 = r0.f65298b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                mc.O$f r0 = (mc.O.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f65297a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f65297a = r2
                r1 = 800(0x320, double:3.953E-321)
                java.lang.Object r4 = Nj.S.b(r1, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                mc.O r4 = p263mc.O.f65263a
                r4.getClass()
                Uj.d r4 = p263mc.O.f65268f
                mc.O$f$a r0 = new mc.O$f$a
                android.content.Context r3 = r3.f65298b
                r1 = 0
                r0.<init>(r3, r1)
                r3 = 3
                Nj.C1699g.c(r4, r1, r1, r0, r3)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$resetWidgetCaches$1", f = "WidgetHelper.kt", l = {317, 319}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.content.Context f65301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Iterator f65302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.Iterator f65303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.List<java.lang.Class<? extends Z2.AbstractC2753f0>> f65305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f65306f;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$resetWidgetCaches$1$1$1$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f65307a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    mc.O$g$a r1 = new mc.O$g$a
                    r0 = 2
                    r1.<init>(r0, r3)
                    r1.f65307a = r2
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    O2.a r1 = (O2.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    mc.O$g$a r0 = (mc.O.g.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    java.lang.Object r1 = r1.f65307a
                    O2.a r1 = (O2.a) r1
                    r1.f()
                    java.util.LinkedHashMap r1 = r1.f14414a
                    r1.clear()
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public g(java.util.List<? extends java.lang.Class<? extends Z2.AbstractC2753f0>> r1, android.content.Context r2, kotlin.coroutines.Continuation<? super mc.O.g> r3) {
                r0 = this;
                r0.f65305e = r1
                r0.f65306f = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                mc.O$g r2 = new mc.O$g
                java.util.List<java.lang.Class<? extends Z2.f0>> r0 = r1.f65305e
                android.content.Context r1 = r1.f65306f
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                mc.O$g r0 = (mc.O.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f65304d
                r2 = 0
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L29
                if (r1 == r3) goto L21
                if (r1 != r4) goto L19
                java.util.Iterator r1 = r9.f65303c
                java.util.Iterator r5 = r9.f65302b
                android.content.Context r6 = r9.f65301a
                p020ai.r.b(r10)
                r10 = r5
                r5 = r6
                goto L63
            L19:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L21:
                java.util.Iterator r1 = r9.f65302b
                android.content.Context r5 = r9.f65301a
                p020ai.r.b(r10)
                goto L58
            L29:
                p020ai.r.b(r10)
                java.util.List<java.lang.Class<? extends Z2.f0>> r10 = r9.f65305e
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.Iterator r10 = r10.iterator()
                android.content.Context r1 = r9.f65306f
                r5 = r1
            L37:
                r1 = r10
                boolean r10 = r1.hasNext()
                if (r10 == 0) goto L83
                java.lang.Object r10 = r1.next()
                java.lang.Class r10 = (java.lang.Class) r10
                Z2.j0 r6 = new Z2.j0
                r6.<init>(r5)
                r9.f65301a = r5
                r9.f65302b = r1
                r9.f65303c = r2
                r9.f65304d = r3
                java.io.Serializable r10 = r6.d(r10, r9)
                if (r10 != r0) goto L58
                goto L82
            L58:
                java.util.List r10 = (java.util.List) r10
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.Iterator r10 = r10.iterator()
                r8 = r1
                r1 = r10
                r10 = r8
            L63:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L37
                java.lang.Object r6 = r1.next()
                X2.r r6 = (X2.r) r6
                mc.O$g$a r7 = new mc.O$g$a
                r7.<init>(r4, r2)
                r9.f65301a = r5
                r9.f65302b = r10
                r9.f65303c = r1
                r9.f65304d = r4
                java.lang.Object r6 = p287ni.a.l(r5, r6, r7, r9)
                if (r6 != r0) goto L63
            L82:
                return r0
            L83:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                mc.O r0 = p263mc.O.f65263a
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                mc.O r0 = p263mc.O.f65263a
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                mc.O r0 = p263mc.O.f65263a
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$withBrowser$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f65308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<J4.C1483x, kotlin.Unit> f65309b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p182ia.a.InterfaceC0705a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f65310a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.l<J4.C1483x, kotlin.Unit> f65311b;

            /* JADX INFO: renamed from: mc.O$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$withBrowser$1$1$onBrowserConnected$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
            public static final class C0773a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ p308oi.l<J4.C1483x, kotlin.Unit> f65312a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ J4.C1483x f65313b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ java.lang.String f65314c;

                public C0773a(p308oi.l<? super J4.C1483x, kotlin.Unit> r1, J4.C1483x r2, java.lang.String r3, kotlin.coroutines.Continuation<? super mc.O.k.a.C0773a> r4) {
                        r0 = this;
                        r0.f65312a = r1
                        r0.f65313b = r2
                        r0.f65314c = r3
                        r1 = 2
                        r0.<init>(r1, r4)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                        r2 = this;
                        mc.O$k$a$a r3 = new mc.O$k$a$a
                        J4.x r0 = r2.f65313b
                        java.lang.String r1 = r2.f65314c
                        oi.l<J4.x, kotlin.Unit> r2 = r2.f65312a
                        r3.<init>(r2, r0, r1, r4)
                        return r3
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        mc.O$k$a$a r0 = (mc.O.k.a.C0773a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        p020ai.r.b(r2)
                        oi.l<J4.x, kotlin.Unit> r2 = r1.f65312a     // Catch: android.os.RemoteException -> Ld
                        J4.x r1 = r1.f65313b     // Catch: android.os.RemoteException -> Ld
                        r2.invoke(r1)     // Catch: android.os.RemoteException -> Ld
                        goto Lf
                    Ld:
                        mc.O r1 = p263mc.O.f65263a
                    Lf:
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        return r1
                }
            }

            public a(java.lang.String r1, p308oi.l<? super J4.C1483x, kotlin.Unit> r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f65310a = r1
                    r0.f65311b = r2
                    return
            }

            @Override // p182ia.a.InterfaceC0705a
            public final void onBrowserConnected(J4.C1483x r5) {
                    r4 = this;
                    java.lang.String r0 = "mediaBrowser"
                    kotlin.jvm.internal.l.g(r5, r0)
                    Uj.d r0 = p263mc.O.f65281t
                    mc.O$k$a$a r1 = new mc.O$k$a$a
                    oi.l<J4.x, kotlin.Unit> r2 = r4.f65311b
                    java.lang.String r4 = r4.f65310a
                    r3 = 0
                    r1.<init>(r2, r5, r4, r3)
                    r4 = 3
                    Nj.C1699g.c(r0, r3, r3, r1, r4)
                    return
            }
        }

        public k(java.lang.String r1, p308oi.l<? super J4.C1483x, kotlin.Unit> r2, kotlin.coroutines.Continuation<? super mc.O.k> r3) {
                r0 = this;
                r0.f65308a = r1
                r0.f65309b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                mc.O$k r2 = new mc.O$k
                java.lang.String r0 = r1.f65308a
                oi.l<J4.x, kotlin.Unit> r1 = r1.f65309b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                mc.O$k r0 = (mc.O.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                ia.a r3 = p182ia.a.f59741a
                r3.getClass()
                J4.x r3 = p182ia.a.f59746f
                if (r3 == 0) goto L2b
                mc.O r0 = p263mc.O.f65263a
                oi.l<J4.x, kotlin.Unit> r0 = r2.f65309b     // Catch: android.os.RemoteException -> L18
                r0.invoke(r3)     // Catch: android.os.RemoteException -> L18
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: android.os.RemoteException -> L18
                goto L39
            L18:
                r3 = move-exception
                java.lang.String r0 = p263mc.O.f65264b
                java.lang.String r2 = r2.f65308a
                java.lang.String r1 = ": "
                java.lang.String r2 = r2.concat(r1)
                int r2 = android.util.Log.e(r0, r2, r3)
                Nj.K.c(r2)
                goto L39
            L2b:
                mc.O r3 = p263mc.O.f65263a
                java.lang.String r3 = r2.f65308a
                mc.O$k$a r0 = new mc.O$k$a
                oi.l<J4.x, kotlin.Unit> r2 = r2.f65309b
                r0.<init>(r3, r2)
                p182ia.a.c(r0)
            L39:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            mc.O r0 = new mc.O
            r0.<init>()
            p263mc.O.f65263a = r0
            java.lang.Class<mc.O> r0 = p263mc.O.class
            java.lang.String r0 = r0.getSimpleName()
            p263mc.O.f65264b = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oj.e r2 = r1.z0()
            ei.e r0 = ei.e.a.C0675a.c(r0, r2)
            Uj.d r0 = Nj.H.a(r0)
            p263mc.O.f65266d = r0
            r0 = 40
            p263mc.O.f65267e = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            Xj.c r0 = Nj.Y.f13596a
            Nj.L0 r2 = Gj.p.c()
            ei.e r0 = r0.plus(r2)
            Nj.D$a r2 = Nj.D.a.f13561a
            mc.O$h r3 = new mc.O$h
            r3.<init>(r2)
            ei.e r0 = r0.plus(r3)
            Uj.d r0 = Nj.H.a(r0)
            p263mc.O.f65268f = r0
            Nj.L0 r3 = Gj.p.c()
            Oj.e r4 = r1.z0()
            ei.e r3 = ei.e.a.C0675a.c(r3, r4)
            Uj.d r3 = Nj.H.a(r3)
            p263mc.O.f65271i = r3
            r3 = -12303292(0xffffffffff444444, float:-2.6088314E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            Qj.z0.a(r3)
            mc.O$d r4 = new mc.O$d
            r14 = 0
            r15 = 0
            java.lang.String r5 = ""
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            java.lang.String r8 = ""
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 32752(0x7ff0, float:4.5895E-41)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            Qj.y0 r3 = Qj.z0.a(r4)
            p263mc.O.f65272j = r3
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r3)
            p263mc.O.f65273k = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            Qj.y0 r4 = Qj.z0.a(r3)
            p263mc.O.l = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            p263mc.O.f65274m = r4
            Qj.y0 r3 = Qj.z0.a(r3)
            p263mc.O.f65275n = r3
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r3)
            p263mc.O.f65276o = r3
            mc.O$a r3 = new mc.O$a
            r4 = 2
            r5 = 0
            r3.<init>(r4, r5)
            r4 = 3
            Nj.C1699g.c(r0, r5, r5, r3, r4)
            mc.O$e r0 = new mc.O$e
            r0.<init>()
            p263mc.O.f65279r = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.b r3 = Xj.b.f26480b
            r3.getClass()
            Xj.j r3 = Xj.j.f26494b
            java.lang.String r4 = "WidgetHelper"
            r5 = 1
            Nj.C r3 = r3.v0(r5, r4)
            ei.e r0 = ei.e.a.C0675a.c(r0, r3)
            mc.O$i r3 = new mc.O$i
            r3.<init>(r2)
            ei.e r0 = r0.plus(r3)
            Uj.d r0 = Nj.H.a(r0)
            p263mc.O.f65280s = r0
            Nj.L0 r0 = Gj.p.c()
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            mc.O$j r1 = new mc.O$j
            r1.<init>(r2)
            ei.e r0 = r0.plus(r1)
            Uj.d r0 = Nj.H.a(r0)
            p263mc.O.f65281t = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            p263mc.O.f65277p = r0
            java.lang.String r1 = android.os.Build.MANUFACTURER
            java.lang.String r2 = "MANUFACTURER"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L123
            java.lang.String r2 = "samsung"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L124
            java.lang.String r2 = "google"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L123
            goto L124
        L123:
            r5 = 0
        L124:
            p202ja.h1.d(r5)
            mc.O$b r1 = new mc.O$b
            r1.<init>()
            p182ia.a.a(r1)
            mc.M r1 = new mc.M
            r1.<init>()
            r0.post(r1)
            return
    }

    public O() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void a(p263mc.O r1, J4.C1483x r2, android.os.Parcelable r3) {
            r1.getClass()
            android.os.Bundle r1 = new android.os.Bundle     // Catch: android.os.RemoteException -> L2c
            r1.<init>()     // Catch: android.os.RemoteException -> L2c
            java.lang.String r0 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            r1.putParcelable(r0, r3)     // Catch: android.os.RemoteException -> L2c
            java.lang.String r3 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r0 = 5
            r1.putInt(r3, r0)     // Catch: android.os.RemoteException -> L2c
            java.lang.String r3 = "com.apple.android.music.playback.action.ARGUMENT_FORCE_PLAY_LOCALLY"
            r0 = 0
            r1.putBoolean(r3, r0)     // Catch: android.os.RemoteException -> L2c
            java.lang.String r3 = "com.apple.android.music.playback.action.ACTION_ARGUMENT_START_PLAYBACK_POSITION"
            r1.putInt(r3, r0)     // Catch: android.os.RemoteException -> L2c
            J4.r4 r3 = new J4.r4     // Catch: android.os.RemoteException -> L2c
            java.lang.String r0 = "com.apple.android.music.playback.action.PLAY_PROVIDER"
            r3.<init>(r0, r1)     // Catch: android.os.RemoteException -> L2c
            Zf.q r1 = r2.q0(r3, r1)     // Catch: android.os.RemoteException -> L2c
            kotlin.jvm.internal.l.d(r1)     // Catch: android.os.RemoteException -> L2c
        L2c:
            return
    }

    public static android.text.SpannableString b(java.lang.String r4) {
            if (r4 == 0) goto L4d
            boolean r0 = Gj.A.Q(r4)
            if (r0 == 0) goto L9
            goto L4d
        L9:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131100768(0x7f060460, float:1.7813927E38)
            int r0 = r0.getColor(r1)
            ai.t r1 = p202ja.L0.f60522q
            java.lang.Object r1 = r1.getValue()
            Qj.x0 r1 = (Qj.x0) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r1.length()
            if (r2 != 0) goto L31
            java.lang.String r1 = com.apple.android.music.utils.C4153i.q()
        L31:
            android.text.SpannableString r2 = new android.text.SpannableString
            java.lang.String r1 = r4.concat(r1)
            r2.<init>(r1)
            android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
            r1.<init>(r0)
            int r4 = r4.length()
            int r0 = r2.length()
            r3 = 33
            r2.setSpan(r1, r4, r0, r3)
            return r2
        L4d:
            r4 = 0
            return r4
    }

    public static java.util.ArrayList c(android.content.Context r3, float r4, boolean r5) {
            l6.b r0 = new l6.b
            r0.<init>(r4, r4, r4, r4)
            r1 = 1
            l6.c[] r1 = new p238l6.c[r1]
            r2 = 0
            r1[r2] = r0
            java.util.ArrayList r0 = p042bi.o.v(r1)
            if (r5 == 0) goto L26
            T7.d r5 = new T7.d
            float r1 = p302oc.b.f67306B
            float r1 = com.apple.android.music.utils.f1.b(r1, r3)
            r2 = 2131099691(0x7f06002b, float:1.7811742E38)
            int r3 = r3.getColor(r2)
            r5.<init>(r4, r1, r3)
            r0.add(r5)
        L26:
            return r0
    }

    public static int[] d(android.content.Context r1, java.lang.Class r2) {
            java.lang.String r0 = "className"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.ComponentName r0 = new android.content.ComponentName
            r0.<init>(r1, r2)
            android.appwidget.AppWidgetManager r1 = android.appwidget.AppWidgetManager.getInstance(r1)
            if (r1 == 0) goto L15
            int[] r1 = r1.getAppWidgetIds(r0)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public static android.content.Intent e(com.apple.android.music.mediaapi.models.MediaEntity r8, java.lang.String r9) {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 0
            r3 = 0
            if (r8 == 0) goto L77
            java.lang.Long r4 = r8.getPersistentId()
            r5 = 0
            if (r4 == 0) goto L1b
            long r6 = r4.longValue()
            int r4 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r4 == 0) goto L1b
            r5 = 1
        L1b:
            boolean r4 = r8 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r4 == 0) goto L2a
            java.lang.String r9 = r8.getId()
            java.lang.String r4 = "apple-musics://music.apple.com/library/playlist/"
        L25:
            java.lang.String r9 = A.b.e(r4, r9)
            goto L5f
        L2a:
            boolean r4 = r8 instanceof com.apple.android.music.mediaapi.models.Album
            java.lang.String r6 = "apple-musics://music.apple.com/library/album/"
            if (r4 == 0) goto L39
            java.lang.String r9 = r8.getId()
            java.lang.String r9 = A.b.e(r6, r9)
            goto L5f
        L39:
            boolean r4 = r8 instanceof com.apple.android.music.mediaapi.models.Artist
            if (r4 == 0) goto L44
            java.lang.String r9 = r8.getId()
            java.lang.String r4 = "apple-musics://music.apple.com/library/artist/"
            goto L25
        L44:
            boolean r4 = r8 instanceof com.apple.android.music.mediaapi.models.Song
            if (r4 == 0) goto L5e
            java.lang.String r4 = r8.getId()
            if (r9 == 0) goto L5e
            if (r4 == 0) goto L57
            java.lang.String r7 = "?i="
            java.lang.String r4 = r7.concat(r4)
            goto L59
        L57:
            java.lang.String r4 = ""
        L59:
            java.lang.String r9 = F9.j.c(r6, r9, r4)
            goto L5f
        L5e:
            r9 = r3
        L5f:
            if (r5 == 0) goto L64
            if (r9 == 0) goto L64
            goto L78
        L64:
            java.lang.String r4 = r8.getUrl()
            if (r4 == 0) goto L78
            boolean r5 = Gj.A.Q(r4)
            if (r5 != 0) goto L71
            goto L72
        L71:
            r4 = r3
        L72:
            if (r4 != 0) goto L75
            goto L78
        L75:
            r9 = r4
            goto L78
        L77:
            r9 = r3
        L78:
            r4 = 872415232(0x34000000, float:1.1920929E-7)
            if (r9 == 0) goto Le1
            android.net.Uri r9 = android.net.Uri.parse(r9)
            android.net.Uri$Builder r9 = r9.buildUpon()
            java.lang.String r5 = "incomingRefApp"
            java.lang.String r6 = "com.apple.android.music.MusicWidgets"
            android.net.Uri$Builder r9 = r9.appendQueryParameter(r5, r6)
            java.lang.String r5 = "apple-musics"
            android.net.Uri$Builder r9 = r9.scheme(r5)
            android.net.Uri r9 = r9.build()
            java.util.Objects.toString(r9)
            android.content.Intent r5 = new android.content.Intent
            java.lang.String r6 = "android.intent.action.VIEW"
            r5.<init>(r6, r9)
            java.lang.String r9 = r0.getPackageName()
            r5.setPackage(r9)
            r5.addFlags(r4)
            if (r8 == 0) goto Lc6
            java.lang.Long r9 = r8.getPersistentId()
            if (r9 == 0) goto Lc6
            long r6 = r9.longValue()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 == 0) goto Lbb
            r3 = r9
        Lbb:
            if (r3 == 0) goto Lc6
            long r0 = r3.longValue()
            java.lang.String r9 = "medialibrary_pid"
            r5.putExtra(r9, r0)
        Lc6:
            if (r8 == 0) goto Ld3
            java.lang.String r9 = r8.getTitle()
            if (r9 == 0) goto Ld3
            java.lang.String r0 = "titleOfPage"
            r5.putExtra(r0, r9)
        Ld3:
            if (r8 == 0) goto Le0
            java.lang.String r8 = r8.getImageUrl()
            if (r8 == 0) goto Le0
            java.lang.String r9 = "artwork_url"
            r5.putExtra(r9, r8)
        Le0:
            return r5
        Le1:
            android.content.Intent r8 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r9 = com.apple.android.music.common.MainActivity.class
            r8.<init>(r0, r9)
            java.lang.String r9 = r0.getPackageName()
            r8.setPackage(r9)
            r8.addFlags(r4)
            return r8
    }

    public static /* synthetic */ android.content.Intent f(p263mc.O r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r3 = r3 & 1
            r0 = 0
            if (r3 == 0) goto L6
            r2 = r0
        L6:
            r1.getClass()
            android.content.Intent r1 = e(r2, r0)
            return r1
    }

    public static android.content.Intent g(android.content.Context r3) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            android.content.pm.PackageManager r0 = r3.getPackageManager()
            java.lang.String r1 = r3.getPackageName()
            android.content.Intent r0 = r0.getLaunchIntentForPackage(r1)
            if (r0 == 0) goto L19
            java.lang.String r1 = "com.apple.android.music.intent.showfullplayer"
            r2 = 1
            r0.putExtra(r1, r2)
        L19:
            if (r0 == 0) goto L20
            r1 = 872415232(0x34000000, float:1.1920929E-7)
            r0.addFlags(r1)
        L20:
            if (r0 != 0) goto L29
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r1 = com.apple.android.music.common.MainActivity.class
            r0.<init>(r3, r1)
        L29:
            return r0
    }

    public static mc.O.c h(p509z3.C7059w r7) {
            if (r7 == 0) goto Laf
            z3.y r0 = r7.f86992d
            java.lang.Long r0 = r0.f87176h
            if (r0 == 0) goto Ld
            long r0 = r0.longValue()
            goto Lf
        Ld:
            r0 = -1
        Lf:
            z3.y r2 = r7.f86992d
            android.os.Bundle r2 = r2.f87167J
            r3 = 0
            if (r2 == 0) goto L21
            java.lang.String r4 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r2 = r2.getInt(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L22
        L21:
            r2 = r3
        L22:
            z3.y r4 = r7.f86992d
            android.os.Bundle r4 = r4.f87167J
            if (r4 == 0) goto L33
            java.lang.String r5 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"
            int r4 = r4.getInt(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L34
        L33:
            r4 = r3
        L34:
            J4.x r5 = p182ia.a.f59746f
            if (r5 == 0) goto L45
            android.os.Bundle r5 = r5.g()
            if (r5 == 0) goto L45
            java.lang.String r6 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
            boolean r5 = r5.getBoolean(r6)
            goto L46
        L45:
            r5 = 0
        L46:
            z3.y r7 = r7.f86992d
            android.os.Bundle r7 = r7.f87167J
            if (r7 == 0) goto L56
            java.lang.String r3 = "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"
            int r7 = r7.getInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
        L56:
            if (r5 == 0) goto L61
            r5 = 0
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 >= 0) goto L61
            mc.O$c r7 = mc.O.c.LIVE
            return r7
        L61:
            r7 = 300000(0x493e0, float:4.2039E-40)
            long r5 = (long) r7
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 <= 0) goto Lac
            if (r2 != 0) goto L6c
            goto L73
        L6c:
            int r7 = r2.intValue()
            r0 = 6
            if (r7 == r0) goto La9
        L73:
            if (r2 != 0) goto L76
            goto L7d
        L76:
            int r7 = r2.intValue()
            r0 = 5
            if (r7 == r0) goto La9
        L7d:
            r7 = 3
            if (r2 != 0) goto L81
            goto L87
        L81:
            int r0 = r2.intValue()
            if (r0 == r7) goto La9
        L87:
            if (r2 != 0) goto L8a
            goto L91
        L8a:
            int r0 = r2.intValue()
            r1 = 4
            if (r0 == r1) goto La9
        L91:
            if (r4 != 0) goto L94
            goto Lac
        L94:
            int r0 = r4.intValue()
            if (r0 != r7) goto Lac
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r7 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
            int r7 = r7.ordinal()
            if (r3 != 0) goto La3
            goto La9
        La3:
            int r0 = r3.intValue()
            if (r0 == r7) goto Lac
        La9:
            mc.O$c r7 = mc.O.c.SEEKABLE
            return r7
        Lac:
            mc.O$c r7 = mc.O.c.DEFAULT
            return r7
        Laf:
            mc.O$c r7 = mc.O.c.DEFAULT
            return r7
    }

    public static void i(java.lang.String r1, java.lang.Throwable r2) {
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "throwable"
            kotlin.jvm.internal.l.g(r2, r1)
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r1.recordException(r2)
            java.lang.String r1 = r2.getMessage()
            if (r1 == 0) goto L2b
            boolean r2 = Gj.A.Q(r1)
            if (r2 == 0) goto L1e
            goto L2b
        L1e:
            java.lang.String r2 = "bitmap"
            r0 = 1
            boolean r1 = Gj.A.F(r1, r2, r0)
            if (r1 == 0) goto L2b
            r1 = 0
            p202ja.h1.d(r1)
        L2b:
            return
    }

    public static void j() {
            I.V0 r0 = new I.V0
            r1 = 7
            r0.<init>(r1)
            java.lang.String r1 = "handlePlayPause"
            q(r1, r0)
            return
    }

    public static void k(p263mc.O r8, com.apple.android.music.mediaapi.models.MediaEntity r9, int r10, boolean r11, int r12) {
            r0 = r12 & 2
            r1 = 0
            if (r0 == 0) goto L7
            r6 = r1
            goto L8
        L7:
            r6 = r10
        L8:
            r10 = r12 & 4
            if (r10 == 0) goto Le
            r4 = r1
            goto Lf
        Le:
            r4 = r11
        Lf:
            r8.getClass()
            java.lang.String r8 = "entity"
            kotlin.jvm.internal.l.g(r9, r8)
            r9.getTitle()
            r9.getCloudId()
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            gc.d r8 = p144gc.d.d()
            r8.getClass()
            boolean r8 = p144gc.d.f(r5)
            if (r8 != 0) goto L31
            goto L3c
        L31:
            Qb.a r8 = Qb.a.f15781a
            r8.getClass()
            boolean r8 = Qb.a.h()
            if (r8 != 0) goto L3d
        L3c:
            return
        L3d:
            mc.Q r2 = new mc.Q
            r7 = 0
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 3
            Uj.d r9 = p263mc.O.f65280s
            r10 = 0
            Nj.C1699g.c(r9, r10, r10, r2, r8)
            return
    }

    public static void l() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            Nj.J0 r1 = p263mc.O.f65270h
            r2 = 0
            if (r1 == 0) goto Le
            r1.a(r2)
        Le:
            mc.O$f r1 = new mc.O$f
            r1.<init>(r0, r2)
            r0 = 3
            Uj.d r3 = p263mc.O.f65271i
            Nj.J0 r0 = Nj.C1699g.c(r3, r2, r2, r1, r0)
            p263mc.O.f65270h = r0
            return
    }

    public static java.lang.Object n(p263mc.O r7, android.content.Context r8, float r9, java.lang.String r10, float r11, p150gi.i r12, int r13) {
            r13 = r13 & 8
            if (r13 == 0) goto L6
            r11 = 0
            float r11 = (float) r11
        L6:
            r4 = r11
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            java.lang.Object r7 = r0.m(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static void p(android.content.Context r7) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Class<vc.g> r3 = p439vc.g.class
            java.lang.Class<nc.d> r4 = p281nc.d.class
            java.lang.Class<qc.c> r1 = p341qc.c.class
            java.lang.Class<uc.e> r2 = p421uc.C6297e.class
            java.lang.Class<rc.d> r5 = p362rc.d.class
            java.lang.Class<tc.d> r6 = p401tc.d.class
            java.lang.Class[] r0 = new java.lang.Class[]{r1, r2, r3, r4, r5, r6}
            java.util.List r0 = p042bi.o.t(r0)
            mc.O$g r1 = new mc.O$g
            r2 = 0
            r1.<init>(r0, r7, r2)
            r7 = 3
            Uj.d r0 = p263mc.O.f65280s
            Nj.C1699g.c(r0, r2, r2, r1, r7)
            return
    }

    public static void q(java.lang.String r2, p308oi.l r3) {
            mc.O$k r0 = new mc.O$k
            r1 = 0
            r0.<init>(r2, r3, r1)
            r2 = 3
            Uj.d r3 = p263mc.O.f65281t
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    public final java.lang.Object m(android.content.Context r5, float r6, java.lang.String r7, float r8, boolean r9, p150gi.c r10) {
            r4 = this;
            boolean r0 = r10 instanceof p263mc.T
            if (r0 == 0) goto L13
            r0 = r10
            mc.T r0 = (p263mc.T) r0
            int r1 = r0.f65334d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65334d = r1
            goto L18
        L13:
            mc.T r0 = new mc.T
            r0.<init>(r4, r10)
        L18:
            java.lang.Object r4 = r0.f65332b
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f65334d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.jvm.internal.F r5 = r0.f65331a
            p020ai.r.b(r4)
            goto L89
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r4)
            O1.f r4 = new O1.f
            r4.<init>(r6)
            float r6 = p302oc.b.f67305A
            O1.f r1 = new O1.f
            r1.<init>(r6)
            int r6 = r4.compareTo(r1)
            if (r6 >= 0) goto L47
            r4 = r1
        L47:
            float r4 = r4.f14397a
            float r4 = com.apple.android.music.utils.f1.b(r4, r5)
            float r6 = com.apple.android.music.utils.f1.b(r8, r5)
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            i6.g$a r1 = new i6.g$a
            r1.<init>(r5)
            r1.f59616c = r7
            java.util.ArrayList r5 = c(r5, r6, r9)
            java.util.List r5 = p276n6.b.a(r5)
            r1.f59620g = r5
            int r4 = (int) r4
            r1.e(r4, r4)
            mc.U r4 = new mc.U
            r4.<init>(r8)
            r1.f59617d = r4
            r1.c()
            i6.g r4 = r1.a()
            X5.g r5 = com.apple.android.music.common.coil.f.a()
            r0.f65331a = r8
            r0.f65334d = r2
            java.lang.Object r4 = r5.b(r4, r0)
            if (r4 != r10) goto L88
            return r10
        L88:
            r5 = r8
        L89:
            i6.h r4 = (p178i6.h) r4
            boolean r6 = r4 instanceof p178i6.e
            if (r6 == 0) goto L93
            i6.e r4 = (p178i6.e) r4
            java.lang.Throwable r4 = r4.f59582c
        L93:
            T r4 = r5.f62969a
            return r4
    }

    public final java.lang.Object o(android.content.Context r5, float r6, int r7, float r8, boolean r9, p150gi.c r10) {
            r4 = this;
            boolean r0 = r10 instanceof p263mc.V
            if (r0 == 0) goto L13
            r0 = r10
            mc.V r0 = (p263mc.V) r0
            int r1 = r0.f65339d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65339d = r1
            goto L18
        L13:
            mc.V r0 = new mc.V
            r0.<init>(r4, r10)
        L18:
            java.lang.Object r4 = r0.f65337b
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f65339d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.jvm.internal.F r5 = r0.f65336a
            p020ai.r.b(r4)
            goto L8e
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r4)
            O1.f r4 = new O1.f
            r4.<init>(r6)
            float r6 = p302oc.b.f67305A
            O1.f r1 = new O1.f
            r1.<init>(r6)
            int r6 = r4.compareTo(r1)
            if (r6 >= 0) goto L47
            r4 = r1
        L47:
            float r4 = r4.f14397a
            float r4 = com.apple.android.music.utils.f1.b(r4, r5)
            float r6 = com.apple.android.music.utils.f1.b(r8, r5)
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            i6.g$a r1 = new i6.g$a
            r1.<init>(r5)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r7)
            r1.f59616c = r3
            java.util.ArrayList r5 = c(r5, r6, r9)
            java.util.List r5 = p276n6.b.a(r5)
            r1.f59620g = r5
            int r4 = (int) r4
            r1.e(r4, r4)
            mc.W r4 = new mc.W
            r4.<init>(r8)
            r1.f59617d = r4
            r1.c()
            i6.g r4 = r1.a()
            X5.g r5 = com.apple.android.music.common.coil.f.a()
            r0.f65336a = r8
            r0.f65339d = r2
            java.lang.Object r4 = r5.b(r4, r0)
            if (r4 != r10) goto L8d
            return r10
        L8d:
            r5 = r8
        L8e:
            i6.h r4 = (p178i6.h) r4
            boolean r6 = r4 instanceof p178i6.e
            if (r6 == 0) goto L98
            i6.e r4 = (p178i6.e) r4
            java.lang.Throwable r4 = r4.f59582c
        L98:
            T r4 = r5.f62969a
            return r4
    }
}
