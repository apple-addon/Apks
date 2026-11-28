package p230kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.io.Closeable {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final java.util.regex.Pattern f62913L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final kh.a.b f62914M = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p230kh.a.CallableC0743a f62915H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f62916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.File f62917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.File f62918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.io.File f62919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f62920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f62921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f62922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f62923h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.io.BufferedWriter f62924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, kh.a.d> f62925k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f62926x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.concurrent.ThreadPoolExecutor f62927y;

    /* JADX INFO: renamed from: kh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class CallableC0743a implements java.util.concurrent.Callable<java.lang.Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p230kh.a f62928a;

        public CallableC0743a(p230kh.a r1) {
                r0 = this;
                r0.<init>()
                r0.f62928a = r1
                return
        }

        @Override // java.util.concurrent.Callable
        public final java.lang.Void call() throws java.lang.Exception {
                r3 = this;
                kh.a r0 = r3.f62928a
                monitor-enter(r0)
                kh.a r1 = r3.f62928a     // Catch: java.lang.Throwable -> Lb
                java.io.BufferedWriter r2 = r1.f62924j     // Catch: java.lang.Throwable -> Lb
                if (r2 != 0) goto Ld
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                goto L23
            Lb:
                r3 = move-exception
                goto L25
            Ld:
                r1.r()     // Catch: java.lang.Throwable -> Lb
                kh.a r1 = r3.f62928a     // Catch: java.lang.Throwable -> Lb
                boolean r1 = r1.i()     // Catch: java.lang.Throwable -> Lb
                if (r1 == 0) goto L22
                kh.a r1 = r3.f62928a     // Catch: java.lang.Throwable -> Lb
                r1.n()     // Catch: java.lang.Throwable -> Lb
                kh.a r3 = r3.f62928a     // Catch: java.lang.Throwable -> Lb
                r1 = 0
                r3.l = r1     // Catch: java.lang.Throwable -> Lb
            L22:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            L23:
                r3 = 0
                return r3
            L25:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends java.io.OutputStream {
        @Override // java.io.OutputStream
        public final void write(int r1) throws java.io.IOException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final kh.a.d f62929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f62930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f62931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p230kh.a f62932d;

        /* JADX INFO: renamed from: kh.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0744a extends java.io.FilterOutputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kh.a.c f62933a;

            public C0744a(kh.a.c r1, java.io.FileOutputStream r2) {
                    r0 = this;
                    r0.f62933a = r1
                    r0.<init>(r2)
                    return
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                    r1 = this;
                    java.io.OutputStream r0 = r1.out     // Catch: java.io.IOException -> L6
                    r0.close()     // Catch: java.io.IOException -> L6
                    return
                L6:
                    kh.a$c r1 = r1.f62933a
                    r0 = 1
                    r1.f62931c = r0
                    return
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                    r1 = this;
                    java.io.OutputStream r0 = r1.out     // Catch: java.io.IOException -> L6
                    r0.flush()     // Catch: java.io.IOException -> L6
                    return
                L6:
                    kh.a$c r1 = r1.f62933a
                    r0 = 1
                    r1.f62931c = r0
                    return
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int r2) {
                    r1 = this;
                    java.io.OutputStream r0 = r1.out     // Catch: java.io.IOException -> L6
                    r0.write(r2)     // Catch: java.io.IOException -> L6
                    return
                L6:
                    kh.a$c r1 = r1.f62933a
                    r2 = 1
                    r1.f62931c = r2
                    return
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] r2, int r3, int r4) {
                    r1 = this;
                    java.io.OutputStream r0 = r1.out     // Catch: java.io.IOException -> L6
                    r0.write(r2, r3, r4)     // Catch: java.io.IOException -> L6
                    return
                L6:
                    kh.a$c r1 = r1.f62933a
                    r2 = 1
                    r1.f62931c = r2
                    return
            }
        }

        public c(p230kh.a r1, kh.a.d r2) {
                r0 = this;
                r0.<init>()
                r0.f62932d = r1
                r0.f62929a = r2
                boolean r2 = r2.f62936c
                if (r2 == 0) goto Ld
                r1 = 0
                goto L11
            Ld:
                int r1 = r1.f62922g
                boolean[] r1 = new boolean[r1]
            L11:
                r0.f62930b = r1
                return
        }

        public final void a() throws java.io.IOException {
                r2 = this;
                kh.a r0 = r2.f62932d
                r1 = 0
                p230kh.a.a(r0, r2, r1)
                return
        }

        public final java.io.OutputStream b() throws java.io.IOException {
                r5 = this;
                kh.a r0 = r5.f62932d
                monitor-enter(r0)
                kh.a$d r1 = r5.f62929a     // Catch: java.lang.Throwable -> L14
                kh.a$c r2 = r1.f62937d     // Catch: java.lang.Throwable -> L14
                if (r2 != r5) goto L37
                boolean r2 = r1.f62936c     // Catch: java.lang.Throwable -> L14
                r3 = 0
                if (r2 != 0) goto L16
                boolean[] r2 = r5.f62930b     // Catch: java.lang.Throwable -> L14
                r4 = 1
                r2[r3] = r4     // Catch: java.lang.Throwable -> L14
                goto L16
            L14:
                r5 = move-exception
                goto L3d
            L16:
                java.io.File r1 = r1.b(r3)     // Catch: java.lang.Throwable -> L14
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L14 java.io.FileNotFoundException -> L20
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L14 java.io.FileNotFoundException -> L20
                goto L2c
            L20:
                kh.a r2 = r5.f62932d     // Catch: java.lang.Throwable -> L14
                java.io.File r2 = r2.f62916a     // Catch: java.lang.Throwable -> L14
                r2.mkdirs()     // Catch: java.lang.Throwable -> L14
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L14 java.io.FileNotFoundException -> L33
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L14 java.io.FileNotFoundException -> L33
            L2c:
                kh.a$c$a r1 = new kh.a$c$a     // Catch: java.lang.Throwable -> L14
                r1.<init>(r5, r2)     // Catch: java.lang.Throwable -> L14
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                return r1
            L33:
                kh.a$b r5 = p230kh.a.f62914M     // Catch: java.lang.Throwable -> L14
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                return r5
            L37:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
                r5.<init>()     // Catch: java.lang.Throwable -> L14
                throw r5     // Catch: java.lang.Throwable -> L14
            L3d:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                throw r5
        }

        public final void c(java.lang.String r4) throws java.io.IOException {
                r3 = this;
                r0 = 0
                java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L16
                java.io.OutputStream r3 = r3.b()     // Catch: java.lang.Throwable -> L16
                java.nio.charset.Charset r2 = p230kh.c.f62947b     // Catch: java.lang.Throwable -> L16
                r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> L16
                r1.write(r4)     // Catch: java.lang.Throwable -> L13
                p230kh.c.a(r1)
                return
            L13:
                r3 = move-exception
                r0 = r1
                goto L17
            L16:
                r3 = move-exception
            L17:
                p230kh.c.a(r0)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f62934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f62935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f62936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public kh.a.c f62937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p230kh.a f62938e;

        public d(p230kh.a r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f62938e = r1
                r0.f62934a = r2
                int r1 = r1.f62922g
                long[] r1 = new long[r1]
                r0.f62935b = r1
                return
        }

        public final java.io.File a(int r4) {
                r3 = this;
                java.io.File r0 = new java.io.File
                kh.a r1 = r3.f62938e
                java.io.File r1 = r1.f62916a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = r3.f62934a
                r2.append(r3)
                java.lang.String r3 = "."
                r2.append(r3)
                r2.append(r4)
                java.lang.String r3 = r2.toString()
                r0.<init>(r1, r3)
                return r0
        }

        public final java.io.File b(int r4) {
                r3 = this;
                java.io.File r0 = new java.io.File
                kh.a r1 = r3.f62938e
                java.io.File r1 = r1.f62916a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = r3.f62934a
                r2.append(r3)
                java.lang.String r3 = "."
                r2.append(r3)
                r2.append(r4)
                java.lang.String r3 = ".tmp"
                r2.append(r3)
                java.lang.String r3 = r2.toString()
                r0.<init>(r1, r3)
                return r0
        }

        public final java.lang.String c() throws java.io.IOException {
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                long[] r6 = r6.f62935b
                int r1 = r6.length
                r2 = 0
            L9:
                if (r2 >= r1) goto L18
                r3 = r6[r2]
                r5 = 32
                r0.append(r5)
                r0.append(r3)
                int r2 = r2 + 1
                goto L9
            L18:
                java.lang.String r6 = r0.toString()
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e implements java.io.Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.InputStream[] f62939a;

        public e(java.io.InputStream[] r1) {
                r0 = this;
                r0.<init>()
                r0.f62939a = r1
                return
        }

        public final java.lang.String a() throws java.io.IOException {
                r5 = this;
                java.io.InputStream[] r5 = r5.f62939a
                r0 = 0
                r5 = r5[r0]
                java.io.InputStreamReader r1 = new java.io.InputStreamReader
                java.nio.charset.Charset r2 = p230kh.c.f62947b
                r1.<init>(r5, r2)
                java.io.StringWriter r5 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L20
                r5.<init>()     // Catch: java.lang.Throwable -> L20
                r2 = 1024(0x400, float:1.435E-42)
                char[] r2 = new char[r2]     // Catch: java.lang.Throwable -> L20
            L15:
                int r3 = r1.read(r2)     // Catch: java.lang.Throwable -> L20
                r4 = -1
                if (r3 == r4) goto L22
                r5.write(r2, r0, r3)     // Catch: java.lang.Throwable -> L20
                goto L15
            L20:
                r5 = move-exception
                goto L2a
            L22:
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L20
                r1.close()
                return r5
            L2a:
                r1.close()
                throw r5
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r3 = this;
                java.io.InputStream[] r3 = r3.f62939a
                int r0 = r3.length
                r1 = 0
            L4:
                if (r1 >= r0) goto Le
                r2 = r3[r1]
                p230kh.c.a(r2)
                int r1 = r1 + 1
                goto L4
            Le:
                return
        }
    }

    static {
            java.lang.String r0 = "[a-z0-9_-]{1,64}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p230kh.a.f62913L = r0
            kh.a$b r0 = new kh.a$b
            r0.<init>()
            p230kh.a.f62914M = r0
            return
    }

    public a(int r14, java.io.File r15) {
            r13 = this;
            r13.<init>()
            r0 = 0
            r13.f62923h = r0
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r3 = 1061158912(0x3f400000, float:0.75)
            r4 = 0
            r5 = 1
            r2.<init>(r4, r3, r5)
            r13.f62925k = r2
            r13.f62926x = r0
            java.util.concurrent.ThreadPoolExecutor r6 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r12 = new java.util.concurrent.LinkedBlockingQueue
            r12.<init>()
            r8 = 1
            r9 = 60
            r7 = 0
            r6.<init>(r7, r8, r9, r11, r12)
            r13.f62927y = r6
            kh.a$a r0 = new kh.a$a
            r0.<init>(r13)
            r13.f62915H = r0
            r13.f62916a = r15
            r13.f62920e = r14
            java.io.File r14 = new java.io.File
            java.lang.String r0 = "journal"
            r14.<init>(r15, r0)
            r13.f62917b = r14
            java.io.File r14 = new java.io.File
            java.lang.String r0 = "journal.tmp"
            r14.<init>(r15, r0)
            r13.f62918c = r14
            java.io.File r14 = new java.io.File
            java.lang.String r0 = "journal.bkp"
            r14.<init>(r15, r0)
            r13.f62919d = r14
            r13.f62922g = r5
            r14 = 104857600(0x6400000, double:5.1806538E-316)
            r13.f62921f = r14
            return
    }

    public static void a(p230kh.a r9, kh.a.c r10, boolean r11) throws java.io.IOException {
            monitor-enter(r9)
            kh.a$d r0 = r10.f62929a     // Catch: java.lang.Throwable -> L28
            kh.a$c r1 = r0.f62937d     // Catch: java.lang.Throwable -> L28
            if (r1 != r10) goto Lf4
            r1 = 0
            if (r11 == 0) goto L48
            boolean r2 = r0.f62936c     // Catch: java.lang.Throwable -> L28
            if (r2 != 0) goto L48
            r2 = r1
        Lf:
            int r3 = r9.f62922g     // Catch: java.lang.Throwable -> L28
            if (r2 >= r3) goto L48
            boolean[] r3 = r10.f62930b     // Catch: java.lang.Throwable -> L28
            boolean r3 = r3[r2]     // Catch: java.lang.Throwable -> L28
            if (r3 == 0) goto L2e
            java.io.File r3 = r0.b(r2)     // Catch: java.lang.Throwable -> L28
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> L28
            if (r3 != 0) goto L2b
            r10.a()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r9)
            return
        L28:
            r10 = move-exception
            goto Lfa
        L2b:
            int r2 = r2 + 1
            goto Lf
        L2e:
            r10.a()     // Catch: java.lang.Throwable -> L28
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L28
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r11.<init>()     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch: java.lang.Throwable -> L28
            r11.append(r2)     // Catch: java.lang.Throwable -> L28
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L28
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L28
            throw r10     // Catch: java.lang.Throwable -> L28
        L48:
            int r10 = r9.f62922g     // Catch: java.lang.Throwable -> L28
            if (r1 >= r10) goto L78
            java.io.File r10 = r0.b(r1)     // Catch: java.lang.Throwable -> L28
            if (r11 == 0) goto L72
            boolean r2 = r10.exists()     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L75
            java.io.File r2 = r0.a(r1)     // Catch: java.lang.Throwable -> L28
            r10.renameTo(r2)     // Catch: java.lang.Throwable -> L28
            long[] r10 = r0.f62935b     // Catch: java.lang.Throwable -> L28
            r3 = r10[r1]     // Catch: java.lang.Throwable -> L28
            long r5 = r2.length()     // Catch: java.lang.Throwable -> L28
            long[] r10 = r0.f62935b     // Catch: java.lang.Throwable -> L28
            r10[r1] = r5     // Catch: java.lang.Throwable -> L28
            long r7 = r9.f62923h     // Catch: java.lang.Throwable -> L28
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.f62923h = r7     // Catch: java.lang.Throwable -> L28
            goto L75
        L72:
            b(r10)     // Catch: java.lang.Throwable -> L28
        L75:
            int r1 = r1 + 1
            goto L48
        L78:
            int r10 = r9.l     // Catch: java.lang.Throwable -> L28
            r1 = 1
            int r10 = r10 + r1
            r9.l = r10     // Catch: java.lang.Throwable -> L28
            r10 = 0
            r0.f62937d = r10     // Catch: java.lang.Throwable -> L28
            boolean r10 = r0.f62936c     // Catch: java.lang.Throwable -> L28
            r10 = r10 | r11
            r2 = 10
            if (r10 == 0) goto Lb6
            r0.f62936c = r1     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f62924j     // Catch: java.lang.Throwable -> L28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r1.<init>()     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = "CLEAN "
            r1.append(r3)     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = r0.f62934a     // Catch: java.lang.Throwable -> L28
            r1.append(r3)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r0.c()     // Catch: java.lang.Throwable -> L28
            r1.append(r0)     // Catch: java.lang.Throwable -> L28
            r1.append(r2)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L28
            r10.write(r0)     // Catch: java.lang.Throwable -> L28
            if (r11 == 0) goto Ld8
            long r10 = r9.f62926x     // Catch: java.lang.Throwable -> L28
            r0 = 1
            long r10 = r10 + r0
            r9.f62926x = r10     // Catch: java.lang.Throwable -> L28
            goto Ld8
        Lb6:
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r10 = r9.f62925k     // Catch: java.lang.Throwable -> L28
            java.lang.String r11 = r0.f62934a     // Catch: java.lang.Throwable -> L28
            r10.remove(r11)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f62924j     // Catch: java.lang.Throwable -> L28
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r11.<init>()     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "REMOVE "
            r11.append(r1)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r0.f62934a     // Catch: java.lang.Throwable -> L28
            r11.append(r0)     // Catch: java.lang.Throwable -> L28
            r11.append(r2)     // Catch: java.lang.Throwable -> L28
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L28
            r10.write(r11)     // Catch: java.lang.Throwable -> L28
        Ld8:
            java.io.BufferedWriter r10 = r9.f62924j     // Catch: java.lang.Throwable -> L28
            r10.flush()     // Catch: java.lang.Throwable -> L28
            long r10 = r9.f62923h     // Catch: java.lang.Throwable -> L28
            long r0 = r9.f62921f     // Catch: java.lang.Throwable -> L28
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto Leb
            boolean r10 = r9.i()     // Catch: java.lang.Throwable -> L28
            if (r10 == 0) goto Lf2
        Leb:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.f62927y     // Catch: java.lang.Throwable -> L28
            kh.a$a r11 = r9.f62915H     // Catch: java.lang.Throwable -> L28
            r10.submit(r11)     // Catch: java.lang.Throwable -> L28
        Lf2:
            monitor-exit(r9)
            return
        Lf4:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L28
            r10.<init>()     // Catch: java.lang.Throwable -> L28
            throw r10     // Catch: java.lang.Throwable -> L28
        Lfa:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L28
            throw r10
    }

    public static void b(java.io.File r1) throws java.io.IOException {
            boolean r0 = r1.exists()
            if (r0 == 0) goto L13
            boolean r1 = r1.delete()
            if (r1 == 0) goto Ld
            goto L13
        Ld:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>()
            throw r1
        L13:
            return
    }

    public static p230kh.a j(int r6, java.io.File r7) throws java.io.IOException {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "journal.bkp"
            r0.<init>(r7, r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L22
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "journal"
            r1.<init>(r7, r2)
            boolean r2 = r1.exists()
            if (r2 == 0) goto L1e
            r0.delete()
            goto L22
        L1e:
            r2 = 0
            p(r0, r1, r2)
        L22:
            kh.a r0 = new kh.a
            r0.<init>(r6, r7)
            java.io.File r1 = r0.f62917b
            boolean r2 = r1.exists()
            if (r2 == 0) goto L77
            r0.l()     // Catch: java.io.IOException -> L4a
            r0.k()     // Catch: java.io.IOException -> L4a
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch: java.io.IOException -> L4a
            java.io.OutputStreamWriter r3 = new java.io.OutputStreamWriter     // Catch: java.io.IOException -> L4a
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L4a
            r5 = 1
            r4.<init>(r1, r5)     // Catch: java.io.IOException -> L4a
            java.nio.charset.Charset r1 = p230kh.c.f62946a     // Catch: java.io.IOException -> L4a
            r3.<init>(r4, r1)     // Catch: java.io.IOException -> L4a
            r2.<init>(r3)     // Catch: java.io.IOException -> L4a
            r0.f62924j = r2     // Catch: java.io.IOException -> L4a
            return r0
        L4a:
            r1 = move-exception
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "DiskLruCache "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r4 = " is corrupt: "
            r3.append(r4)
            java.lang.String r1 = r1.getMessage()
            r3.append(r1)
            java.lang.String r1 = ", removing"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.println(r1)
            r0.close()
            java.io.File r0 = r0.f62916a
            p230kh.c.b(r0)
        L77:
            r7.mkdirs()
            kh.a r0 = new kh.a
            r0.<init>(r6, r7)
            r0.n()
            return r0
    }

    public static void p(java.io.File r0, java.io.File r1, boolean r2) throws java.io.IOException {
            if (r2 == 0) goto L5
            b(r1)
        L5:
            boolean r0 = r0.renameTo(r1)
            if (r0 == 0) goto Lc
            return
        Lc:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>()
            throw r0
    }

    public static void t(java.lang.String r3) {
            java.util.regex.Pattern r0 = p230kh.a.f62913L
            java.util.regex.Matcher r0 = r0.matcher(r3)
            boolean r0 = r0.matches()
            if (r0 == 0) goto Ld
            return
        Ld:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "keys must match regex [a-z0-9_-]{1,64}: \""
            java.lang.String r2 = "\""
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public final kh.a.c c(java.lang.String r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "DIRTY "
            monitor-enter(r4)
            java.io.BufferedWriter r1 = r4.f62924j     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L4c
            t(r5)     // Catch: java.lang.Throwable -> L1f
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r1 = r4.f62925k     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L1f
            kh.a$d r1 = (kh.a.d) r1     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L21
            kh.a$d r1 = new kh.a$d     // Catch: java.lang.Throwable -> L1f
            r1.<init>(r4, r5)     // Catch: java.lang.Throwable -> L1f
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r2 = r4.f62925k     // Catch: java.lang.Throwable -> L1f
            r2.put(r5, r1)     // Catch: java.lang.Throwable -> L1f
            goto L28
        L1f:
            r5 = move-exception
            goto L54
        L21:
            kh.a$c r2 = r1.f62937d     // Catch: java.lang.Throwable -> L1f
            if (r2 == 0) goto L28
            monitor-exit(r4)
            r4 = 0
            return r4
        L28:
            kh.a$c r2 = new kh.a$c     // Catch: java.lang.Throwable -> L1f
            r2.<init>(r4, r1)     // Catch: java.lang.Throwable -> L1f
            r1.f62937d = r2     // Catch: java.lang.Throwable -> L1f
            java.io.BufferedWriter r1 = r4.f62924j     // Catch: java.lang.Throwable -> L1f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L1f
            r3.append(r5)     // Catch: java.lang.Throwable -> L1f
            r5 = 10
            r3.append(r5)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L1f
            r1.write(r5)     // Catch: java.lang.Throwable -> L1f
            java.io.BufferedWriter r5 = r4.f62924j     // Catch: java.lang.Throwable -> L1f
            r5.flush()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r4)
            return r2
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = "cache is closed"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L1f
            throw r5     // Catch: java.lang.Throwable -> L1f
        L54:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f
            throw r5
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws java.io.IOException {
            r2 = this;
            monitor-enter(r2)
            java.io.BufferedWriter r0 = r2.f62924j     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L7
            monitor-exit(r2)
            return
        L7:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2a
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r1 = r2.f62925k     // Catch: java.lang.Throwable -> L2a
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L2a
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2a
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2a
        L16:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L2a
            kh.a$d r1 = (kh.a.d) r1     // Catch: java.lang.Throwable -> L2a
            kh.a$c r1 = r1.f62937d     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L16
            r1.a()     // Catch: java.lang.Throwable -> L2a
            goto L16
        L2a:
            r0 = move-exception
            goto L39
        L2c:
            r2.r()     // Catch: java.lang.Throwable -> L2a
            java.io.BufferedWriter r0 = r2.f62924j     // Catch: java.lang.Throwable -> L2a
            r0.close()     // Catch: java.lang.Throwable -> L2a
            r0 = 0
            r2.f62924j = r0     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)
            return
        L39:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r0
    }

    public final synchronized kh.a.e h(java.lang.String r8) throws java.io.IOException {
            r7 = this;
            monitor-enter(r7)
            java.io.BufferedWriter r0 = r7.f62924j     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L7a
            t(r8)     // Catch: java.lang.Throwable -> L33
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r0 = r7.f62925k     // Catch: java.lang.Throwable -> L33
            java.lang.Object r0 = r0.get(r8)     // Catch: java.lang.Throwable -> L33
            kh.a$d r0 = (kh.a.d) r0     // Catch: java.lang.Throwable -> L33
            r1 = 0
            if (r0 != 0) goto L15
            monitor-exit(r7)
            return r1
        L15:
            boolean r2 = r0.f62936c     // Catch: java.lang.Throwable -> L33
            if (r2 != 0) goto L1b
            monitor-exit(r7)
            return r1
        L1b:
            int r2 = r7.f62922g     // Catch: java.lang.Throwable -> L33
            java.io.InputStream[] r2 = new java.io.InputStream[r2]     // Catch: java.lang.Throwable -> L33
            r3 = 0
            r4 = r3
        L21:
            int r5 = r7.f62922g     // Catch: java.lang.Throwable -> L33 java.io.FileNotFoundException -> L6a
            if (r4 >= r5) goto L35
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L33 java.io.FileNotFoundException -> L6a
            java.io.File r6 = r0.a(r4)     // Catch: java.lang.Throwable -> L33 java.io.FileNotFoundException -> L6a
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L33 java.io.FileNotFoundException -> L6a
            r2[r4] = r5     // Catch: java.lang.Throwable -> L33 java.io.FileNotFoundException -> L6a
            int r4 = r4 + 1
            goto L21
        L33:
            r8 = move-exception
            goto L82
        L35:
            int r0 = r7.l     // Catch: java.lang.Throwable -> L33
            int r0 = r0 + 1
            r7.l = r0     // Catch: java.lang.Throwable -> L33
            java.io.BufferedWriter r0 = r7.f62924j     // Catch: java.lang.Throwable -> L33
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33
            r1.<init>()     // Catch: java.lang.Throwable -> L33
            java.lang.String r3 = "READ "
            r1.append(r3)     // Catch: java.lang.Throwable -> L33
            r1.append(r8)     // Catch: java.lang.Throwable -> L33
            r8 = 10
            r1.append(r8)     // Catch: java.lang.Throwable -> L33
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Throwable -> L33
            r0.append(r8)     // Catch: java.lang.Throwable -> L33
            boolean r8 = r7.i()     // Catch: java.lang.Throwable -> L33
            if (r8 == 0) goto L63
            java.util.concurrent.ThreadPoolExecutor r8 = r7.f62927y     // Catch: java.lang.Throwable -> L33
            kh.a$a r0 = r7.f62915H     // Catch: java.lang.Throwable -> L33
            r8.submit(r0)     // Catch: java.lang.Throwable -> L33
        L63:
            kh.a$e r8 = new kh.a$e     // Catch: java.lang.Throwable -> L33
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r7)
            return r8
        L6a:
            int r8 = r7.f62922g     // Catch: java.lang.Throwable -> L33
            if (r3 >= r8) goto L78
            r8 = r2[r3]     // Catch: java.lang.Throwable -> L33
            if (r8 == 0) goto L78
            p230kh.c.a(r8)     // Catch: java.lang.Throwable -> L33
            int r3 = r3 + 1
            goto L6a
        L78:
            monitor-exit(r7)
            return r1
        L7a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "cache is closed"
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L33
            throw r8     // Catch: java.lang.Throwable -> L33
        L82:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L33
            throw r8
    }

    public final boolean i() {
            r2 = this;
            int r0 = r2.l
            r1 = 2000(0x7d0, float:2.803E-42)
            if (r0 < r1) goto L10
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r2 = r2.f62925k
            int r2 = r2.size()
            if (r0 < r2) goto L10
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
    }

    public final void k() throws java.io.IOException {
            r9 = this;
            java.io.File r0 = r9.f62918c
            b(r0)
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r0 = r9.f62925k
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r0.next()
            kh.a$d r1 = (kh.a.d) r1
            kh.a$c r2 = r1.f62937d
            int r3 = r9.f62922g
            r4 = 0
            if (r2 != 0) goto L30
        L22:
            if (r4 >= r3) goto Lf
            long r5 = r9.f62923h
            long[] r2 = r1.f62935b
            r7 = r2[r4]
            long r5 = r5 + r7
            r9.f62923h = r5
            int r4 = r4 + 1
            goto L22
        L30:
            r2 = 0
            r1.f62937d = r2
        L33:
            if (r4 >= r3) goto L46
            java.io.File r2 = r1.a(r4)
            b(r2)
            java.io.File r2 = r1.b(r4)
            b(r2)
            int r4 = r4 + 1
            goto L33
        L46:
            r0.remove()
            goto Lf
        L4a:
            return
    }

    public final void l() throws java.io.IOException {
            r9 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            kh.b r2 = new kh.b
            java.io.FileInputStream r3 = new java.io.FileInputStream
            java.io.File r4 = r9.f62917b
            r3.<init>(r4)
            java.nio.charset.Charset r4 = p230kh.c.f62946a
            r2.<init>(r3, r4)
            java.lang.String r3 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r6 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = "libcore.io.DiskLruCache"
            boolean r8 = r8.equals(r3)     // Catch: java.lang.Throwable -> L61
            if (r8 == 0) goto L70
            java.lang.String r8 = "1"
            boolean r8 = r8.equals(r4)     // Catch: java.lang.Throwable -> L61
            if (r8 == 0) goto L70
            int r8 = r9.f62920e     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = java.lang.Integer.toString(r8)     // Catch: java.lang.Throwable -> L61
            boolean r5 = r8.equals(r5)     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto L70
            int r5 = r9.f62922g     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = java.lang.Integer.toString(r5)     // Catch: java.lang.Throwable -> L61
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto L70
            java.lang.String r5 = ""
            boolean r5 = r5.equals(r7)     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto L70
            r0 = 0
        L57:
            java.lang.String r1 = r2.a()     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            r9.m(r1)     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            int r0 = r0 + 1
            goto L57
        L61:
            r9 = move-exception
            goto L99
        L63:
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r1 = r9.f62925k     // Catch: java.lang.Throwable -> L61
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L61
            int r0 = r0 - r1
            r9.l = r0     // Catch: java.lang.Throwable -> L61
            p230kh.c.a(r2)
            return
        L70:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L61
            r5.append(r3)     // Catch: java.lang.Throwable -> L61
            r5.append(r0)     // Catch: java.lang.Throwable -> L61
            r5.append(r4)     // Catch: java.lang.Throwable -> L61
            r5.append(r0)     // Catch: java.lang.Throwable -> L61
            r5.append(r6)     // Catch: java.lang.Throwable -> L61
            r5.append(r0)     // Catch: java.lang.Throwable -> L61
            r5.append(r7)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = "]"
            r5.append(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L61
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L61
            throw r9     // Catch: java.lang.Throwable -> L61
        L99:
            p230kh.c.a(r2)
            throw r9
    }

    public final void m(java.lang.String r8) throws java.io.IOException {
            r7 = this;
            r0 = 32
            int r1 = r8.indexOf(r0)
            java.lang.String r2 = "unexpected journal line: "
            r3 = -1
            if (r1 == r3) goto Lca
            int r4 = r1 + 1
            int r0 = r8.indexOf(r0, r4)
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r5 = r7.f62925k
            if (r0 != r3) goto L28
            java.lang.String r4 = r8.substring(r4)
            r6 = 6
            if (r1 != r6) goto L2c
            java.lang.String r6 = "REMOVE"
            boolean r6 = r8.startsWith(r6)
            if (r6 == 0) goto L2c
            r5.remove(r4)
            return
        L28:
            java.lang.String r4 = r8.substring(r4, r0)
        L2c:
            java.lang.Object r6 = r5.get(r4)
            kh.a$d r6 = (kh.a.d) r6
            if (r6 != 0) goto L3c
            kh.a$d r6 = new kh.a$d
            r6.<init>(r7, r4)
            r5.put(r4, r6)
        L3c:
            r4 = 5
            if (r0 == r3) goto L9e
            if (r1 != r4) goto L9e
            java.lang.String r5 = "CLEAN"
            boolean r5 = r8.startsWith(r5)
            if (r5 == 0) goto L9e
            r7 = 1
            int r0 = r0 + r7
            java.lang.String r8 = r8.substring(r0)
            java.lang.String r0 = " "
            java.lang.String[] r8 = r8.split(r0)
            r6.f62936c = r7
            r7 = 0
            r6.f62937d = r7
            int r7 = r8.length
            kh.a r0 = r6.f62938e
            int r0 = r0.f62922g
            if (r7 != r0) goto L88
            r7 = 0
        L62:
            int r0 = r8.length     // Catch: java.lang.NumberFormatException -> L72
            if (r7 >= r0) goto Lbf
            long[] r0 = r6.f62935b     // Catch: java.lang.NumberFormatException -> L72
            r1 = r8[r7]     // Catch: java.lang.NumberFormatException -> L72
            long r3 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L72
            r0[r7] = r3     // Catch: java.lang.NumberFormatException -> L72
            int r7 = r7 + 1
            goto L62
        L72:
            java.io.IOException r7 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r8 = java.util.Arrays.toString(r8)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L88:
            java.io.IOException r7 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r8 = java.util.Arrays.toString(r8)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L9e:
            if (r0 != r3) goto Lb2
            if (r1 != r4) goto Lb2
            java.lang.String r4 = "DIRTY"
            boolean r4 = r8.startsWith(r4)
            if (r4 == 0) goto Lb2
            kh.a$c r8 = new kh.a$c
            r8.<init>(r7, r6)
            r6.f62937d = r8
            return
        Lb2:
            if (r0 != r3) goto Lc0
            r7 = 4
            if (r1 != r7) goto Lc0
            java.lang.String r7 = "READ"
            boolean r7 = r8.startsWith(r7)
            if (r7 == 0) goto Lc0
        Lbf:
            return
        Lc0:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = r2.concat(r8)
            r7.<init>(r8)
            throw r7
        Lca:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = r2.concat(r8)
            r7.<init>(r8)
            throw r7
    }

    public final synchronized void n() throws java.io.IOException {
            r6 = this;
            monitor-enter(r6)
            java.io.BufferedWriter r0 = r6.f62924j     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto Lc
            r0.close()     // Catch: java.lang.Throwable -> L9
            goto Lc
        L9:
            r0 = move-exception
            goto Le8
        Lc:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L9
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L9
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L9
            java.io.File r3 = r6.f62918c     // Catch: java.lang.Throwable -> L9
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L9
            java.nio.charset.Charset r3 = p230kh.c.f62946a     // Catch: java.lang.Throwable -> L9
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L9
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L9
            java.lang.String r1 = "libcore.io.DiskLruCache"
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "1"
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            int r1 = r6.f62920e     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch: java.lang.Throwable -> L8a
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            int r1 = r6.f62922g     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch: java.lang.Throwable -> L8a
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L8a
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r1 = r6.f62925k     // Catch: java.lang.Throwable -> L8a
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L8a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L8a
        L5e:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L8a
            if (r2 == 0) goto Lad
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L8a
            kh.a$d r2 = (kh.a.d) r2     // Catch: java.lang.Throwable -> L8a
            kh.a$c r3 = r2.f62937d     // Catch: java.lang.Throwable -> L8a
            r4 = 10
            if (r3 == 0) goto L8c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r3.<init>()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r5 = "DIRTY "
            r3.append(r5)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = r2.f62934a     // Catch: java.lang.Throwable -> L8a
            r3.append(r2)     // Catch: java.lang.Throwable -> L8a
            r3.append(r4)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L8a
            r0.write(r2)     // Catch: java.lang.Throwable -> L8a
            goto L5e
        L8a:
            r1 = move-exception
            goto Le4
        L8c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r3.<init>()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r5 = "CLEAN "
            r3.append(r5)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r5 = r2.f62934a     // Catch: java.lang.Throwable -> L8a
            r3.append(r5)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = r2.c()     // Catch: java.lang.Throwable -> L8a
            r3.append(r2)     // Catch: java.lang.Throwable -> L8a
            r3.append(r4)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L8a
            r0.write(r2)     // Catch: java.lang.Throwable -> L8a
            goto L5e
        Lad:
            r0.close()     // Catch: java.lang.Throwable -> L9
            java.io.File r0 = r6.f62917b     // Catch: java.lang.Throwable -> L9
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L9
            r1 = 1
            if (r0 == 0) goto Lc0
            java.io.File r0 = r6.f62917b     // Catch: java.lang.Throwable -> L9
            java.io.File r2 = r6.f62919d     // Catch: java.lang.Throwable -> L9
            p(r0, r2, r1)     // Catch: java.lang.Throwable -> L9
        Lc0:
            java.io.File r0 = r6.f62918c     // Catch: java.lang.Throwable -> L9
            java.io.File r2 = r6.f62917b     // Catch: java.lang.Throwable -> L9
            r3 = 0
            p(r0, r2, r3)     // Catch: java.lang.Throwable -> L9
            java.io.File r0 = r6.f62919d     // Catch: java.lang.Throwable -> L9
            r0.delete()     // Catch: java.lang.Throwable -> L9
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L9
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L9
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L9
            java.io.File r4 = r6.f62917b     // Catch: java.lang.Throwable -> L9
            r3.<init>(r4, r1)     // Catch: java.lang.Throwable -> L9
            java.nio.charset.Charset r1 = p230kh.c.f62946a     // Catch: java.lang.Throwable -> L9
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L9
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L9
            r6.f62924j = r0     // Catch: java.lang.Throwable -> L9
            monitor-exit(r6)
            return
        Le4:
            r0.close()     // Catch: java.lang.Throwable -> L9
            throw r1     // Catch: java.lang.Throwable -> L9
        Le8:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    public final synchronized void o(java.lang.String r8) throws java.io.IOException {
            r7 = this;
            monitor-enter(r7)
            java.io.BufferedWriter r0 = r7.f62924j     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L8e
            t(r8)     // Catch: java.lang.Throwable -> L45
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r0 = r7.f62925k     // Catch: java.lang.Throwable -> L45
            java.lang.Object r0 = r0.get(r8)     // Catch: java.lang.Throwable -> L45
            kh.a$d r0 = (kh.a.d) r0     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L8c
            kh.a$c r1 = r0.f62937d     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L18
            goto L8c
        L18:
            r1 = 0
        L19:
            int r2 = r7.f62922g     // Catch: java.lang.Throwable -> L45
            if (r1 >= r2) goto L57
            java.io.File r2 = r0.a(r1)     // Catch: java.lang.Throwable -> L45
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L47
            boolean r3 = r2.delete()     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L2e
            goto L47
        L2e:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L45
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            r0.<init>()     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = "failed to delete "
            r0.append(r1)     // Catch: java.lang.Throwable -> L45
            r0.append(r2)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L45
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L45
            throw r8     // Catch: java.lang.Throwable -> L45
        L45:
            r8 = move-exception
            goto L96
        L47:
            long r2 = r7.f62923h     // Catch: java.lang.Throwable -> L45
            long[] r4 = r0.f62935b     // Catch: java.lang.Throwable -> L45
            r5 = r4[r1]     // Catch: java.lang.Throwable -> L45
            long r2 = r2 - r5
            r7.f62923h = r2     // Catch: java.lang.Throwable -> L45
            r2 = 0
            r4[r1] = r2     // Catch: java.lang.Throwable -> L45
            int r1 = r1 + 1
            goto L19
        L57:
            int r0 = r7.l     // Catch: java.lang.Throwable -> L45
            int r0 = r0 + 1
            r7.l = r0     // Catch: java.lang.Throwable -> L45
            java.io.BufferedWriter r0 = r7.f62924j     // Catch: java.lang.Throwable -> L45
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            r1.<init>()     // Catch: java.lang.Throwable -> L45
            java.lang.String r2 = "REMOVE "
            r1.append(r2)     // Catch: java.lang.Throwable -> L45
            r1.append(r8)     // Catch: java.lang.Throwable -> L45
            r2 = 10
            r1.append(r2)     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L45
            r0.append(r1)     // Catch: java.lang.Throwable -> L45
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r0 = r7.f62925k     // Catch: java.lang.Throwable -> L45
            r0.remove(r8)     // Catch: java.lang.Throwable -> L45
            boolean r8 = r7.i()     // Catch: java.lang.Throwable -> L45
            if (r8 == 0) goto L8a
            java.util.concurrent.ThreadPoolExecutor r8 = r7.f62927y     // Catch: java.lang.Throwable -> L45
            kh.a$a r0 = r7.f62915H     // Catch: java.lang.Throwable -> L45
            r8.submit(r0)     // Catch: java.lang.Throwable -> L45
        L8a:
            monitor-exit(r7)
            return
        L8c:
            monitor-exit(r7)
            return
        L8e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "cache is closed"
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L45
            throw r8     // Catch: java.lang.Throwable -> L45
        L96:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L45
            throw r8
    }

    public final void r() throws java.io.IOException {
            r4 = this;
        L0:
            long r0 = r4.f62923h
            long r2 = r4.f62921f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L22
            java.util.LinkedHashMap<java.lang.String, kh.a$d> r0 = r4.f62925k
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r4.o(r0)
            goto L0
        L22:
            return
    }
}
