package J4;

/* JADX INFO: renamed from: J4.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1441o1 implements J4.B.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f8842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J4.B f8843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J4.w4 f8844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.C1004w<z3.F.c> f8845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J4.C1441o1.b f8846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J4.C1389e f8847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.Bundle f8848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K4.x f8850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public K4.C1624d f8851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8852k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public J4.C1441o1.d f8853m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public J4.C1441o1.d f8854n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8855o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public J4.C1441o1.c f8856p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f8857q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f8858r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8859s;

    /* JADX INFO: renamed from: J4.o1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends K4.C1624d.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J4.C1441o1 f8860c;

        public a(J4.C1441o1 r1) {
                r0 = this;
                r0.f8860c = r1
                r0.<init>()
                return
        }
    }

    /* JADX INFO: renamed from: J4.o1$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends K4.x.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Handler f8861d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ J4.C1441o1 f8862e;

        public b(J4.C1441o1 r2, android.os.Looper r3) {
                r1 = this;
                r1.f8862e = r2
                r1.<init>()
                android.os.Handler r2 = new android.os.Handler
                J4.p1 r0 = new J4.p1
                r0.<init>(r1)
                r2.<init>(r3, r0)
                r1.f8861d = r2
                return
        }

        @Override // K4.x.a
        public final void a(K4.x.d r12) {
                r11 = this;
                J4.o1 r0 = r11.f8862e
                J4.o1$d r1 = r0.f8854n
                J4.o1$d r2 = new J4.o1$d
                int r9 = r1.f8875g
                java.util.List<K4.A$g> r6 = r1.f8872d
                android.os.Bundle r10 = r1.f8876h
                K4.C r4 = r1.f8870b
                K4.z r5 = r1.f8871c
                java.lang.CharSequence r7 = r1.f8873e
                int r8 = r1.f8874f
                r3 = r12
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f8854n = r2
                r11.o()
                return
        }

        @Override // K4.x.a
        public final void b(boolean r5) {
                r4 = this;
                J4.o1 r4 = r4.f8862e
                J4.B r0 = r4.h()
                r0.getClass()
                android.os.Looper r1 = android.os.Looper.myLooper()
                android.os.Handler r2 = r0.f7998e
                android.os.Looper r2 = r2.getLooper()
                if (r1 != r2) goto L17
                r1 = 1
                goto L18
            L17:
                r1 = 0
            L18:
                F3.m.y(r1)
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                java.lang.String r2 = "androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED"
                r1.putBoolean(r2, r5)
                J4.B r4 = r4.h()
                J4.r4 r5 = new J4.r4
                java.lang.String r2 = "androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED"
                android.os.Bundle r3 = android.os.Bundle.EMPTY
                r5.<init>(r2, r3)
                J4.B$a r0 = r0.f7997d
                r0.i(r4, r5, r1)
                return
        }

        @Override // K4.x.a
        public final void c(android.os.Bundle r10) {
                r9 = this;
                if (r10 != 0) goto L7
                android.os.Bundle r10 = new android.os.Bundle
                r10.<init>()
            L7:
                r8 = r10
                J4.o1 r10 = r9.f8862e
                J4.o1$d r0 = r10.f8854n
                r1 = r0
                J4.o1$d r0 = new J4.o1$d
                int r6 = r1.f8874f
                java.util.List<K4.A$g> r4 = r1.f8872d
                java.lang.CharSequence r5 = r1.f8873e
                r2 = r1
                K4.x$d r1 = r2.f8869a
                r3 = r2
                K4.C r2 = r3.f8870b
                r7 = r3
                K4.z r3 = r7.f8871c
                int r7 = r7.f8875g
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                r10.f8854n = r0
                r0 = 1
                r10.f8855o = r0
                r9.o()
                return
        }

        @Override // K4.x.a
        public final void d(K4.z r12) {
                r11 = this;
                J4.o1 r0 = r11.f8862e
                J4.o1$d r1 = r0.f8854n
                J4.o1$d r2 = new J4.o1$d
                int r9 = r1.f8875g
                java.lang.CharSequence r7 = r1.f8873e
                int r8 = r1.f8874f
                K4.x$d r3 = r1.f8869a
                K4.C r4 = r1.f8870b
                java.util.List<K4.A$g> r6 = r1.f8872d
                android.os.Bundle r10 = r1.f8876h
                r5 = r12
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f8854n = r2
                r11.o()
                return
        }

        @Override // K4.x.a
        public final void e(K4.C r12) {
                r11 = this;
                J4.o1 r0 = r11.f8862e
                J4.o1$d r1 = r0.f8854n
                K4.C r4 = J4.C1441o1.f(r12)
                J4.o1$d r2 = new J4.o1$d
                int r9 = r1.f8875g
                java.lang.CharSequence r7 = r1.f8873e
                int r8 = r1.f8874f
                K4.x$d r3 = r1.f8869a
                K4.z r5 = r1.f8871c
                java.util.List<K4.A$g> r6 = r1.f8872d
                android.os.Bundle r10 = r1.f8876h
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f8854n = r2
                r11.o()
                return
        }

        @Override // K4.x.a
        public final void f(java.util.ArrayList r12) {
                r11 = this;
                J4.o1 r0 = r11.f8862e
                J4.o1$d r1 = r0.f8854n
                java.util.List r6 = J4.C1441o1.e(r12)
                J4.o1$d r2 = new J4.o1$d
                int r9 = r1.f8875g
                K4.z r5 = r1.f8871c
                android.os.Bundle r10 = r1.f8876h
                K4.x$d r3 = r1.f8869a
                K4.C r4 = r1.f8870b
                java.lang.CharSequence r7 = r1.f8873e
                int r8 = r1.f8874f
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f8854n = r2
                r11.o()
                return
        }

        @Override // K4.x.a
        public final void g(java.lang.CharSequence r12) {
                r11 = this;
                J4.o1 r0 = r11.f8862e
                J4.o1$d r1 = r0.f8854n
                J4.o1$d r2 = new J4.o1$d
                int r9 = r1.f8875g
                java.util.List<K4.A$g> r6 = r1.f8872d
                int r8 = r1.f8874f
                K4.x$d r3 = r1.f8869a
                K4.C r4 = r1.f8870b
                K4.z r5 = r1.f8871c
                android.os.Bundle r10 = r1.f8876h
                r7 = r12
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f8854n = r2
                r11.o()
                return
        }

        @Override // K4.x.a
        public final void h(int r12) {
                r11 = this;
                J4.o1 r0 = r11.f8862e
                J4.o1$d r1 = r0.f8854n
                J4.o1$d r2 = new J4.o1$d
                int r9 = r1.f8875g
                java.util.List<K4.A$g> r6 = r1.f8872d
                java.lang.CharSequence r7 = r1.f8873e
                K4.x$d r3 = r1.f8869a
                K4.C r4 = r1.f8870b
                K4.z r5 = r1.f8871c
                android.os.Bundle r10 = r1.f8876h
                r8 = r12
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f8854n = r2
                r11.o()
                return
        }

        @Override // K4.x.a
        public final void i() {
                r0 = this;
                J4.o1 r0 = r0.f8862e
                J4.B r0 = r0.h()
                r0.release()
                return
        }

        @Override // K4.x.a
        public final void j(java.lang.String r4, android.os.Bundle r5) {
                r3 = this;
                if (r4 != 0) goto L3
                return
            L3:
                if (r5 != 0) goto L7
                android.os.Bundle r5 = android.os.Bundle.EMPTY
            L7:
                J4.o1 r3 = r3.f8862e
                J4.B r0 = r3.h()
                r0.getClass()
                android.os.Looper r1 = android.os.Looper.myLooper()
                android.os.Handler r2 = r0.f7998e
                android.os.Looper r2 = r2.getLooper()
                if (r1 != r2) goto L1e
                r1 = 1
                goto L1f
            L1e:
                r1 = 0
            L1f:
                F3.m.y(r1)
                J4.B r3 = r3.h()
                J4.r4 r1 = new J4.r4
                r1.<init>(r4, r5)
                J4.B$a r4 = r0.f7997d
                r4.i(r3, r1, r5)
                return
        }

        @Override // K4.x.a
        public final void k() {
                r12 = this;
                J4.o1 r1 = r12.f8862e
                boolean r0 = r1.l
                if (r0 != 0) goto La
                r1.s0()
                return
            La:
                J4.o1$d r2 = r1.f8854n
                K4.x r0 = r1.f8850i
                K4.C r0 = r0.c()
                K4.C r5 = J4.C1441o1.f(r0)
                K4.x r0 = r1.f8850i
                K4.x$c r0 = r0.f10650a
                K4.A$h r0 = r0.f10663e
                K4.b r0 = r0.a()
                r3 = -1
                if (r0 == 0) goto L2f
                int r0 = r0.getRepeatMode()     // Catch: java.lang.Throwable -> L29
                r9 = r0
                goto L30
            L29:
                r0 = move-exception
                java.lang.String r4 = "Dead object in getRepeatMode."
                C3.C1005x.e(r4, r0)
            L2f:
                r9 = r3
            L30:
                K4.x r0 = r1.f8850i
                K4.x$c r0 = r0.f10650a
                K4.A$h r0 = r0.f10663e
                K4.b r0 = r0.a()
                if (r0 == 0) goto L40
                int r3 = r0.getShuffleMode()     // Catch: java.lang.Throwable -> L42
            L40:
                r10 = r3
                goto L49
            L42:
                r0 = move-exception
                java.lang.String r4 = "Dead object in getShuffleMode."
                C3.C1005x.e(r4, r0)
                goto L40
            L49:
                J4.o1$d r3 = new J4.o1$d
                java.lang.CharSequence r8 = r2.f8873e
                K4.x$d r4 = r2.f8869a
                android.os.Bundle r11 = r2.f8876h
                K4.z r6 = r2.f8871c
                java.util.List<K4.A$g> r7 = r2.f8872d
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                r1.f8854n = r3
                K4.x r0 = r1.f8850i
                K4.x$c r0 = r0.f10650a
                K4.A$h r0 = r0.f10663e
                K4.b r0 = r0.a()
                r2 = 0
                if (r0 == 0) goto L72
                boolean r0 = r0.r()     // Catch: java.lang.Throwable -> L6c
                goto L73
            L6c:
                r0 = move-exception
                java.lang.String r3 = "Dead object in isCaptioningEnabled."
                C3.C1005x.e(r3, r0)
            L72:
                r0 = r2
            L73:
                r12.b(r0)
                android.os.Handler r12 = r12.f8861d
                r0 = 1
                r12.removeMessages(r0)
                J4.o1$d r12 = r1.f8854n
                r1.i(r2, r12)
                return
        }

        @Override // K4.x.a
        public final void l(int r12) {
                r11 = this;
                J4.o1 r0 = r11.f8862e
                J4.o1$d r1 = r0.f8854n
                J4.o1$d r2 = new J4.o1$d
                int r8 = r1.f8874f
                java.util.List<K4.A$g> r6 = r1.f8872d
                java.lang.CharSequence r7 = r1.f8873e
                K4.x$d r3 = r1.f8869a
                K4.C r4 = r1.f8870b
                K4.z r5 = r1.f8871c
                android.os.Bundle r10 = r1.f8876h
                r9 = r12
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f8854n = r2
                r11.o()
                return
        }

        public final void o() {
                r4 = this;
                android.os.Handler r0 = r4.f8861d
                r1 = 1
                boolean r2 = r0.hasMessages(r1)
                if (r2 == 0) goto La
                return
            La:
                J4.o1 r4 = r4.f8862e
                long r2 = r4.f8849h
                r0.sendEmptyMessageDelayed(r1, r2)
                return
        }
    }

    /* JADX INFO: renamed from: J4.o1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J4.m4 f8863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J4.s4 f8864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z3.F.a f8865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uf.E<J4.C1394f> f8866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.os.Bundle f8867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final J4.t4 f8868f;

        public c() {
                r2 = this;
                r2.<init>()
                J4.m4 r0 = J4.m4.f8755H
                J4.o4 r1 = J4.o4.f8900g
                J4.m4 r0 = r0.l(r1)
                r2.f8863a = r0
                J4.s4 r0 = J4.s4.f9000b
                r2.f8864b = r0
                z3.F$a r0 = z3.F.a.f86457b
                r2.f8865c = r0
                Uf.l0 r0 = Uf.l0.f22820e
                r2.f8866d = r0
                android.os.Bundle r0 = android.os.Bundle.EMPTY
                r2.f8867e = r0
                r0 = 0
                r2.f8868f = r0
                return
        }

        public c(J4.m4 r1, J4.s4 r2, z3.F.a r3, Uf.E<J4.C1394f> r4, android.os.Bundle r5, J4.t4 r6) {
                r0 = this;
                r0.<init>()
                r0.f8863a = r1
                r0.f8864b = r2
                r0.f8865c = r3
                r0.f8866d = r4
                if (r5 != 0) goto Lf
                android.os.Bundle r5 = android.os.Bundle.EMPTY
            Lf:
                r0.f8867e = r5
                r0.f8868f = r6
                return
        }
    }

    /* JADX INFO: renamed from: J4.o1$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.x.d f8869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.C f8870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K4.z f8871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<K4.A.g> f8872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.CharSequence f8873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f8874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f8875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final android.os.Bundle f8876h;

        public d() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.f8869a = r0
                r2.f8870b = r0
                r2.f8871c = r0
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r2.f8872d = r1
                r2.f8873e = r0
                r0 = 0
                r2.f8874f = r0
                r2.f8875g = r0
                android.os.Bundle r0 = android.os.Bundle.EMPTY
                r2.f8876h = r0
                return
        }

        public d(K4.x.d r1, K4.C r2, K4.z r3, java.util.List<K4.A.g> r4, java.lang.CharSequence r5, int r6, int r7, android.os.Bundle r8) {
                r0 = this;
                r0.<init>()
                r0.f8869a = r1
                r0.f8870b = r2
                r0.f8871c = r3
                r4.getClass()
                java.util.List r4 = (java.util.List) r4
                r0.f8872d = r4
                r0.f8873e = r5
                r0.f8874f = r6
                r0.f8875g = r7
                if (r8 == 0) goto L19
                goto L1b
            L19:
                android.os.Bundle r8 = android.os.Bundle.EMPTY
            L1b:
                r0.f8876h = r8
                return
        }
    }

    public C1441o1(android.content.Context r5, J4.B r6, J4.w4 r7, android.os.Bundle r8, android.os.Looper r9, J4.C1389e r10) {
            r4 = this;
            r4.<init>()
            J4.o1$d r0 = new J4.o1$d
            r0.<init>()
            r4.f8853m = r0
            J4.o1$d r0 = new J4.o1$d
            r0.<init>()
            r4.f8854n = r0
            J4.o1$c r0 = new J4.o1$c
            r0.<init>()
            r4.f8856p = r0
            C3.w r0 = new C3.w
            C3.Q r1 = C3.InterfaceC0992j.f1768a
            C2.e r2 = new C2.e
            r3 = 2
            r2.<init>(r4, r3)
            r0.<init>(r9, r1, r2)
            r4.f8845d = r0
            r4.f8842a = r5
            r4.f8843b = r6
            J4.o1$b r5 = new J4.o1$b
            r5.<init>(r4, r9)
            r4.f8846e = r5
            r4.f8844c = r7
            r4.f8848g = r8
            r4.f8847f = r10
            r5 = 100
            r4.f8849h = r5
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f8857q = r5
            r4.f8858r = r5
            Uf.l0 r4 = Uf.l0.f22820e
            return
    }

    public static boolean d(J4.C1441o1.c r3) {
            J4.m4 r0 = r3.f8863a
            int r1 = r0.f8790A
            r2 = 1
            if (r1 == r2) goto L1f
            z3.M r0 = r0.f8806j
            boolean r0 = r0.p()
            if (r0 != 0) goto L1f
            z3.F$a r0 = r3.f8865c
            r1 = 2
            boolean r0 = r0.a(r1)
            if (r0 != 0) goto L1e
            J4.m4 r3 = r3.f8863a
            boolean r3 = r3.f8817v
            if (r3 == 0) goto L1f
        L1e:
            return r2
        L1f:
            r3 = 0
            return r3
    }

    public static java.util.List e(java.util.ArrayList r2) {
            if (r2 != 0) goto L5
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        L5:
            K4.g$b r0 = J4.k4.f8686a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r2.next()
            if (r1 == 0) goto L10
            r0.add(r1)
            goto L10
        L20:
            return r0
    }

    public static K4.C f(K4.C r19) {
            r0 = r19
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            r1 = 0
            float r2 = r0.f10510d
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 > 0) goto L3c
            java.lang.String r1 = "Adjusting playback speed to 1.0f because negative playback speed isn't supported."
            C3.C1005x.g(r1)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.AbstractCollection r1 = r0.f10515j
            if (r1 == 0) goto L1e
            r15.addAll(r1)
        L1e:
            K4.C r2 = new K4.C
            long r3 = r0.f10516k
            android.os.Bundle r1 = r0.l
            r16 = r3
            int r3 = r0.f10507a
            long r4 = r0.f10508b
            long r6 = r0.f10509c
            r8 = 1065353216(0x3f800000, float:1.0)
            long r9 = r0.f10511e
            int r11 = r0.f10512f
            java.lang.CharSequence r12 = r0.f10513g
            long r13 = r0.f10514h
            r18 = r1
            r2.<init>(r3, r4, r6, r8, r9, r11, r12, r13, r15, r16, r18)
            return r2
        L3c:
            return r0
    }

    public static z3.F.d g(int r12, p509z3.C7059w r13, long r14, boolean r16) {
            z3.F$d r0 = new z3.F$d
            r1 = -1
            r2 = 0
            if (r16 == 0) goto L8
            r10 = r2
            goto L9
        L8:
            r10 = r1
        L9:
            if (r16 == 0) goto Ld
            r11 = r2
            goto Le
        Ld:
            r11 = r1
        Le:
            r1 = 0
            r4 = 0
            r5 = r12
            r8 = r14
            r2 = r12
            r3 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11)
            return r0
    }

    @Override // J4.B.b
    public final p509z3.Q A() {
            r0 = this;
            z3.Q r0 = p509z3.Q.f86674b
            return r0
    }

    @Override // J4.B.b
    public final boolean B() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }

    @Override // J4.B.b
    public final B3.c C() {
            r0 = this;
            java.lang.String r0 = "Session doesn't support getting Cue"
            C3.C1005x.g(r0)
            B3.c r0 = B3.c.f869d
            return r0
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void D(boolean r2) {
            r1 = this;
            r0 = 1
            r1.o(r0, r2)
            return
    }

    @Override // J4.B.b
    public final void E(p509z3.y r1) {
            r0 = this;
            java.lang.String r0 = "Session doesn't support setting playlist metadata"
            C3.C1005x.g(r0)
            return
    }

    @Override // J4.B.b
    public final void F() {
            r0 = this;
            java.lang.String r0 = "Session doesn't support muting the player"
            C3.C1005x.g(r0)
            return
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void G() {
            r1 = this;
            r0 = 1
            r1.q(r0)
            return
    }

    @Override // J4.B.b
    public final p509z3.P H() {
            r0 = this;
            z3.P r0 = p509z3.P.f86559J
            return r0
    }

    @Override // J4.B.b
    public final void I() {
            r0 = this;
            K4.x r0 = r0.f8850i
            K4.x$h r0 = r0.d()
            android.media.session.MediaController$TransportControls r0 = r0.f10671a
            r0.skipToNext()
            return
    }

    @Override // J4.B.b
    public final int J() {
            r3 = this;
            J4.o1$c r0 = r3.f8856p
            J4.m4 r0 = r0.f8863a
            z3.o r1 = r0.f8814s
            int r1 = r1.f86812a
            r2 = 1
            if (r1 != r2) goto Le
            int r3 = r0.f8815t
            return r3
        Le:
            K4.x r3 = r3.f8850i
            r0 = 0
            if (r3 == 0) goto L1f
            K4.x$d r3 = r3.b()
            Uf.L<java.lang.String> r1 = J4.C1463t.f9003a
            if (r3 != 0) goto L1c
            return r0
        L1c:
            int r3 = r3.f10669e
            return r3
        L1f:
            return r0
    }

    @Override // J4.B.b
    public final long K() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // J4.B.b
    public final z3.F.a L() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            z3.F$a r0 = r0.f8865c
            return r0
    }

    @Override // J4.B.b
    public final void M(p509z3.P r1) {
            r0 = this;
            return
    }

    @Override // J4.B.b
    public final long N() {
            r2 = this;
            J4.o1$c r2 = r2.f8856p
            J4.m4 r2 = r2.f8863a
            long r0 = r2.f8794E
            return r0
    }

    @Override // J4.B.b
    public final p509z3.W O() {
            r0 = this;
            java.lang.String r0 = "Session doesn't support getting VideoSize"
            C3.C1005x.g(r0)
            z3.W r0 = p509z3.W.f86688d
            return r0
    }

    @Override // J4.B.b
    public final void P(p509z3.C7059w r2, int r3) {
            r1 = this;
            int r0 = r3 + 1
            Uf.l0 r2 = Uf.E.E(r2)
            r1.s(r3, r0, r2)
            return
    }

    @Override // J4.B.b
    public final p509z3.C7052o Q() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            z3.o r0 = r0.f8814s
            return r0
    }

    @Override // J4.B.b
    public final void R(int r9, int r10) {
            r8 = this;
            z3.o r0 = r8.Q()
            int r1 = r0.f86813b
            if (r1 > r9) goto L2e
            int r0 = r0.f86814c
            if (r0 == 0) goto Le
            if (r9 > r0) goto L2e
        Le:
            boolean r0 = r8.d0()
            J4.o1$c r1 = new J4.o1$c
            J4.o1$c r2 = r8.f8856p
            J4.m4 r2 = r2.f8863a
            J4.m4 r2 = r2.c(r9, r0)
            J4.o1$c r0 = r8.f8856p
            J4.s4 r3 = r0.f8864b
            android.os.Bundle r6 = r0.f8867e
            r7 = 0
            z3.F$a r4 = r0.f8865c
            Uf.E<J4.f> r5 = r0.f8866d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = 0
            r8.v0(r1, r0, r0)
        L2e:
            K4.x r8 = r8.f8850i
            K4.x$c r8 = r8.f10650a
            android.media.session.MediaController r8 = r8.f10659a
            r8.setVolumeTo(r9, r10)
            return
    }

    @Override // J4.B.b
    public final void S(p509z3.C7059w r1) {
            r0 = this;
            r0.r(r1)
            return
    }

    @Override // J4.B.b
    public final void T(java.util.List<p509z3.C7059w> r26, int r27, long r28) {
            r25 = this;
            r0 = r25
            boolean r1 = r26.isEmpty()
            if (r1 == 0) goto Lc
            r0.l()
            return
        Lc:
            J4.o4 r1 = J4.o4.f8900g
            r2 = 0
            r3 = r26
            J4.o4 r1 = r1.q(r2, r3)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r28 > r4 ? 1 : (r28 == r4 ? 0 : -1))
            if (r4 != 0) goto L21
            r4 = 0
            goto L23
        L21:
            r4 = r28
        L23:
            J4.o1$c r6 = r0.f8856p
            J4.m4 r6 = r6.f8863a
            java.lang.Object r3 = r26.get(r27)
            z3.w r3 = (p509z3.C7059w) r3
            r7 = r27
            z3.F$d r8 = g(r7, r3, r4, r2)
            J4.u4 r7 = new J4.u4
            long r10 = android.os.SystemClock.elapsedRealtime()
            r19 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 0
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            r16 = 0
            r17 = 0
            r21 = r12
            r23 = r14
            r7.<init>(r8, r9, r10, r12, r14, r16, r17, r19, r21, r23)
            J4.m4 r9 = r6.n(r1, r7, r2)
            J4.o1$c r8 = new J4.o1$c
            J4.o1$c r1 = r0.f8856p
            J4.s4 r10 = r1.f8864b
            android.os.Bundle r13 = r1.f8867e
            r14 = 0
            z3.F$a r11 = r1.f8865c
            Uf.E<J4.f> r12 = r1.f8866d
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r1 = 0
            r0.v0(r8, r1, r1)
            J4.o1$c r1 = r0.f8856p
            boolean r1 = d(r1)
            if (r1 == 0) goto L74
            r0.r0()
        L74:
            return
    }

    @Override // J4.B.b
    public final long U() {
            r2 = this;
            J4.o1$c r2 = r2.f8856p
            J4.m4 r2 = r2.f8863a
            long r0 = r2.f8793D
            return r0
    }

    @Override // J4.B.b
    public final void V(int r11, java.util.List<p509z3.C7059w> r12) {
            r10 = this;
            r0 = 0
            if (r11 < 0) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            F3.m.n(r1)
            boolean r1 = r12.isEmpty()
            if (r1 == 0) goto L10
            goto L66
        L10:
            J4.o1$c r1 = r10.f8856p
            J4.m4 r1 = r1.f8863a
            z3.M r1 = r1.f8806j
            J4.o4 r1 = (J4.o4) r1
            boolean r2 = r1.p()
            if (r2 == 0) goto L27
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10.T(r12, r0, r1)
            return
        L27:
            z3.M r0 = r10.getCurrentTimeline()
            int r0 = r0.o()
            int r11 = java.lang.Math.min(r11, r0)
            J4.o4 r0 = r1.q(r11, r12)
            int r1 = r10.Z()
            int r2 = r12.size()
            if (r1 >= r11) goto L42
            goto L43
        L42:
            int r1 = r1 + r2
        L43:
            J4.o1$c r2 = r10.f8856p
            J4.m4 r2 = r2.f8863a
            J4.m4 r4 = r2.m(r0, r1)
            J4.o1$c r3 = new J4.o1$c
            J4.o1$c r0 = r10.f8856p
            J4.s4 r5 = r0.f8864b
            android.os.Bundle r8 = r0.f8867e
            r9 = 0
            z3.F$a r6 = r0.f8865c
            Uf.E<J4.f> r7 = r0.f8866d
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r0 = 0
            r10.v0(r3, r0, r0)
            boolean r0 = r10.f8859s
            if (r0 == 0) goto L66
            r10.c(r11, r12)
        L66:
            return
    }

    @Override // J4.B.b
    public final void W(p509z3.C7059w r2, long r3) {
            r1 = this;
            Uf.l0 r2 = Uf.E.E(r2)
            r0 = 0
            r1.T(r2, r0, r3)
            return
    }

    @Override // J4.B.b
    public final p509z3.y X() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            z3.y r0 = r0.f8808m
            return r0
    }

    @Override // J4.B.b
    public final void Y(z3.F.c r1) {
            r0 = this;
            C3.w<z3.F$c> r0 = r0.f8845d
            r0.a(r1)
            return
    }

    @Override // J4.B.b
    public final int Z() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            J4.u4 r0 = r0.f8799c
            z3.F$d r0 = r0.f9050a
            int r0 = r0.f86470b
            return r0
    }

    @Override // J4.B.b
    public final p509z3.D a() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            z3.D r0 = r0.f8797a
            return r0
    }

    @Override // J4.B.b
    public final void a0(int r2, int r3) {
            r1 = this;
            int r0 = r2 + 1
            r1.b0(r2, r0, r3)
            return
    }

    @Override // J4.B.b
    public final void b(p509z3.E r9) {
            r8 = this;
            z3.E r0 = r8.getPlaybackParameters()
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L26
            J4.o1$c r1 = new J4.o1$c
            J4.o1$c r0 = r8.f8856p
            J4.m4 r0 = r0.f8863a
            J4.m4 r2 = r0.e(r9)
            J4.o1$c r0 = r8.f8856p
            J4.s4 r3 = r0.f8864b
            android.os.Bundle r6 = r0.f8867e
            r7 = 0
            z3.F$a r4 = r0.f8865c
            Uf.E<J4.f> r5 = r0.f8866d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = 0
            r8.v0(r1, r0, r0)
        L26:
            K4.x r8 = r8.f8850i
            K4.x$h r8 = r8.d()
            r0 = 0
            float r9 = r9.f86454a
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L39
            android.media.session.MediaController$TransportControls r8 = r8.f10671a
            r8.setPlaybackSpeed(r9)
            return
        L39:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "speed must not be zero"
            r8.<init>(r9)
            throw r8
    }

    @Override // J4.B.b
    public final void b0(int r12, int r13, int r14) {
            r11 = this;
            r0 = 0
            if (r12 < 0) goto L9
            if (r12 > r13) goto L9
            if (r14 < 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            F3.m.n(r1)
            J4.o1$c r1 = r11.f8856p
            J4.m4 r1 = r1.f8863a
            z3.M r1 = r1.f8806j
            J4.o4 r1 = (J4.o4) r1
            int r2 = r1.o()
            int r13 = java.lang.Math.min(r13, r2)
            int r3 = r13 - r12
            int r4 = r2 - r3
            int r5 = r4 + (-1)
            int r14 = java.lang.Math.min(r14, r4)
            if (r12 >= r2) goto Ld2
            if (r12 == r13) goto Ld2
            if (r12 != r14) goto L2f
            goto Ld2
        L2f:
            int r2 = r11.Z()
            r4 = -1
            if (r2 >= r12) goto L37
            goto L3c
        L37:
            if (r2 >= r13) goto L3b
            r2 = r4
            goto L3c
        L3b:
            int r2 = r2 - r3
        L3c:
            if (r2 != r4) goto L58
            int r2 = C3.d0.j(r12, r0, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Currently playing item will be removed and added back to mimic move. Assumes item at "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = " would be the new current item"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            C3.C1005x.g(r4)
        L58:
            if (r2 >= r14) goto L5b
            goto L5c
        L5b:
            int r2 = r2 + r3
        L5c:
            java.util.ArrayList r4 = new java.util.ArrayList
            Uf.E<J4.o4$a> r5 = r1.f8902e
            r4.<init>(r5)
            C3.d0.M(r12, r13, r14, r4)
            J4.o4 r13 = new J4.o4
            Uf.E r4 = Uf.E.y(r4)
            J4.o4$a r1 = r1.f8903f
            r13.<init>(r4, r1)
            J4.o1$c r1 = r11.f8856p
            J4.m4 r1 = r1.f8863a
            J4.m4 r5 = r1.m(r13, r2)
            J4.o1$c r4 = new J4.o1$c
            J4.o1$c r13 = r11.f8856p
            J4.s4 r6 = r13.f8864b
            android.os.Bundle r9 = r13.f8867e
            r10 = 0
            z3.F$a r7 = r13.f8865c
            Uf.E<J4.f> r8 = r13.f8866d
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r13 = 0
            r11.v0(r4, r13, r13)
            boolean r13 = r11.f8859s
            if (r13 == 0) goto Ld2
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r1 = r0
        L97:
            if (r1 >= r3) goto Lba
            J4.o1$d r2 = r11.f8853m
            java.util.List<K4.A$g> r2 = r2.f8872d
            java.lang.Object r2 = r2.get(r12)
            K4.A$g r2 = (K4.A.g) r2
            r13.add(r2)
            K4.x r2 = r11.f8850i
            J4.o1$d r4 = r11.f8853m
            java.util.List<K4.A$g> r4 = r4.f8872d
            java.lang.Object r4 = r4.get(r12)
            K4.A$g r4 = (K4.A.g) r4
            K4.y r4 = r4.f10491a
            r2.e(r4)
            int r1 = r1 + 1
            goto L97
        Lba:
            int r12 = r13.size()
            if (r0 >= r12) goto Ld2
            java.lang.Object r12 = r13.get(r0)
            K4.A$g r12 = (K4.A.g) r12
            K4.x r1 = r11.f8850i
            K4.y r12 = r12.f10491a
            int r2 = r0 + r14
            r1.a(r12, r2)
            int r0 = r0 + 1
            goto Lba
        Ld2:
            return
    }

    public final void c(int r8, java.util.List r9) {
            r7 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r6 = 0
            r2.<init>(r6)
            J4.l1 r0 = new J4.l1
            r1 = r7
            r5 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
        L13:
            int r7 = r3.size()
            if (r6 >= r7) goto L4a
            java.lang.Object r7 = r3.get(r6)
            z3.w r7 = (p509z3.C7059w) r7
            z3.y r7 = r7.f86992d
            byte[] r7 = r7.f87179k
            if (r7 != 0) goto L2d
            r7 = 0
            r4.add(r7)
            r0.run()
            goto L47
        L2d:
            J4.e r8 = r1.f8847f
            Zf.q r7 = r8.c(r7)
            r4.add(r7)
            J4.B r8 = r1.h()
            android.os.Handler r8 = r8.f7998e
            java.util.Objects.requireNonNull(r8)
            K3.A r9 = new K3.A
            r9.<init>(r8)
            r7.o(r0, r9)
        L47:
            int r6 = r6 + 1
            goto L13
        L4a:
            return
    }

    @Override // J4.B.b
    public final void c0(java.util.List<p509z3.C7059w> r2) {
            r1 = this;
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.V(r0, r2)
            return
    }

    @Override // J4.B.b
    public final boolean d0() {
            r3 = this;
            J4.o1$c r0 = r3.f8856p
            J4.m4 r0 = r0.f8863a
            z3.o r1 = r0.f8814s
            int r1 = r1.f86812a
            r2 = 1
            if (r1 != r2) goto Le
            boolean r3 = r0.f8816u
            return r3
        Le:
            K4.x r3 = r3.f8850i
            if (r3 == 0) goto L20
            K4.x$d r3 = r3.b()
            Uf.L<java.lang.String> r0 = J4.C1463t.f9003a
            if (r3 != 0) goto L1b
            goto L20
        L1b:
            int r3 = r3.f10669e
            if (r3 != 0) goto L20
            return r2
        L20:
            r3 = 0
            return r3
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void e0(int r2) {
            r1 = this;
            r0 = 1
            r1.R(r2, r0)
            return
    }

    @Override // J4.B.b
    public final void f0(J4.i4.g r1) {
            r0 = this;
            java.lang.String r0 = "Session doesn't support setting SurfaceHolder"
            C3.C1005x.g(r0)
            return
    }

    @Override // J4.B.b
    public final void g0() {
            r0 = this;
            K4.x r0 = r0.f8850i
            K4.x$h r0 = r0.d()
            android.media.session.MediaController$TransportControls r0 = r0.f10671a
            r0.fastForward()
            return
    }

    @Override // J4.B.b
    public final p509z3.C7043f getAudioAttributes() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            z3.f r0 = r0.f8812q
            return r0
    }

    @Override // J4.B.b
    public final int getBufferedPercentage() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            J4.u4 r0 = r0.f8799c
            int r0 = r0.f9055f
            return r0
    }

    @Override // J4.B.b
    public final long getBufferedPosition() {
            r2 = this;
            J4.o1$c r2 = r2.f8856p
            J4.m4 r2 = r2.f8863a
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9054e
            return r0
    }

    @Override // J4.B.b
    public final long getContentBufferedPosition() {
            r2 = this;
            long r0 = r2.getBufferedPosition()
            return r0
    }

    @Override // J4.B.b
    public final long getContentDuration() {
            r2 = this;
            long r0 = r2.getDuration()
            return r0
    }

    @Override // J4.B.b
    public final long getContentPosition() {
            r2 = this;
            long r0 = r2.getCurrentPosition()
            return r0
    }

    @Override // J4.B.b
    public final int getCurrentAdGroupIndex() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // J4.B.b
    public final int getCurrentAdIndexInAdGroup() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // J4.B.b
    public final int getCurrentPeriodIndex() {
            r0 = this;
            int r0 = r0.Z()
            return r0
    }

    @Override // J4.B.b
    public final long getCurrentPosition() {
            r8 = this;
            J4.o1$c r0 = r8.f8856p
            J4.m4 r1 = r0.f8863a
            long r2 = r8.f8857q
            long r4 = r8.f8858r
            J4.B r0 = r8.h()
            long r6 = r0.f7999f
            long r0 = J4.k4.c(r1, r2, r4, r6)
            r8.f8857q = r0
            return r0
    }

    @Override // J4.B.b
    public final p509z3.M getCurrentTimeline() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            z3.M r0 = r0.f8806j
            return r0
    }

    @Override // J4.B.b
    public final long getDuration() {
            r2 = this;
            J4.o1$c r2 = r2.f8856p
            J4.m4 r2 = r2.f8863a
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9053d
            return r0
    }

    @Override // J4.B.b
    public final boolean getPlayWhenReady() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            boolean r0 = r0.f8817v
            return r0
    }

    @Override // J4.B.b
    public final p509z3.E getPlaybackParameters() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            z3.E r0 = r0.f8803g
            return r0
    }

    @Override // J4.B.b
    public final int getPlaybackState() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            int r0 = r0.f8790A
            return r0
    }

    @Override // J4.B.b
    public final int getPlaybackSuppressionReason() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // J4.B.b
    public final int getRepeatMode() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            int r0 = r0.f8804h
            return r0
    }

    @Override // J4.B.b
    public final boolean getShuffleModeEnabled() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            boolean r0 = r0.f8805i
            return r0
    }

    @Override // J4.B.b
    public final long getTotalBufferedDuration() {
            r2 = this;
            J4.o1$c r2 = r2.f8856p
            J4.m4 r2 = r2.f8863a
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9056g
            return r0
    }

    @Override // J4.B.b
    public final float getVolume() {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
    }

    public J4.B h() {
            r0 = this;
            J4.B r0 = r0.f8843b
            return r0
    }

    @Override // J4.B.b
    public final void h0() {
            r0 = this;
            K4.x r0 = r0.f8850i
            K4.x$h r0 = r0.d()
            android.media.session.MediaController$TransportControls r0 = r0.f10671a
            r0.rewind()
            return
    }

    public final void i(boolean r76, J4.C1441o1.d r77) {
            r75 = this;
            r0 = r75
            r2 = r77
            boolean r3 = r0.f8852k
            if (r3 != 0) goto L853
            boolean r3 = r0.l
            if (r3 != 0) goto Le
            goto L853
        Le:
            J4.o1$d r3 = r0.f8853m
            J4.o1$c r4 = r0.f8856p
            K4.x r5 = r0.f8850i
            K4.x$c r5 = r5.f10650a
            android.media.session.MediaController r5 = r5.f10659a
            java.lang.String r5 = r5.getPackageName()
            K4.x r6 = r0.f8850i
            K4.x$c r6 = r6.f10650a
            android.media.session.MediaController r6 = r6.f10659a
            long r9 = r6.getFlags()
            K4.x r6 = r0.f8850i
            K4.x$c r6 = r6.f10650a
            K4.A$h r6 = r6.f10663e
            K4.b r6 = r6.a()
            if (r6 == 0) goto L34
            r6 = 1
            goto L35
        L34:
            r6 = 0
        L35:
            K4.x r11 = r0.f8850i
            K4.x$c r11 = r11.f10650a
            android.media.session.MediaController r11 = r11.f10659a
            int r11 = r11.getRatingType()
            J4.B r12 = r0.h()
            long r12 = r12.f7999f
            boolean r14 = r0.f8855o
            K4.z r15 = r3.f8871c
            if (r15 == 0) goto L6f
            K4.z r1 = r2.f8871c
            if (r1 == 0) goto L6f
            r17 = 1
            byte[] r8 = r15.f10686c
            if (r8 != 0) goto L56
            goto L71
        L56:
            android.graphics.Bitmap r8 = r1.b()
            if (r8 != 0) goto L5d
            goto L71
        L5d:
            android.graphics.Bitmap r7 = r15.b()
            if (r7 == 0) goto L71
            boolean r7 = r8.sameAs(r7)
            if (r7 != 0) goto L6a
            goto L71
        L6a:
            byte[] r7 = r15.f10686c
            r1.f10686c = r7
            goto L71
        L6f:
            r17 = 1
        L71:
            java.util.List<K4.A$g> r1 = r2.f8872d
            java.util.List<K4.A$g> r7 = r3.f8872d
            if (r7 == r1) goto Lf3
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r19 = r6
            r15 = 0
        L7f:
            int r6 = r7.size()
            if (r15 >= r6) goto La1
            java.lang.Object r6 = r7.get(r15)
            K4.A$g r6 = (K4.A.g) r6
            r20 = r9
            K4.y r9 = r6.f10491a
            android.graphics.Bitmap r9 = r9.f10676e
            if (r9 == 0) goto L9c
            long r9 = r6.f10492b
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            r8.put(r9, r6)
        L9c:
            int r15 = r15 + 1
            r9 = r20
            goto L7f
        La1:
            r20 = r9
            r6 = 0
        La4:
            int r9 = r1.size()
            if (r6 >= r9) goto Lf1
            java.lang.Object r9 = r1.get(r6)
            K4.A$g r9 = (K4.A.g) r9
            K4.y r10 = r9.f10491a
            android.graphics.Bitmap r10 = r10.f10676e
            if (r10 == 0) goto Lea
            r10 = r14
            long r14 = r9.f10492b
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            java.lang.Object r14 = r8.get(r14)
            K4.A$g r14 = (K4.A.g) r14
            if (r14 == 0) goto Le7
            K4.y r9 = r9.f10491a
            r9.getClass()
            K4.y r14 = r14.f10491a
            byte[] r15 = r14.f10677f
            if (r15 == 0) goto Le7
            android.graphics.Bitmap r15 = r9.f10676e
            if (r15 == 0) goto Le7
            r22 = r6
            android.graphics.Bitmap r6 = r14.f10676e
            if (r6 != 0) goto Ldb
            goto Led
        Ldb:
            boolean r6 = r15.sameAs(r6)
            if (r6 != 0) goto Le2
            goto Led
        Le2:
            byte[] r6 = r14.f10677f
            r9.f10677f = r6
            goto Led
        Le7:
            r22 = r6
            goto Led
        Lea:
            r22 = r6
            r10 = r14
        Led:
            int r6 = r22 + 1
            r14 = r10
            goto La4
        Lf1:
            r10 = r14
            goto Lf8
        Lf3:
            r19 = r6
            r20 = r9
            goto Lf1
        Lf8:
            if (r7 == r1) goto Lfd
            r6 = r17
            goto Lfe
        Lfd:
            r6 = 0
        Lfe:
            r7 = 0
            if (r6 == 0) goto L13d
            J4.o4 r8 = J4.o4.f8900g
            Uf.E$a r8 = new Uf.E$a
            r8.<init>()
            r9 = 0
        L109:
            int r14 = r1.size()
            if (r9 >= r14) goto L133
            java.lang.Object r14 = r1.get(r9)
            K4.A$g r14 = (K4.A.g) r14
            Uf.L<java.lang.String> r15 = J4.C1463t.f9003a
            K4.y r15 = r14.f10491a
            z3.w r23 = J4.C1463t.j(r15)
            J4.o4$a r22 = new J4.o4$a
            r26 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r14 = r14.f10492b
            r24 = r14
            r22.<init>(r23, r24, r26)
            r14 = r22
            r8.c(r14)
            int r9 = r9 + 1
            goto L109
        L133:
            J4.o4 r9 = new J4.o4
            Uf.l0 r8 = r8.g()
            r9.<init>(r8, r7)
            goto L14c
        L13d:
            J4.m4 r8 = r4.f8863a
            z3.M r8 = r8.f8806j
            J4.o4 r8 = (J4.o4) r8
            J4.o4 r9 = new J4.o4
            Uf.E<J4.o4$a> r14 = r8.f8902e
            J4.o4$a r8 = r8.f8903f
            r9.<init>(r14, r8)
        L14c:
            K4.z r8 = r3.f8871c
            K4.z r14 = r2.f8871c
            if (r8 != r14) goto L157
            if (r76 == 0) goto L155
            goto L157
        L155:
            r8 = 0
            goto L159
        L157:
            r8 = r17
        L159:
            r22 = -1
            K4.C r15 = r3.f8870b
            r25 = r8
            if (r15 != 0) goto L166
            r7 = r22
        L163:
            r26 = r6
            goto L169
        L166:
            long r7 = r15.f10516k
            goto L163
        L169:
            K4.C r6 = r2.f8870b
            r27 = r7
            if (r6 != 0) goto L172
            r7 = r22
            goto L174
        L172:
            long r7 = r6.f10516k
        L174:
            int r27 = (r27 > r7 ? 1 : (r27 == r7 ? 0 : -1))
            if (r27 != 0) goto L17e
            if (r76 == 0) goto L17b
            goto L17e
        L17b:
            r27 = 0
            goto L180
        L17e:
            r27 = r17
        L180:
            long r32 = J4.C1463t.d(r14)
            if (r25 != 0) goto L18a
            if (r27 != 0) goto L18a
            if (r26 == 0) goto L18d
        L18a:
            r28 = r7
            goto L19b
        L18d:
            J4.m4 r1 = r4.f8863a
            J4.u4 r7 = r1.f8799c
            z3.F$d r7 = r7.f9050a
            int r7 = r7.f86470b
            z3.y r1 = r1.f8791B
            r62 = r1
            goto L2bf
        L19b:
            if (r1 == 0) goto L1bd
            int r8 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r8 != 0) goto L1a2
            goto L1bd
        L1a2:
            r8 = 0
        L1a3:
            int r7 = r1.size()
            if (r8 >= r7) goto L1bd
            java.lang.Object r7 = r1.get(r8)
            K4.A$g r7 = (K4.A.g) r7
            r23 = r8
            long r7 = r7.f10492b
            int r7 = (r7 > r28 ? 1 : (r7 == r28 ? 0 : -1))
            if (r7 != 0) goto L1ba
            r7 = r23
            goto L1be
        L1ba:
            int r8 = r23 + 1
            goto L1a3
        L1bd:
            r7 = -1
        L1be:
            if (r14 == 0) goto L1c3
            r8 = r17
            goto L1c4
        L1c3:
            r8 = 0
        L1c4:
            if (r8 == 0) goto L1cf
            if (r25 == 0) goto L1cf
            z3.y r1 = J4.C1463t.m(r14, r11)
            r23 = r8
            goto L1ee
        L1cf:
            if (r8 != 0) goto L1e8
            if (r27 == 0) goto L1e8
            r23 = r8
            r8 = -1
            if (r7 != r8) goto L1db
            z3.y r1 = p509z3.y.f87122L
            goto L1ee
        L1db:
            java.lang.Object r1 = r1.get(r7)
            K4.A$g r1 = (K4.A.g) r1
            K4.y r1 = r1.f10491a
            z3.y r1 = J4.C1463t.l(r1, r11)
            goto L1ee
        L1e8:
            r23 = r8
            J4.m4 r1 = r4.f8863a
            z3.y r1 = r1.f8791B
        L1ee:
            Uf.E<J4.o4$a> r8 = r9.f8902e
            r26 = r1
            r1 = -1
            if (r7 != r1) goto L233
            if (r25 == 0) goto L232
            if (r23 == 0) goto L229
            java.lang.String r1 = "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem."
            C3.C1005x.g(r1)
            android.os.Bundle r1 = r14.f10684a
            java.lang.String r7 = "android.media.metadata.MEDIA_ID"
            java.lang.CharSequence r1 = r1.getCharSequence(r7)
            if (r1 == 0) goto L20d
            java.lang.String r1 = r1.toString()
            goto L20e
        L20d:
            r1 = 0
        L20e:
            z3.w r29 = J4.C1463t.k(r1, r14, r11)
            J4.o4 r9 = new J4.o4
            J4.o4$a r28 = new J4.o4$a
            r30 = -1
            r28.<init>(r29, r30, r32)
            r1 = r28
            r9.<init>(r8, r1)
            int r1 = r9.o()
            int r1 = r1 + (-1)
            r7 = r1
            goto L2bb
        L229:
            J4.o4 r9 = new J4.o4
            r1 = 0
            r9.<init>(r8, r1)
        L22f:
            r7 = 0
            goto L2bb
        L232:
            r1 = -1
        L233:
            if (r7 == r1) goto L22f
            J4.o4 r9 = new J4.o4
            r1 = 0
            r9.<init>(r8, r1)
            if (r23 == 0) goto L2bb
            int r8 = r9.o()
            if (r7 < r8) goto L245
            r8 = r1
            goto L24b
        L245:
            J4.o4$a r8 = r9.s(r7)
            z3.w r8 = r8.f8904a
        L24b:
            r8.getClass()
            java.lang.String r8 = r8.f86989a
            z3.w r29 = J4.C1463t.k(r8, r14, r11)
            Uf.E<J4.o4$a> r8 = r9.f8902e
            int r11 = r8.size()
            J4.o4$a r9 = r9.f8903f
            if (r7 < r11) goto L269
            int r11 = r8.size()
            if (r7 != r11) goto L267
            if (r9 == 0) goto L267
            goto L269
        L267:
            r11 = 0
            goto L26b
        L269:
            r11 = r17
        L26b:
            F3.m.n(r11)
            int r11 = r8.size()
            if (r7 != r11) goto L283
            J4.o4 r9 = new J4.o4
            J4.o4$a r28 = new J4.o4$a
            r30 = -1
            r28.<init>(r29, r30, r32)
            r11 = r28
            r9.<init>(r8, r11)
            goto L2bb
        L283:
            java.lang.Object r11 = r8.get(r7)
            J4.o4$a r11 = (J4.o4.a) r11
            long r1 = r11.f8905b
            Uf.E$a r11 = new Uf.E$a
            r11.<init>()
            r30 = r1
            r1 = 0
            Uf.E r2 = r8.J(r1, r7)
            r11.e(r2)
            J4.o4$a r28 = new J4.o4$a
            r28.<init>(r29, r30, r32)
            r1 = r28
            r11.c(r1)
            int r1 = r7 + 1
            int r2 = r8.size()
            Uf.E r1 = r8.J(r1, r2)
            r11.e(r1)
            J4.o4 r1 = new J4.o4
            Uf.l0 r2 = r11.g()
            r1.<init>(r2, r9)
            r9 = r1
        L2bb:
            r2 = r77
            r62 = r26
        L2bf:
            K4.x$d r1 = r2.f8869a
            if (r1 == 0) goto L2c6
            int r8 = r1.f10667c
            goto L2c7
        L2c6:
            r8 = 0
        L2c7:
            z3.q$a r11 = new z3.q$a
            r11.<init>()
            r22 = 0
            r26 = r9
            r25 = r10
            if (r6 != 0) goto L2d7
            r9 = r22
            goto L2d9
        L2d7:
            long r9 = r6.f10511e
        L2d9:
            if (r6 != 0) goto L2e1
            r27 = r7
        L2dd:
            r28 = r12
            r7 = 0
            goto L2ed
        L2e1:
            r27 = r7
            int r7 = r6.f10507a
            switch(r7) {
                case 3: goto L2e9;
                case 4: goto L2e9;
                case 5: goto L2e9;
                case 6: goto L2e9;
                case 7: goto L2e8;
                case 8: goto L2e8;
                case 9: goto L2e9;
                case 10: goto L2e9;
                case 11: goto L2e9;
                default: goto L2e8;
            }
        L2e8:
            goto L2dd
        L2e9:
            r28 = r12
            r7 = r17
        L2ed:
            r12 = 4
            boolean r30 = J4.C1463t.y(r9, r12)
            if (r30 == 0) goto L2f7
            if (r7 == 0) goto L2fa
        L2f7:
            r30 = r12
            goto L2ff
        L2fa:
            r30 = r12
        L2fc:
            r7 = r17
            goto L312
        L2ff:
            r12 = 2
            boolean r12 = J4.C1463t.y(r9, r12)
            if (r12 == 0) goto L309
            if (r7 != 0) goto L2fc
        L309:
            r12 = 512(0x200, double:2.53E-321)
            boolean r7 = J4.C1463t.y(r9, r12)
            if (r7 == 0) goto L315
            goto L2fc
        L312:
            r11.a(r7)
        L315:
            r12 = 1024(0x400, double:5.06E-321)
            boolean r7 = J4.C1463t.y(r9, r12)
            if (r7 != 0) goto L32d
            r12 = 2048(0x800, double:1.012E-320)
            boolean r7 = J4.C1463t.y(r9, r12)
            if (r7 != 0) goto L32d
            r12 = 8192(0x2000, double:4.0474E-320)
            boolean r7 = J4.C1463t.y(r9, r12)
            if (r7 == 0) goto L332
        L32d:
            r7 = 31
            r11.a(r7)
        L332:
            r12 = 16384(0x4000, double:8.095E-320)
            boolean r7 = J4.C1463t.y(r9, r12)
            if (r7 != 0) goto L355
            r12 = 32768(0x8000, double:1.61895E-319)
            boolean r12 = J4.C1463t.y(r9, r12)
            if (r12 != 0) goto L355
            r12 = 65536(0x10000, double:3.2379E-319)
            boolean r12 = J4.C1463t.y(r9, r12)
            if (r12 != 0) goto L355
            r12 = 131072(0x20000, double:6.4758E-319)
            boolean r12 = J4.C1463t.y(r9, r12)
            if (r12 == 0) goto L359
        L355:
            r7 = 2
            r11.a(r7)
        L359:
            r12 = 8
            boolean r12 = J4.C1463t.y(r9, r12)
            if (r12 == 0) goto L366
            r12 = 11
            r11.a(r12)
        L366:
            r12 = 64
            boolean r12 = J4.C1463t.y(r9, r12)
            if (r12 == 0) goto L373
            r12 = 12
            r11.a(r12)
        L373:
            r12 = 256(0x100, double:1.265E-321)
            boolean r12 = J4.C1463t.y(r9, r12)
            r13 = 5
            r7 = 4
            if (r12 == 0) goto L384
            int[] r12 = new int[]{r13, r7}
            r11.c(r12)
        L384:
            r71 = r13
            r12 = r14
            r13 = 32
            boolean r13 = J4.C1463t.y(r9, r13)
            if (r13 == 0) goto L39a
            r13 = 9
            r14 = 8
            int[] r13 = new int[]{r13, r14}
            r11.c(r13)
        L39a:
            r13 = 16
            boolean r13 = J4.C1463t.y(r9, r13)
            r14 = 7
            r72 = r7
            if (r13 == 0) goto L3ad
            r13 = 6
            int[] r7 = new int[]{r14, r13}
            r11.c(r7)
        L3ad:
            r7 = r15
            r14 = 4194304(0x400000, double:2.0722615E-317)
            boolean r14 = J4.C1463t.y(r9, r14)
            if (r14 == 0) goto L3bc
            r14 = 13
            r11.a(r14)
        L3bc:
            r14 = 1
            boolean r14 = J4.C1463t.y(r9, r14)
            r15 = 3
            if (r14 == 0) goto L3c8
            r11.a(r15)
        L3c8:
            r14 = 34
            r13 = 26
            r15 = 1
            if (r8 != r15) goto L3d8
            int[] r8 = new int[]{r13, r14}
            r11.c(r8)
        L3d6:
            r13 = 6
            goto L3e7
        L3d8:
            r15 = 2
            if (r8 != r15) goto L3d6
            r8 = 25
            r15 = 33
            int[] r8 = new int[]{r13, r14, r8, r15}
            r11.c(r8)
            goto L3d6
        L3e7:
            int[] r8 = new int[r13]
            r8 = {x089c: FILL_ARRAY_DATA , data: [23, 17, 18, 16, 21, 32} // fill-array
            r11.c(r8)
            long r13 = r20 & r30
            int r8 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r8 == 0) goto L3fa
            r8 = 20
            r11.a(r8)
        L3fa:
            r13 = 4096(0x1000, double:2.0237E-320)
            boolean r8 = J4.C1463t.y(r9, r13)
            if (r8 == 0) goto L407
            r8 = 10
            r11.a(r8)
        L407:
            if (r19 == 0) goto L425
            r13 = 262144(0x40000, double:1.295163E-318)
            boolean r8 = J4.C1463t.y(r9, r13)
            if (r8 == 0) goto L417
            r8 = 15
            r11.a(r8)
        L417:
            r13 = 2097152(0x200000, double:1.036131E-317)
            boolean r8 = J4.C1463t.y(r9, r13)
            if (r8 == 0) goto L425
            r8 = 14
            r11.a(r8)
        L425:
            z3.F$a r8 = new z3.F$a
            z3.q r9 = r11.d()
            r8.<init>(r9)
            java.lang.CharSequence r3 = r3.f8873e
            java.lang.CharSequence r9 = r2.f8873e
            if (r3 != r9) goto L43b
            J4.m4 r3 = r4.f8863a
            z3.y r3 = r3.f8808m
        L438:
            r47 = r3
            goto L44e
        L43b:
            if (r9 != 0) goto L440
            z3.y r3 = p509z3.y.f87122L
            goto L438
        L440:
            z3.y$a r3 = new z3.y$a
            r3.<init>()
            r3.f87203a = r9
            z3.y r9 = new z3.y
            r9.<init>(r3)
            r3 = r9
            goto L438
        L44e:
            int r3 = r2.f8874f
            int r3 = J4.C1463t.s(r3)
            int r9 = r2.f8875g
            boolean r9 = J4.C1463t.u(r9)
            android.os.Bundle r10 = r2.f8876h
            if (r7 != r6) goto L46b
            if (r25 == 0) goto L461
            goto L46b
        L461:
            J4.s4 r7 = r4.f8864b
            Uf.E<J4.f> r11 = r4.f8866d
            r16 = r3
            r20 = r9
            goto L585
        L46b:
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            Uf.l0 r11 = J4.r4.f8984d
            r13 = 0
        L473:
            int r14 = r11.size()
            if (r13 >= r14) goto L490
            J4.r4 r14 = new J4.r4
            java.lang.Object r15 = r11.get(r13)
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            r14.<init>(r15)
            r7.add(r14)
            r17 = 1
            int r13 = r13 + 1
            goto L473
        L490:
            if (r19 != 0) goto L4ac
            java.util.Iterator r11 = r7.iterator()
        L496:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L4ac
            java.lang.Object r13 = r11.next()
            J4.r4 r13 = (J4.r4) r13
            int r14 = r13.f8989a
            r15 = 40010(0x9c4a, float:5.6066E-41)
            if (r14 != r15) goto L496
            r7.remove(r13)
        L4ac:
            if (r6 == 0) goto L4d1
            java.util.AbstractCollection r11 = r6.f10515j
            java.util.Iterator r11 = r11.iterator()
        L4b4:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L4d1
            java.lang.Object r13 = r11.next()
            K4.C$b r13 = (K4.C.b) r13
            java.lang.String r14 = r13.f10518a
            J4.r4 r15 = new J4.r4
            android.os.Bundle r13 = r13.f10521d
            if (r13 != 0) goto L4ca
            android.os.Bundle r13 = android.os.Bundle.EMPTY
        L4ca:
            r15.<init>(r14, r13)
            r7.add(r15)
            goto L4b4
        L4d1:
            J4.s4 r11 = new J4.s4
            r11.<init>(r7)
            if (r6 != 0) goto L4e5
            Uf.E$b r7 = Uf.E.f22670b
            Uf.l0 r7 = Uf.l0.f22820e
            r16 = r3
            r20 = r9
            r21 = r11
            r11 = r7
            goto L583
        L4e5:
            java.util.AbstractCollection r7 = r6.f10515j
            Uf.E$a r13 = new Uf.E$a
            r13.<init>()
            java.util.Iterator r7 = r7.iterator()
        L4f0:
            boolean r14 = r7.hasNext()
            if (r14 == 0) goto L574
            java.lang.Object r14 = r7.next()
            K4.C$b r14 = (K4.C.b) r14
            java.lang.String r15 = r14.f10518a
            r16 = r3
            android.os.Bundle r3 = r14.f10521d
            if (r3 == 0) goto L510
            r19 = r7
            java.lang.String r7 = "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT"
            r20 = r9
            r9 = 0
            int r7 = r3.getInt(r7, r9)
            goto L515
        L510:
            r19 = r7
            r20 = r9
            r7 = 0
        L515:
            J4.f$a r9 = new J4.f$a
            r21 = r11
            int r11 = r14.f10520c
            r9.<init>(r7, r11)
            J4.r4 r7 = new J4.r4
            if (r3 != 0) goto L525
            android.os.Bundle r11 = android.os.Bundle.EMPTY
            goto L526
        L525:
            r11 = r3
        L526:
            r7.<init>(r15, r11)
            r9.d(r7)
            java.lang.CharSequence r7 = r14.f10519b
            r9.f8558f = r7
            r15 = 1
            r9.f8560h = r15
            if (r3 == 0) goto L53c
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r3)
            r9.f8559g = r7
        L53c:
            if (r3 == 0) goto L545
            java.lang.String r7 = "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT"
            java.lang.String r3 = r3.getString(r7)
            goto L546
        L545:
            r3 = 0
        L546:
            if (r3 == 0) goto L563
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r7 = r3.getScheme()
            java.lang.String r11 = "content"
            boolean r11 = java.util.Objects.equals(r7, r11)
            if (r11 != 0) goto L560
            java.lang.String r11 = "android.resource"
            boolean r7 = java.util.Objects.equals(r7, r11)
            if (r7 == 0) goto L563
        L560:
            r9.b(r3)
        L563:
            J4.f r3 = r9.a()
            r13.c(r3)
            r3 = r16
            r7 = r19
            r9 = r20
            r11 = r21
            goto L4f0
        L574:
            r16 = r3
            r20 = r9
            r21 = r11
            Uf.l0 r3 = r13.g()
            Uf.l0 r3 = J4.C1394f.k(r3, r8, r10)
            r11 = r3
        L583:
            r7 = r21
        L585:
            android.content.Context r3 = r0.f8842a
            z3.D r9 = J4.C1463t.o(r6, r3)
            if (r6 != 0) goto L595
        L58d:
            r19 = r7
            r15 = r8
            r3 = r12
            r12 = r28
            r14 = 0
            goto L5c2
        L595:
            int r13 = r6.f10507a
            r14 = 7
            if (r13 == r14) goto L58d
            int r13 = r6.f10512f
            if (r13 != 0) goto L59f
            goto L58d
        L59f:
            int r13 = J4.C1463t.t(r13)
            J4.t4 r14 = new J4.t4
            java.lang.CharSequence r15 = r6.f10513g
            if (r15 == 0) goto L5ae
            java.lang.String r3 = r15.toString()
            goto L5b2
        L5ae:
            java.lang.String r3 = J4.C1463t.x(r3, r13)
        L5b2:
            android.os.Bundle r15 = r6.l
            if (r15 == 0) goto L5b7
            goto L5b9
        L5b7:
            android.os.Bundle r15 = android.os.Bundle.EMPTY
        L5b9:
            r14.<init>(r3, r13, r15)
            r19 = r7
            r15 = r8
            r3 = r12
            r12 = r28
        L5c2:
            long r7 = J4.C1463t.c(r6, r3, r12)
            long r35 = J4.C1463t.b(r6, r3, r12)
            r21 = r14
            r25 = r15
            long r14 = J4.C1463t.b(r6, r3, r12)
            r46 = r9
            r74 = r10
            long r9 = J4.C1463t.d(r3)
            int r37 = J4.k4.b(r14, r9)
            long r9 = J4.C1463t.b(r6, r3, r12)
            long r14 = J4.C1463t.c(r6, r3, r12)
            long r38 = r9 - r14
            if (r3 != 0) goto L5ec
        L5ea:
            r9 = 0
            goto L5f7
        L5ec:
            java.lang.String r9 = "android.media.metadata.ADVERTISEMENT"
            long r9 = r3.a(r9)
            int r9 = (r9 > r22 ? 1 : (r9 == r22 ? 0 : -1))
            if (r9 == 0) goto L5ea
            r9 = 1
        L5f7:
            if (r6 != 0) goto L5fc
            z3.E r10 = p509z3.E.f86451d
            goto L603
        L5fc:
            z3.E r10 = new z3.E
            float r14 = r6.f10510d
            r10.<init>(r14)
        L603:
            if (r1 != 0) goto L60a
            z3.f r14 = p509z3.C7043f.f86736i
        L607:
            r50 = r14
            goto L60d
        L60a:
            z3.f r14 = r1.f10666b
            goto L607
        L60d:
            if (r6 != 0) goto L612
        L60f:
            r56 = 0
            goto L61a
        L612:
            int r14 = r6.f10507a
            switch(r14) {
                case 3: goto L618;
                case 4: goto L618;
                case 5: goto L618;
                case 6: goto L618;
                case 7: goto L617;
                case 8: goto L617;
                case 9: goto L618;
                case 10: goto L618;
                case 11: goto L618;
                default: goto L617;
            }
        L617:
            goto L60f
        L618:
            r56 = 1
        L61a:
            if (r6 != 0) goto L61e
        L61c:
            r5 = 1
            goto L65b
        L61e:
            long r14 = J4.C1463t.d(r3)     // Catch: J4.C1463t.a -> L65e
            r28 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r28 = (r14 > r28 ? 1 : (r14 == r28 ? 0 : -1))
            if (r28 != 0) goto L62d
        L62b:
            r12 = 0
            goto L636
        L62d:
            long r12 = J4.C1463t.c(r6, r3, r12)     // Catch: J4.C1463t.a -> L65e
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 < 0) goto L62b
            r12 = 1
        L636:
            int r13 = r6.f10507a     // Catch: J4.C1463t.a -> L65e
            switch(r13) {
                case 0: goto L61c;
                case 1: goto L658;
                case 2: goto L653;
                case 3: goto L651;
                case 4: goto L64f;
                case 5: goto L64f;
                case 6: goto L64f;
                case 7: goto L61c;
                case 8: goto L61c;
                case 9: goto L64f;
                case 10: goto L64f;
                case 11: goto L64f;
                default: goto L63b;
            }     // Catch: J4.C1463t.a -> L65e
        L63b:
            J4.t$a r12 = new J4.t$a     // Catch: J4.C1463t.a -> L65e
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: J4.C1463t.a -> L65e
            java.lang.String r15 = "Invalid state of PlaybackStateCompat: "
            r14.<init>(r15)     // Catch: J4.C1463t.a -> L65e
            r14.append(r13)     // Catch: J4.C1463t.a -> L65e
            java.lang.String r13 = r14.toString()     // Catch: J4.C1463t.a -> L65e
            r12.<init>(r13)     // Catch: J4.C1463t.a -> L65e
            throw r12     // Catch: J4.C1463t.a -> L65e
        L64f:
            r5 = 2
            goto L65b
        L651:
            r5 = 3
            goto L65b
        L653:
            if (r12 == 0) goto L651
        L655:
            r5 = r72
            goto L65b
        L658:
            if (r12 == 0) goto L61c
            goto L655
        L65b:
            r59 = r5
            goto L683
        L65e:
            int r12 = r6.f10507a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Received invalid playback state "
            r13.<init>(r14)
            r13.append(r12)
            java.lang.String r12 = " from package "
            r13.append(r12)
            r13.append(r5)
            java.lang.String r5 = ". Keeping the previous state."
            r13.append(r5)
            java.lang.String r5 = r13.toString()
            C3.C1005x.d(r5)
            J4.m4 r5 = r4.f8863a
            int r5 = r5.f8790A
            goto L65b
        L683:
            if (r6 != 0) goto L688
        L685:
            r60 = 0
            goto L68f
        L688:
            int r5 = r6.f10507a
            r12 = 3
            if (r5 != r12) goto L685
            r60 = 1
        L68f:
            if (r1 != 0) goto L696
            z3.o r5 = p509z3.C7052o.f86807e
        L693:
            r53 = r5
            goto L6bb
        L696:
            z3.o$a r5 = new z3.o$a
            int r12 = r1.f10665a
            r15 = 2
            if (r12 != r15) goto L69f
            r12 = 1
            goto L6a0
        L69f:
            r12 = 0
        L6a0:
            r5.<init>(r12)
            int r13 = r1.f10668d
            r5.f86818c = r13
            java.lang.String r13 = r1.f10670f
            if (r12 != 0) goto L6b0
            if (r13 != 0) goto L6ae
            goto L6b0
        L6ae:
            r12 = 0
            goto L6b1
        L6b0:
            r12 = 1
        L6b1:
            F3.m.n(r12)
            r5.f86819d = r13
            z3.o r5 = r5.a()
            goto L693
        L6bb:
            if (r1 != 0) goto L6c0
            r54 = 0
            goto L6c4
        L6c0:
            int r5 = r1.f10669e
            r54 = r5
        L6c4:
            if (r1 != 0) goto L6c9
        L6c6:
            r55 = 0
            goto L6cf
        L6c9:
            int r1 = r1.f10669e
            if (r1 != 0) goto L6c6
            r55 = 1
        L6cf:
            J4.m4 r1 = r4.f8863a
            long r4 = r1.f8792C
            int r12 = r26.o()
            r13 = r27
            if (r13 < r12) goto L6df
            r12 = r26
            r14 = 0
            goto L6e7
        L6df:
            r12 = r26
            J4.o4$a r14 = r12.s(r13)
            z3.w r14 = r14.f8904a
        L6e7:
            z3.F$d r29 = g(r13, r14, r7, r9)
            J4.u4 r28 = new J4.u4
            r33 = r32
            long r31 = android.os.SystemClock.elapsedRealtime()
            r40 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r42 = r33
            r44 = r35
            r30 = r9
            r28.<init>(r29, r30, r31, r33, r35, r37, r38, r40, r42, r44)
            r37 = r28
            J4.m4 r34 = new J4.m4
            z3.F$d r38 = J4.u4.f9039k
            z3.W r44 = p509z3.W.f86688d
            B3.c r52 = B3.c.f869d
            z3.Q r69 = p509z3.Q.f86674b
            z3.P r70 = p509z3.P.f86559J
            long r7 = r1.f8793D
            long r13 = r1.f8794E
            r36 = 0
            r40 = 0
            r35 = r46
            r46 = 0
            r48 = 1065353216(0x3f800000, float:1.0)
            r49 = 1065353216(0x3f800000, float:1.0)
            r51 = 0
            r57 = 1
            r58 = 0
            r61 = 0
            r39 = r38
            r63 = r4
            r65 = r7
            r41 = r10
            r45 = r12
            r67 = r13
            r42 = r16
            r43 = r20
            r34.<init>(r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r65, r67, r69, r70)
            r1 = r42
            J4.o1$c r36 = new J4.o1$c
            android.os.Bundle r4 = r2.f8876h
            r41 = r4
            r40 = r11
            r38 = r19
            r42 = r21
            r39 = r25
            r37 = r34
            r36.<init>(r37, r38, r39, r40, r41, r42)
            J4.o1$d r4 = r0.f8853m
            J4.o1$c r5 = r0.f8856p
            J4.B r7 = r0.h()
            long r7 = r7.f7999f
            J4.m4 r9 = r5.f8863a
            z3.M r9 = r9.f8806j
            boolean r9 = r9.p()
            boolean r10 = r12.p()
            if (r9 == 0) goto L76f
            if (r10 == 0) goto L76f
            r1 = 0
            r7 = 0
        L76b:
            r17 = 1
            goto L811
        L76f:
            if (r9 == 0) goto L780
            if (r10 != 0) goto L780
            r18 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r18)
            r73 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r73)
            goto L76b
        L780:
            J4.m4 r5 = r5.f8863a
            z3.w r5 = r5.s()
            r5.getClass()
            J4.o4$a r9 = r12.f8903f
            if (r9 == 0) goto L796
            z3.w r9 = r9.f8904a
            boolean r9 = r5.equals(r9)
            if (r9 == 0) goto L796
            goto L7ad
        L796:
            r9 = 0
        L797:
            Uf.E<J4.o4$a> r10 = r12.f8902e
            int r11 = r10.size()
            if (r9 >= r11) goto L7b4
            java.lang.Object r10 = r10.get(r9)
            J4.o4$a r10 = (J4.o4.a) r10
            z3.w r10 = r10.f8904a
            boolean r10 = r5.equals(r10)
            if (r10 == 0) goto L7af
        L7ad:
            r9 = 1
            goto L7b5
        L7af:
            r17 = 1
            int r9 = r9 + 1
            goto L797
        L7b4:
            r9 = 0
        L7b5:
            if (r9 != 0) goto L7c2
            java.lang.Integer r7 = java.lang.Integer.valueOf(r72)
            r73 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r73)
            goto L76b
        L7c2:
            z3.w r9 = r34.s()
            boolean r5 = r5.equals(r9)
            if (r5 == 0) goto L805
            K4.C r5 = r4.f8870b
            K4.z r4 = r4.f8871c
            long r4 = J4.C1463t.c(r5, r4, r7)
            long r6 = J4.C1463t.c(r6, r3, r7)
            int r3 = (r6 > r22 ? 1 : (r6 == r22 ? 0 : -1))
            if (r3 != 0) goto L7ec
            r15 = 1
            if (r1 != r15) goto L7ec
            r18 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r18)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            r24 = r1
            goto L801
        L7ec:
            long r4 = r4 - r6
            long r3 = java.lang.Math.abs(r4)
            r5 = 100
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L7ff
            java.lang.Integer r1 = java.lang.Integer.valueOf(r71)
            r7 = r1
        L7fc:
            r24 = 0
            goto L801
        L7ff:
            r7 = 0
            goto L7fc
        L801:
            r1 = r24
            goto L76b
        L805:
            r18 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r18)
            r17 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r17)
        L811:
            android.util.Pair r1 = android.util.Pair.create(r7, r1)
            java.lang.Object r3 = r1.first
            r5 = r3
            java.lang.Integer r5 = (java.lang.Integer) r5
            java.lang.Object r1 = r1.second
            r6 = r1
            java.lang.Integer r6 = (java.lang.Integer) r6
            r3 = 1
            r1 = r76
            r4 = r36
            r0.u0(r1, r2, r3, r4, r5, r6)
            boolean r1 = r0.f8855o
            if (r1 == 0) goto L853
            r1 = 0
            r0.f8855o = r1
            J4.B r2 = r0.h()
            r2.getClass()
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Handler r4 = r2.f7998e
            android.os.Looper r4 = r4.getLooper()
            if (r3 != r4) goto L844
            r7 = r17
            goto L845
        L844:
            r7 = r1
        L845:
            F3.m.y(r7)
            J4.B r0 = r0.h()
            J4.B$a r1 = r2.f7997d
            r2 = r74
            r1.u(r0, r2)
        L853:
            return
    }

    @Override // J4.B.b
    public final p509z3.y i0() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            z3.w r0 = r0.s()
            if (r0 != 0) goto Ld
            z3.y r0 = p509z3.y.f87122L
            return r0
        Ld:
            z3.y r0 = r0.f86992d
            return r0
    }

    @Override // J4.B.b
    public final boolean isLoading() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // J4.B.b
    public final boolean isPlaying() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            boolean r0 = r0.f8818x
            return r0
    }

    @Override // J4.B.b
    public final boolean isPlayingAd() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.m4 r0 = r0.f8863a
            J4.u4 r0 = r0.f8799c
            boolean r0 = r0.f9051b
            return r0
    }

    @Override // J4.B.b
    public final void j(float r9) {
            r8 = this;
            z3.E r0 = r8.getPlaybackParameters()
            float r0 = r0.f86454a
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L2b
            J4.o1$c r1 = new J4.o1$c
            J4.o1$c r0 = r8.f8856p
            J4.m4 r0 = r0.f8863a
            z3.E r2 = new z3.E
            r2.<init>(r9)
            J4.m4 r2 = r0.e(r2)
            J4.o1$c r0 = r8.f8856p
            J4.s4 r3 = r0.f8864b
            android.os.Bundle r6 = r0.f8867e
            r7 = 0
            z3.F$a r4 = r0.f8865c
            Uf.E<J4.f> r5 = r0.f8866d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = 0
            r8.v0(r1, r0, r0)
        L2b:
            K4.x r8 = r8.f8850i
            K4.x$h r8 = r8.d()
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L3c
            android.media.session.MediaController$TransportControls r8 = r8.f10671a
            r8.setPlaybackSpeed(r9)
            return
        L3c:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "speed must not be zero"
            r8.<init>(r9)
            throw r8
    }

    @Override // J4.B.b
    public final void j0(java.util.List r4) {
            r3 = this;
            r0 = 0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.T(r4, r0, r1)
            return
    }

    @Override // J4.B.b
    public final boolean k() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }

    @Override // J4.B.b
    public final long k0() {
            r2 = this;
            J4.o1$c r2 = r2.f8856p
            J4.m4 r2 = r2.f8863a
            long r0 = r2.f8792C
            return r0
    }

    @Override // J4.B.b
    public final void l() {
            r2 = this;
            r0 = 0
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2.v(r0, r1)
            return
    }

    @Override // J4.B.b
    public J4.s4 l0() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            J4.s4 r0 = r0.f8864b
            return r0
    }

    @Override // J4.B.b
    public final void m(z3.F.c r1) {
            r0 = this;
            C3.w<z3.F$c> r0 = r0.f8845d
            r0.e(r1)
            return
    }

    @Override // J4.B.b
    public final android.os.Bundle m0() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            android.os.Bundle r0 = r0.f8867e
            return r0
    }

    @Override // J4.B.b
    public final void n() {
            r0 = this;
            K4.x r0 = r0.f8850i
            K4.x$h r0 = r0.d()
            android.media.session.MediaController$TransportControls r0 = r0.f10671a
            r0.skipToPrevious()
            return
    }

    @Override // J4.B.b
    public final void n0() {
            r4 = this;
            J4.w4 r0 = r4.f8844c
            J4.w4$a r1 = r0.f9097a
            int r1 = r1.getType()
            if (r1 != 0) goto L34
            J4.w4$a r0 = r0.f9097a
            java.lang.Object r0 = r0.w()
            r0.getClass()
            K4.A$h r0 = (K4.A.h) r0
            J4.B r1 = r4.h()
            J4.g1 r2 = new J4.g1
            r3 = 0
            r2.<init>(r4, r3, r0)
            r1.p0(r2)
            J4.B r0 = r4.h()
            android.os.Handler r0 = r0.f7998e
            J4.c r1 = new J4.c
            r2 = 1
            r1.<init>(r4, r2)
            r2 = 500(0x1f4, double:2.47E-321)
            r0.postDelayed(r1, r2)
            return
        L34:
            J4.B r0 = r4.h()
            J4.k1 r1 = new J4.k1
            r2 = 0
            r1.<init>(r4, r2)
            r0.p0(r1)
            return
    }

    @Override // J4.B.b
    public final void o(int r9, boolean r10) {
            r8 = this;
            boolean r0 = r8.d0()
            if (r10 == r0) goto L26
            int r0 = r8.J()
            J4.o1$c r1 = new J4.o1$c
            J4.o1$c r2 = r8.f8856p
            J4.m4 r2 = r2.f8863a
            J4.m4 r2 = r2.c(r0, r10)
            J4.o1$c r0 = r8.f8856p
            J4.s4 r3 = r0.f8864b
            android.os.Bundle r6 = r0.f8867e
            r7 = 0
            z3.F$a r4 = r0.f8865c
            Uf.E<J4.f> r5 = r0.f8866d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = 0
            r8.v0(r1, r0, r0)
        L26:
            if (r10 == 0) goto L2b
            r10 = -100
            goto L2d
        L2b:
            r10 = 100
        L2d:
            K4.x r8 = r8.f8850i
            K4.x$c r8 = r8.f10650a
            android.media.session.MediaController r8 = r8.f10659a
            r8.adjustVolume(r10, r9)
            return
    }

    @Override // J4.B.b
    public final Uf.E<J4.C1394f> o0() {
            r0 = this;
            J4.o1$c r0 = r0.f8856p
            Uf.E<J4.f> r0 = r0.f8866d
            return r0
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void p() {
            r1 = this;
            r0 = 1
            r1.z(r0)
            return
    }

    @Override // J4.B.b
    public Zf.q<J4.v4> p0(J4.r4 r3, android.os.Bundle r4) {
            r2 = this;
            K4.x r0 = r2.f8850i
            if (r0 == 0) goto L34
            boolean r0 = r4.isEmpty()
            android.os.Bundle r1 = r3.f8991c
            if (r0 == 0) goto Le
            r4 = r1
            goto L1e
        Le:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L15
            goto L1e
        L15:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r1)
            r0.putAll(r4)
            r4 = r0
        L1e:
            K4.x r2 = r2.f8850i
            K4.x$h r2 = r2.d()
            java.lang.String r3 = r3.f8990b
            r2.a(r3, r4)
            J4.v4 r2 = new J4.v4
            r3 = 0
            r2.<init>(r3)
            Zf.o r2 = Zf.m.j1(r2)
            return r2
        L34:
            r2 = -100
            Zf.o r2 = F9.i.e(r2)
            return r2
    }

    @Override // J4.B.b
    public final void pause() {
            r1 = this;
            r0 = 0
            r1.setPlayWhenReady(r0)
            return
    }

    @Override // J4.B.b
    public final void play() {
            r1 = this;
            r0 = 1
            r1.setPlayWhenReady(r0)
            return
    }

    @Override // J4.B.b
    public final void prepare() {
            r10 = this;
            J4.o1$c r0 = r10.f8856p
            J4.m4 r0 = r0.f8863a
            int r1 = r0.f8790A
            r2 = 1
            if (r1 == r2) goto La
            goto L38
        La:
            J4.o1$c r3 = new J4.o1$c
            z3.M r1 = r0.f8806j
            boolean r1 = r1.p()
            if (r1 == 0) goto L16
            r1 = 4
            goto L17
        L16:
            r1 = 2
        L17:
            r2 = 0
            J4.m4 r4 = r0.f(r1, r2)
            J4.o1$c r0 = r10.f8856p
            J4.s4 r5 = r0.f8864b
            z3.F$a r6 = r0.f8865c
            Uf.E<J4.f> r7 = r0.f8866d
            android.os.Bundle r8 = r0.f8867e
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10.v0(r3, r2, r2)
            J4.o1$c r0 = r10.f8856p
            boolean r0 = d(r0)
            if (r0 == 0) goto L38
            r10.r0()
        L38:
            return
    }

    @Override // J4.B.b
    public final void q(int r11) {
            r10 = this;
            int r0 = r10.J()
            z3.o r1 = r10.Q()
            int r1 = r1.f86814c
            r2 = 1
            if (r1 == 0) goto L11
            int r3 = r0 + 1
            if (r3 > r1) goto L32
        L11:
            boolean r1 = r10.d0()
            J4.o1$c r3 = new J4.o1$c
            J4.o1$c r4 = r10.f8856p
            J4.m4 r4 = r4.f8863a
            int r0 = r0 + r2
            J4.m4 r4 = r4.c(r0, r1)
            J4.o1$c r0 = r10.f8856p
            J4.s4 r5 = r0.f8864b
            android.os.Bundle r8 = r0.f8867e
            r9 = 0
            z3.F$a r6 = r0.f8865c
            Uf.E<J4.f> r7 = r0.f8866d
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r0 = 0
            r10.v0(r3, r0, r0)
        L32:
            K4.x r10 = r10.f8850i
            K4.x$c r10 = r10.f10650a
            android.media.session.MediaController r10 = r10.f10659a
            r10.adjustVolume(r2, r11)
            return
    }

    @Override // J4.B.b
    public final android.os.Bundle q0() {
            r0 = this;
            android.os.Bundle r0 = r0.f8848g
            return r0
    }

    @Override // J4.B.b
    public final void r(p509z3.C7059w r3) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.W(r3, r0)
            return
    }

    public final void r0() {
            r12 = this;
            r0 = 1
            r12.f8859s = r0
            z3.M$d r0 = new z3.M$d
            r0.<init>()
            J4.o1$c r1 = r12.f8856p
            J4.m4 r1 = r1.f8863a
            z3.M r2 = r1.f8806j
            J4.o4 r2 = (J4.o4) r2
            J4.u4 r1 = r1.f8799c
            z3.F$d r1 = r1.f9050a
            int r1 = r1.f86470b
            r3 = 0
            r2.m(r1, r0, r3)
            z3.w r5 = r0.f86534c
            long r6 = r2.r(r1)
            r8 = -1
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L49
            J4.o1$c r5 = r12.f8856p
            J4.m4 r5 = r5.f8863a
            boolean r5 = r5.f8817v
            if (r5 == 0) goto L3c
            K4.x r5 = r12.f8850i
            K4.x$h r5 = r5.d()
            android.media.session.MediaController$TransportControls r5 = r5.f10671a
            r5.play()
            goto Le1
        L3c:
            K4.x r5 = r12.f8850i
            K4.x$h r5 = r5.d()
            android.media.session.MediaController$TransportControls r5 = r5.f10671a
            r5.prepare()
            goto Le1
        L49:
            z3.w$h r6 = r5.f86994f
            android.net.Uri r7 = r6.f87094a
            if (r7 == 0) goto L80
            J4.o1$c r5 = r12.f8856p
            J4.m4 r5 = r5.f8863a
            boolean r5 = r5.f8817v
            if (r5 == 0) goto L6c
            K4.x r5 = r12.f8850i
            K4.x$h r5 = r5.d()
            android.net.Uri r7 = r6.f87094a
            android.os.Bundle r6 = r6.f87096c
            if (r6 != 0) goto L65
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        L65:
            android.media.session.MediaController$TransportControls r5 = r5.f10671a
            r5.playFromUri(r7, r6)
            goto Le1
        L6c:
            K4.x r5 = r12.f8850i
            K4.x$h r5 = r5.d()
            android.net.Uri r7 = r6.f87094a
            android.os.Bundle r6 = r6.f87096c
            if (r6 != 0) goto L7a
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        L7a:
            android.media.session.MediaController$TransportControls r5 = r5.f10671a
            r5.prepareFromUri(r7, r6)
            goto Le1
        L80:
            java.lang.String r7 = r6.f87095b
            if (r7 == 0) goto Lb4
            J4.o1$c r5 = r12.f8856p
            J4.m4 r5 = r5.f8863a
            boolean r5 = r5.f8817v
            if (r5 == 0) goto La0
            K4.x r5 = r12.f8850i
            K4.x$h r5 = r5.d()
            java.lang.String r7 = r6.f87095b
            android.os.Bundle r6 = r6.f87096c
            if (r6 != 0) goto L9a
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        L9a:
            android.media.session.MediaController$TransportControls r5 = r5.f10671a
            r5.playFromSearch(r7, r6)
            goto Le1
        La0:
            K4.x r5 = r12.f8850i
            K4.x$h r5 = r5.d()
            java.lang.String r7 = r6.f87095b
            android.os.Bundle r6 = r6.f87096c
            if (r6 != 0) goto Lae
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        Lae:
            android.media.session.MediaController$TransportControls r5 = r5.f10671a
            r5.prepareFromSearch(r7, r6)
            goto Le1
        Lb4:
            J4.o1$c r7 = r12.f8856p
            J4.m4 r7 = r7.f8863a
            boolean r7 = r7.f8817v
            java.lang.String r5 = r5.f86989a
            if (r7 == 0) goto Ld0
            K4.x r7 = r12.f8850i
            K4.x$h r7 = r7.d()
            android.os.Bundle r6 = r6.f87096c
            if (r6 != 0) goto Lca
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        Lca:
            android.media.session.MediaController$TransportControls r7 = r7.f10671a
            r7.playFromMediaId(r5, r6)
            goto Le1
        Ld0:
            K4.x r7 = r12.f8850i
            K4.x$h r7 = r7.d()
            android.os.Bundle r6 = r6.f87096c
            if (r6 != 0) goto Ldc
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        Ldc:
            android.media.session.MediaController$TransportControls r7 = r7.f10671a
            r7.prepareFromMediaId(r5, r6)
        Le1:
            J4.o1$c r5 = r12.f8856p
            J4.m4 r5 = r5.f8863a
            J4.u4 r5 = r5.f8799c
            z3.F$d r5 = r5.f9050a
            long r5 = r5.f86474f
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L104
            K4.x r5 = r12.f8850i
            K4.x$h r5 = r5.d()
            J4.o1$c r6 = r12.f8856p
            J4.m4 r6 = r6.f8863a
            J4.u4 r6 = r6.f8799c
            z3.F$d r6 = r6.f9050a
            long r6 = r6.f86474f
            android.media.session.MediaController$TransportControls r5 = r5.f10671a
            r5.seekTo(r6)
        L104:
            J4.o1$c r5 = r12.f8856p
            z3.F$a r5 = r5.f8865c
            r6 = 20
            boolean r5 = r5.a(r6)
            if (r5 == 0) goto L136
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            r7 = r6
        L117:
            int r10 = r2.o()
            if (r7 >= r10) goto L133
            if (r7 == r1) goto L130
            long r10 = r2.r(r7)
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 == 0) goto L128
            goto L130
        L128:
            r2.m(r7, r0, r3)
            z3.w r10 = r0.f86534c
            r5.add(r10)
        L130:
            int r7 = r7 + 1
            goto L117
        L133:
            r12.c(r6, r5)
        L136:
            return
    }

    @Override // J4.B.b
    public void release() {
            r4 = this;
            boolean r0 = r4.f8852k
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f8852k = r0
            K4.d r0 = r4.f8851j
            r1 = 0
            if (r0 == 0) goto L12
            r0.a()
            r4.f8851j = r1
        L12:
            K4.x r0 = r4.f8850i
            if (r0 == 0) goto L3b
            java.util.Set<K4.x$a> r2 = r0.f10651b
            J4.o1$b r3 = r4.f8846e
            boolean r2 = r2.remove(r3)
            if (r2 != 0) goto L26
            java.lang.String r0 = "the callback has never been registered"
            C3.C1005x.g(r0)
            goto L2e
        L26:
            K4.x$c r0 = r0.f10650a     // Catch: java.lang.Throwable -> L36
            r0.b(r3)     // Catch: java.lang.Throwable -> L36
            r3.n(r1)
        L2e:
            android.os.Handler r0 = r3.f8861d
            r0.removeCallbacksAndMessages(r1)
            r4.f8850i = r1
            goto L3b
        L36:
            r4 = move-exception
            r3.n(r1)
            throw r4
        L3b:
            r0 = 0
            r4.l = r0
            C3.w<z3.F$c> r4 = r4.f8845d
            r4.d()
            return
    }

    @Override // J4.B.b
    public final void s(int r2, int r3, java.util.List<p509z3.C7059w> r4) {
            r1 = this;
            if (r2 < 0) goto L6
            if (r2 > r3) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            F3.m.n(r0)
            J4.o1$c r0 = r1.f8856p
            J4.m4 r0 = r0.f8863a
            z3.M r0 = r0.f8806j
            J4.o4 r0 = (J4.o4) r0
            int r0 = r0.o()
            if (r2 <= r0) goto L19
            return
        L19:
            int r3 = java.lang.Math.min(r3, r0)
            r1.V(r3, r4)
            r1.v(r2, r3)
            return
    }

    public final void s0() {
            r12 = this;
            boolean r0 = r12.f8852k
            if (r0 != 0) goto Lb0
            boolean r0 = r12.l
            if (r0 == 0) goto La
            goto Lb0
        La:
            r1 = 1
            r12.l = r1
            J4.o1$d r2 = new J4.o1$d
            K4.x r0 = r12.f8850i
            K4.x$d r3 = r0.b()
            K4.x r0 = r12.f8850i
            K4.C r0 = r0.c()
            K4.C r4 = f(r0)
            K4.x r0 = r12.f8850i
            K4.x$c r0 = r0.f10650a
            android.media.session.MediaController r0 = r0.f10659a
            android.media.MediaMetadata r0 = r0.getMetadata()
            r5 = 0
            if (r0 == 0) goto L47
            F.a<java.lang.String, java.lang.Integer> r6 = K4.z.f10682d
            android.os.Parcel r6 = android.os.Parcel.obtain()
            r7 = 0
            r0.writeToParcel(r6, r7)
            r6.setDataPosition(r7)
            android.os.Parcelable$Creator<K4.z> r7 = K4.z.CREATOR
            java.lang.Object r7 = r7.createFromParcel(r6)
            K4.z r7 = (K4.z) r7
            r6.recycle()
            r7.f10685b = r0
            goto L48
        L47:
            r7 = r5
        L48:
            K4.x r0 = r12.f8850i
            K4.x$c r0 = r0.f10650a
            android.media.session.MediaController r0 = r0.f10659a
            java.util.List r0 = r0.getQueue()
            if (r0 == 0) goto L58
            java.util.ArrayList r5 = K4.A.g.a(r0)
        L58:
            java.util.List r6 = e(r5)
            K4.x r0 = r12.f8850i
            K4.x$c r0 = r0.f10650a
            android.media.session.MediaController r0 = r0.f10659a
            java.lang.CharSequence r5 = r0.getQueueTitle()
            K4.x r0 = r12.f8850i
            K4.x$c r0 = r0.f10650a
            K4.A$h r0 = r0.f10663e
            K4.b r0 = r0.a()
            r8 = -1
            if (r0 == 0) goto L80
            int r0 = r0.getRepeatMode()     // Catch: java.lang.Throwable -> L7a
            r9 = r8
            r8 = r0
            goto L81
        L7a:
            r0 = move-exception
            java.lang.String r9 = "Dead object in getRepeatMode."
            C3.C1005x.e(r9, r0)
        L80:
            r9 = r8
        L81:
            K4.x r0 = r12.f8850i
            K4.x$c r0 = r0.f10650a
            K4.A$h r0 = r0.f10663e
            K4.b r0 = r0.a()
            if (r0 == 0) goto L99
            int r0 = r0.getShuffleMode()     // Catch: java.lang.Throwable -> L93
            r9 = r0
            goto L99
        L93:
            r0 = move-exception
            java.lang.String r10 = "Dead object in getShuffleMode."
            C3.C1005x.e(r10, r0)
        L99:
            K4.x r0 = r12.f8850i
            K4.x$c r0 = r0.f10650a
            android.media.session.MediaController r0 = r0.f10659a
            android.os.Bundle r0 = r0.getExtras()
            android.os.Bundle r10 = C3.d0.n(r0)
            r11 = r7
            r7 = r5
            r5 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r12.i(r1, r2)
        Lb0:
            return
    }

    @Override // J4.B.b
    public final void seekTo(int r1, long r2) {
            r0 = this;
            r0.t0(r1, r2)
            return
    }

    @Override // J4.B.b
    public final void seekTo(long r2) {
            r1 = this;
            int r0 = r1.Z()
            r1.t0(r0, r2)
            return
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition() {
            r3 = this;
            int r0 = r3.Z()
            r1 = 0
            r3.t0(r0, r1)
            return
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition(int r3) {
            r2 = this;
            r0 = 0
            r2.t0(r3, r0)
            return
    }

    @Override // J4.B.b
    public final void setPlayWhenReady(boolean r10) {
            r9 = this;
            J4.o1$c r0 = r9.f8856p
            J4.m4 r1 = r0.f8863a
            boolean r0 = r1.f8817v
            if (r0 != r10) goto L9
            goto L66
        L9:
            long r2 = r9.f8857q
            long r4 = r9.f8858r
            J4.B r0 = r9.h()
            long r6 = r0.f7999f
            long r0 = J4.k4.c(r1, r2, r4, r6)
            r9.f8857q = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            r9.f8858r = r0
            J4.o1$c r2 = new J4.o1$c
            J4.o1$c r0 = r9.f8856p
            J4.m4 r0 = r0.f8863a
            r1 = 1
            r3 = 0
            J4.m4 r3 = r0.d(r1, r3, r10)
            J4.o1$c r0 = r9.f8856p
            J4.s4 r4 = r0.f8864b
            android.os.Bundle r7 = r0.f8867e
            r8 = 0
            z3.F$a r5 = r0.f8865c
            Uf.E<J4.f> r6 = r0.f8866d
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0 = 0
            r9.v0(r2, r0, r0)
            boolean r0 = r9.f8859s
            if (r0 == 0) goto L5b
            if (r10 == 0) goto L4f
            K4.x r9 = r9.f8850i
            K4.x$h r9 = r9.d()
            android.media.session.MediaController$TransportControls r9 = r9.f10671a
            r9.play()
            return
        L4f:
            K4.x r9 = r9.f8850i
            K4.x$h r9 = r9.d()
            android.media.session.MediaController$TransportControls r9 = r9.f10671a
            r9.pause()
            return
        L5b:
            J4.o1$c r10 = r9.f8856p
            boolean r10 = d(r10)
            if (r10 == 0) goto L66
            r9.r0()
        L66:
            return
    }

    @Override // J4.B.b
    public final void setRepeatMode(int r9) {
            r8 = this;
            int r0 = r8.getRepeatMode()
            if (r9 == r0) goto L22
            J4.o1$c r1 = new J4.o1$c
            J4.o1$c r0 = r8.f8856p
            J4.m4 r0 = r0.f8863a
            J4.m4 r2 = r0.i(r9)
            J4.o1$c r0 = r8.f8856p
            J4.s4 r3 = r0.f8864b
            android.os.Bundle r6 = r0.f8867e
            r7 = 0
            z3.F$a r4 = r0.f8865c
            Uf.E<J4.f> r5 = r0.f8866d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = 0
            r8.v0(r1, r0, r0)
        L22:
            K4.x r8 = r8.f8850i
            K4.x$h r8 = r8.d()
            int r9 = J4.C1463t.p(r9)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"
            r0.putInt(r1, r9)
            java.lang.String r9 = "android.support.v4.media.session.action.SET_REPEAT_MODE"
            r8.a(r9, r0)
            return
    }

    @Override // J4.B.b
    public final void setShuffleModeEnabled(boolean r9) {
            r8 = this;
            boolean r0 = r8.getShuffleModeEnabled()
            if (r9 == r0) goto L22
            J4.o1$c r1 = new J4.o1$c
            J4.o1$c r0 = r8.f8856p
            J4.m4 r0 = r0.f8863a
            J4.m4 r2 = r0.k(r9)
            J4.o1$c r0 = r8.f8856p
            J4.s4 r3 = r0.f8864b
            android.os.Bundle r6 = r0.f8867e
            r7 = 0
            z3.F$a r4 = r0.f8865c
            Uf.E<J4.f> r5 = r0.f8866d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = 0
            r8.v0(r1, r0, r0)
        L22:
            K4.x r8 = r8.f8850i
            K4.x$h r8 = r8.d()
            Uf.L<java.lang.String> r0 = J4.C1463t.f9003a
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"
            r0.putInt(r1, r9)
            java.lang.String r9 = "android.support.v4.media.session.action.SET_SHUFFLE_MODE"
            r8.a(r9, r0)
            return
    }

    @Override // J4.B.b
    public final void setVideoSurface(android.view.Surface r1) {
            r0 = this;
            java.lang.String r0 = "Session doesn't support setting Surface"
            C3.C1005x.g(r0)
            return
    }

    @Override // J4.B.b
    public final void setVolume(float r1) {
            r0 = this;
            java.lang.String r0 = "Session doesn't support setting player volume"
            C3.C1005x.g(r0)
            return
    }

    @Override // J4.B.b
    public final void stop() {
            r22 = this;
            r0 = r22
            J4.o1$c r1 = r0.f8856p
            J4.m4 r1 = r1.f8863a
            int r2 = r1.f8790A
            r3 = 1
            if (r2 != r3) goto Lc
            return
        Lc:
            J4.u4 r2 = r1.f8799c
            z3.F$d r5 = r2.f9050a
            long r11 = r5.f86474f
            long r9 = r2.f9053d
            int r13 = J4.k4.b(r11, r9)
            J4.u4 r4 = new J4.u4
            long r7 = android.os.SystemClock.elapsedRealtime()
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            boolean r6 = r2.f9051b
            r14 = 0
            r18 = r9
            r20 = r11
            r4.<init>(r5, r6, r7, r9, r11, r13, r14, r16, r18, r20)
            J4.m4 r1 = r1.j(r4)
            J4.o1$c r2 = r0.f8856p
            J4.m4 r2 = r2.f8863a
            int r4 = r2.f8790A
            if (r4 == r3) goto L40
            z3.D r2 = r2.f8797a
            J4.m4 r1 = r1.f(r3, r2)
        L40:
            r3 = r1
            J4.o1$c r2 = new J4.o1$c
            J4.o1$c r1 = r0.f8856p
            J4.s4 r4 = r1.f8864b
            android.os.Bundle r7 = r1.f8867e
            r8 = 0
            z3.F$a r5 = r1.f8865c
            Uf.E<J4.f> r6 = r1.f8866d
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r1 = 0
            r0.v0(r2, r1, r1)
            r1 = 0
            r0.f8859s = r1
            K4.x r0 = r0.f8850i
            K4.x$h r0 = r0.d()
            android.media.session.MediaController$TransportControls r0 = r0.f10671a
            r0.stop()
            return
    }

    @Override // J4.B.b
    public final void t(int r2) {
            r1 = this;
            int r0 = r2 + 1
            r1.v(r2, r0)
            return
    }

    public final void t0(int r38, long r39) {
            r37 = this;
            r0 = r37
            r1 = r38
            r2 = r39
            r4 = 1
            r5 = 0
            if (r1 < 0) goto Lc
            r6 = r4
            goto Ld
        Lc:
            r6 = r5
        Ld:
            F3.m.n(r6)
            int r6 = r0.Z()
            J4.o1$c r7 = r0.f8856p
            J4.m4 r7 = r7.f8863a
            z3.M r7 = r7.f8806j
            boolean r8 = r7.p()
            if (r8 != 0) goto L26
            int r8 = r7.o()
            if (r1 >= r8) goto L2c
        L26:
            boolean r8 = r0.isPlayingAd()
            if (r8 == 0) goto L2d
        L2c:
            return
        L2d:
            r8 = 2
            if (r1 == r6) goto L57
            J4.o1$c r10 = r0.f8856p
            J4.m4 r10 = r10.f8863a
            z3.M r10 = r10.f8806j
            J4.o4 r10 = (J4.o4) r10
            long r10 = r10.r(r1)
            r12 = -1
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 == 0) goto L52
            K4.x r6 = r0.f8850i
            K4.x$h r6 = r6.d()
            android.media.session.MediaController$TransportControls r6 = r6.f10671a
            r6.skipToQueueItem(r10)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            goto L59
        L52:
            java.lang.String r10 = "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex="
            A3.f.f(r1, r10)
        L57:
            r1 = r6
            r6 = 0
        L59:
            long r10 = r0.getCurrentPosition()
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r14 != 0) goto L6a
            r2 = r10
            r14 = 0
        L68:
            r15 = r12
            goto L7a
        L6a:
            K4.x r14 = r0.f8850i
            K4.x$h r14 = r14.d()
            android.media.session.MediaController$TransportControls r14 = r14.f10671a
            r14.seekTo(r2)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r4)
            goto L68
        L7a:
            r12 = 0
            if (r6 != 0) goto La7
            long r8 = r0.getBufferedPosition()
            long r17 = r0.getDuration()
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 >= 0) goto L8c
            r8 = r2
            goto L90
        L8c:
            long r8 = java.lang.Math.max(r2, r8)
        L90:
            int r10 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r10 != 0) goto L96
            r10 = r5
            goto L9c
        L96:
            r10 = 100
            long r10 = r10 * r8
            long r10 = r10 / r17
            int r10 = (int) r10
        L9c:
            long r15 = r8 - r2
            r26 = r8
            r28 = r10
            r29 = r15
            r24 = r17
            goto Laf
        La7:
            r28 = r5
            r26 = r12
            r29 = r26
            r24 = r15
        Laf:
            boolean r8 = r7.p()
            if (r8 != 0) goto Lc1
            z3.M$d r8 = new z3.M$d
            r8.<init>()
            z3.M$d r7 = r7.m(r1, r8, r12)
            z3.w r7 = r7.f86534c
            goto Lc2
        Lc1:
            r7 = 0
        Lc2:
            z3.F$d r20 = g(r1, r7, r2, r5)
            J4.o1$c r1 = r0.f8856p
            J4.m4 r1 = r1.f8863a
            J4.u4 r19 = new J4.u4
            long r22 = android.os.SystemClock.elapsedRealtime()
            r31 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r21 = 0
            r33 = r24
            r35 = r26
            r19.<init>(r20, r21, r22, r24, r26, r28, r29, r31, r33, r35)
            r2 = r19
            J4.m4 r1 = r1.j(r2)
            int r2 = r1.f8790A
            if (r2 == r4) goto Lee
            r2 = 2
            r3 = 0
            J4.m4 r1 = r1.f(r2, r3)
        Lee:
            r8 = r1
            J4.o1$c r7 = new J4.o1$c
            J4.o1$c r1 = r0.f8856p
            J4.s4 r9 = r1.f8864b
            android.os.Bundle r12 = r1.f8867e
            r13 = 0
            z3.F$a r10 = r1.f8865c
            Uf.E<J4.f> r11 = r1.f8866d
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r0.v0(r7, r14, r6)
            return
    }

    @Override // J4.B.b
    public final void u(p509z3.C7043f r1, boolean r2) {
            r0 = this;
            java.lang.String r0 = "Legacy session doesn't support setting audio attributes remotely"
            C3.C1005x.g(r0)
            return
    }

    public final void u0(boolean r17, J4.C1441o1.d r18, boolean r19, J4.C1441o1.c r20, java.lang.Integer r21, java.lang.Integer r22) {
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = 3
            r6 = 0
            r7 = 4
            r8 = 2
            J4.o1$d r9 = r0.f8853m
            J4.o1$c r10 = r0.f8856p
            r11 = 1
            if (r19 == 0) goto L21
            r0.f8853m = r1
            r0.f8854n = r1
            boolean r12 = d(r2)
            if (r12 == 0) goto L21
            r0.f8859s = r11
        L21:
            r0.f8856p = r2
            Uf.E<J4.f> r12 = r2.f8866d
            if (r17 == 0) goto L45
            J4.B r1 = r0.h()
            r1.m0()
            Uf.E<J4.f> r1 = r10.f8866d
            boolean r1 = r1.equals(r12)
            if (r1 != 0) goto L44
            J4.B r1 = r0.h()
            android.os.Handler r1 = r1.f7998e
            Gf.A r3 = new Gf.A
            r3.<init>(r0, r2)
            r1.post(r3)
        L44:
            return
        L45:
            J4.m4 r13 = r10.f8863a
            z3.M r13 = r13.f8806j
            J4.m4 r14 = r2.f8863a
            z3.M r15 = r14.f8806j
            boolean r13 = r13.equals(r15)
            C3.w<z3.F$c> r15 = r0.f8845d
            if (r13 != 0) goto L5d
            A6.k r13 = new A6.k
            r13.<init>(r2)
            r15.c(r6, r13)
        L5d:
            java.lang.CharSequence r13 = r9.f8873e
            java.lang.CharSequence r6 = r1.f8873e
            boolean r6 = android.text.TextUtils.equals(r13, r6)
            if (r6 != 0) goto L71
            G4.E r6 = new G4.E
            r6.<init>(r2, r8)
            r13 = 15
            r15.c(r13, r6)
        L71:
            if (r3 == 0) goto L7d
            J4.h1 r6 = new J4.h1
            r6.<init>(r10, r2, r3)
            r3 = 11
            r15.c(r3, r6)
        L7d:
            if (r4 == 0) goto L87
            J4.i1 r3 = new J4.i1
            r3.<init>(r4, r2)
            r15.c(r11, r3)
        L87:
            K4.g$b r3 = J4.k4.f8686a
            r3 = 7
            K4.C r4 = r9.f8870b
            if (r4 == 0) goto L94
            int r6 = r4.f10507a
            if (r6 != r3) goto L94
            r6 = r11
            goto L95
        L94:
            r6 = 0
        L95:
            K4.C r13 = r1.f8870b
            if (r13 == 0) goto L9f
            int r11 = r13.f10507a
            if (r11 != r3) goto L9f
            r11 = 1
            goto La0
        L9f:
            r11 = 0
        La0:
            if (r6 == 0) goto Lb7
            if (r11 == 0) goto Lb7
            int r6 = C3.d0.f1720a
            int r6 = r4.f10512f
            int r11 = r13.f10512f
            if (r6 != r11) goto Lba
            java.lang.CharSequence r4 = r4.f10513g
            java.lang.CharSequence r6 = r13.f10513g
            boolean r4 = android.text.TextUtils.equals(r4, r6)
            if (r4 == 0) goto Lba
            goto Ld4
        Lb7:
            if (r6 != r11) goto Lba
            goto Ld4
        Lba:
            android.content.Context r4 = r0.f8842a
            z3.D r4 = J4.C1463t.o(r13, r4)
            J4.j1 r6 = new J4.j1
            r6.<init>(r4)
            r11 = 10
            r15.c(r11, r6)
            if (r4 == 0) goto Ld4
            G4.M r6 = new G4.M
            r6.<init>(r4, r8)
            r15.c(r11, r6)
        Ld4:
            K4.z r4 = r9.f8871c
            K4.z r1 = r1.f8871c
            if (r4 == r1) goto Le4
            C2.a r1 = new C2.a
            r1.<init>(r0, r7)
            r4 = 14
            r15.c(r4, r1)
        Le4:
            J4.m4 r1 = r10.f8863a
            int r4 = r1.f8790A
            int r6 = r14.f8790A
            if (r4 == r6) goto Lf4
            C2.b r4 = new C2.b
            r4.<init>(r2, r5)
            r15.c(r7, r4)
        Lf4:
            boolean r4 = r1.f8817v
            boolean r6 = r14.f8817v
            if (r4 == r6) goto L103
            C2.c r4 = new C2.c
            r4.<init>(r2, r7)
            r6 = 5
            r15.c(r6, r4)
        L103:
            boolean r4 = r1.f8818x
            boolean r6 = r14.f8818x
            if (r4 == r6) goto L111
            C2.h r4 = new C2.h
            r4.<init>(r2)
            r15.c(r3, r4)
        L111:
            z3.E r3 = r1.f8803g
            z3.E r4 = r14.f8803g
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L125
            D9.k r3 = new D9.k
            r3.<init>(r2, r8)
            r4 = 12
            r15.c(r4, r3)
        L125:
            int r3 = r1.f8804h
            int r4 = r14.f8804h
            if (r3 == r4) goto L137
            J4.m1 r3 = new J4.m1
            r4 = 0
            r3.<init>(r2, r4)
            r6 = 8
            r15.c(r6, r3)
            goto L138
        L137:
            r4 = 0
        L138:
            boolean r3 = r1.f8805i
            boolean r6 = r14.f8805i
            if (r3 == r6) goto L148
            J4.n1 r3 = new J4.n1
            r3.<init>(r2)
            r6 = 9
            r15.c(r6, r3)
        L148:
            z3.f r3 = r1.f8812q
            z3.f r6 = r14.f8812q
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L15c
            D9.o r3 = new D9.o
            r3.<init>(r2, r8)
            r6 = 20
            r15.c(r6, r3)
        L15c:
            int r3 = r1.f8811p
            int r6 = r14.f8811p
            if (r3 == r6) goto L16c
            A6.g r3 = new A6.g
            r3.<init>(r2, r5)
            r5 = 21
            r15.c(r5, r3)
        L16c:
            z3.o r3 = r1.f8814s
            z3.o r5 = r14.f8814s
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L182
            I3.G r3 = new I3.G
            r5 = 1
            r3.<init>(r2, r5)
            r6 = 29
            r15.c(r6, r3)
            goto L183
        L182:
            r5 = 1
        L183:
            int r3 = r1.f8815t
            int r6 = r14.f8815t
            if (r3 != r6) goto L18f
            boolean r1 = r1.f8816u
            boolean r3 = r14.f8816u
            if (r1 == r3) goto L199
        L18f:
            A6.i r1 = new A6.i
            r1.<init>(r2, r8)
            r3 = 30
            r15.c(r3, r1)
        L199:
            z3.F$a r1 = r10.f8865c
            z3.F$a r3 = r2.f8865c
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1ad
            A6.j r1 = new A6.j
            r1.<init>(r2)
            r3 = 13
            r15.c(r3, r1)
        L1ad:
            J4.s4 r1 = r10.f8864b
            J4.s4 r3 = r2.f8864b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1d5
            J4.B r1 = r0.h()
            r1.getClass()
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Handler r6 = r1.f7998e
            android.os.Looper r6 = r6.getLooper()
            if (r3 != r6) goto L1cc
            r3 = r5
            goto L1cd
        L1cc:
            r3 = r4
        L1cd:
            F3.m.y(r3)
            J4.B$a r1 = r1.f7997d
            r1.y()
        L1d5:
            Uf.E<J4.f> r1 = r10.f8866d
            boolean r1 = r1.equals(r12)
            if (r1 != 0) goto L201
            J4.B r1 = r0.h()
            r1.getClass()
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Handler r6 = r1.f7998e
            android.os.Looper r6 = r6.getLooper()
            if (r3 != r6) goto L1f2
            r3 = r5
            goto L1f3
        L1f2:
            r3 = r4
        L1f3:
            F3.m.y(r3)
            J4.B$a r1 = r1.f7997d
            r1.getClass()
            J4.B.a.m()
            r1.j()
        L201:
            J4.t4 r1 = r2.f8868f
            if (r1 == 0) goto L223
            J4.B r0 = r0.h()
            r0.getClass()
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Handler r2 = r0.f7998e
            android.os.Looper r2 = r2.getLooper()
            if (r1 != r2) goto L21a
            r6 = r5
            goto L21b
        L21a:
            r6 = r4
        L21b:
            F3.m.y(r6)
            J4.B$a r0 = r0.f7997d
            r0.getClass()
        L223:
            r15.b()
            return
    }

    @Override // J4.B.b
    public final void v(int r13, int r14) {
            r12 = this;
            r0 = 1
            r1 = 0
            if (r13 < 0) goto L8
            if (r14 < r13) goto L8
            r2 = r0
            goto L9
        L8:
            r2 = r1
        L9:
            F3.m.n(r2)
            z3.M r2 = r12.getCurrentTimeline()
            int r2 = r2.o()
            int r14 = java.lang.Math.min(r14, r2)
            if (r13 >= r2) goto Lbd
            if (r13 != r14) goto L1e
            goto Lbd
        L1e:
            J4.o1$c r2 = r12.f8856p
            J4.m4 r2 = r2.f8863a
            z3.M r2 = r2.f8806j
            J4.o4 r2 = (J4.o4) r2
            r2.getClass()
            Uf.E$a r3 = new Uf.E$a
            r3.<init>()
            Uf.E<J4.o4$a> r4 = r2.f8902e
            Uf.E r5 = r4.J(r1, r13)
            r3.e(r5)
            int r5 = r4.size()
            Uf.E r4 = r4.J(r14, r5)
            r3.e(r4)
            J4.o4 r4 = new J4.o4
            Uf.l0 r3 = r3.g()
            J4.o4$a r2 = r2.f8903f
            r4.<init>(r3, r2)
            int r2 = r12.Z()
            int r3 = r14 - r13
            r5 = -1
            if (r2 >= r13) goto L57
            goto L5c
        L57:
            if (r2 >= r14) goto L5b
            r2 = r5
            goto L5c
        L5b:
            int r2 = r2 - r3
        L5c:
            if (r2 != r5) goto L7d
            int r2 = r4.o()
            int r2 = r2 - r0
            int r2 = C3.d0.j(r13, r1, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Currently playing item is removed. Assumes item at "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = " is the new current item"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.g(r0)
        L7d:
            J4.o1$c r0 = r12.f8856p
            J4.m4 r0 = r0.f8863a
            J4.m4 r6 = r0.m(r4, r2)
            J4.o1$c r5 = new J4.o1$c
            J4.o1$c r0 = r12.f8856p
            J4.s4 r7 = r0.f8864b
            android.os.Bundle r10 = r0.f8867e
            r11 = 0
            z3.F$a r8 = r0.f8865c
            Uf.E<J4.f> r9 = r0.f8866d
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r0 = 0
            r12.v0(r5, r0, r0)
            boolean r0 = r12.f8859s
            if (r0 == 0) goto Lbd
        L9d:
            if (r13 >= r14) goto Lbd
            J4.o1$d r0 = r12.f8853m
            java.util.List<K4.A$g> r0 = r0.f8872d
            int r0 = r0.size()
            if (r13 >= r0) goto Lbd
            K4.x r0 = r12.f8850i
            J4.o1$d r1 = r12.f8853m
            java.util.List<K4.A$g> r1 = r1.f8872d
            java.lang.Object r1 = r1.get(r13)
            K4.A$g r1 = (K4.A.g) r1
            K4.y r1 = r1.f10491a
            r0.e(r1)
            int r13 = r13 + 1
            goto L9d
        Lbd:
            return
    }

    public final void v0(J4.C1441o1.c r8, java.lang.Integer r9, java.lang.Integer r10) {
            r7 = this;
            J4.o1$d r2 = r7.f8853m
            r3 = 0
            r1 = 0
            r0 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            r0.u0(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // J4.B.b
    public final void w() {
            r0 = this;
            K4.x r0 = r0.f8850i
            K4.x$h r0 = r0.d()
            android.media.session.MediaController$TransportControls r0 = r0.f10671a
            r0.skipToPrevious()
            return
    }

    @Override // J4.B.b
    public final void x() {
            r0 = this;
            java.lang.String r0 = "Session doesn't support unmuting the player"
            C3.C1005x.g(r0)
            return
    }

    @Override // J4.B.b
    public final void y() {
            r0 = this;
            K4.x r0 = r0.f8850i
            K4.x$h r0 = r0.d()
            android.media.session.MediaController$TransportControls r0 = r0.f10671a
            r0.skipToNext()
            return
    }

    @Override // J4.B.b
    public final void z(int r10) {
            r9 = this;
            int r0 = r9.J()
            z3.o r1 = r9.Q()
            int r1 = r1.f86813b
            int r0 = r0 + (-1)
            if (r0 < r1) goto L2e
            boolean r1 = r9.d0()
            J4.o1$c r2 = new J4.o1$c
            J4.o1$c r3 = r9.f8856p
            J4.m4 r3 = r3.f8863a
            J4.m4 r3 = r3.c(r0, r1)
            J4.o1$c r0 = r9.f8856p
            J4.s4 r4 = r0.f8864b
            android.os.Bundle r7 = r0.f8867e
            r8 = 0
            z3.F$a r5 = r0.f8865c
            Uf.E<J4.f> r6 = r0.f8866d
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0 = 0
            r9.v0(r2, r0, r0)
        L2e:
            K4.x r9 = r9.f8850i
            K4.x$c r9 = r9.f10650a
            android.media.session.MediaController r9 = r9.f10659a
            r0 = -1
            r9.adjustVolume(r0, r10)
            return
    }
}
