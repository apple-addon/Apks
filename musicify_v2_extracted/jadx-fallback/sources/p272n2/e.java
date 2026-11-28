package p272n2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p272n2.f f65677a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F.C1114w<java.lang.String, android.graphics.Typeface> f65678b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends G4.L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public m2.g.c f65679a;
    }

    static {
            java.lang.String r0 = "TypefaceCompat static init"
            p415u5.a.b(r0)
            n2.f r0 = new n2.f
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            p272n2.e.f65677a = r0
            F.w r0 = new F.w
            r1 = 16
            r0.<init>(r1)
            p272n2.e.f65678b = r0
            android.os.Trace.endSection()
            return
    }

    public static android.graphics.Typeface a(android.content.Context r1, p392t2.m[] r2, int r3) {
            java.lang.String r0 = "TypefaceCompat.createFromFontInfo"
            p415u5.a.b(r0)
            n2.f r0 = p272n2.e.f65677a     // Catch: java.lang.Throwable -> L2f
            r0.getClass()     // Catch: java.lang.Throwable -> L2f
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L2f
            r0 = 0
            android.graphics.fonts.FontFamily r1 = p272n2.f.c(r2, r1)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L2f
            if (r1 != 0) goto L16
            goto L2b
        L16:
            android.graphics.Typeface$CustomFallbackBuilder r2 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L2f
            r2.<init>(r1)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L2f
            android.graphics.fonts.Font r1 = p272n2.f.b(r1, r3)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L2f
            android.graphics.fonts.FontStyle r1 = r1.getStyle()     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L2f
            android.graphics.Typeface$CustomFallbackBuilder r1 = r2.setStyle(r1)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L2f
            android.graphics.Typeface r0 = r1.build()     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L2f
        L2b:
            android.os.Trace.endSection()
            return r0
        L2f:
            r1 = move-exception
            android.os.Trace.endSection()
            throw r1
    }

    public static android.graphics.Typeface b(android.content.Context r12, m2.e.a r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, m2.g.c r19, boolean r20) {
            r1 = r18
            r0 = r19
            r2 = 1
            boolean r3 = r13 instanceof m2.e.d
            r4 = 0
            r5 = 0
            r6 = -3
            if (r3 == 0) goto L177
            m2.e$d r13 = (m2.e.d) r13
            java.lang.String r3 = r13.f65054e
            if (r3 == 0) goto L2c
            boolean r7 = r3.isEmpty()
            if (r7 == 0) goto L19
            goto L2c
        L19:
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r4)
            android.graphics.Typeface r7 = android.graphics.Typeface.DEFAULT
            android.graphics.Typeface r7 = android.graphics.Typeface.create(r7, r4)
            if (r3 == 0) goto L2c
            boolean r7 = r3.equals(r7)
            if (r7 != 0) goto L2c
            goto L2d
        L2c:
            r3 = r5
        L2d:
            if (r3 == 0) goto L43
            if (r0 == 0) goto L42
            android.os.Handler r12 = new android.os.Handler
            android.os.Looper r13 = android.os.Looper.getMainLooper()
            r12.<init>(r13)
            m2.h r13 = new m2.h
            r13.<init>(r0, r3)
            r12.post(r13)
        L42:
            return r3
        L43:
            if (r20 == 0) goto L4d
            int r3 = r13.f65053d
            if (r3 != 0) goto L4b
        L49:
            r3 = r2
            goto L50
        L4b:
            r3 = r4
            goto L50
        L4d:
            if (r0 != 0) goto L4b
            goto L49
        L50:
            r7 = -1
            if (r20 == 0) goto L56
            int r8 = r13.f65052c
            goto L57
        L56:
            r8 = r7
        L57:
            android.os.Handler r9 = new android.os.Handler
            android.os.Looper r10 = android.os.Looper.getMainLooper()
            r9.<init>(r10)
            n2.e$a r10 = new n2.e$a
            r10.<init>()
            r10.f65679a = r0
            t2.f r0 = r13.f65051b
            if (r0 == 0) goto L72
            t2.f r13 = r13.f65050a
            java.util.List r13 = java.util.List.of(r13, r0)
            goto L78
        L72:
            t2.f r13 = r13.f65050a
            java.util.List r13 = java.util.List.of(r13)
        L78:
            t2.c r11 = new t2.c
            t2.o r0 = new t2.o
            r0.<init>(r9)
            r11.<init>(r10, r0)
            if (r3 == 0) goto L106
            int r3 = r13.size()
            if (r3 > r2) goto Lfe
            java.lang.Object r13 = r13.get(r4)
            t2.f r13 = (p392t2.f) r13
            F.w<java.lang.String, android.graphics.Typeface> r2 = p392t2.k.f75850a
            java.util.List r2 = java.util.List.of(r13)
            java.lang.String r2 = p392t2.k.a(r1, r2)
            F.w<java.lang.String, android.graphics.Typeface> r3 = p392t2.k.f75850a
            java.lang.Object r3 = r3.c(r2)
            android.graphics.Typeface r3 = (android.graphics.Typeface) r3
            if (r3 == 0) goto Laf
            t2.a r12 = new t2.a
            r12.<init>(r10, r3)
            r0.execute(r12)
        Lac:
            r5 = r3
            goto L1ec
        Laf:
            if (r8 != r7) goto Lc0
            java.util.List r13 = java.util.List.of(r13)
            t2.k$a r12 = p392t2.k.b(r1, r12, r2, r13)
            r11.a(r12)
            android.graphics.Typeface r5 = r12.f75854a
            goto L1ec
        Lc0:
            t2.g r0 = new t2.g
            r0.<init>(r2, r12, r13, r1)
            java.util.concurrent.ThreadPoolExecutor r12 = p392t2.k.f75851b     // Catch: java.lang.InterruptedException -> Lf0
            java.util.concurrent.Future r12 = r12.submit(r0)     // Catch: java.lang.InterruptedException -> Lf0
            long r2 = (long) r8
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> Ldb java.util.concurrent.ExecutionException -> Lde java.util.concurrent.TimeoutException -> Le1
            java.lang.Object r12 = r12.get(r2, r13)     // Catch: java.lang.InterruptedException -> Ldb java.util.concurrent.ExecutionException -> Lde java.util.concurrent.TimeoutException -> Le1
            t2.k$a r12 = (t2.k.a) r12     // Catch: java.lang.InterruptedException -> Lf0
            r11.a(r12)     // Catch: java.lang.InterruptedException -> Lf0
            android.graphics.Typeface r5 = r12.f75854a     // Catch: java.lang.InterruptedException -> Lf0
            goto L1ec
        Ldb:
            r0 = move-exception
            r12 = r0
            goto Le9
        Lde:
            r0 = move-exception
            r12 = r0
            goto Lea
        Le1:
            java.lang.InterruptedException r12 = new java.lang.InterruptedException     // Catch: java.lang.InterruptedException -> Lf0
            java.lang.String r13 = "timeout"
            r12.<init>(r13)     // Catch: java.lang.InterruptedException -> Lf0
            throw r12     // Catch: java.lang.InterruptedException -> Lf0
        Le9:
            throw r12     // Catch: java.lang.InterruptedException -> Lf0
        Lea:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException     // Catch: java.lang.InterruptedException -> Lf0
            r13.<init>(r12)     // Catch: java.lang.InterruptedException -> Lf0
            throw r13     // Catch: java.lang.InterruptedException -> Lf0
        Lf0:
            t2.b r12 = new t2.b
            n2.e$a r13 = r11.f75828a
            r12.<init>(r13, r6)
            t2.o r13 = r11.f75829b
            r13.execute(r12)
            goto L1ec
        Lfe:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "Fallbacks with blocking fetches are not supported for performance reasons"
            r12.<init>(r13)
            throw r12
        L106:
            java.lang.String r2 = p392t2.k.a(r1, r13)
            F.w<java.lang.String, android.graphics.Typeface> r3 = p392t2.k.f75850a
            java.lang.Object r3 = r3.c(r2)
            android.graphics.Typeface r3 = (android.graphics.Typeface) r3
            if (r3 == 0) goto L11d
            t2.a r12 = new t2.a
            r12.<init>(r10, r3)
            r0.execute(r12)
            goto Lac
        L11d:
            t2.h r0 = new t2.h
            r0.<init>(r11)
            java.lang.Object r3 = p392t2.k.f75852c
            monitor-enter(r3)
            F.b0<java.lang.String, java.util.ArrayList<w2.a<t2.k$a>>> r4 = p392t2.k.f75853d     // Catch: java.lang.Throwable -> L135
            java.lang.Object r6 = r4.get(r2)     // Catch: java.lang.Throwable -> L135
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch: java.lang.Throwable -> L135
            if (r6 == 0) goto L138
            r6.add(r0)     // Catch: java.lang.Throwable -> L135
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L135
            goto L1ec
        L135:
            r0 = move-exception
            r12 = r0
            goto L175
        L138:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L135
            r6.<init>()     // Catch: java.lang.Throwable -> L135
            r6.add(r0)     // Catch: java.lang.Throwable -> L135
            r4.put(r2, r6)     // Catch: java.lang.Throwable -> L135
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L135
            t2.i r0 = new t2.i
            r0.<init>(r1, r12, r2, r13)
            java.util.concurrent.ThreadPoolExecutor r12 = p392t2.k.f75851b
            t2.j r13 = new t2.j
            r13.<init>(r2)
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 != 0) goto L160
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            goto L165
        L160:
            android.os.Handler r2 = new android.os.Handler
            r2.<init>()
        L165:
            t2.p r3 = new t2.p
            r3.<init>()
            r3.f75865a = r0
            r3.f75866b = r13
            r3.f75867c = r2
            r12.execute(r3)
            goto L1ec
        L175:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L135
            throw r12
        L177:
            n2.f r12 = p272n2.e.f65677a
            m2.e$b r13 = (m2.e.b) r13
            r12.getClass()
            m2.e$c[] r12 = r13.f65044a     // Catch: java.lang.Exception -> L1d3
            int r13 = r12.length     // Catch: java.lang.Exception -> L1d3
            r3 = r5
        L182:
            if (r4 >= r13) goto L1b7
            r7 = r12[r4]     // Catch: java.lang.Exception -> L1d3
            android.graphics.fonts.Font$Builder r8 = new android.graphics.fonts.Font$Builder     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            int r9 = r7.f65049e     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            r8.<init>(r14, r9)     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            int r9 = r7.f65045a     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            android.graphics.fonts.Font$Builder r8 = r8.setWeight(r9)     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            boolean r9 = r7.f65046b     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            android.graphics.fonts.Font$Builder r8 = r8.setSlant(r9)     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            int r9 = r7.f65048d     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            android.graphics.fonts.Font$Builder r8 = r8.setTtcIndex(r9)     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            java.lang.String r7 = r7.f65047c     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            android.graphics.fonts.Font$Builder r7 = r8.setFontVariationSettings(r7)     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            android.graphics.fonts.Font r7 = r7.build()     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            if (r3 != 0) goto L1b2
            android.graphics.fonts.FontFamily$Builder r8 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            r8.<init>(r7)     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
            r3 = r8
            goto L1b5
        L1b2:
            r3.addFont(r7)     // Catch: java.io.IOException -> L1b5 java.lang.Exception -> L1d3
        L1b5:
            int r4 = r4 + r2
            goto L182
        L1b7:
            if (r3 != 0) goto L1ba
            goto L1d3
        L1ba:
            android.graphics.fonts.FontFamily r12 = r3.build()     // Catch: java.lang.Exception -> L1d3
            android.graphics.Typeface$CustomFallbackBuilder r13 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L1d3
            r13.<init>(r12)     // Catch: java.lang.Exception -> L1d3
            android.graphics.fonts.Font r12 = p272n2.f.b(r12, r1)     // Catch: java.lang.Exception -> L1d3
            android.graphics.fonts.FontStyle r12 = r12.getStyle()     // Catch: java.lang.Exception -> L1d3
            android.graphics.Typeface$CustomFallbackBuilder r12 = r13.setStyle(r12)     // Catch: java.lang.Exception -> L1d3
            android.graphics.Typeface r5 = r12.build()     // Catch: java.lang.Exception -> L1d3
        L1d3:
            if (r0 == 0) goto L1ec
            if (r5 == 0) goto L1e9
            android.os.Handler r12 = new android.os.Handler
            android.os.Looper r13 = android.os.Looper.getMainLooper()
            r12.<init>(r13)
            m2.h r13 = new m2.h
            r13.<init>(r0, r5)
            r12.post(r13)
            goto L1ec
        L1e9:
            r0.a(r6)
        L1ec:
            if (r5 == 0) goto L1f7
            F.w<java.lang.String, android.graphics.Typeface> r12 = p272n2.e.f65678b
            java.lang.String r13 = d(r14, r15, r16, r17, r18)
            r12.d(r13, r5)
        L1f7:
            return r5
    }

    public static android.graphics.Typeface c(android.content.res.Resources r3, int r4, java.lang.String r5, int r6, int r7) {
            n2.f r0 = p272n2.e.f65677a
            r0.getClass()
            android.graphics.fonts.Font$Builder r0 = new android.graphics.fonts.Font$Builder     // Catch: java.lang.Exception -> L29
            r0.<init>(r3, r4)     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.Font r0 = r0.build()     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.FontFamily$Builder r1 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.lang.Exception -> L29
            r1.<init>(r0)     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.FontFamily r1 = r1.build()     // Catch: java.lang.Exception -> L29
            android.graphics.Typeface$CustomFallbackBuilder r2 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L29
            r2.<init>(r1)     // Catch: java.lang.Exception -> L29
            android.graphics.fonts.FontStyle r0 = r0.getStyle()     // Catch: java.lang.Exception -> L29
            android.graphics.Typeface$CustomFallbackBuilder r0 = r2.setStyle(r0)     // Catch: java.lang.Exception -> L29
            android.graphics.Typeface r0 = r0.build()     // Catch: java.lang.Exception -> L29
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L35
            java.lang.String r3 = d(r3, r4, r5, r6, r7)
            F.w<java.lang.String, android.graphics.Typeface> r4 = p272n2.e.f65678b
            r4.d(r3, r0)
        L35:
            return r0
    }

    public static java.lang.String d(android.content.res.Resources r1, int r2, java.lang.String r3, int r4, int r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r1.getResourcePackageName(r2)
            r0.append(r1)
            r1 = 45
            r0.append(r1)
            r0.append(r3)
            r0.append(r1)
            r0.append(r4)
            r0.append(r1)
            r0.append(r2)
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = r0.toString()
            return r1
    }
}
