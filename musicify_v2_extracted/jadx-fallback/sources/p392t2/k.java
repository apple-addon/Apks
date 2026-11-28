package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.C1114w<java.lang.String, android.graphics.Typeface> f75850a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.ThreadPoolExecutor f75851b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f75852c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F.b0<java.lang.String, java.util.ArrayList<p448w2.a<t2.k.a>>> f75853d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Typeface f75854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75855b;

        public a(int r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f75854a = r0
                r1.f75855b = r2
                return
        }

        @android.annotation.SuppressLint({"WrongConstant"})
        public a(android.graphics.Typeface r1) {
                r0 = this;
                r0.<init>()
                r0.f75854a = r1
                r1 = 0
                r0.f75855b = r1
                return
        }
    }

    static {
            F.w r0 = new F.w
            r1 = 16
            r0.<init>(r1)
            p392t2.k.f75850a = r0
            t2.n r9 = new t2.n
            r9.<init>()
            java.util.concurrent.ThreadPoolExecutor r2 = new java.util.concurrent.ThreadPoolExecutor
            r0 = 10000(0x2710, float:1.4013E-41)
            long r5 = (long) r0
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingDeque r8 = new java.util.concurrent.LinkedBlockingDeque
            r8.<init>()
            r3 = 0
            r4 = 1
            r2.<init>(r3, r4, r5, r7, r8, r9)
            r0 = 1
            r2.allowCoreThreadTimeOut(r0)
            p392t2.k.f75851b = r2
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p392t2.k.f75852c = r0
            F.b0 r0 = new F.b0
            r0.<init>()
            p392t2.k.f75853d = r0
            return
    }

    public static java.lang.String a(int r3, java.util.List r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r4.size()
            if (r1 >= r2) goto L2f
            java.lang.Object r2 = r4.get(r1)
            t2.f r2 = (p392t2.f) r2
            java.lang.String r2 = r2.f75839e
            r0.append(r2)
            java.lang.String r2 = "-"
            r0.append(r2)
            r0.append(r3)
            int r2 = r4.size()
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L2c
            java.lang.String r2 = ";"
            r0.append(r2)
        L2c:
            int r1 = r1 + 1
            goto L6
        L2f:
            java.lang.String r3 = r0.toString()
            return r3
    }

    public static t2.k.a b(int r8, android.content.Context r9, java.lang.String r10, java.util.List r11) {
            r0 = 1
            java.lang.String r1 = "getFontSync"
            p415u5.a.b(r1)
            F.w<java.lang.String, android.graphics.Typeface> r1 = p392t2.k.f75850a
            java.lang.Object r2 = r1.c(r10)     // Catch: java.lang.Throwable -> L9d
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L19
            t2.k$a r8 = new t2.k$a     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L19:
            t2.l r11 = p392t2.e.a(r9, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93 java.lang.Throwable -> L9d
            int r2 = r11.f75856a     // Catch: java.lang.Throwable -> L9d
            r3 = 0
            java.util.List<t2.m[]> r11 = r11.f75857b
            r4 = -3
            if (r2 == 0) goto L2b
            if (r2 == r0) goto L29
        L27:
            r2 = r4
            goto L4b
        L29:
            r2 = -2
            goto L4b
        L2b:
            java.lang.Object r2 = r11.get(r3)     // Catch: java.lang.Throwable -> L9d
            t2.m[] r2 = (p392t2.m[]) r2     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L4a
            int r5 = r2.length     // Catch: java.lang.Throwable -> L9d
            if (r5 != 0) goto L37
            goto L4a
        L37:
            int r5 = r2.length     // Catch: java.lang.Throwable -> L9d
            r6 = r3
        L39:
            if (r6 >= r5) goto L48
            r7 = r2[r6]     // Catch: java.lang.Throwable -> L9d
            int r7 = r7.f75862e     // Catch: java.lang.Throwable -> L9d
            if (r7 == 0) goto L46
            if (r7 >= 0) goto L44
            goto L27
        L44:
            r2 = r7
            goto L4b
        L46:
            int r6 = r6 + r0
            goto L39
        L48:
            r2 = r3
            goto L4b
        L4a:
            r2 = r0
        L4b:
            if (r2 == 0) goto L56
            t2.k$a r8 = new t2.k$a     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L56:
            int r2 = r11.size()     // Catch: java.lang.Throwable -> L9d
            if (r2 <= r0) goto L72
            n2.f r0 = p272n2.e.f65677a     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = "TypefaceCompat.createFromFontInfoWithFallback"
            p415u5.a.b(r0)     // Catch: java.lang.Throwable -> L9d
            n2.f r0 = p272n2.e.f65677a     // Catch: java.lang.Throwable -> L6d
            android.graphics.Typeface r8 = r0.a(r9, r11, r8)     // Catch: java.lang.Throwable -> L6d
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L9d
            goto L7c
        L6d:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L9d
            throw r8     // Catch: java.lang.Throwable -> L9d
        L72:
            java.lang.Object r11 = r11.get(r3)     // Catch: java.lang.Throwable -> L9d
            t2.m[] r11 = (p392t2.m[]) r11     // Catch: java.lang.Throwable -> L9d
            android.graphics.Typeface r8 = p272n2.e.a(r9, r11, r8)     // Catch: java.lang.Throwable -> L9d
        L7c:
            if (r8 == 0) goto L8a
            r1.d(r10, r8)     // Catch: java.lang.Throwable -> L9d
            t2.k$a r9 = new t2.k$a     // Catch: java.lang.Throwable -> L9d
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r9
        L8a:
            t2.k$a r8 = new t2.k$a     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L93:
            t2.k$a r8 = new t2.k$a     // Catch: java.lang.Throwable -> L9d
            r9 = -1
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L9d:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
    }
}
