package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final z3.F.a f86457b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.String f86458c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.C7054q f86459a;

        /* JADX INFO: renamed from: z3.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0915a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int[] f86460b = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p509z3.C7054q.a f86461a;

            static {
                    r0 = 35
                    int[] r0 = new int[r0]
                    r0 = {x000a: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32} // fill-array
                    z3.F.a.C0915a.f86460b = r0
                    return
            }

            public C0915a() {
                    r1 = this;
                    r1.<init>()
                    z3.q$a r0 = new z3.q$a
                    r0.<init>()
                    r1.f86461a = r0
                    return
            }

            public C0915a(z3.F.a r2) {
                    r1 = this;
                    r1.<init>()
                    z3.q$a r0 = new z3.q$a
                    r0.<init>()
                    r1.f86461a = r0
                    z3.q r1 = r2.f86459a
                    r0.b(r1)
                    return
            }

            public final void a(int r1, boolean r2) {
                    r0 = this;
                    z3.q$a r0 = r0.f86461a
                    if (r2 == 0) goto L8
                    r0.a(r1)
                    return
                L8:
                    r0.getClass()
                    return
            }

            public final z3.F.a b() {
                    r1 = this;
                    z3.F$a r0 = new z3.F$a
                    z3.q$a r1 = r1.f86461a
                    z3.q r1 = r1.d()
                    r0.<init>(r1)
                    return r0
            }

            public final void c(int r1, boolean r2) {
                    r0 = this;
                    z3.q$a r0 = r0.f86461a
                    if (r2 == 0) goto L11
                    boolean r2 = r0.f86834b
                    r2 = r2 ^ 1
                    F3.m.y(r2)
                    android.util.SparseBooleanArray r0 = r0.f86833a
                    r0.delete(r1)
                    return
                L11:
                    r0.getClass()
                    return
            }
        }

        static {
                android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
                r0.<init>()
                z3.F$a r1 = new z3.F$a
                r2 = 0
                r3 = r2 ^ 1
                F3.m.y(r3)
                z3.q r3 = new z3.q
                r3.<init>(r0)
                r1.<init>(r3)
                z3.F.a.f86457b = r1
                int r0 = C3.d0.f1720a
                r0 = 36
                java.lang.String r0 = java.lang.Integer.toString(r2, r0)
                z3.F.a.f86458c = r0
                return
        }

        public a(p509z3.C7054q r1) {
                r0 = this;
                r0.<init>()
                r0.f86459a = r1
                return
        }

        public static z3.F.a b(android.os.Bundle r6) {
                java.lang.String r0 = z3.F.a.f86458c
                java.util.ArrayList r6 = r6.getIntegerArrayList(r0)
                if (r6 != 0) goto Lb
                z3.F$a r6 = z3.F.a.f86457b
                return r6
            Lb:
                android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
                r0.<init>()
                r1 = 0
                r2 = r1
            L12:
                int r3 = r6.size()
                r4 = 1
                if (r2 >= r3) goto L2e
                java.lang.Object r3 = r6.get(r2)
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r3 = r3.intValue()
                r5 = 0
                r5 = r5 ^ r4
                F3.m.y(r5)
                r0.append(r3, r4)
                int r2 = r2 + 1
                goto L12
            L2e:
                z3.F$a r6 = new z3.F$a
                r1 = r1 ^ r4
                F3.m.y(r1)
                z3.q r1 = new z3.q
                r1.<init>(r0)
                r6.<init>(r1)
                return r6
        }

        public final boolean a(int r1) {
                r0 = this;
                z3.q r0 = r0.f86459a
                android.util.SparseBooleanArray r0 = r0.f86832a
                boolean r0 = r0.get(r1)
                return r0
        }

        public final android.os.Bundle c() {
                r5 = this;
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r2 = 0
            Lb:
                z3.q r3 = r5.f86459a
                android.util.SparseBooleanArray r4 = r3.f86832a
                int r4 = r4.size()
                if (r2 >= r4) goto L23
                int r3 = r3.b(r2)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r1.add(r3)
                int r2 = r2 + 1
                goto Lb
            L23:
                java.lang.String r5 = z3.F.a.f86458c
                r0.putIntegerArrayList(r5, r1)
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof z3.F.a
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                z3.F$a r2 = (z3.F.a) r2
                z3.q r1 = r1.f86459a
                z3.q r2 = r2.f86459a
                boolean r1 = r1.equals(r2)
                return r1
        }

        public final int hashCode() {
                r0 = this;
                z3.q r0 = r0.f86459a
                android.util.SparseBooleanArray r0 = r0.f86832a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.C7054q f86462a;

        public b(p509z3.C7054q r1) {
                r0 = this;
                r0.<init>()
                r0.f86462a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof z3.F.b
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                z3.F$b r2 = (z3.F.b) r2
                z3.q r1 = r1.f86462a
                z3.q r2 = r2.f86462a
                boolean r1 = r1.equals(r2)
                return r1
        }

        public final int hashCode() {
                r0 = this;
                z3.q r0 = r0.f86462a
                android.util.SparseBooleanArray r0 = r0.f86832a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        default void onAudioAttributesChanged(p509z3.C7043f r1) {
                r0 = this;
                return
        }

        default void onAudioSessionIdChanged(int r1) {
                r0 = this;
                return
        }

        default void onAvailableCommandsChanged(z3.F.a r1) {
                r0 = this;
                return
        }

        default void onCues(B3.c r1) {
                r0 = this;
                return
        }

        @java.lang.Deprecated
        default void onCues(java.util.List<B3.a> r1) {
                r0 = this;
                return
        }

        default void onDeviceInfoChanged(p509z3.C7052o r1) {
                r0 = this;
                return
        }

        default void onDeviceVolumeChanged(int r1, boolean r2) {
                r0 = this;
                return
        }

        default void onEvents(p509z3.F r1, z3.F.b r2) {
                r0 = this;
                return
        }

        default void onIsLoadingChanged(boolean r1) {
                r0 = this;
                return
        }

        default void onIsPlayingChanged(boolean r1) {
                r0 = this;
                return
        }

        @java.lang.Deprecated
        default void onLoadingChanged(boolean r1) {
                r0 = this;
                return
        }

        default void onMaxSeekToPreviousPositionChanged(long r1) {
                r0 = this;
                return
        }

        default void onMediaItemTransition(p509z3.C7059w r1, int r2) {
                r0 = this;
                return
        }

        default void onMediaMetadataChanged(p509z3.y r1) {
                r0 = this;
                return
        }

        default void onMetadata(p509z3.z r1) {
                r0 = this;
                return
        }

        default void onPlayWhenReadyChanged(boolean r1, int r2) {
                r0 = this;
                return
        }

        default void onPlaybackParametersChanged(p509z3.E r1) {
                r0 = this;
                return
        }

        default void onPlaybackStateChanged(int r1) {
                r0 = this;
                return
        }

        default void onPlaybackSuppressionReasonChanged(int r1) {
                r0 = this;
                return
        }

        default void onPlayerError(p509z3.D r1) {
                r0 = this;
                return
        }

        default void onPlayerErrorChanged(p509z3.D r1) {
                r0 = this;
                return
        }

        @java.lang.Deprecated
        default void onPlayerStateChanged(boolean r1, int r2) {
                r0 = this;
                return
        }

        default void onPlaylistMetadataChanged(p509z3.y r1) {
                r0 = this;
                return
        }

        @java.lang.Deprecated
        default void onPositionDiscontinuity(int r1) {
                r0 = this;
                return
        }

        default void onPositionDiscontinuity(z3.F.d r1, z3.F.d r2, int r3) {
                r0 = this;
                return
        }

        default void onRenderedFirstFrame() {
                r0 = this;
                return
        }

        default void onRepeatModeChanged(int r1) {
                r0 = this;
                return
        }

        default void onSeekBackIncrementChanged(long r1) {
                r0 = this;
                return
        }

        default void onSeekForwardIncrementChanged(long r1) {
                r0 = this;
                return
        }

        default void onShuffleModeEnabledChanged(boolean r1) {
                r0 = this;
                return
        }

        default void onSkipSilenceEnabledChanged(boolean r1) {
                r0 = this;
                return
        }

        default void onSurfaceSizeChanged(int r1, int r2) {
                r0 = this;
                return
        }

        default void onTimelineChanged(p509z3.M r1, int r2) {
                r0 = this;
                return
        }

        default void onTrackSelectionParametersChanged(p509z3.P r1) {
                r0 = this;
                return
        }

        default void onTracksChanged(p509z3.Q r1) {
                r0 = this;
                return
        }

        default void onVideoSizeChanged(p509z3.W r1) {
                r0 = this;
                return
        }

        default void onVolumeChanged(float r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final java.lang.String f86463j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final java.lang.String f86464k = null;
        public static final java.lang.String l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final java.lang.String f86465m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final java.lang.String f86466n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final java.lang.String f86467o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final java.lang.String f86468p = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f86469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p509z3.C7059w f86471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Object f86472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f86473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f86474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f86475g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f86476h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f86477i;

        static {
                int r0 = C3.d0.f1720a
                r0 = 0
                r1 = 36
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.F.d.f86463j = r0
                r0 = 1
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.F.d.f86464k = r0
                r0 = 2
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.F.d.l = r0
                r0 = 3
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.F.d.f86465m = r0
                r0 = 4
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.F.d.f86466n = r0
                r0 = 5
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.F.d.f86467o = r0
                r0 = 6
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.F.d.f86468p = r0
                return
        }

        public d(java.lang.Object r4, int r5, p509z3.C7059w r6, java.lang.Object r7, int r8, long r9, long r11, int r13, int r14) {
                r3 = this;
                r3.<init>()
                r0 = 0
                r1 = 1
                if (r5 < 0) goto L9
                r2 = r1
                goto La
            L9:
                r2 = r0
            La:
                F3.m.n(r2)
                if (r8 < 0) goto L10
                r0 = r1
            L10:
                F3.m.n(r0)
                r3.f86469a = r4
                r3.f86470b = r5
                r3.f86471c = r6
                r3.f86472d = r7
                r3.f86473e = r8
                r3.f86474f = r9
                r3.f86475g = r11
                r3.f86476h = r13
                r3.f86477i = r14
                return
        }

        public static z3.F.d c(int r14, android.os.Bundle r15) {
                java.lang.String r0 = z3.F.d.f86463j
                r1 = 0
                int r0 = r15.getInt(r0, r1)
                int r4 = java.lang.Math.max(r1, r0)
                java.lang.String r0 = z3.F.d.f86464k
                android.os.Bundle r0 = r15.getBundle(r0)
                if (r0 != 0) goto L16
                r14 = 0
            L14:
                r5 = r14
                goto L1b
            L16:
                z3.w r14 = p509z3.C7059w.b(r14, r0)
                goto L14
            L1b:
                java.lang.String r14 = z3.F.d.l
                int r14 = r15.getInt(r14, r1)
                int r7 = java.lang.Math.max(r1, r14)
                java.lang.String r14 = z3.F.d.f86465m
                r0 = 0
                long r8 = r15.getLong(r14, r0)
                java.lang.String r14 = z3.F.d.f86466n
                long r10 = r15.getLong(r14, r0)
                java.lang.String r14 = z3.F.d.f86467o
                r0 = -1
                int r12 = r15.getInt(r14, r0)
                java.lang.String r14 = z3.F.d.f86468p
                int r13 = r15.getInt(r14, r0)
                z3.F$d r2 = new z3.F$d
                r3 = 0
                r6 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8, r10, r12, r13)
                return r2
        }

        public final boolean a(z3.F.d r5) {
                r4 = this;
                int r0 = r5.f86470b
                int r1 = r4.f86470b
                if (r1 != r0) goto L34
                int r0 = r4.f86473e
                int r1 = r5.f86473e
                if (r0 != r1) goto L34
                long r0 = r4.f86474f
                long r2 = r5.f86474f
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L34
                long r0 = r4.f86475g
                long r2 = r5.f86475g
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L34
                int r0 = r4.f86476h
                int r1 = r5.f86476h
                if (r0 != r1) goto L34
                int r0 = r4.f86477i
                int r1 = r5.f86477i
                if (r0 != r1) goto L34
                z3.w r4 = r4.f86471c
                z3.w r5 = r5.f86471c
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L34
                r4 = 1
                return r4
            L34:
                r4 = 0
                return r4
        }

        public final z3.F.d b(boolean r15, boolean r16) {
                r14 = this;
                if (r15 == 0) goto L5
                if (r16 == 0) goto L5
                return r14
            L5:
                z3.F$d r0 = new z3.F$d
                r1 = 0
                if (r16 == 0) goto Ld
                int r2 = r14.f86470b
                goto Le
            Ld:
                r2 = r1
            Le:
                if (r15 == 0) goto L13
                z3.w r3 = r14.f86471c
                goto L14
            L13:
                r3 = 0
            L14:
                if (r16 == 0) goto L18
                int r1 = r14.f86473e
            L18:
                r5 = r1
                r6 = 0
                if (r15 == 0) goto L20
                long r8 = r14.f86474f
                goto L21
            L20:
                r8 = r6
            L21:
                if (r15 == 0) goto L25
                long r6 = r14.f86475g
            L25:
                r1 = -1
                if (r15 == 0) goto L2c
                int r4 = r14.f86476h
                r10 = r4
                goto L2d
            L2c:
                r10 = r1
            L2d:
                if (r15 == 0) goto L31
                int r1 = r14.f86477i
            L31:
                r11 = r1
                java.lang.Object r1 = r14.f86469a
                java.lang.Object r4 = r14.f86472d
                r12 = r8
                r8 = r6
                r6 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11)
                return r0
        }

        public final android.os.Bundle d(int r8) {
                r7 = this;
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                int r1 = r7.f86470b
                r2 = 3
                if (r8 < r2) goto Lc
                if (r1 == 0) goto L11
            Lc:
                java.lang.String r3 = z3.F.d.f86463j
                r0.putInt(r3, r1)
            L11:
                z3.w r1 = r7.f86471c
                if (r1 == 0) goto L1f
                r3 = 0
                android.os.Bundle r1 = r1.d(r8, r3)
                java.lang.String r3 = z3.F.d.f86464k
                r0.putBundle(r3, r1)
            L1f:
                int r1 = r7.f86473e
                if (r8 < r2) goto L25
                if (r1 == 0) goto L2a
            L25:
                java.lang.String r3 = z3.F.d.l
                r0.putInt(r3, r1)
            L2a:
                r3 = 0
                long r5 = r7.f86474f
                if (r8 < r2) goto L34
                int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r1 == 0) goto L39
            L34:
                java.lang.String r1 = z3.F.d.f86465m
                r0.putLong(r1, r5)
            L39:
                long r5 = r7.f86475g
                if (r8 < r2) goto L41
                int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r8 == 0) goto L46
            L41:
                java.lang.String r8 = z3.F.d.f86466n
                r0.putLong(r8, r5)
            L46:
                r8 = -1
                int r1 = r7.f86476h
                if (r1 == r8) goto L50
                java.lang.String r2 = z3.F.d.f86467o
                r0.putInt(r2, r1)
            L50:
                int r7 = r7.f86477i
                if (r7 == r8) goto L59
                java.lang.String r8 = z3.F.d.f86468p
                r0.putInt(r8, r7)
            L59:
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L2d
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<z3.F$d> r3 = z3.F.d.class
                if (r3 == r2) goto L10
                goto L2d
            L10:
                z3.F$d r5 = (z3.F.d) r5
                boolean r2 = r4.a(r5)
                if (r2 == 0) goto L2d
                java.lang.Object r2 = r4.f86469a
                java.lang.Object r3 = r5.f86469a
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L2d
                java.lang.Object r4 = r4.f86472d
                java.lang.Object r5 = r5.f86472d
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L2d
                return r0
            L2d:
                return r1
        }

        public final int hashCode() {
                r10 = this;
                int r0 = r10.f86470b
                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                int r0 = r10.f86473e
                java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                long r0 = r10.f86474f
                java.lang.Long r6 = java.lang.Long.valueOf(r0)
                long r0 = r10.f86475g
                java.lang.Long r7 = java.lang.Long.valueOf(r0)
                int r0 = r10.f86476h
                java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                int r0 = r10.f86477i
                java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
                java.lang.Object r1 = r10.f86469a
                z3.w r3 = r10.f86471c
                java.lang.Object r4 = r10.f86472d
                java.lang.Object[] r10 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9}
                int r10 = java.util.Objects.hash(r10)
                return r10
        }

        public final java.lang.String toString() {
                r5 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "mediaItem="
                r0.<init>(r1)
                int r1 = r5.f86470b
                r0.append(r1)
                java.lang.String r1 = ", period="
                r0.append(r1)
                int r1 = r5.f86473e
                r0.append(r1)
                java.lang.String r1 = ", pos="
                r0.append(r1)
                long r1 = r5.f86474f
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r1 = -1
                int r2 = r5.f86476h
                if (r2 != r1) goto L2a
                return r0
            L2a:
                java.lang.String r1 = ", contentPos="
                java.lang.StringBuilder r0 = A.e.e(r0, r1)
                long r3 = r5.f86475g
                r0.append(r3)
                java.lang.String r1 = ", adGroup="
                r0.append(r1)
                r0.append(r2)
                java.lang.String r1 = ", ad="
                r0.append(r1)
                int r5 = r5.f86477i
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                return r5
        }
    }

    p509z3.Q A();

    boolean B();

    B3.c C();

    @java.lang.Deprecated
    void D(boolean r1);

    void E(p509z3.y r1);

    void F();

    @java.lang.Deprecated
    void G();

    p509z3.P H();

    void I();

    int J();

    long K();

    z3.F.a L();

    void M(p509z3.P r1);

    long N();

    p509z3.W O();

    void P(p509z3.C7059w r1, int r2);

    p509z3.C7052o Q();

    void R(int r1, int r2);

    void S(p509z3.C7059w r1);

    void T(java.util.List<p509z3.C7059w> r1, int r2, long r3);

    long U();

    void V(int r1, java.util.List<p509z3.C7059w> r2);

    void W(p509z3.C7059w r1, long r2);

    p509z3.y X();

    void Y(z3.F.c r1);

    int Z();

    p509z3.D a();

    void a0(int r1, int r2);

    void b(p509z3.E r1);

    void b0(int r1, int r2, int r3);

    p509z3.C7059w c();

    void c0(java.util.List<p509z3.C7059w> r1);

    boolean d0();

    boolean e();

    @java.lang.Deprecated
    void e0(int r1);

    int f();

    void f0(J4.i4.g r1);

    void g0();

    android.os.Looper getApplicationLooper();

    p509z3.C7043f getAudioAttributes();

    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    p509z3.M getCurrentTimeline();

    long getDuration();

    boolean getPlayWhenReady();

    p509z3.E getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    int getRepeatMode();

    boolean getShuffleModeEnabled();

    long getTotalBufferedDuration();

    float getVolume();

    boolean h(int r1);

    void h0();

    boolean i();

    p509z3.y i0();

    boolean isLoading();

    boolean isPlaying();

    boolean isPlayingAd();

    void j(float r1);

    void j0(java.util.List r1);

    boolean k();

    long k0();

    void l();

    boolean l0();

    void m(z3.F.c r1);

    void n();

    void o(int r1, boolean r2);

    @java.lang.Deprecated
    void p();

    void pause();

    void play();

    void prepare();

    void q(int r1);

    void r(p509z3.C7059w r1);

    void s(int r1, int r2, java.util.List<p509z3.C7059w> r3);

    void seekTo(int r1, long r2);

    void seekTo(long r1);

    void seekToDefaultPosition();

    void seekToDefaultPosition(int r1);

    void setPlayWhenReady(boolean r1);

    void setRepeatMode(int r1);

    void setShuffleModeEnabled(boolean r1);

    void setVideoSurface(android.view.Surface r1);

    void setVolume(float r1);

    void stop();

    void t(int r1);

    void u(p509z3.C7043f r1, boolean r2);

    void v(int r1, int r2);

    void w();

    void x();

    void y();

    void z(int r1);
}
