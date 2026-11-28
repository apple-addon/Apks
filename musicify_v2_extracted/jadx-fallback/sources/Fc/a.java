package Fc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.io.Closeable {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Fc.a.CallableC0049a f4340H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f4341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.File f4342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.File f4343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.io.File f4344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4348h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.io.BufferedWriter f4349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, Fc.a.d> f4350k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f4351x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.concurrent.ThreadPoolExecutor f4352y;

    /* JADX INFO: renamed from: Fc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class CallableC0049a implements java.util.concurrent.Callable<java.lang.Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Fc.a f4353a;

        public CallableC0049a(Fc.a r1) {
                r0 = this;
                r0.<init>()
                r0.f4353a = r1
                return
        }

        @Override // java.util.concurrent.Callable
        public final java.lang.Void call() throws java.lang.Exception {
                r3 = this;
                Fc.a r0 = r3.f4353a
                monitor-enter(r0)
                Fc.a r1 = r3.f4353a     // Catch: java.lang.Throwable -> Lb
                java.io.BufferedWriter r2 = r1.f4349j     // Catch: java.lang.Throwable -> Lb
                if (r2 != 0) goto Ld
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                goto L23
            Lb:
                r3 = move-exception
                goto L25
            Ld:
                r1.t()     // Catch: java.lang.Throwable -> Lb
                Fc.a r1 = r3.f4353a     // Catch: java.lang.Throwable -> Lb
                boolean r1 = r1.k()     // Catch: java.lang.Throwable -> Lb
                if (r1 == 0) goto L22
                Fc.a r1 = r3.f4353a     // Catch: java.lang.Throwable -> Lb
                r1.p()     // Catch: java.lang.Throwable -> Lb
                Fc.a r3 = r3.f4353a     // Catch: java.lang.Throwable -> Lb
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
    public static final class b implements java.util.concurrent.ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final synchronized java.lang.Thread newThread(java.lang.Runnable r3) {
                r2 = this;
                monitor-enter(r2)
                java.lang.Thread r0 = new java.lang.Thread     // Catch: java.lang.Throwable -> Le
                java.lang.String r1 = "glide-disk-lru-cache-thread"
                r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> Le
                r3 = 1
                r0.setPriority(r3)     // Catch: java.lang.Throwable -> Le
                monitor-exit(r2)
                return r0
            Le:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.a.d f4354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f4355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Fc.a f4357d;

        public c(Fc.a r1, Fc.a.d r2) {
                r0 = this;
                r0.<init>()
                r0.f4357d = r1
                r0.f4354a = r2
                boolean r2 = r2.f4362e
                if (r2 == 0) goto Ld
                r1 = 0
                goto L11
            Ld:
                int r1 = r1.f4347g
                boolean[] r1 = new boolean[r1]
            L11:
                r0.f4355b = r1
                return
        }

        public final void a() throws java.io.IOException {
                r2 = this;
                Fc.a r0 = r2.f4357d
                r1 = 0
                Fc.a.a(r0, r2, r1)
                return
        }

        public final java.io.File b() throws java.io.IOException {
                r5 = this;
                Fc.a r0 = r5.f4357d
                monitor-enter(r0)
                Fc.a$d r1 = r5.f4354a     // Catch: java.lang.Throwable -> L14
                Fc.a$c r2 = r1.f4363f     // Catch: java.lang.Throwable -> L14
                if (r2 != r5) goto L23
                boolean r2 = r1.f4362e     // Catch: java.lang.Throwable -> L14
                r3 = 0
                if (r2 != 0) goto L16
                boolean[] r2 = r5.f4355b     // Catch: java.lang.Throwable -> L14
                r4 = 1
                r2[r3] = r4     // Catch: java.lang.Throwable -> L14
                goto L16
            L14:
                r5 = move-exception
                goto L29
            L16:
                java.io.File[] r1 = r1.f4361d     // Catch: java.lang.Throwable -> L14
                r1 = r1[r3]     // Catch: java.lang.Throwable -> L14
                Fc.a r5 = r5.f4357d     // Catch: java.lang.Throwable -> L14
                java.io.File r5 = r5.f4341a     // Catch: java.lang.Throwable -> L14
                r5.mkdirs()     // Catch: java.lang.Throwable -> L14
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                return r1
            L23:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
                r5.<init>()     // Catch: java.lang.Throwable -> L14
                throw r5     // Catch: java.lang.Throwable -> L14
            L29:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f4358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f4359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.io.File[] f4360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.io.File[] f4361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Fc.a.c f4363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Fc.a f4364g;

        public d(Fc.a r7, java.lang.String r8) {
                r6 = this;
                r6.<init>()
                r6.f4364g = r7
                r6.f4358a = r8
                int r0 = r7.f4347g
                long[] r1 = new long[r0]
                r6.f4359b = r1
                java.io.File[] r1 = new java.io.File[r0]
                r6.f4360c = r1
                java.io.File[] r0 = new java.io.File[r0]
                r6.f4361d = r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r8)
                r8 = 46
                r0.append(r8)
                int r8 = r0.length()
                r1 = 0
            L24:
                int r2 = r7.f4347g
                if (r1 >= r2) goto L52
                r0.append(r1)
                java.io.File[] r2 = r6.f4360c
                java.io.File r3 = new java.io.File
                java.lang.String r4 = r0.toString()
                java.io.File r5 = r7.f4341a
                r3.<init>(r5, r4)
                r2[r1] = r3
                java.lang.String r2 = ".tmp"
                r0.append(r2)
                java.io.File[] r2 = r6.f4361d
                java.io.File r3 = new java.io.File
                java.lang.String r4 = r0.toString()
                r3.<init>(r5, r4)
                r2[r1] = r3
                r0.setLength(r8)
                int r1 = r1 + 1
                goto L24
            L52:
                return
        }

        public final java.lang.String a() throws java.io.IOException {
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                long[] r6 = r6.f4359b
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
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.File[] f4365a;

        public e(java.io.File[] r1) {
                r0 = this;
                r0.<init>()
                r0.f4365a = r1
                return
        }
    }

    public a(java.io.File r17, long r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            r0.<init>()
            r2 = 0
            r0.f4348h = r2
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r5 = 1061158912(0x3f400000, float:0.75)
            r6 = 0
            r7 = 1
            r4.<init>(r6, r5, r7)
            r0.f4350k = r4
            r0.f4351x = r2
            java.util.concurrent.ThreadPoolExecutor r8 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r14 = new java.util.concurrent.LinkedBlockingQueue
            r14.<init>()
            Fc.a$b r15 = new Fc.a$b
            r15.<init>()
            r10 = 1
            r11 = 60
            r9 = 0
            r8.<init>(r9, r10, r11, r13, r14, r15)
            r0.f4352y = r8
            Fc.a$a r2 = new Fc.a$a
            r2.<init>(r0)
            r0.f4340H = r2
            r0.f4341a = r1
            r0.f4345e = r7
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "journal"
            r2.<init>(r1, r3)
            r0.f4342b = r2
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "journal.tmp"
            r2.<init>(r1, r3)
            r0.f4343c = r2
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "journal.bkp"
            r2.<init>(r1, r3)
            r0.f4344d = r2
            r0.f4347g = r7
            r1 = r18
            r0.f4346f = r1
            return
    }

    public static void a(Fc.a r9, Fc.a.c r10, boolean r11) throws java.io.IOException {
            monitor-enter(r9)
            Fc.a$d r0 = r10.f4354a     // Catch: java.lang.Throwable -> L28
            Fc.a$c r1 = r0.f4363f     // Catch: java.lang.Throwable -> L28
            if (r1 != r10) goto Lf2
            r1 = 0
            if (r11 == 0) goto L48
            boolean r2 = r0.f4362e     // Catch: java.lang.Throwable -> L28
            if (r2 != 0) goto L48
            r2 = r1
        Lf:
            int r3 = r9.f4347g     // Catch: java.lang.Throwable -> L28
            if (r2 >= r3) goto L48
            boolean[] r3 = r10.f4355b     // Catch: java.lang.Throwable -> L28
            boolean r3 = r3[r2]     // Catch: java.lang.Throwable -> L28
            if (r3 == 0) goto L2e
            java.io.File[] r3 = r0.f4361d     // Catch: java.lang.Throwable -> L28
            r3 = r3[r2]     // Catch: java.lang.Throwable -> L28
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> L28
            if (r3 != 0) goto L2b
            r10.a()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r9)
            return
        L28:
            r10 = move-exception
            goto Lf8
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
            int r10 = r9.f4347g     // Catch: java.lang.Throwable -> L28
            if (r1 >= r10) goto L78
            java.io.File[] r10 = r0.f4361d     // Catch: java.lang.Throwable -> L28
            r10 = r10[r1]     // Catch: java.lang.Throwable -> L28
            if (r11 == 0) goto L72
            boolean r2 = r10.exists()     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L75
            java.io.File[] r2 = r0.f4360c     // Catch: java.lang.Throwable -> L28
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L28
            r10.renameTo(r2)     // Catch: java.lang.Throwable -> L28
            long[] r10 = r0.f4359b     // Catch: java.lang.Throwable -> L28
            r3 = r10[r1]     // Catch: java.lang.Throwable -> L28
            long r5 = r2.length()     // Catch: java.lang.Throwable -> L28
            long[] r10 = r0.f4359b     // Catch: java.lang.Throwable -> L28
            r10[r1] = r5     // Catch: java.lang.Throwable -> L28
            long r7 = r9.f4348h     // Catch: java.lang.Throwable -> L28
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.f4348h = r7     // Catch: java.lang.Throwable -> L28
            goto L75
        L72:
            c(r10)     // Catch: java.lang.Throwable -> L28
        L75:
            int r1 = r1 + 1
            goto L48
        L78:
            int r10 = r9.l     // Catch: java.lang.Throwable -> L28
            r1 = 1
            int r10 = r10 + r1
            r9.l = r10     // Catch: java.lang.Throwable -> L28
            r10 = 0
            r0.f4363f = r10     // Catch: java.lang.Throwable -> L28
            boolean r10 = r0.f4362e     // Catch: java.lang.Throwable -> L28
            r10 = r10 | r11
            r2 = 10
            r3 = 32
            if (r10 == 0) goto Lb7
            r0.f4362e = r1     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "CLEAN"
            r10.append(r1)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            r10.append(r3)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = r0.f4358a     // Catch: java.lang.Throwable -> L28
            r10.append(r1)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r0.a()     // Catch: java.lang.Throwable -> L28
            r10.append(r0)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            r10.append(r2)     // Catch: java.lang.Throwable -> L28
            if (r11 == 0) goto Ld6
            long r10 = r9.f4351x     // Catch: java.lang.Throwable -> L28
            r0 = 1
            long r10 = r10 + r0
            r9.f4351x = r10     // Catch: java.lang.Throwable -> L28
            goto Ld6
        Lb7:
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r10 = r9.f4350k     // Catch: java.lang.Throwable -> L28
            java.lang.String r11 = r0.f4358a     // Catch: java.lang.Throwable -> L28
            r10.remove(r11)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            java.lang.String r11 = "REMOVE"
            r10.append(r11)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            r10.append(r3)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            java.lang.String r11 = r0.f4358a     // Catch: java.lang.Throwable -> L28
            r10.append(r11)     // Catch: java.lang.Throwable -> L28
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            r10.append(r2)     // Catch: java.lang.Throwable -> L28
        Ld6:
            java.io.BufferedWriter r10 = r9.f4349j     // Catch: java.lang.Throwable -> L28
            i(r10)     // Catch: java.lang.Throwable -> L28
            long r10 = r9.f4348h     // Catch: java.lang.Throwable -> L28
            long r0 = r9.f4346f     // Catch: java.lang.Throwable -> L28
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto Le9
            boolean r10 = r9.k()     // Catch: java.lang.Throwable -> L28
            if (r10 == 0) goto Lf0
        Le9:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.f4352y     // Catch: java.lang.Throwable -> L28
            Fc.a$a r11 = r9.f4340H     // Catch: java.lang.Throwable -> L28
            r10.submit(r11)     // Catch: java.lang.Throwable -> L28
        Lf0:
            monitor-exit(r9)
            return
        Lf2:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L28
            r10.<init>()     // Catch: java.lang.Throwable -> L28
            throw r10     // Catch: java.lang.Throwable -> L28
        Lf8:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L28
            throw r10
    }

    @android.annotation.TargetApi(26)
    public static void b(java.io.BufferedWriter r2) throws java.io.IOException {
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.getThreadPolicy()
            android.os.StrictMode$ThreadPolicy$Builder r1 = new android.os.StrictMode$ThreadPolicy$Builder
            r1.<init>(r0)
            android.os.StrictMode$ThreadPolicy$Builder r1 = r1.permitUnbufferedIo()
            android.os.StrictMode$ThreadPolicy r1 = r1.build()
            android.os.StrictMode.setThreadPolicy(r1)
            r2.close()     // Catch: java.lang.Throwable -> L1b
            android.os.StrictMode.setThreadPolicy(r0)
            return
        L1b:
            r2 = move-exception
            android.os.StrictMode.setThreadPolicy(r0)
            throw r2
    }

    public static void c(java.io.File r1) throws java.io.IOException {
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

    @android.annotation.TargetApi(26)
    public static void i(java.io.BufferedWriter r2) throws java.io.IOException {
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.getThreadPolicy()
            android.os.StrictMode$ThreadPolicy$Builder r1 = new android.os.StrictMode$ThreadPolicy$Builder
            r1.<init>(r0)
            android.os.StrictMode$ThreadPolicy$Builder r1 = r1.permitUnbufferedIo()
            android.os.StrictMode$ThreadPolicy r1 = r1.build()
            android.os.StrictMode.setThreadPolicy(r1)
            r2.flush()     // Catch: java.lang.Throwable -> L1b
            android.os.StrictMode.setThreadPolicy(r0)
            return
        L1b:
            r2 = move-exception
            android.os.StrictMode.setThreadPolicy(r0)
            throw r2
    }

    public static Fc.a l(java.io.File r5, long r6) throws java.io.IOException {
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L75
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "journal.bkp"
            r0.<init>(r5, r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L28
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "journal"
            r1.<init>(r5, r2)
            boolean r2 = r1.exists()
            if (r2 == 0) goto L24
            r0.delete()
            goto L28
        L24:
            r2 = 0
            r(r0, r1, r2)
        L28:
            Fc.a r0 = new Fc.a
            r0.<init>(r5, r6)
            java.io.File r1 = r0.f4342b
            boolean r1 = r1.exists()
            if (r1 == 0) goto L69
            r0.n()     // Catch: java.io.IOException -> L3c
            r0.m()     // Catch: java.io.IOException -> L3c
            return r0
        L3c:
            r1 = move-exception
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "DiskLruCache "
            r3.<init>(r4)
            r3.append(r5)
            java.lang.String r4 = " is corrupt: "
            r3.append(r4)
            java.lang.String r1 = r1.getMessage()
            r3.append(r1)
            java.lang.String r1 = ", removing"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.println(r1)
            r0.close()
            java.io.File r0 = r0.f4341a
            Fc.c.a(r0)
        L69:
            r5.mkdirs()
            Fc.a r0 = new Fc.a
            r0.<init>(r5, r6)
            r0.p()
            return r0
        L75:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "maxSize <= 0"
            r5.<init>(r6)
            throw r5
    }

    public static void r(java.io.File r0, java.io.File r1, boolean r2) throws java.io.IOException {
            if (r2 == 0) goto L5
            c(r1)
        L5:
            boolean r0 = r0.renameTo(r1)
            if (r0 == 0) goto Lc
            return
        Lc:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>()
            throw r0
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws java.io.IOException {
            r2 = this;
            monitor-enter(r2)
            java.io.BufferedWriter r0 = r2.f4349j     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L7
            monitor-exit(r2)
            return
        L7:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2a
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r1 = r2.f4350k     // Catch: java.lang.Throwable -> L2a
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L2a
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2a
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2a
        L16:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L2a
            Fc.a$d r1 = (Fc.a.d) r1     // Catch: java.lang.Throwable -> L2a
            Fc.a$c r1 = r1.f4363f     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L16
            r1.a()     // Catch: java.lang.Throwable -> L2a
            goto L16
        L2a:
            r0 = move-exception
            goto L39
        L2c:
            r2.t()     // Catch: java.lang.Throwable -> L2a
            java.io.BufferedWriter r0 = r2.f4349j     // Catch: java.lang.Throwable -> L2a
            b(r0)     // Catch: java.lang.Throwable -> L2a
            r0 = 0
            r2.f4349j = r0     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)
            return
        L39:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r0
    }

    public final Fc.a.c h(java.lang.String r4) throws java.io.IOException {
            r3 = this;
            monitor-enter(r3)
            java.io.BufferedWriter r0 = r3.f4349j     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L4b
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r0 = r3.f4350k     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L1a
            Fc.a$d r0 = (Fc.a.d) r0     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L1c
            Fc.a$d r0 = new Fc.a$d     // Catch: java.lang.Throwable -> L1a
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L1a
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r1 = r3.f4350k     // Catch: java.lang.Throwable -> L1a
            r1.put(r4, r0)     // Catch: java.lang.Throwable -> L1a
            goto L23
        L1a:
            r4 = move-exception
            goto L53
        L1c:
            Fc.a$c r1 = r0.f4363f     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L23
            monitor-exit(r3)
            r3 = 0
            return r3
        L23:
            Fc.a$c r1 = new Fc.a$c     // Catch: java.lang.Throwable -> L1a
            r1.<init>(r3, r0)     // Catch: java.lang.Throwable -> L1a
            r0.f4363f = r1     // Catch: java.lang.Throwable -> L1a
            java.io.BufferedWriter r0 = r3.f4349j     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = "DIRTY"
            r0.append(r2)     // Catch: java.lang.Throwable -> L1a
            java.io.BufferedWriter r0 = r3.f4349j     // Catch: java.lang.Throwable -> L1a
            r2 = 32
            r0.append(r2)     // Catch: java.lang.Throwable -> L1a
            java.io.BufferedWriter r0 = r3.f4349j     // Catch: java.lang.Throwable -> L1a
            r0.append(r4)     // Catch: java.lang.Throwable -> L1a
            java.io.BufferedWriter r4 = r3.f4349j     // Catch: java.lang.Throwable -> L1a
            r0 = 10
            r4.append(r0)     // Catch: java.lang.Throwable -> L1a
            java.io.BufferedWriter r4 = r3.f4349j     // Catch: java.lang.Throwable -> L1a
            i(r4)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)
            return r1
        L4b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = "cache is closed"
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L1a
            throw r4     // Catch: java.lang.Throwable -> L1a
        L53:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r4
    }

    public final synchronized Fc.a.e j(java.lang.String r7) throws java.io.IOException {
            r6 = this;
            monitor-enter(r6)
            java.io.BufferedWriter r0 = r6.f4349j     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L63
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r0 = r6.f4350k     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L2b
            Fc.a$d r0 = (Fc.a.d) r0     // Catch: java.lang.Throwable -> L2b
            r1 = 0
            if (r0 != 0) goto L12
            monitor-exit(r6)
            return r1
        L12:
            boolean r2 = r0.f4362e     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L18
            monitor-exit(r6)
            return r1
        L18:
            java.io.File[] r2 = r0.f4360c     // Catch: java.lang.Throwable -> L2b
            int r3 = r2.length     // Catch: java.lang.Throwable -> L2b
            r4 = 0
        L1c:
            if (r4 >= r3) goto L2d
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L2b
            boolean r5 = r5.exists()     // Catch: java.lang.Throwable -> L2b
            if (r5 != 0) goto L28
            monitor-exit(r6)
            return r1
        L28:
            int r4 = r4 + 1
            goto L1c
        L2b:
            r7 = move-exception
            goto L6b
        L2d:
            int r1 = r6.l     // Catch: java.lang.Throwable -> L2b
            int r1 = r1 + 1
            r6.l = r1     // Catch: java.lang.Throwable -> L2b
            java.io.BufferedWriter r1 = r6.f4349j     // Catch: java.lang.Throwable -> L2b
            java.lang.String r2 = "READ"
            r1.append(r2)     // Catch: java.lang.Throwable -> L2b
            java.io.BufferedWriter r1 = r6.f4349j     // Catch: java.lang.Throwable -> L2b
            r2 = 32
            r1.append(r2)     // Catch: java.lang.Throwable -> L2b
            java.io.BufferedWriter r1 = r6.f4349j     // Catch: java.lang.Throwable -> L2b
            r1.append(r7)     // Catch: java.lang.Throwable -> L2b
            java.io.BufferedWriter r7 = r6.f4349j     // Catch: java.lang.Throwable -> L2b
            r1 = 10
            r7.append(r1)     // Catch: java.lang.Throwable -> L2b
            boolean r7 = r6.k()     // Catch: java.lang.Throwable -> L2b
            if (r7 == 0) goto L5a
            java.util.concurrent.ThreadPoolExecutor r7 = r6.f4352y     // Catch: java.lang.Throwable -> L2b
            Fc.a$a r1 = r6.f4340H     // Catch: java.lang.Throwable -> L2b
            r7.submit(r1)     // Catch: java.lang.Throwable -> L2b
        L5a:
            Fc.a$e r7 = new Fc.a$e     // Catch: java.lang.Throwable -> L2b
            java.io.File[] r0 = r0.f4360c     // Catch: java.lang.Throwable -> L2b
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r6)
            return r7
        L63:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = "cache is closed"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            throw r7     // Catch: java.lang.Throwable -> L2b
        L6b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2b
            throw r7
    }

    public final boolean k() {
            r2 = this;
            int r0 = r2.l
            r1 = 2000(0x7d0, float:2.803E-42)
            if (r0 < r1) goto L10
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r2 = r2.f4350k
            int r2 = r2.size()
            if (r0 < r2) goto L10
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
    }

    public final void m() throws java.io.IOException {
            r9 = this;
            java.io.File r0 = r9.f4343c
            c(r0)
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r0 = r9.f4350k
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r0.next()
            Fc.a$d r1 = (Fc.a.d) r1
            Fc.a$c r2 = r1.f4363f
            int r3 = r9.f4347g
            r4 = 0
            if (r2 != 0) goto L30
        L22:
            if (r4 >= r3) goto Lf
            long r5 = r9.f4348h
            long[] r2 = r1.f4359b
            r7 = r2[r4]
            long r5 = r5 + r7
            r9.f4348h = r5
            int r4 = r4 + 1
            goto L22
        L30:
            r2 = 0
            r1.f4363f = r2
        L33:
            if (r4 >= r3) goto L46
            java.io.File[] r2 = r1.f4360c
            r2 = r2[r4]
            c(r2)
            java.io.File[] r2 = r1.f4361d
            r2 = r2[r4]
            c(r2)
            int r4 = r4 + 1
            goto L33
        L46:
            r0.remove()
            goto Lf
        L4a:
            return
    }

    public final void n() throws java.io.IOException {
            r10 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            Fc.b r2 = new Fc.b
            java.io.FileInputStream r3 = new java.io.FileInputStream
            java.io.File r4 = r10.f4342b
            r3.<init>(r4)
            java.nio.charset.Charset r5 = Fc.c.f4372a
            r2.<init>(r3, r5)
            java.lang.String r3 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r6 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = r2.a()     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = "libcore.io.DiskLruCache"
            boolean r9 = r9.equals(r3)     // Catch: java.lang.Throwable -> L61
            if (r9 == 0) goto L8f
            java.lang.String r9 = "1"
            boolean r9 = r9.equals(r5)     // Catch: java.lang.Throwable -> L61
            if (r9 == 0) goto L8f
            int r9 = r10.f4345e     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch: java.lang.Throwable -> L61
            boolean r6 = r9.equals(r6)     // Catch: java.lang.Throwable -> L61
            if (r6 == 0) goto L8f
            int r6 = r10.f4347g     // Catch: java.lang.Throwable -> L61
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch: java.lang.Throwable -> L61
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L61
            if (r6 == 0) goto L8f
            java.lang.String r6 = ""
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Throwable -> L61
            if (r6 == 0) goto L8f
            r0 = 0
        L57:
            java.lang.String r1 = r2.a()     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            r10.o(r1)     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            int r0 = r0 + 1
            goto L57
        L61:
            r10 = move-exception
            goto Lb8
        L63:
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r1 = r10.f4350k     // Catch: java.lang.Throwable -> L61
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L61
            int r0 = r0 - r1
            r10.l = r0     // Catch: java.lang.Throwable -> L61
            int r0 = r2.f4370e     // Catch: java.lang.Throwable -> L61
            r1 = -1
            if (r0 != r1) goto L75
            r10.p()     // Catch: java.lang.Throwable -> L61
            goto L89
        L75:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L61
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L61
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L61
            r5 = 1
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L61
            java.nio.charset.Charset r4 = Fc.c.f4372a     // Catch: java.lang.Throwable -> L61
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L61
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L61
            r10.f4349j = r0     // Catch: java.lang.Throwable -> L61
        L89:
            r2.close()     // Catch: java.lang.Exception -> L8c java.lang.RuntimeException -> L8d
        L8c:
            return
        L8d:
            r10 = move-exception
            throw r10
        L8f:
            java.io.IOException r10 = new java.io.IOException     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L61
            r4.append(r3)     // Catch: java.lang.Throwable -> L61
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            r4.append(r5)     // Catch: java.lang.Throwable -> L61
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            r4.append(r7)     // Catch: java.lang.Throwable -> L61
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            r4.append(r8)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = "]"
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L61
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L61
            throw r10     // Catch: java.lang.Throwable -> L61
        Lb8:
            r2.close()     // Catch: java.lang.Exception -> Lbb java.lang.RuntimeException -> Lbc
        Lbb:
            throw r10
        Lbc:
            r10 = move-exception
            throw r10
    }

    public final void o(java.lang.String r8) throws java.io.IOException {
            r7 = this;
            r0 = 32
            int r1 = r8.indexOf(r0)
            java.lang.String r2 = "unexpected journal line: "
            r3 = -1
            if (r1 == r3) goto Lca
            int r4 = r1 + 1
            int r0 = r8.indexOf(r0, r4)
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r5 = r7.f4350k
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
            Fc.a$d r6 = (Fc.a.d) r6
            if (r6 != 0) goto L3c
            Fc.a$d r6 = new Fc.a$d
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
            r6.f4362e = r7
            r7 = 0
            r6.f4363f = r7
            int r7 = r8.length
            Fc.a r0 = r6.f4364g
            int r0 = r0.f4347g
            if (r7 != r0) goto L88
            r7 = 0
        L62:
            int r0 = r8.length     // Catch: java.lang.NumberFormatException -> L72
            if (r7 >= r0) goto Lbf
            long[] r0 = r6.f4359b     // Catch: java.lang.NumberFormatException -> L72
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
            Fc.a$c r8 = new Fc.a$c
            r8.<init>(r7, r6)
            r6.f4363f = r8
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

    public final synchronized void p() throws java.io.IOException {
            r6 = this;
            monitor-enter(r6)
            java.io.BufferedWriter r0 = r6.f4349j     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L8
            b(r0)     // Catch: java.lang.Throwable -> Lbd
        L8:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> Lbd
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> Lbd
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lbd
            java.io.File r3 = r6.f4343c     // Catch: java.lang.Throwable -> Lbd
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Lbd
            java.nio.charset.Charset r3 = Fc.c.f4372a     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lbd
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r1 = "libcore.io.DiskLruCache"
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "1"
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            int r1 = r6.f4345e     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch: java.lang.Throwable -> L86
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            int r1 = r6.f4347g     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch: java.lang.Throwable -> L86
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch: java.lang.Throwable -> L86
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r1 = r6.f4350k     // Catch: java.lang.Throwable -> L86
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L86
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L86
        L5a:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L86
            if (r2 == 0) goto La9
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L86
            Fc.a$d r2 = (Fc.a.d) r2     // Catch: java.lang.Throwable -> L86
            Fc.a$c r3 = r2.f4363f     // Catch: java.lang.Throwable -> L86
            r4 = 10
            if (r3 == 0) goto L88
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L86
            r3.<init>()     // Catch: java.lang.Throwable -> L86
            java.lang.String r5 = "DIRTY "
            r3.append(r5)     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = r2.f4358a     // Catch: java.lang.Throwable -> L86
            r3.append(r2)     // Catch: java.lang.Throwable -> L86
            r3.append(r4)     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L86
            r0.write(r2)     // Catch: java.lang.Throwable -> L86
            goto L5a
        L86:
            r1 = move-exception
            goto Le3
        L88:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L86
            r3.<init>()     // Catch: java.lang.Throwable -> L86
            java.lang.String r5 = "CLEAN "
            r3.append(r5)     // Catch: java.lang.Throwable -> L86
            java.lang.String r5 = r2.f4358a     // Catch: java.lang.Throwable -> L86
            r3.append(r5)     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = r2.a()     // Catch: java.lang.Throwable -> L86
            r3.append(r2)     // Catch: java.lang.Throwable -> L86
            r3.append(r4)     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L86
            r0.write(r2)     // Catch: java.lang.Throwable -> L86
            goto L5a
        La9:
            b(r0)     // Catch: java.lang.Throwable -> Lbd
            java.io.File r0 = r6.f4342b     // Catch: java.lang.Throwable -> Lbd
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> Lbd
            r1 = 1
            if (r0 == 0) goto Lbf
            java.io.File r0 = r6.f4342b     // Catch: java.lang.Throwable -> Lbd
            java.io.File r2 = r6.f4344d     // Catch: java.lang.Throwable -> Lbd
            r(r0, r2, r1)     // Catch: java.lang.Throwable -> Lbd
            goto Lbf
        Lbd:
            r0 = move-exception
            goto Le7
        Lbf:
            java.io.File r0 = r6.f4343c     // Catch: java.lang.Throwable -> Lbd
            java.io.File r2 = r6.f4342b     // Catch: java.lang.Throwable -> Lbd
            r3 = 0
            r(r0, r2, r3)     // Catch: java.lang.Throwable -> Lbd
            java.io.File r0 = r6.f4344d     // Catch: java.lang.Throwable -> Lbd
            r0.delete()     // Catch: java.lang.Throwable -> Lbd
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> Lbd
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> Lbd
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lbd
            java.io.File r4 = r6.f4342b     // Catch: java.lang.Throwable -> Lbd
            r3.<init>(r4, r1)     // Catch: java.lang.Throwable -> Lbd
            java.nio.charset.Charset r1 = Fc.c.f4372a     // Catch: java.lang.Throwable -> Lbd
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> Lbd
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lbd
            r6.f4349j = r0     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r6)
            return
        Le3:
            b(r0)     // Catch: java.lang.Throwable -> Lbd
            throw r1     // Catch: java.lang.Throwable -> Lbd
        Le7:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lbd
            throw r0
    }

    public final void t() throws java.io.IOException {
            r8 = this;
        L0:
            long r0 = r8.f4348h
            long r2 = r8.f4346f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lb4
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r0 = r8.f4350k
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            monitor-enter(r8)
            java.io.BufferedWriter r1 = r8.f4349j     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto Laa
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r1 = r8.f4350k     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L60
            Fc.a$d r1 = (Fc.a.d) r1     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto La7
            Fc.a$c r2 = r1.f4363f     // Catch: java.lang.Throwable -> L60
            if (r2 == 0) goto L33
            goto La7
        L33:
            r2 = 0
        L34:
            int r3 = r8.f4347g     // Catch: java.lang.Throwable -> L60
            if (r2 >= r3) goto L72
            java.io.File[] r3 = r1.f4360c     // Catch: java.lang.Throwable -> L60
            r3 = r3[r2]     // Catch: java.lang.Throwable -> L60
            boolean r4 = r3.exists()     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L62
            boolean r4 = r3.delete()     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L49
            goto L62
        L49:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r1.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r2 = "failed to delete "
            r1.append(r2)     // Catch: java.lang.Throwable -> L60
            r1.append(r3)     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L60
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L60:
            r0 = move-exception
            goto Lb2
        L62:
            long r3 = r8.f4348h     // Catch: java.lang.Throwable -> L60
            long[] r5 = r1.f4359b     // Catch: java.lang.Throwable -> L60
            r6 = r5[r2]     // Catch: java.lang.Throwable -> L60
            long r3 = r3 - r6
            r8.f4348h = r3     // Catch: java.lang.Throwable -> L60
            r3 = 0
            r5[r2] = r3     // Catch: java.lang.Throwable -> L60
            int r2 = r2 + 1
            goto L34
        L72:
            int r1 = r8.l     // Catch: java.lang.Throwable -> L60
            int r1 = r1 + 1
            r8.l = r1     // Catch: java.lang.Throwable -> L60
            java.io.BufferedWriter r1 = r8.f4349j     // Catch: java.lang.Throwable -> L60
            java.lang.String r2 = "REMOVE"
            r1.append(r2)     // Catch: java.lang.Throwable -> L60
            java.io.BufferedWriter r1 = r8.f4349j     // Catch: java.lang.Throwable -> L60
            r2 = 32
            r1.append(r2)     // Catch: java.lang.Throwable -> L60
            java.io.BufferedWriter r1 = r8.f4349j     // Catch: java.lang.Throwable -> L60
            r1.append(r0)     // Catch: java.lang.Throwable -> L60
            java.io.BufferedWriter r1 = r8.f4349j     // Catch: java.lang.Throwable -> L60
            r2 = 10
            r1.append(r2)     // Catch: java.lang.Throwable -> L60
            java.util.LinkedHashMap<java.lang.String, Fc.a$d> r1 = r8.f4350k     // Catch: java.lang.Throwable -> L60
            r1.remove(r0)     // Catch: java.lang.Throwable -> L60
            boolean r0 = r8.k()     // Catch: java.lang.Throwable -> L60
            if (r0 == 0) goto La4
            java.util.concurrent.ThreadPoolExecutor r0 = r8.f4352y     // Catch: java.lang.Throwable -> L60
            Fc.a$a r1 = r8.f4340H     // Catch: java.lang.Throwable -> L60
            r0.submit(r1)     // Catch: java.lang.Throwable -> L60
        La4:
            monitor-exit(r8)
            goto L0
        La7:
            monitor-exit(r8)
            goto L0
        Laa:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = "cache is closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        Lb2:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L60
            throw r0
        Lb4:
            return
    }
}
