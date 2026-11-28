package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T> implements Ak.InterfaceC0950d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ak.D f691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object[] f693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jk.InterfaceC5166e.a f694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ak.InterfaceC0954h<jk.F, T> f695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jk.InterfaceC5166e f697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Throwable f698h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f699j;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements jk.InterfaceC5167f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ak.InterfaceC0952f f700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ak.v f701b;

        public a(Ak.v r1, Ak.InterfaceC0952f r2) {
                r0 = this;
                r0.<init>()
                r0.f701b = r1
                r0.f700a = r2
                return
        }

        @Override // jk.InterfaceC5167f
        public final void onFailure(jk.InterfaceC5166e r1, java.io.IOException r2) {
                r0 = this;
                Ak.f r1 = r0.f700a     // Catch: java.lang.Throwable -> L8
                Ak.v r0 = r0.f701b     // Catch: java.lang.Throwable -> L8
                r1.c(r0, r2)     // Catch: java.lang.Throwable -> L8
                return
            L8:
                r0 = move-exception
                Ak.K.n(r0)
                r0.printStackTrace()
                return
        }

        @Override // jk.InterfaceC5167f
        public final void onResponse(jk.InterfaceC5166e r1, jk.D r2) {
                r0 = this;
                Ak.f r1 = r0.f700a
                Ak.v r0 = r0.f701b
                Ak.E r2 = r0.c(r2)     // Catch: java.lang.Throwable -> L14
                r1.g(r0, r2)     // Catch: java.lang.Throwable -> Lc
                return
            Lc:
                r0 = move-exception
                Ak.K.n(r0)
                r0.printStackTrace()
                goto L23
            L14:
                r2 = move-exception
                Ak.K.n(r2)
                r1.c(r0, r2)     // Catch: java.lang.Throwable -> L1c
                goto L23
            L1c:
                r0 = move-exception
                Ak.K.n(r0)
                r0.printStackTrace()
            L23:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends jk.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.F f702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final wk.C f703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.io.IOException f704c;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends wk.n {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Ak.v.b f705b;

            public a(Ak.v.b r1, wk.InterfaceC6718h r2) {
                    r0 = this;
                    r0.f705b = r1
                    r0.<init>(r2)
                    return
            }

            @Override // wk.n, wk.I
            public final long m0(wk.C6716f r1, long r2) throws java.io.IOException {
                    r0 = this;
                    long r0 = super.m0(r1, r2)     // Catch: java.io.IOException -> L5
                    return r0
                L5:
                    r1 = move-exception
                    Ak.v$b r0 = r0.f705b
                    r0.f704c = r1
                    throw r1
            }
        }

        public b(jk.F r2) {
                r1 = this;
                r1.<init>()
                r1.f702a = r2
                Ak.v$b$a r0 = new Ak.v$b$a
                wk.h r2 = r2.h()
                r0.<init>(r1, r2)
                wk.C r2 = wk.v.b(r0)
                r1.f703b = r2
                return
        }

        @Override // jk.F
        public final long b() {
                r2 = this;
                jk.F r2 = r2.f702a
                long r0 = r2.b()
                return r0
        }

        @Override // jk.F
        public final jk.w c() {
                r0 = this;
                jk.F r0 = r0.f702a
                jk.w r0 = r0.c()
                return r0
        }

        @Override // jk.F, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r0 = this;
                jk.F r0 = r0.f702a
                r0.close()
                return
        }

        @Override // jk.F
        public final wk.InterfaceC6718h h() {
                r0 = this;
                wk.C r0 = r0.f703b
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends jk.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.w f706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f707b;

        public c(jk.w r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f706a = r1
                r0.f707b = r2
                return
        }

        @Override // jk.F
        public final long b() {
                r2 = this;
                long r0 = r2.f707b
                return r0
        }

        @Override // jk.F
        public final jk.w c() {
                r0 = this;
                jk.w r0 = r0.f706a
                return r0
        }

        @Override // jk.F
        public final wk.InterfaceC6718h h() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Cannot read raw response body of a converted body."
                r1.<init>(r0)
                throw r1
        }
    }

    public v(Ak.D r1, java.lang.Object r2, java.lang.Object[] r3, jk.InterfaceC5166e.a r4, Ak.InterfaceC0954h<jk.F, T> r5) {
            r0 = this;
            r0.<init>()
            r0.f691a = r1
            r0.f692b = r2
            r0.f693c = r3
            r0.f694d = r4
            r0.f695e = r5
            return
    }

    @Override // Ak.InterfaceC0950d
    public final synchronized boolean L() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f699j     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public final jk.InterfaceC5166e a() throws java.io.IOException {
            r14 = this;
            Ak.D r0 = r14.f691a
            r0.getClass()
            java.lang.Object[] r1 = r14.f693c
            int r2 = r1.length
            Ak.z<?>[] r3 = r0.f597j
            int r4 = r3.length
            if (r2 != r4) goto L102
            Ak.C r5 = new Ak.C
            boolean r12 = r0.f595h
            boolean r13 = r0.f596i
            java.lang.String r6 = r0.f590c
            jk.u r7 = r0.f589b
            java.lang.String r8 = r0.f591d
            jk.t r9 = r0.f592e
            jk.w r10 = r0.f593f
            boolean r11 = r0.f594g
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r4 = r0.f598k
            if (r4 == 0) goto L28
            int r2 = r2 + (-1)
        L28:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r2)
            r6 = 0
            r7 = r6
        L2f:
            if (r7 >= r2) goto L40
            r8 = r1[r7]
            r4.add(r8)
            r8 = r3[r7]
            r9 = r1[r7]
            r8.a(r5, r9)
            int r7 = r7 + 1
            goto L2f
        L40:
            jk.u$a r1 = r5.f578d
            r2 = 0
            if (r1 == 0) goto L4a
            jk.u r1 = r1.b()
            goto L64
        L4a:
            java.lang.String r1 = r5.f577c
            jk.u r3 = r5.f576b
            r3.getClass()
            java.lang.String r7 = "link"
            kotlin.jvm.internal.l.g(r1, r7)
            jk.u$a r1 = r3.g(r1)
            if (r1 == 0) goto L61
            jk.u r1 = r1.b()
            goto L62
        L61:
            r1 = r2
        L62:
            if (r1 == 0) goto Le4
        L64:
            jk.C r3 = r5.f585k
            if (r3 != 0) goto La2
            jk.q$a r7 = r5.f584j
            if (r7 == 0) goto L76
            jk.q r3 = new jk.q
            java.util.ArrayList r2 = r7.f61440a
            java.util.ArrayList r6 = r7.f61441b
            r3.<init>(r2, r6)
            goto La2
        L76:
            jk.x$a r7 = r5.f583i
            if (r7 == 0) goto L98
            java.util.ArrayList r2 = r7.f61487c
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L90
            jk.x r3 = new jk.x
            wk.i r6 = r7.f61485a
            jk.w r7 = r7.f61486b
            java.util.List r2 = kk.b.x(r2)
            r3.<init>(r6, r7, r2)
            goto La2
        L90:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Multipart body must have at least one part."
            r14.<init>(r0)
            throw r14
        L98:
            boolean r7 = r5.f582h
            if (r7 == 0) goto La2
            byte[] r3 = new byte[r6]
            jk.B r3 = jk.C.a.a(r6, r2, r3)
        La2:
            jk.w r2 = r5.f581g
            jk.t$a r6 = r5.f580f
            if (r2 == 0) goto Lb8
            if (r3 == 0) goto Lb1
            Ak.C$a r7 = new Ak.C$a
            r7.<init>(r3, r2)
            r3 = r7
            goto Lb8
        Lb1:
            java.lang.String r7 = "Content-Type"
            java.lang.String r2 = r2.f61472a
            r6.a(r7, r2)
        Lb8:
            jk.A$a r2 = r5.f579e
            r2.getClass()
            r2.f61284a = r1
            jk.t r1 = r6.e()
            r2.e(r1)
            java.lang.String r1 = r5.f575a
            r2.f(r1, r3)
            Ak.p r1 = new Ak.p
            java.lang.reflect.Method r0 = r0.f588a
            java.lang.Object r3 = r14.f692b
            r1.<init>(r3, r0, r4)
            java.lang.Class<Ak.p> r0 = Ak.p.class
            r2.g(r0, r1)
            jk.A r0 = r2.b()
            jk.e$a r14 = r14.f694d
            nk.e r14 = r14.a(r0)
            return r14
        Le4:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Malformed URL. Base: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = ", Relative: "
            r0.append(r1)
            java.lang.String r1 = r5.f577c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L102:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Argument count ("
            java.lang.String r1 = ") doesn't match expected count ("
            java.lang.StringBuilder r0 = J3.C1334e.c(r2, r0, r1)
            int r1 = r3.length
            java.lang.String r2 = ")"
            java.lang.String r0 = G8.m.b(r1, r2, r0)
            r14.<init>(r0)
            throw r14
    }

    public final jk.InterfaceC5166e b() throws java.io.IOException {
            r1 = this;
            jk.e r0 = r1.f697g
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.Throwable r0 = r1.f698h
            if (r0 == 0) goto L1a
            boolean r1 = r0 instanceof java.io.IOException
            if (r1 != 0) goto L17
            boolean r1 = r0 instanceof java.lang.RuntimeException
            if (r1 == 0) goto L14
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0
            throw r0
        L14:
            java.lang.Error r0 = (java.lang.Error) r0
            throw r0
        L17:
            java.io.IOException r0 = (java.io.IOException) r0
            throw r0
        L1a:
            jk.e r0 = r1.a()     // Catch: java.lang.Throwable -> L21
            r1.f697g = r0     // Catch: java.lang.Throwable -> L21
            return r0
        L21:
            r0 = move-exception
            Ak.K.n(r0)
            r1.f698h = r0
            throw r0
    }

    public final Ak.E<T> c(jk.D r7) throws java.io.IOException {
            r6 = this;
            jk.F r0 = r7.f61299g
            jk.D$a r7 = r7.h()
            Ak.v$c r1 = new Ak.v$c
            jk.w r2 = r0.c()
            long r3 = r0.b()
            r1.<init>(r2, r3)
            r7.f61311g = r1
            jk.D r7 = r7.a()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            int r3 = r7.f61296d
            if (r3 < r1) goto L69
            r1 = 300(0x12c, float:4.2E-43)
            if (r3 < r1) goto L25
            goto L69
        L25:
            r1 = 204(0xcc, float:2.86E-43)
            java.lang.String r4 = "rawResponse must be successful response"
            if (r3 == r1) goto L54
            r1 = 205(0xcd, float:2.87E-43)
            if (r3 != r1) goto L30
            goto L54
        L30:
            Ak.v$b r1 = new Ak.v$b
            r1.<init>(r0)
            Ak.h<jk.F, T> r6 = r6.f695e     // Catch: java.lang.RuntimeException -> L4d
            java.lang.Object r6 = r6.convert(r1)     // Catch: java.lang.RuntimeException -> L4d
            boolean r0 = r7.c()     // Catch: java.lang.RuntimeException -> L4d
            if (r0 == 0) goto L47
            Ak.E r0 = new Ak.E     // Catch: java.lang.RuntimeException -> L4d
            r0.<init>(r7, r6)     // Catch: java.lang.RuntimeException -> L4d
            return r0
        L47:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.RuntimeException -> L4d
            r6.<init>(r4)     // Catch: java.lang.RuntimeException -> L4d
            throw r6     // Catch: java.lang.RuntimeException -> L4d
        L4d:
            r6 = move-exception
            java.io.IOException r7 = r1.f704c
            if (r7 != 0) goto L53
            throw r6
        L53:
            throw r7
        L54:
            r0.close()
            boolean r6 = r7.c()
            if (r6 == 0) goto L63
            Ak.E r6 = new Ak.E
            r6.<init>(r7, r2)
            return r6
        L63:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
        L69:
            wk.f r6 = new wk.f     // Catch: java.lang.Throwable -> L99
            r6.<init>()     // Catch: java.lang.Throwable -> L99
            wk.h r1 = r0.h()     // Catch: java.lang.Throwable -> L99
            r1.T(r6)     // Catch: java.lang.Throwable -> L99
            jk.w r1 = r0.c()     // Catch: java.lang.Throwable -> L99
            long r3 = r0.b()     // Catch: java.lang.Throwable -> L99
            jk.E r5 = new jk.E     // Catch: java.lang.Throwable -> L99
            r5.<init>(r1, r3, r6)     // Catch: java.lang.Throwable -> L99
            boolean r6 = r7.c()     // Catch: java.lang.Throwable -> L99
            if (r6 != 0) goto L91
            Ak.E r6 = new Ak.E     // Catch: java.lang.Throwable -> L99
            r6.<init>(r7, r2)     // Catch: java.lang.Throwable -> L99
            r0.close()
            return r6
        L91:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L99
            java.lang.String r7 = "rawResponse should not be successful response"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L99
            throw r6     // Catch: java.lang.Throwable -> L99
        L99:
            r6 = move-exception
            r0.close()
            throw r6
    }

    @Override // Ak.InterfaceC0950d
    public final void cancel() {
            r1 = this;
            r0 = 1
            r1.f696f = r0
            monitor-enter(r1)
            jk.e r0 = r1.f697g     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto Lc
            r0.cancel()
        Lc:
            return
        Ld:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    @Override // Ak.InterfaceC0950d
    public final Ak.InterfaceC0950d clone() {
            r6 = this;
            Ak.v r0 = new Ak.v
            java.lang.Object r2 = r6.f692b
            java.lang.Object[] r3 = r6.f693c
            Ak.D r1 = r6.f691a
            jk.e$a r4 = r6.f694d
            Ak.h<jk.F, T> r5 = r6.f695e
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final java.lang.Object m1clone() throws java.lang.CloneNotSupportedException {
            r6 = this;
            Ak.v r0 = new Ak.v
            java.lang.Object r2 = r6.f692b
            java.lang.Object[] r3 = r6.f693c
            Ak.D r1 = r6.f691a
            jk.e$a r4 = r6.f694d
            Ak.h<jk.F, T> r5 = r6.f695e
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // Ak.InterfaceC0950d
    public final Ak.E<T> d() throws java.io.IOException {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f699j     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1f
            r0 = 1
            r2.f699j = r0     // Catch: java.lang.Throwable -> L1d
            jk.e r0 = r2.b()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r2.f696f
            if (r1 == 0) goto L14
            r0.cancel()
        L14:
            jk.D r0 = r0.d()
            Ak.E r2 = r2.c(r0)
            return r2
        L1d:
            r0 = move-exception
            goto L27
        L1f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = "Already executed."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1d
            throw r0     // Catch: java.lang.Throwable -> L1d
        L27:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
    }

    @Override // Ak.InterfaceC0950d
    public final boolean isCanceled() {
            r2 = this;
            boolean r0 = r2.f696f
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            monitor-enter(r2)
            jk.e r0 = r2.f697g     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            boolean r0 = r0.isCanceled()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            goto L15
        L12:
            r0 = move-exception
            goto L17
        L14:
            r1 = 0
        L15:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r1
        L17:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    @Override // Ak.InterfaceC0950d
    public final void l0(Ak.InterfaceC0952f<T> r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f699j     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L38
            r0 = 1
            r3.f699j = r0     // Catch: java.lang.Throwable -> L1f
            jk.e r0 = r3.f697g     // Catch: java.lang.Throwable -> L1f
            java.lang.Throwable r1 = r3.f698h     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L21
            if (r1 != 0) goto L21
            jk.e r2 = r3.a()     // Catch: java.lang.Throwable -> L18
            r3.f697g = r2     // Catch: java.lang.Throwable -> L18
            r0 = r2
            goto L21
        L18:
            r1 = move-exception
            Ak.K.n(r1)     // Catch: java.lang.Throwable -> L1f
            r3.f698h = r1     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r4 = move-exception
            goto L40
        L21:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L28
            r4.c(r3, r1)
            return
        L28:
            boolean r1 = r3.f696f
            if (r1 == 0) goto L2f
            r0.cancel()
        L2f:
            Ak.v$a r1 = new Ak.v$a
            r1.<init>(r3, r4)
            r0.z0(r1)
            return
        L38:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = "Already executed."
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L1f
            throw r4     // Catch: java.lang.Throwable -> L1f
        L40:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            throw r4
    }

    @Override // Ak.InterfaceC0950d
    public final synchronized jk.A u() {
            r3 = this;
            monitor-enter(r3)
            jk.e r0 = r3.b()     // Catch: java.lang.Throwable -> Lb java.io.IOException -> Ld
            jk.A r0 = r0.u()     // Catch: java.lang.Throwable -> Lb java.io.IOException -> Ld
            monitor-exit(r3)
            return r0
        Lb:
            r0 = move-exception
            goto L16
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lb
            java.lang.String r2 = "Unable to create request."
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lb
            throw r1     // Catch: java.lang.Throwable -> Lb
        L16:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }
}
