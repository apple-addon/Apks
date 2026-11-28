package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.c f1646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.N f1647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.O.a f1648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.Q f1649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z3.M.b f1650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3.InterfaceC1001t f1651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3.O.b f1652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3.O.c f1653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3.O.d f1654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3.O.e f1655j;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f1657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1662g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f1663h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ C3.O f1664i;

        public b(C3.O r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f1664i = r1
                r0.f1656a = r2
                return
        }

        public final void a() {
                r18 = this;
                r0 = r18
                C3.O r1 = r0.f1664i
                androidx.media3.exoplayer.c r2 = r1.f1646a
                int r2 = r2.getPlaybackState()
                r3 = 2
                C3.t r4 = r1.f1651f
                r5 = 1
                if (r2 != r3) goto L1e
                androidx.media3.exoplayer.c r2 = r1.f1646a
                boolean r6 = r2.getPlayWhenReady()
                if (r6 == 0) goto L1e
                int r6 = r2.getPlaybackSuppressionReason()
                if (r6 == 0) goto L21
            L1e:
                r1 = r4
                goto Ld1
            L21:
                z3.M r6 = r2.getCurrentTimeline()
                boolean r7 = r6.p()
                if (r7 == 0) goto L2d
                r7 = 0
                goto L35
            L2d:
                int r7 = r2.getCurrentPeriodIndex()
                java.lang.Object r7 = r6.l(r7)
            L35:
                int r8 = r2.getCurrentAdGroupIndex()
                int r9 = r2.getCurrentAdIndexInAdGroup()
                long r10 = r2.getBufferedPosition()
                long r12 = r2.getCurrentPosition()
                long r12 = r10 - r12
                r14 = 0
                long r12 = java.lang.Math.max(r14, r12)
                long r16 = r2.getTotalBufferedDuration()
                long r12 = r16 - r12
                long r12 = java.lang.Math.max(r14, r12)
                if (r7 == 0) goto L69
                r2 = -1
                if (r8 != r2) goto L69
                z3.M$b r2 = r1.f1650e
                z3.M$b r2 = r6.g(r7, r2)
                long r14 = r2.f86508e
                long r14 = C3.d0.e0(r14)
                long r10 = r10 - r14
            L69:
                C3.Q r2 = r1.f1649d
                r2.getClass()
                long r14 = android.os.SystemClock.elapsedRealtime()
                boolean r2 = r0.f1662g
                int r6 = r0.f1656a
                if (r2 == 0) goto Lb8
                java.lang.Object r2 = r0.f1657b
                boolean r2 = java.util.Objects.equals(r7, r2)
                if (r2 == 0) goto Lb8
                int r2 = r0.f1658c
                if (r8 != r2) goto Lb8
                int r2 = r0.f1659d
                if (r9 != r2) goto Lb8
                r16 = r4
                long r3 = r0.f1660e
                int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
                if (r3 != 0) goto Lba
                long r3 = r0.f1661f
                int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
                if (r3 != 0) goto Lba
                long r3 = r0.f1663h
                long r14 = r14 - r3
                long r3 = (long) r6
                int r0 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
                if (r0 < 0) goto Lb7
                C3.P r0 = new C3.P
                r0.<init>(r5, r6)
                C3.O$a r1 = r1.f1648c
                androidx.media3.exoplayer.c$b r1 = (androidx.media3.exoplayer.c.b) r1
                r1.getClass()
                I3.k r3 = new I3.k
                r4 = 1003(0x3eb, float:1.406E-42)
                r2 = 2
                r3.<init>(r2, r0, r4)
                androidx.media3.exoplayer.c r0 = r1.f31752a
                r0.H0(r3)
            Lb7:
                return
            Lb8:
                r16 = r4
            Lba:
                r0.f1662g = r5
                r0.f1663h = r14
                r0.f1657b = r7
                r0.f1658c = r8
                r0.f1659d = r9
                r0.f1660e = r10
                r0.f1661f = r12
                r1 = r16
                r1.removeMessages(r5)
                r1.a(r5, r6)
                return
            Ld1:
                boolean r2 = r0.f1662g
                if (r2 == 0) goto Ld8
                r1.removeMessages(r5)
            Ld8:
                r1 = 0
                r0.f1662g = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f1666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1670f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f1671g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ C3.O f1672h;

        public c(C3.O r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f1672h = r1
                r0.f1665a = r2
                return
        }

        public final void a() {
                r14 = this;
                C3.O r0 = r14.f1672h
                androidx.media3.exoplayer.c r1 = r0.f1646a
                boolean r1 = r1.isPlaying()
                r2 = 2
                C3.t r3 = r0.f1651f
                if (r1 != 0) goto L18
                boolean r0 = r14.f1670f
                if (r0 == 0) goto L14
                r3.removeMessages(r2)
            L14:
                r0 = 0
                r14.f1670f = r0
                return
            L18:
                androidx.media3.exoplayer.c r1 = r0.f1646a
                z3.M r4 = r1.getCurrentTimeline()
                boolean r5 = r4.p()
                if (r5 == 0) goto L26
                r5 = 0
                goto L2e
            L26:
                int r5 = r1.getCurrentPeriodIndex()
                java.lang.Object r5 = r4.l(r5)
            L2e:
                int r6 = r1.getCurrentAdGroupIndex()
                int r7 = r1.getCurrentAdIndexInAdGroup()
                long r8 = r1.getCurrentPosition()
                if (r5 == 0) goto L4c
                r1 = -1
                if (r6 != r1) goto L4c
                z3.M$b r1 = r0.f1650e
                z3.M$b r1 = r4.g(r5, r1)
                long r10 = r1.f86508e
                long r10 = C3.d0.e0(r10)
                long r8 = r8 - r10
            L4c:
                C3.Q r1 = r0.f1649d
                r1.getClass()
                long r10 = android.os.SystemClock.elapsedRealtime()
                boolean r1 = r14.f1670f
                int r4 = r14.f1665a
                if (r1 == 0) goto L92
                java.lang.Object r1 = r14.f1666b
                boolean r1 = java.util.Objects.equals(r5, r1)
                if (r1 == 0) goto L92
                int r1 = r14.f1667c
                if (r6 != r1) goto L92
                int r1 = r14.f1668d
                if (r7 != r1) goto L92
                long r12 = r14.f1669e
                int r1 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
                if (r1 != 0) goto L92
                long r5 = r14.f1671g
                long r10 = r10 - r5
                long r5 = (long) r4
                int r14 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
                if (r14 < 0) goto L91
                C3.P r14 = new C3.P
                r14.<init>(r2, r4)
                C3.O$a r0 = r0.f1648c
                androidx.media3.exoplayer.c$b r0 = (androidx.media3.exoplayer.c.b) r0
                r0.getClass()
                I3.k r1 = new I3.k
                r3 = 1003(0x3eb, float:1.406E-42)
                r1.<init>(r2, r14, r3)
                androidx.media3.exoplayer.c r14 = r0.f31752a
                r14.H0(r1)
            L91:
                return
            L92:
                r0 = 1
                r14.f1670f = r0
                r14.f1671g = r10
                r14.f1666b = r5
                r14.f1667c = r6
                r14.f1668d = r7
                r14.f1669e = r8
                r3.removeMessages(r2)
                r3.a(r2, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f1674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ C3.O f1679g;

        public d(C3.O r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f1679g = r1
                r0.f1673a = r2
                return
        }

        public final void a() {
                r15 = this;
                C3.O r0 = r15.f1679g
                androidx.media3.exoplayer.c r1 = r0.f1646a
                z3.M r1 = r1.getCurrentTimeline()
                boolean r2 = r1.p()
                androidx.media3.exoplayer.c r3 = r0.f1646a
                if (r2 == 0) goto L12
                r2 = 0
                goto L1a
            L12:
                int r2 = r3.getCurrentPeriodIndex()
                java.lang.Object r2 = r1.l(r2)
            L1a:
                int r4 = r3.getCurrentAdGroupIndex()
                int r5 = r3.getCurrentAdIndexInAdGroup()
                long r6 = r3.getCurrentPosition()
                r8 = -1
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                if (r2 == 0) goto L43
                if (r4 != r8) goto L43
                z3.M$b r8 = r0.f1650e
                r1.g(r2, r8)
                long r11 = r8.f86508e
                long r11 = C3.d0.e0(r11)
                long r6 = r6 - r11
                long r11 = r8.f86507d
                long r11 = C3.d0.e0(r11)
                goto L4b
            L43:
                if (r4 == r8) goto L4a
                long r11 = r3.getDuration()
                goto L4b
            L4a:
                r11 = r9
            L4b:
                boolean r1 = r3.isPlaying()
                C3.t r8 = r0.f1651f
                r13 = 3
                if (r1 == 0) goto Lb0
                int r14 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r14 == 0) goto Lb0
                int r14 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r14 >= 0) goto L5d
                goto Lb0
            L5d:
                C3.Q r1 = r0.f1649d
                r1.getClass()
                long r6 = android.os.SystemClock.elapsedRealtime()
                boolean r1 = r15.f1677e
                int r3 = r15.f1673a
                if (r1 == 0) goto L9e
                java.lang.Object r1 = r15.f1674b
                boolean r1 = java.util.Objects.equals(r2, r1)
                if (r1 == 0) goto L9e
                int r1 = r15.f1675c
                if (r4 != r1) goto L9e
                int r1 = r15.f1676d
                if (r5 != r1) goto L9e
                long r1 = r15.f1678f
                long r6 = r6 - r1
                long r1 = (long) r3
                int r15 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r15 < 0) goto L9d
                C3.P r15 = new C3.P
                r15.<init>(r13, r3)
                C3.O$a r0 = r0.f1648c
                androidx.media3.exoplayer.c$b r0 = (androidx.media3.exoplayer.c.b) r0
                r0.getClass()
                I3.k r1 = new I3.k
                r2 = 2
                r3 = 1003(0x3eb, float:1.406E-42)
                r1.<init>(r2, r15, r3)
                androidx.media3.exoplayer.c r15 = r0.f31752a
                r15.H0(r1)
            L9d:
                return
            L9e:
                r0 = 1
                r15.f1677e = r0
                r15.f1678f = r6
                r15.f1674b = r2
                r15.f1675c = r4
                r15.f1676d = r5
                r8.removeMessages(r13)
                r8.a(r13, r3)
                return
            Lb0:
                r8.removeMessages(r13)
                if (r1 == 0) goto Lcb
                int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r0 == 0) goto Lcb
                long r11 = r11 - r6
                float r0 = (float) r11
                z3.E r1 = r3.getPlaybackParameters()
                float r1 = r1.f86454a
                float r0 = r0 / r1
                double r0 = (double) r0
                double r0 = java.lang.Math.ceil(r0)
                int r0 = (int) r0
                r8.a(r13, r0)
            Lcb:
                r0 = 0
                r15.f1677e = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C3.O f1684e;

        public e(C3.O r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f1684e = r1
                r0.f1680a = r2
                return
        }

        public final void a() {
                r9 = this;
                C3.O r0 = r9.f1684e
                androidx.media3.exoplayer.c r1 = r0.f1646a
                int r1 = r1.getPlaybackSuppressionReason()
                androidx.media3.exoplayer.c r2 = r0.f1646a
                boolean r3 = r2.getPlayWhenReady()
                C3.t r4 = r0.f1651f
                r5 = 4
                if (r3 == 0) goto L67
                int r3 = r2.getPlaybackState()
                r6 = 1
                if (r3 == r6) goto L67
                int r2 = r2.getPlaybackState()
                if (r2 == r5) goto L67
                if (r1 == 0) goto L67
                if (r1 != r6) goto L25
                goto L67
            L25:
                C3.Q r2 = r0.f1649d
                r2.getClass()
                long r2 = android.os.SystemClock.elapsedRealtime()
                boolean r7 = r9.f1682c
                int r8 = r9.f1680a
                if (r7 == 0) goto L5a
                int r7 = r9.f1681b
                if (r7 != r1) goto L5a
                long r6 = r9.f1683d
                long r2 = r2 - r6
                long r6 = (long) r8
                int r9 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r9 < 0) goto L59
                C3.P r9 = new C3.P
                r9.<init>(r5, r8)
                C3.O$a r0 = r0.f1648c
                androidx.media3.exoplayer.c$b r0 = (androidx.media3.exoplayer.c.b) r0
                r0.getClass()
                I3.k r1 = new I3.k
                r2 = 2
                r3 = 1003(0x3eb, float:1.406E-42)
                r1.<init>(r2, r9, r3)
                androidx.media3.exoplayer.c r9 = r0.f31752a
                r9.H0(r1)
            L59:
                return
            L5a:
                r9.f1682c = r6
                r9.f1683d = r2
                r9.f1681b = r1
                r4.removeMessages(r5)
                r4.a(r5, r8)
                return
            L67:
                boolean r0 = r9.f1682c
                if (r0 == 0) goto L6e
                r4.removeMessages(r5)
            L6e:
                r0 = 0
                r9.f1682c = r0
                return
        }
    }

    public O(androidx.media3.exoplayer.c r2, C3.O.a r3, C3.Q r4, int r5, int r6, int r7, int r8) {
            r1 = this;
            r1.<init>()
            r1.f1646a = r2
            r1.f1648c = r3
            r1.f1649d = r4
            z3.M$b r3 = new z3.M$b
            r3.<init>()
            r1.f1650e = r3
            C3.M r3 = new C3.M
            r3.<init>(r1)
            android.os.Looper r0 = r2.f31744t
            C3.S r3 = r4.createHandler(r0, r3)
            r1.f1651f = r3
            C3.O$b r3 = new C3.O$b
            r3.<init>(r1, r5)
            r1.f1652g = r3
            C3.O$c r3 = new C3.O$c
            r3.<init>(r1, r6)
            r1.f1653h = r3
            C3.O$d r3 = new C3.O$d
            r3.<init>(r1, r7)
            r1.f1654i = r3
            C3.O$e r3 = new C3.O$e
            r3.<init>(r1, r8)
            r1.f1655j = r3
            C3.N r3 = new C3.N
            r3.<init>(r1)
            r1.f1647b = r3
            C3.w<z3.F$c> r1 = r2.f31732m
            r1.a(r3)
            return
    }
}
