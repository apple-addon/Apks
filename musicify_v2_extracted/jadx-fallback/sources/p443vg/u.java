package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p443vg.C6358m f77837s = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f77838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p443vg.E f77839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p443vg.A f77840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p481xg.o f77841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p462wg.i f77842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p443vg.K f77843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bg.g f77844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p443vg.C6346a f77845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p481xg.f f77846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p385sg.c f77847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J4.P0 f77848k;
    public final p443vg.C6357l l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p443vg.S f77849m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p443vg.D f77850n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ve.l<java.lang.Boolean> f77851o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ve.l<java.lang.Boolean> f77852p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ve.l<java.lang.Void> f77853q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f77854r;

    static {
            vg.m r0 = new vg.m
            r0.<init>()
            p443vg.u.f77837s = r0
            return
    }

    public u(android.content.Context r3, p443vg.K r4, p443vg.E r5, Bg.g r6, p443vg.A r7, p443vg.C6346a r8, p481xg.o r9, p481xg.f r10, p443vg.S r11, p385sg.c r12, J4.P0 r13, p443vg.C6357l r14, p462wg.i r15) {
            r2 = this;
            r2.<init>()
            Ve.l r0 = new Ve.l
            r0.<init>()
            r2.f77851o = r0
            Ve.l r0 = new Ve.l
            r0.<init>()
            r2.f77852p = r0
            Ve.l r0 = new Ve.l
            r0.<init>()
            r2.f77853q = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.f77854r = r0
            r2.f77838a = r3
            r2.f77843f = r4
            r2.f77839b = r5
            r2.f77844g = r6
            r2.f77840c = r7
            r2.f77845h = r8
            r2.f77841d = r9
            r2.f77846i = r10
            r2.f77847j = r12
            r2.f77848k = r13
            r2.l = r14
            r2.f77849m = r11
            r2.f77842e = r15
            return
    }

    public static Ve.F a(p443vg.u r7) {
            r7.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            vg.m r1 = p443vg.u.f77837s
            Bg.g r2 = r7.f77844g
            java.io.File r2 = r2.f1436c
            java.io.File[] r1 = r2.listFiles(r1)
            java.util.List r1 = Bg.g.f(r1)
            java.util.Iterator r1 = r1.iterator()
        L1a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r1.next()
            java.io.File r2 = (java.io.File) r2
            java.lang.String r3 = r2.getName()     // Catch: java.lang.NumberFormatException -> L56
            r4 = 3
            java.lang.String r3 = r3.substring(r4)     // Catch: java.lang.NumberFormatException -> L56
            long r5 = java.lang.Long.parseLong(r3)     // Catch: java.lang.NumberFormatException -> L56
            java.lang.String r3 = "com.google.firebase.crash.FirebaseCrash"
            java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L3e java.lang.NumberFormatException -> L56
            r3 = 0
            Ve.F r3 = Ve.n.e(r3)     // Catch: java.lang.NumberFormatException -> L56
            goto L52
        L3e:
            java.lang.String r3 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r3, r4)     // Catch: java.lang.NumberFormatException -> L56
            java.util.concurrent.ScheduledThreadPoolExecutor r3 = new java.util.concurrent.ScheduledThreadPoolExecutor     // Catch: java.lang.NumberFormatException -> L56
            r4 = 1
            r3.<init>(r4)     // Catch: java.lang.NumberFormatException -> L56
            vg.t r4 = new vg.t     // Catch: java.lang.NumberFormatException -> L56
            r4.<init>(r7, r5)     // Catch: java.lang.NumberFormatException -> L56
            Ve.F r3 = Ve.n.c(r3, r4)     // Catch: java.lang.NumberFormatException -> L56
        L52:
            r0.add(r3)     // Catch: java.lang.NumberFormatException -> L56
            goto L59
        L56:
            r2.getName()
        L59:
            r2.delete()
            goto L1a
        L5d:
            Ve.F r7 = Ve.n.f(r0)
            return r7
    }

    public final void b(boolean r31, Dg.h r32, boolean r33) {
            r30 = this;
            r1 = r30
            r2 = r31
            r3 = 0
            r4 = 1
            p462wg.i.a()
            java.util.ArrayList r5 = new java.util.ArrayList
            vg.S r0 = r1.f77849m
            Bg.e r0 = r0.f77787b
            java.util.NavigableSet r0 = r0.c()
            r5.<init>(r0)
            int r0 = r5.size()
            r6 = 2
            if (r0 > r2) goto L23
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r6)
            return
        L23:
            java.lang.Object r0 = r5.get(r2)
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            r10 = 3
            r11 = 0
            if (r33 == 0) goto L394
            Dg.d r0 = r32.b()
            Dg.d$a r0 = r0.f2868b
            boolean r0 = r0.f2874b
            if (r0 == 0) goto L394
            android.content.Context r0 = r1.f77838a
            java.lang.String r12 = "activity"
            java.lang.Object r0 = r0.getSystemService(r12)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            java.util.List r0 = r0.getHistoricalProcessExitReasons(r11, r3, r3)
            int r12 = r0.size()
            if (r12 == 0) goto L386
            xg.f r12 = new xg.f
            Bg.g r13 = r1.f77844g
            r12.<init>(r13)
            xg.f$a r14 = p481xg.f.f83864c
            r14.a()
            r12.f83866b = r14
            if (r7 != 0) goto L5d
            goto L6a
        L5d:
            java.lang.String r14 = "userlog"
            java.io.File r13 = r13.c(r7, r14)
            xg.k r14 = new xg.k
            r14.<init>(r13)
            r12.f83866b = r14
        L6a:
            Bg.g r13 = r1.f77844g
            wg.i r14 = r1.f77842e
            xg.h r15 = new xg.h
            r15.<init>(r13)
            r16 = 4
            xg.o r8 = new xg.o
            r8.<init>(r7, r13, r14)
            xg.o$a r14 = r8.f83901d
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r14 = r14.f83905a
            java.lang.Object r14 = r14.getReference()
            xg.e r14 = (p481xg.e) r14
            java.util.Map r11 = r15.c(r7, r3)
            r14.c(r11)
            xg.o$a r11 = r8.f83902e
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r11 = r11.f83905a
            java.lang.Object r11 = r11.getReference()
            xg.e r11 = (p481xg.e) r11
            java.util.Map r14 = r15.c(r7, r4)
            r11.c(r14)
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r11 = r8.f83904g
            java.lang.String r14 = r15.d(r7)
            r11.set(r14, r3)
            xg.m r11 = r8.f83903f
            java.lang.String r14 = "rollouts-state"
            java.io.File r13 = r13.c(r7, r14)
            boolean r14 = r13.exists()
            if (r14 == 0) goto Lbd
            long r14 = r13.length()
            r17 = 0
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 != 0) goto Lc0
        Lbd:
            r17 = r4
            goto Lf5
        Lc0:
            java.io.FileInputStream r14 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Le2 java.lang.Exception -> Le5
            r14.<init>(r13)     // Catch: java.lang.Throwable -> Le2 java.lang.Exception -> Le5
            java.lang.String r15 = p443vg.C6353h.j(r14)     // Catch: java.lang.Throwable -> Ldd java.lang.Exception -> Ldf
            java.util.ArrayList r15 = p481xg.h.b(r15)     // Catch: java.lang.Throwable -> Ldd java.lang.Exception -> Ldf
            r15.toString()     // Catch: java.lang.Throwable -> Ldd java.lang.Exception -> Ldf
            r17 = r4
            java.lang.String r4 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r4, r10)     // Catch: java.lang.Throwable -> Ldd java.lang.Exception -> Le8
            p443vg.C6353h.b(r14)
            goto L106
        Ldb:
            r11 = r14
            goto Lf1
        Ldd:
            r0 = move-exception
            goto Ldb
        Ldf:
            r17 = r4
            goto Le8
        Le2:
            r0 = move-exception
            r11 = 0
            goto Lf1
        Le5:
            r17 = r4
            r14 = 0
        Le8:
            p481xg.h.f(r13)     // Catch: java.lang.Throwable -> Ldd
            p443vg.C6353h.b(r14)
            java.util.List r15 = java.util.Collections.EMPTY_LIST
            goto L106
        Lf1:
            p443vg.C6353h.b(r11)
            throw r0
        Lf5:
            boolean r4 = r13.exists()
            if (r4 == 0) goto L104
            boolean r4 = r13.delete()
            if (r4 == 0) goto L104
            r13.getAbsolutePath()
        L104:
            java.util.List r15 = java.util.Collections.EMPTY_LIST
        L106:
            monitor-enter(r11)
            java.util.ArrayList r4 = r11.f83892a     // Catch: java.lang.Throwable -> L11f
            r4.clear()     // Catch: java.lang.Throwable -> L11f
            int r4 = r15.size()     // Catch: java.lang.Throwable -> L11f
            int r13 = r11.f83893b     // Catch: java.lang.Throwable -> L11f
            if (r4 <= r13) goto L122
            java.util.List r4 = r15.subList(r3, r13)     // Catch: java.lang.Throwable -> L11f
            java.util.ArrayList r13 = r11.f83892a     // Catch: java.lang.Throwable -> L11f
            r13.addAll(r4)     // Catch: java.lang.Throwable -> L11f
            monitor-exit(r11)
            goto L128
        L11f:
            r0 = move-exception
            goto L384
        L122:
            java.util.ArrayList r4 = r11.f83892a     // Catch: java.lang.Throwable -> L11f
            r4.addAll(r15)     // Catch: java.lang.Throwable -> L11f
            monitor-exit(r11)
        L128:
            vg.S r4 = r1.f77849m
            Bg.e r11 = r4.f77787b
            Bg.g r13 = r11.f1430b
            java.lang.String r14 = "start-time"
            java.io.File r13 = r13.c(r7, r14)
            long r13 = r13.lastModified()
            java.util.Iterator r0 = r0.iterator()
        L13c:
            boolean r15 = r0.hasNext()
            if (r15 == 0) goto L15f
            java.lang.Object r15 = r0.next()
            android.app.ApplicationExitInfo r15 = (android.app.ApplicationExitInfo) r15
            long r18 = r15.getTimestamp()
            int r18 = (r18 > r13 ? 1 : (r18 == r13 ? 0 : -1))
            if (r18 >= 0) goto L154
            r15 = 0
            r19 = 8
            goto L162
        L154:
            int r10 = r15.getReason()
            r19 = 8
            r9 = 6
            if (r10 == r9) goto L162
            r10 = 3
            goto L13c
        L15f:
            r19 = 8
            r15 = 0
        L162:
            java.lang.String r9 = "FirebaseCrashlytics"
            if (r15 != 0) goto L16f
            android.util.Log.isLoggable(r9, r6)
            r29 = r3
            r20 = r6
            goto L351
        L16f:
            java.io.InputStream r0 = r15.getTraceInputStream()     // Catch: java.io.IOException -> L19d
            if (r0 == 0) goto L19a
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L19d
            r10.<init>()     // Catch: java.io.IOException -> L19d
            r13 = 8192(0x2000, float:1.148E-41)
            byte[] r13 = new byte[r13]     // Catch: java.io.IOException -> L19d
        L17e:
            int r14 = r0.read(r13)     // Catch: java.io.IOException -> L19d
            r20 = r6
            r6 = -1
            if (r14 == r6) goto L18d
            r10.write(r13, r3, r14)     // Catch: java.io.IOException -> L198
            r6 = r20
            goto L17e
        L18d:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.io.IOException -> L198
            java.lang.String r0 = r0.name()     // Catch: java.io.IOException -> L198
            java.lang.String r0 = r10.toString(r0)     // Catch: java.io.IOException -> L198
            goto L1a7
        L198:
            r0 = move-exception
            goto L1a0
        L19a:
            r20 = r6
            goto L1a6
        L19d:
            r0 = move-exception
            r20 = r6
        L1a0:
            r15.toString()
            r0.toString()
        L1a6:
            r0 = 0
        L1a7:
            yg.c$a r6 = new yg.c$a
            r6.<init>()
            int r10 = r15.getImportance()
            r6.f85468d = r10
            byte r10 = r6.f85474j
            r10 = r10 | 4
            byte r10 = (byte) r10
            r6.f85474j = r10
            java.lang.String r10 = r15.getProcessName()
            if (r10 == 0) goto L37c
            r6.f85466b = r10
            int r10 = r15.getReason()
            r6.f85467c = r10
            byte r10 = r6.f85474j
            r10 = r10 | 2
            byte r10 = (byte) r10
            r6.f85474j = r10
            long r13 = r15.getTimestamp()
            r6.f85471g = r13
            byte r10 = r6.f85474j
            r10 = r10 | 32
            byte r10 = (byte) r10
            r6.f85474j = r10
            int r10 = r15.getPid()
            r6.f85465a = r10
            byte r10 = r6.f85474j
            r10 = r10 | 1
            byte r10 = (byte) r10
            r6.f85474j = r10
            long r13 = r15.getPss()
            r6.f85469e = r13
            byte r10 = r6.f85474j
            r10 = r10 | 8
            byte r10 = (byte) r10
            r6.f85474j = r10
            long r13 = r15.getRss()
            r6.f85470f = r13
            byte r10 = r6.f85474j
            r10 = r10 | 16
            byte r10 = (byte) r10
            r6.f85474j = r10
            r6.f85472h = r0
            yg.c r0 = r6.a()
            vg.B r4 = r4.f77786a
            android.content.Context r6 = r4.f77747a
            android.content.res.Resources r6 = r6.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            int r6 = r6.orientation
            yg.l$a r10 = new yg.l$a
            r10.<init>()
            java.lang.String r13 = "anr"
            r10.f85539b = r13
            long r13 = r0.f85462g
            r10.f85538a = r13
            byte r13 = r10.f85544g
            r13 = r13 | 1
            byte r13 = (byte) r13
            r10.f85544g = r13
            Dg.h r13 = r4.f77751e
            Dg.d r13 = r13.b()
            Dg.d$a r13 = r13.f2868b
            boolean r13 = r13.f2875c
            if (r13 == 0) goto L297
            vg.a r13 = r4.f77749c
            java.util.ArrayList r14 = r13.f77796c
            int r14 = r14.size()
            if (r14 <= 0) goto L297
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.ArrayList r13 = r13.f77796c
            java.util.Iterator r13 = r13.iterator()
        L24b:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L28e
            java.lang.Object r15 = r13.next()
            vg.e r15 = (p443vg.C6350e) r15
            r29 = r3
            java.lang.String r3 = r15.f77808a
            if (r3 == 0) goto L286
            java.lang.String r2 = r15.f77809b
            if (r2 == 0) goto L27e
            java.lang.String r15 = r15.f77810c
            if (r15 == 0) goto L276
            r28 = r6
            yg.d r6 = new yg.d
            r6.<init>(r2, r3, r15)
            r14.add(r6)
            r2 = r31
            r6 = r28
            r3 = r29
            goto L24b
        L276:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null buildId"
            r0.<init>(r1)
            throw r0
        L27e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null arch"
            r0.<init>(r1)
            throw r0
        L286:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null libraryName"
            r0.<init>(r1)
            throw r0
        L28e:
            r29 = r3
            r28 = r6
            java.util.List r2 = java.util.Collections.unmodifiableList(r14)
            goto L29c
        L297:
            r29 = r3
            r28 = r6
            r2 = 0
        L29c:
            yg.c$a r3 = new yg.c$a
            r3.<init>()
            int r6 = r0.f85459d
            r3.f85468d = r6
            byte r6 = r3.f85474j
            r6 = r6 | 4
            byte r6 = (byte) r6
            r3.f85474j = r6
            java.lang.String r13 = r0.f85457b
            if (r13 == 0) goto L374
            r3.f85466b = r13
            int r13 = r0.f85458c
            r3.f85467c = r13
            r6 = r6 | 2
            byte r6 = (byte) r6
            long r13 = r0.f85462g
            r3.f85471g = r13
            r6 = r6 | 32
            byte r6 = (byte) r6
            int r13 = r0.f85456a
            r3.f85465a = r13
            r6 = r6 | 1
            byte r6 = (byte) r6
            long r13 = r0.f85460e
            r3.f85469e = r13
            r6 = r6 | 8
            byte r6 = (byte) r6
            long r13 = r0.f85461f
            r3.f85470f = r13
            r6 = r6 | 16
            byte r6 = (byte) r6
            r3.f85474j = r6
            java.lang.String r0 = r0.f85463h
            r3.f85472h = r0
            r3.f85473i = r2
            yg.c r0 = r3.a()
            int r2 = r0.f85459d
            r3 = 100
            if (r2 == r3) goto L2ea
            r2 = r17
            goto L2ec
        L2ea:
            r2 = r29
        L2ec:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            sg.g r3 = p385sg.g.f75698a
            java.lang.String r6 = r0.f85457b
            int r13 = r0.f85456a
            int r14 = r0.f85459d
            java.lang.String r15 = "processName"
            kotlin.jvm.internal.l.g(r6, r15)
            r15 = r19
            yg.t r3 = p385sg.g.a(r3, r6, r13, r14, r15)
            r6 = r17
            byte r13 = (byte) r6
            yg.q r25 = p443vg.B.e()
            java.util.List r26 = r4.a()
            if (r26 == 0) goto L36c
            yg.n r21 = new yg.n
            r23 = 0
            r22 = 0
            r24 = r0
            r21.<init>(r22, r23, r24, r25, r26)
            r6 = 1
            if (r13 != r6) goto L354
            r22 = r21
            yg.m r21 = new yg.m
            r24 = 0
            r27 = 0
            r23 = 0
            r25 = r2
            r26 = r3
            r21.<init>(r22, r23, r24, r25, r26, r27, r28)
            r2 = r21
            r0 = r28
            r10.f85540c = r2
            yg.u r0 = r4.b(r0)
            r10.f85541d = r0
            yg.l r0 = r10.a()
            r2 = 3
            android.util.Log.isLoggable(r9, r2)
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            yg.l r0 = p443vg.S.a(r0, r12, r8, r2)
            yg.F$e$d r0 = p443vg.S.b(r0, r8)
            r6 = 1
            r11.d(r0, r7, r6)
        L351:
            r2 = r20
            goto L39e
        L354:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r13 != 0) goto L360
            java.lang.String r1 = " uiOrientation"
            r0.append(r1)
        L360:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required properties:"
            java.lang.String r0 = A3.f.d(r2, r0)
            r1.<init>(r0)
            throw r1
        L36c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null binaries"
            r0.<init>(r1)
            throw r0
        L374:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null processName"
            r0.<init>(r1)
            throw r0
        L37c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null processName"
            r0.<init>(r1)
            throw r0
        L384:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L11f
            throw r0
        L386:
            r29 = r3
            r20 = r6
            r16 = 4
            java.lang.String r0 = "FirebaseCrashlytics"
            r2 = r20
            android.util.Log.isLoggable(r0, r2)
            goto L39e
        L394:
            r29 = r3
            r2 = r6
            r16 = 4
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r2)
        L39e:
            if (r33 == 0) goto L581
            sg.c r0 = r1.f77847j
            boolean r0 = r0.d(r7)
            if (r0 == 0) goto L581
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r2)
            sg.c r2 = r1.f77847j
            sg.e r2 = r2.a(r7)
            java.io.File r3 = r2.c()
            yg.F$a r4 = r2.b()
            if (r3 == 0) goto L3c1
            boolean r6 = r3.exists()
        L3c1:
            if (r3 == 0) goto L3c9
            boolean r6 = r3.exists()
            if (r6 != 0) goto L3cd
        L3c9:
            if (r4 != 0) goto L3cd
            goto L581
        L3cd:
            long r8 = r3.lastModified()
            Bg.g r3 = r1.f77844g
            xg.f$a r6 = p481xg.f.f83864c
            if (r7 != 0) goto L3d8
            goto L3e4
        L3d8:
            java.lang.String r6 = "userlog"
            java.io.File r6 = r3.c(r7, r6)
            xg.k r10 = new xg.k
            r10.<init>(r6)
            r6 = r10
        L3e4:
            java.io.File r10 = r3.b(r7)
            boolean r11 = r10.isDirectory()
            if (r11 != 0) goto L3f0
            goto L581
        L3f0:
            r1.d(r8)
            byte[] r8 = r6.c()
            java.lang.String r9 = "user-data"
            java.io.File r9 = r3.c(r7, r9)
            java.lang.String r11 = "keys"
            java.io.File r12 = r3.c(r7, r11)
            java.lang.String r13 = "rollouts-state"
            java.io.File r3 = r3.c(r7, r13)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            vg.f r14 = new vg.f
            java.lang.String r15 = "logs_file"
            r32 = r2
            java.lang.String r2 = "logs"
            r14.<init>(r8, r15, r2)
            r13.add(r14)
            vg.I r2 = new vg.I
            java.io.File r8 = r32.d()
            java.lang.String r14 = "crash_meta_file"
            java.lang.String r15 = "metadata"
            r2.<init>(r8, r14, r15)
            r13.add(r2)
            vg.I r2 = new vg.I
            java.io.File r8 = r32.g()
            java.lang.String r14 = "session_meta_file"
            java.lang.String r15 = "session"
            r2.<init>(r8, r14, r15)
            r13.add(r2)
            vg.I r2 = new vg.I
            java.io.File r8 = r32.e()
            java.lang.String r14 = "app_meta_file"
            java.lang.String r15 = "app"
            r2.<init>(r8, r14, r15)
            r13.add(r2)
            vg.I r2 = new vg.I
            java.io.File r8 = r32.a()
            java.lang.String r14 = "device_meta_file"
            java.lang.String r15 = "device"
            r2.<init>(r8, r14, r15)
            r13.add(r2)
            vg.I r2 = new vg.I
            java.io.File r8 = r32.f()
            java.lang.String r14 = "os_meta_file"
            java.lang.String r15 = "os"
            r2.<init>(r8, r14, r15)
            r13.add(r2)
            java.io.File r2 = r32.c()
            java.lang.String r8 = "minidump"
            java.lang.String r14 = "minidump_file"
            if (r2 == 0) goto L485
            boolean r15 = r2.exists()
            if (r15 != 0) goto L47d
            goto L485
        L47d:
            vg.I r15 = new vg.I
            r15.<init>(r2, r14, r8)
            r32 = r6
            goto L491
        L485:
            vg.f r15 = new vg.f
            r32 = r6
            r2 = 1
            byte[] r6 = new byte[r2]
            r6[r29] = r29
            r15.<init>(r6, r14, r8)
        L491:
            r13.add(r15)
            vg.I r2 = new vg.I
            java.lang.String r6 = "user_meta_file"
            java.lang.String r8 = "user"
            r2.<init>(r9, r6, r8)
            r13.add(r2)
            vg.I r2 = new vg.I
            java.lang.String r6 = "keys_file"
            r2.<init>(r12, r6, r11)
            r13.add(r2)
            vg.I r2 = new vg.I
            java.lang.String r6 = "rollouts_file"
            java.lang.String r8 = "rollouts"
            r2.<init>(r3, r6, r8)
            r13.add(r2)
            java.util.Iterator r2 = r13.iterator()
        L4ba:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4e8
            java.lang.Object r3 = r2.next()
            vg.N r3 = (p443vg.N) r3
            java.io.InputStream r6 = r3.getStream()     // Catch: java.lang.Throwable -> L4e0 java.io.IOException -> L4e6
            if (r6 != 0) goto L4d0
        L4cc:
            p443vg.C6353h.c(r6)
            goto L4ba
        L4d0:
            java.io.File r8 = new java.io.File     // Catch: java.io.IOException -> L4cc java.lang.Throwable -> L4dd
            java.lang.String r3 = r3.b()     // Catch: java.io.IOException -> L4cc java.lang.Throwable -> L4dd
            r8.<init>(r10, r3)     // Catch: java.io.IOException -> L4cc java.lang.Throwable -> L4dd
            p443vg.O.a(r6, r8)     // Catch: java.io.IOException -> L4cc java.lang.Throwable -> L4dd
            goto L4cc
        L4dd:
            r0 = move-exception
            r11 = r6
            goto L4e2
        L4e0:
            r0 = move-exception
            r11 = 0
        L4e2:
            p443vg.C6353h.c(r11)
            throw r0
        L4e6:
            r6 = 0
            goto L4cc
        L4e8:
            r3 = 3
            android.util.Log.isLoggable(r0, r3)
            vg.S r2 = r1.f77849m
            r2.getClass()
            android.util.Log.isLoggable(r0, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r6 = r13.iterator()
        L4fd:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L513
            java.lang.Object r8 = r6.next()
            vg.N r8 = (p443vg.N) r8
            yg.g r8 = r8.a()
            if (r8 == 0) goto L4fd
            r3.add(r8)
            goto L4fd
        L513:
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            if (r3 == 0) goto L579
            yg.f r6 = new yg.f
            r8 = 0
            r6.<init>(r3, r8)
            Bg.e r2 = r2.f77787b
            Bg.g r3 = r2.f1430b
            java.lang.String r8 = "report"
            java.io.File r8 = r3.c(r7, r8)
            r8.toString()
            r9 = 3
            android.util.Log.isLoggable(r0, r9)
            vg.l r0 = r2.f1432d
            java.lang.String r0 = r0.d(r7)
            zg.a r2 = Bg.e.f1426g     // Catch: java.io.IOException -> L572
            java.lang.String r9 = Bg.e.e(r8)     // Catch: java.io.IOException -> L572
            r2.getClass()     // Catch: java.io.IOException -> L572
            yg.b r2 = p521zg.a.i(r9)     // Catch: java.io.IOException -> L572
            yg.b$a r2 = r2.m()     // Catch: java.io.IOException -> L572
            r9 = 0
            r2.f85453j = r9     // Catch: java.io.IOException -> L572
            r2.f85454k = r6     // Catch: java.io.IOException -> L572
            yg.b r2 = r2.a()     // Catch: java.io.IOException -> L572
            if (r4 != 0) goto L553
            goto L55d
        L553:
            yg.b$a r2 = r2.m()     // Catch: java.io.IOException -> L572
            r2.l = r4     // Catch: java.io.IOException -> L572
            yg.b r2 = r2.a()     // Catch: java.io.IOException -> L572
        L55d:
            yg.b r0 = r2.n(r0)     // Catch: java.io.IOException -> L572
            java.io.File r2 = new java.io.File     // Catch: java.io.IOException -> L572
            java.io.File r3 = r3.f1440g     // Catch: java.io.IOException -> L572
            r2.<init>(r3, r7)     // Catch: java.io.IOException -> L572
            Ck.q0 r3 = p521zg.a.f87518a     // Catch: java.io.IOException -> L572
            java.lang.String r0 = r3.b(r0)     // Catch: java.io.IOException -> L572
            Bg.e.f(r2, r0)     // Catch: java.io.IOException -> L572
            goto L575
        L572:
            java.util.Objects.toString(r8)
        L575:
            r32.d()
            goto L581
        L579:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null files"
            r0.<init>(r1)
            throw r0
        L581:
            if (r31 == 0) goto L58d
            r6 = r29
            java.lang.Object r0 = r5.get(r6)
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11
            goto L596
        L58d:
            r6 = r29
            vg.l r0 = r1.l
            r8 = 0
            r0.e(r8)
            r11 = r8
        L596:
            vg.S r0 = r1.f77849m
            long r1 = java.lang.System.currentTimeMillis()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            Bg.e r3 = r0.f77787b
            Bg.g r4 = r3.f1430b
            java.lang.String r0 = ".com.google.firebase.crashlytics"
            r4.a(r0)
            java.lang.String r0 = ".com.google.firebase.crashlytics-ndk"
            r4.a(r0)
            java.lang.String r0 = r4.f1434a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5eb
            java.lang.String r0 = ".com.google.firebase.crashlytics.files.v1"
            r4.a(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = ".com.google.firebase.crashlytics.files.v2"
            r0.<init>(r5)
            java.lang.String r5 = java.io.File.pathSeparator
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.io.File r5 = r4.f1435b
            boolean r7 = r5.exists()
            if (r7 == 0) goto L5eb
            Bg.f r7 = new Bg.f
            r7.<init>(r0)
            java.lang.String[] r0 = r5.list(r7)
            if (r0 == 0) goto L5eb
            int r5 = r0.length
            r7 = r6
        L5df:
            if (r7 >= r5) goto L5eb
            r8 = r0[r7]
            r4.a(r8)
            r17 = 1
            int r7 = r7 + 1
            goto L5df
        L5eb:
            r17 = 1
            java.util.NavigableSet r0 = r3.c()
            if (r11 == 0) goto L5f6
            r0.remove(r11)
        L5f6:
            int r5 = r0.size()
            java.lang.String r7 = "FirebaseCrashlytics"
            r15 = 8
            if (r5 > r15) goto L601
            goto L61f
        L601:
            int r5 = r0.size()
            if (r5 <= r15) goto L61f
            java.lang.Object r5 = r0.last()
            java.lang.String r5 = (java.lang.String) r5
            r9 = 3
            android.util.Log.isLoggable(r7, r9)
            java.io.File r8 = new java.io.File
            java.io.File r9 = r4.f1437d
            r8.<init>(r9, r5)
            Bg.g.e(r8)
            r0.remove(r5)
            goto L601
        L61f:
            java.util.Iterator r5 = r0.iterator()
        L623:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L751
            java.lang.Object r0 = r5.next()
            r8 = r0
            java.lang.String r8 = (java.lang.String) r8
            r9 = 2
            android.util.Log.isLoggable(r7, r9)
            Bg.b r0 = Bg.e.f1428i
            java.io.File r9 = new java.io.File
            java.io.File r10 = r4.f1437d
            r9.<init>(r10, r8)
            r9.mkdirs()
            java.io.File[] r0 = r9.listFiles(r0)
            java.util.List r0 = Bg.g.f(r0)
            boolean r9 = r0.isEmpty()
            if (r9 == 0) goto L655
            r9 = 2
            android.util.Log.isLoggable(r7, r9)
        L652:
            r11 = 3
            goto L745
        L655:
            r9 = 2
            java.util.Collections.sort(r0)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r11 = r0.iterator()
            r12 = r6
        L663:
            boolean r0 = r11.hasNext()
            zg.a r13 = Bg.e.f1426g
            if (r0 == 0) goto L6c1
            java.lang.Object r0 = r11.next()
            r14 = r0
            java.io.File r14 = (java.io.File) r14
            java.lang.String r0 = Bg.e.e(r14)     // Catch: java.io.IOException -> L6bd
            r13.getClass()     // Catch: java.io.IOException -> L6bd
            android.util.JsonReader r13 = new android.util.JsonReader     // Catch: java.lang.IllegalStateException -> L6aa java.io.IOException -> L6bd
            java.io.StringReader r15 = new java.io.StringReader     // Catch: java.lang.IllegalStateException -> L6aa java.io.IOException -> L6bd
            r15.<init>(r0)     // Catch: java.lang.IllegalStateException -> L6aa java.io.IOException -> L6bd
            r13.<init>(r15)     // Catch: java.lang.IllegalStateException -> L6aa java.io.IOException -> L6bd
            yg.l r0 = p521zg.a.e(r13)     // Catch: java.lang.Throwable -> L6ac
            r13.close()     // Catch: java.lang.IllegalStateException -> L6aa java.io.IOException -> L6bd
            r10.add(r0)     // Catch: java.io.IOException -> L6bd
            if (r12 != 0) goto L6a6
            java.lang.String r0 = r14.getName()     // Catch: java.io.IOException -> L6bd
            java.lang.String r13 = "event"
            boolean r13 = r0.startsWith(r13)     // Catch: java.io.IOException -> L6bd
            if (r13 == 0) goto L6a4
            java.lang.String r13 = "_"
            boolean r0 = r0.endsWith(r13)     // Catch: java.io.IOException -> L6bd
            if (r0 == 0) goto L6a4
            goto L6a6
        L6a4:
            r0 = r6
            goto L6a8
        L6a6:
            r0 = r17
        L6a8:
            r12 = r0
            goto L663
        L6aa:
            r0 = move-exception
            goto L6b7
        L6ac:
            r0 = move-exception
            r15 = r0
            r13.close()     // Catch: java.lang.Throwable -> L6b2
            goto L6b6
        L6b2:
            r0 = move-exception
            r15.addSuppressed(r0)     // Catch: java.lang.IllegalStateException -> L6aa java.io.IOException -> L6bd
        L6b6:
            throw r15     // Catch: java.lang.IllegalStateException -> L6aa java.io.IOException -> L6bd
        L6b7:
            java.io.IOException r13 = new java.io.IOException     // Catch: java.io.IOException -> L6bd
            r13.<init>(r0)     // Catch: java.io.IOException -> L6bd
            throw r13     // Catch: java.io.IOException -> L6bd
        L6bd:
            java.util.Objects.toString(r14)
            goto L663
        L6c1:
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L6c8
            goto L652
        L6c8:
            xg.h r0 = new xg.h
            r0.<init>(r4)
            java.lang.String r0 = r0.d(r8)
            vg.l r11 = r3.f1432d
            java.lang.String r11 = r11.d(r8)
            java.lang.String r14 = "report"
            java.io.File r14 = r4.c(r8, r14)
            java.lang.String r15 = Bg.e.e(r14)     // Catch: java.io.IOException -> L737
            r13.getClass()     // Catch: java.io.IOException -> L737
            yg.b r13 = p521zg.a.i(r15)     // Catch: java.io.IOException -> L737
            yg.b r0 = r13.o(r12, r0, r1)     // Catch: java.io.IOException -> L737
            yg.b r0 = r0.n(r11)     // Catch: java.io.IOException -> L737
            yg.F$e r11 = r0.f85442k     // Catch: java.io.IOException -> L737
            if (r11 == 0) goto L739
            yg.b$a r11 = r0.m()     // Catch: java.io.IOException -> L737
            yg.F$e r0 = r0.f85442k     // Catch: java.io.IOException -> L737
            yg.h$a r0 = r0.m()     // Catch: java.io.IOException -> L737
            r0.f85505k = r10     // Catch: java.io.IOException -> L737
            yg.h r0 = r0.a()     // Catch: java.io.IOException -> L737
            r11.f85453j = r0     // Catch: java.io.IOException -> L737
            yg.b r0 = r11.a()     // Catch: java.io.IOException -> L737
            yg.F$e r10 = r0.f85442k     // Catch: java.io.IOException -> L737
            if (r10 != 0) goto L710
            goto L652
        L710:
            r11 = 3
            android.util.Log.isLoggable(r7, r11)     // Catch: java.io.IOException -> L742
            if (r12 == 0) goto L722
            java.lang.String r10 = r10.h()     // Catch: java.io.IOException -> L742
            java.io.File r12 = new java.io.File     // Catch: java.io.IOException -> L742
            java.io.File r13 = r4.f1439f     // Catch: java.io.IOException -> L742
            r12.<init>(r13, r10)     // Catch: java.io.IOException -> L742
            goto L72d
        L722:
            java.lang.String r10 = r10.h()     // Catch: java.io.IOException -> L742
            java.io.File r12 = new java.io.File     // Catch: java.io.IOException -> L742
            java.io.File r13 = r4.f1438e     // Catch: java.io.IOException -> L742
            r12.<init>(r13, r10)     // Catch: java.io.IOException -> L742
        L72d:
            Ck.q0 r10 = p521zg.a.f87518a     // Catch: java.io.IOException -> L742
            java.lang.String r0 = r10.b(r0)     // Catch: java.io.IOException -> L742
            Bg.e.f(r12, r0)     // Catch: java.io.IOException -> L742
            goto L745
        L737:
            r11 = 3
            goto L742
        L739:
            r11 = 3
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L742
            java.lang.String r10 = "Reports without sessions cannot have events added to them."
            r0.<init>(r10)     // Catch: java.io.IOException -> L742
            throw r0     // Catch: java.io.IOException -> L742
        L742:
            java.util.Objects.toString(r14)
        L745:
            java.io.File r0 = new java.io.File
            java.io.File r10 = r4.f1437d
            r0.<init>(r10, r8)
            Bg.g.e(r0)
            goto L623
        L751:
            Dg.h r0 = r3.f1431c
            Dg.d r0 = r0.b()
            Dg.d$b r0 = r0.f2867a
            java.util.ArrayList r0 = r3.b()
            int r1 = r0.size()
            r2 = r16
            if (r1 > r2) goto L766
            goto L77e
        L766:
            java.util.List r0 = r0.subList(r2, r1)
            java.util.Iterator r0 = r0.iterator()
        L76e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L77e
            java.lang.Object r1 = r0.next()
            java.io.File r1 = (java.io.File) r1
            r1.delete()
            goto L76e
        L77e:
            return
    }

    public final void c(java.lang.String r28, java.lang.Boolean r29) {
            r27 = this;
            r0 = r27
            r1 = r28
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            java.lang.String r6 = "FirebaseCrashlytics"
            r7 = 3
            android.util.Log.isLoggable(r6, r7)
            java.util.Locale r6 = java.util.Locale.US
            vg.K r8 = r0.f77843f
            vg.a r9 = r0.f77845h
            java.lang.String r11 = r8.f77777c
            java.lang.String r12 = r9.f77799f
            vg.L r8 = r8.c()
            vg.c r8 = (p443vg.C6348c) r8
            java.lang.String r14 = r8.f77805a
            java.lang.String r8 = r9.f77797d
            if (r8 == 0) goto L2a
            vg.F r8 = p443vg.F.APP_STORE
            goto L2c
        L2a:
            vg.F r8 = p443vg.F.DEVELOPER
        L2c:
            int r15 = r8.getId()
            yg.C r10 = new yg.C
            java.lang.String r13 = r9.f77800g
            sg.d r8 = r9.f77801h
            r16 = r8
            r10.<init>(r11, r12, r13, r14, r15, r16)
            java.lang.String r8 = android.os.Build.VERSION.RELEASE
            java.lang.String r9 = android.os.Build.VERSION.CODENAME
            boolean r11 = p443vg.C6353h.h()
            yg.E r12 = new yg.E
            r12.<init>(r11)
            android.content.Context r11 = r0.f77838a
            android.os.StatFs r13 = new android.os.StatFs
            java.io.File r14 = android.os.Environment.getDataDirectory()
            java.lang.String r14 = r14.getPath()
            r13.<init>(r14)
            int r14 = r13.getBlockCount()
            long r14 = (long) r14
            int r13 = r13.getBlockSize()
            r16 = r4
            long r4 = (long) r13
            long r23 = r14 * r4
            vg.h$a r4 = p443vg.C6353h.a.a()
            int r19 = r4.ordinal()
            java.lang.String r4 = android.os.Build.MODEL
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            int r20 = r5.availableProcessors()
            long r21 = p443vg.C6353h.a(r11)
            boolean r25 = p443vg.C6353h.g()
            int r26 = p443vg.C6353h.d()
            java.lang.String r5 = android.os.Build.MANUFACTURER
            java.lang.String r11 = android.os.Build.PRODUCT
            yg.D r18 = new yg.D
            r18.<init>(r19, r20, r21, r23, r25, r26)
            r13 = r18
            sg.c r14 = r0.f77847j
            yg.B r15 = new yg.B
            r15.<init>(r10, r12, r13)
            r14.c(r1, r2, r15)
            boolean r10 = r29.booleanValue()
            if (r10 == 0) goto Le5
            if (r1 == 0) goto Le5
            xg.o r10 = r0.f77841d
            java.lang.String r12 = r10.f83900c
            monitor-enter(r12)
            r10.f83900c = r1     // Catch: java.lang.Throwable -> Ldb
            xg.o$a r13 = r10.f83901d     // Catch: java.lang.Throwable -> Ldb
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r13 = r13.f83905a     // Catch: java.lang.Throwable -> Ldb
            java.lang.Object r13 = r13.getReference()     // Catch: java.lang.Throwable -> Ldb
            xg.e r13 = (p481xg.e) r13     // Catch: java.lang.Throwable -> Ldb
            monitor-enter(r13)     // Catch: java.lang.Throwable -> Ldb
            java.util.HashMap r14 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le0
            java.util.HashMap r15 = r13.f83861a     // Catch: java.lang.Throwable -> Le0
            r14.<init>(r15)     // Catch: java.lang.Throwable -> Le0
            java.util.Map r14 = java.util.Collections.unmodifiableMap(r14)     // Catch: java.lang.Throwable -> Le0
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Ldb
            xg.m r13 = r10.f83903f     // Catch: java.lang.Throwable -> Ldb
            monitor-enter(r13)     // Catch: java.lang.Throwable -> Ldb
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ldd
            java.util.ArrayList r7 = r13.f83892a     // Catch: java.lang.Throwable -> Ldd
            r15.<init>(r7)     // Catch: java.lang.Throwable -> Ldd
            java.util.List r7 = java.util.Collections.unmodifiableList(r15)     // Catch: java.lang.Throwable -> Ldd
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Ldb
            wg.i r13 = r10.f83899b     // Catch: java.lang.Throwable -> Ldb
            wg.b r13 = r13.f82339b     // Catch: java.lang.Throwable -> Ldb
            xg.n r15 = new xg.n     // Catch: java.lang.Throwable -> Ldb
            r15.<init>(r10, r1, r14, r7)     // Catch: java.lang.Throwable -> Ldb
            r13.a(r15)     // Catch: java.lang.Throwable -> Ldb
            monitor-exit(r12)     // Catch: java.lang.Throwable -> Ldb
            goto Le5
        Ldb:
            r0 = move-exception
            goto Le3
        Ldd:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Ldd
            throw r0     // Catch: java.lang.Throwable -> Ldb
        Le0:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Le0
            throw r0     // Catch: java.lang.Throwable -> Ldb
        Le3:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> Ldb
            throw r0
        Le5:
            xg.f r7 = r0.f77846i
            xg.d r10 = r7.f83866b
            r10.a()
            xg.f$a r10 = p481xg.f.f83864c
            r7.f83866b = r10
            if (r1 != 0) goto Lf3
            goto L102
        Lf3:
            Bg.g r10 = r7.f83865a
            java.lang.String r12 = "userlog"
            java.io.File r10 = r10.c(r1, r12)
            xg.k r12 = new xg.k
            r12.<init>(r10)
            r7.f83866b = r12
        L102:
            vg.l r7 = r0.l
            r7.e(r1)
            vg.S r0 = r0.f77849m
            vg.B r7 = r0.f77786a
            java.nio.charset.Charset r10 = p501yg.F.f85287a
            yg.b$a r10 = new yg.b$a
            r10.<init>()
            java.lang.String r12 = "19.4.1"
            r10.f85444a = r12
            vg.a r12 = r7.f77749c
            java.lang.String r13 = r12.f77794a
            if (r13 == 0) goto L31f
            r10.f85445b = r13
            vg.K r13 = r7.f77748b
            vg.L r14 = r13.c()
            vg.c r14 = (p443vg.C6348c) r14
            java.lang.String r14 = r14.f77805a
            if (r14 == 0) goto L317
            r10.f85447d = r14
            vg.L r14 = r13.c()
            vg.c r14 = (p443vg.C6348c) r14
            java.lang.String r14 = r14.f77806b
            r10.f85448e = r14
            vg.L r14 = r13.c()
            vg.c r14 = (p443vg.C6348c) r14
            java.lang.String r14 = r14.f77807c
            r10.f85449f = r14
            java.lang.String r14 = r12.f77799f
            if (r14 == 0) goto L30f
            r10.f85451h = r14
            java.lang.String r15 = r12.f77800g
            if (r15 == 0) goto L307
            r10.f85452i = r15
            r21 = r14
            r14 = 4
            r10.f85446c = r14
            r27 = r14
            byte r14 = r10.f85455m
            r14 = r14 | 1
            byte r14 = (byte) r14
            r10.f85455m = r14
            yg.h$a r14 = new yg.h$a
            r14.<init>()
            r22 = r15
            r15 = 0
            r14.f85500f = r15
            byte r15 = r14.f85506m
            r15 = r15 | 2
            byte r15 = (byte) r15
            r14.f85498d = r2
            r2 = r15 | 1
            byte r2 = (byte) r2
            r14.f85506m = r2
            if (r1 == 0) goto L2ff
            r14.f85496b = r1
            java.lang.String r1 = p443vg.B.f77746g
            if (r1 == 0) goto L2f7
            r14.f85495a = r1
            java.lang.String r1 = r13.f77777c
            if (r1 == 0) goto L2ef
            vg.L r2 = r13.c()
            vg.c r2 = (p443vg.C6348c) r2
            java.lang.String r2 = r2.f77805a
            sg.d r3 = r12.f77801h
            sg.d$a r12 = r3.a()
            java.lang.String r12 = r12.f75696a
            sg.d$a r3 = r3.a()
            java.lang.String r3 = r3.f75697b
            yg.i r19 = new yg.i
            r20 = r1
            r23 = r2
            r25 = r3
            r24 = r12
            r19.<init>(r20, r21, r22, r23, r24, r25)
            r1 = r19
            r14.f85501g = r1
            yg.z$a r1 = new yg.z$a
            r1.<init>()
            r2 = 3
            r1.f85630a = r2
            byte r2 = r1.f85634e
            r2 = r2 | 1
            byte r2 = (byte) r2
            r1.f85634e = r2
            if (r8 == 0) goto L2e7
            r1.f85631b = r8
            if (r9 == 0) goto L2df
            r1.f85632c = r9
            boolean r2 = p443vg.C6353h.h()
            r1.f85633d = r2
            byte r2 = r1.f85634e
            r2 = r2 | 2
            byte r2 = (byte) r2
            r1.f85634e = r2
            yg.z r1 = r1.a()
            r14.f85503i = r1
            android.os.StatFs r1 = new android.os.StatFs
            java.io.File r2 = android.os.Environment.getDataDirectory()
            java.lang.String r2 = r2.getPath()
            r1.<init>(r2)
            java.lang.String r2 = android.os.Build.CPU_ABI
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            r8 = 7
            if (r3 == 0) goto L1e6
            goto L1f9
        L1e6:
            java.util.HashMap r3 = p443vg.B.f77745f
            java.lang.String r2 = r2.toLowerCase(r6)
            java.lang.Object r2 = r3.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto L1f5
            goto L1f9
        L1f5:
            int r8 = r2.intValue()
        L1f9:
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            int r2 = r2.availableProcessors()
            android.content.Context r3 = r7.f77747a
            long r6 = p443vg.C6353h.a(r3)
            int r3 = r1.getBlockCount()
            long r12 = (long) r3
            int r1 = r1.getBlockSize()
            r19 = r12
            long r12 = (long) r1
            long r12 = r12 * r19
            boolean r1 = p443vg.C6353h.g()
            int r3 = p443vg.C6353h.d()
            yg.k$a r9 = new yg.k$a
            r9.<init>()
            r9.f85522a = r8
            byte r8 = r9.f85531j
            r8 = r8 | 1
            byte r8 = (byte) r8
            r9.f85531j = r8
            if (r4 == 0) goto L2d7
            r9.f85523b = r4
            r9.f85524c = r2
            r2 = r8 | 2
            byte r2 = (byte) r2
            r9.f85525d = r6
            r2 = r2 | 4
            byte r2 = (byte) r2
            r9.f85526e = r12
            r2 = r2 | 8
            byte r2 = (byte) r2
            r9.f85527f = r1
            r1 = r2 | 16
            byte r1 = (byte) r1
            r9.f85528g = r3
            r1 = r1 | 32
            byte r1 = (byte) r1
            r9.f85531j = r1
            if (r5 == 0) goto L2cf
            r9.f85529h = r5
            if (r11 == 0) goto L2c7
            r9.f85530i = r11
            yg.k r1 = r9.a()
            r14.f85504j = r1
            r2 = 3
            r14.l = r2
            byte r1 = r14.f85506m
            r1 = r1 | 4
            byte r1 = (byte) r1
            r14.f85506m = r1
            yg.h r1 = r14.a()
            r10.f85453j = r1
            yg.b r1 = r10.a()
            Bg.e r0 = r0.f77787b
            Bg.g r0 = r0.f1430b
            yg.F$e r2 = r1.f85442k
            java.lang.String r3 = "FirebaseCrashlytics"
            if (r2 != 0) goto L27b
            r4 = 3
            android.util.Log.isLoggable(r3, r4)
            return
        L27b:
            java.lang.String r4 = r2.h()
            zg.a r5 = Bg.e.f1426g     // Catch: java.io.IOException -> L2c2
            r5.getClass()     // Catch: java.io.IOException -> L2c2
            Ck.q0 r5 = p521zg.a.f87518a     // Catch: java.io.IOException -> L2c2
            java.lang.String r1 = r5.b(r1)     // Catch: java.io.IOException -> L2c2
            java.lang.String r5 = "report"
            java.io.File r5 = r0.c(r4, r5)     // Catch: java.io.IOException -> L2c2
            Bg.e.f(r5, r1)     // Catch: java.io.IOException -> L2c2
            java.lang.String r1 = "start-time"
            java.io.File r0 = r0.c(r4, r1)     // Catch: java.io.IOException -> L2c2
            java.lang.String r1 = ""
            long r4 = r2.j()     // Catch: java.io.IOException -> L2c2
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch: java.io.IOException -> L2c2
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L2c2
            r6.<init>(r0)     // Catch: java.io.IOException -> L2c2
            java.nio.charset.Charset r7 = Bg.e.f1424e     // Catch: java.io.IOException -> L2c2
            r2.<init>(r6, r7)     // Catch: java.io.IOException -> L2c2
            r2.write(r1)     // Catch: java.lang.Throwable -> L2b7
            long r4 = r4 * r16
            r0.setLastModified(r4)     // Catch: java.lang.Throwable -> L2b7
            r2.close()     // Catch: java.io.IOException -> L2c2
            return
        L2b7:
            r0 = move-exception
            r1 = r0
            r2.close()     // Catch: java.lang.Throwable -> L2bd
            goto L2c1
        L2bd:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.io.IOException -> L2c2
        L2c1:
            throw r1     // Catch: java.io.IOException -> L2c2
        L2c2:
            r2 = 3
            android.util.Log.isLoggable(r3, r2)
            return
        L2c7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null modelClass"
            r0.<init>(r1)
            throw r0
        L2cf:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null manufacturer"
            r0.<init>(r1)
            throw r0
        L2d7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null model"
            r0.<init>(r1)
            throw r0
        L2df:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null buildVersion"
            r0.<init>(r1)
            throw r0
        L2e7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null version"
            r0.<init>(r1)
            throw r0
        L2ef:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null identifier"
            r0.<init>(r1)
            throw r0
        L2f7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null generator"
            r0.<init>(r1)
            throw r0
        L2ff:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null identifier"
            r0.<init>(r1)
            throw r0
        L307:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null displayVersion"
            r0.<init>(r1)
            throw r0
        L30f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null buildVersion"
            r0.<init>(r1)
            throw r0
        L317:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null installationUuid"
            r0.<init>(r1)
            throw r0
        L31f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null gmpAppId"
            r0.<init>(r1)
            throw r0
    }

    public final void d(long r3) {
            r2 = this;
            java.lang.String r0 = ".ae"
            Bg.g r2 = r2.f77844g     // Catch: java.io.IOException -> L29
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L29
            r1.<init>(r0)     // Catch: java.io.IOException -> L29
            r1.append(r3)     // Catch: java.io.IOException -> L29
            java.lang.String r3 = r1.toString()     // Catch: java.io.IOException -> L29
            r2.getClass()     // Catch: java.io.IOException -> L29
            java.io.File r4 = new java.io.File     // Catch: java.io.IOException -> L29
            java.io.File r2 = r2.f1436c     // Catch: java.io.IOException -> L29
            r4.<init>(r2, r3)     // Catch: java.io.IOException -> L29
            boolean r2 = r4.createNewFile()     // Catch: java.io.IOException -> L29
            if (r2 == 0) goto L21
            goto L29
        L21:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.io.IOException -> L29
            java.lang.String r3 = "Create new file failed."
            r2.<init>(r3)     // Catch: java.io.IOException -> L29
            throw r2     // Catch: java.io.IOException -> L29
        L29:
            return
    }

    public final java.lang.String e() {
            r1 = this;
            vg.S r1 = r1.f77849m
            Bg.e r1 = r1.f77787b
            java.util.NavigableSet r1 = r1.c()
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L15
            java.lang.Object r1 = r1.first()
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final void f() {
            r6 = this;
            java.lang.Class<vg.u> r0 = p443vg.u.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.io.IOException -> L5a
            r1 = 0
            if (r0 != 0) goto Lb
        L9:
            r0 = r1
            goto L14
        Lb:
            java.lang.String r2 = "META-INF/version-control-info.textproto"
            java.io.InputStream r0 = r0.getResourceAsStream(r2)     // Catch: java.io.IOException -> L5a
            if (r0 != 0) goto L14
            goto L9
        L14:
            r2 = 0
            if (r0 != 0) goto L18
            goto L3a
        L18:
            java.lang.String r1 = "FirebaseCrashlytics"
            r3 = 3
            android.util.Log.isLoggable(r1, r3)     // Catch: java.io.IOException -> L5a
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L5a
            r1.<init>()     // Catch: java.io.IOException -> L5a
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch: java.io.IOException -> L5a
        L27:
            int r4 = r0.read(r3)     // Catch: java.io.IOException -> L5a
            r5 = -1
            if (r4 == r5) goto L32
            r1.write(r3, r2, r4)     // Catch: java.io.IOException -> L5a
            goto L27
        L32:
            byte[] r0 = r1.toByteArray()     // Catch: java.io.IOException -> L5a
            java.lang.String r1 = android.util.Base64.encodeToString(r0, r2)     // Catch: java.io.IOException -> L5a
        L3a:
            if (r1 == 0) goto L5a
            java.lang.String r0 = "com.crashlytics.version-control-info"
            xg.o r3 = r6.f77841d     // Catch: java.lang.IllegalArgumentException -> L46 java.io.IOException -> L5a
            xg.o$a r3 = r3.f83902e     // Catch: java.lang.IllegalArgumentException -> L46 java.io.IOException -> L5a
            r3.b(r0, r1)     // Catch: java.lang.IllegalArgumentException -> L46 java.io.IOException -> L5a
            goto L5a
        L46:
            r0 = move-exception
            android.content.Context r6 = r6.f77838a     // Catch: java.io.IOException -> L5a
            if (r6 == 0) goto L5a
            android.content.pm.ApplicationInfo r6 = r6.getApplicationInfo()     // Catch: java.io.IOException -> L5a
            int r6 = r6.flags     // Catch: java.io.IOException -> L5a
            r6 = r6 & 2
            if (r6 == 0) goto L56
            r2 = 1
        L56:
            if (r2 != 0) goto L59
            goto L5a
        L59:
            throw r0     // Catch: java.io.IOException -> L5a
        L5a:
            return
    }

    public final void g(Ve.F r7) {
            r6 = this;
            vg.S r0 = r6.f77849m
            Bg.e r0 = r0.f77787b
            Bg.g r0 = r0.f1430b
            java.io.File r1 = r0.f1438e
            java.io.File[] r1 = r1.listFiles()
            java.util.List r1 = Bg.g.f(r1)
            boolean r1 = r1.isEmpty()
            Ve.l<java.lang.Boolean> r2 = r6.f77851o
            java.lang.String r3 = "FirebaseCrashlytics"
            r4 = 2
            if (r1 == 0) goto L45
            java.io.File r1 = r0.f1439f
            java.io.File[] r1 = r1.listFiles()
            java.util.List r1 = Bg.g.f(r1)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L45
            java.io.File r0 = r0.f1440g
            java.io.File[] r0 = r0.listFiles()
            java.util.List r0 = Bg.g.f(r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3c
            goto L45
        L3c:
            android.util.Log.isLoggable(r3, r4)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r2.d(r6)
            return
        L45:
            android.util.Log.isLoggable(r3, r4)
            vg.E r0 = r6.f77839b
            boolean r1 = r0.b()
            r5 = 3
            if (r1 == 0) goto L60
            android.util.Log.isLoggable(r3, r5)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.d(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            Ve.F r0 = Ve.n.e(r0)
            goto L87
        L60:
            android.util.Log.isLoggable(r3, r5)
            android.util.Log.isLoggable(r3, r4)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r2.d(r1)
            java.lang.Object r1 = r0.f77759c
            monitor-enter(r1)
            Ve.l<java.lang.Void> r0 = r0.f77760d     // Catch: java.lang.Throwable -> L94
            Ve.F r0 = r0.f24187a     // Catch: java.lang.Throwable -> L94
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L94
            vg.q r1 = new vg.q
            r1.<init>()
            Ve.k r0 = r0.p(r1)
            android.util.Log.isLoggable(r3, r5)
            Ve.l<java.lang.Boolean> r1 = r6.f77852p
            Ve.F r1 = r1.f24187a
            Ve.F r0 = p462wg.a.a(r0, r1)
        L87:
            wg.i r1 = r6.f77842e
            wg.b r1 = r1.f82338a
            vg.s r2 = new vg.s
            r2.<init>(r6, r7)
            r0.q(r1, r2)
            return
        L94:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L94
            throw r6
    }
}
