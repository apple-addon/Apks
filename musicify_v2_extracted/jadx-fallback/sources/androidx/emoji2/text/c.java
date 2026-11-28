package androidx.emoji2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Object f30818j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile androidx.emoji2.text.c f30819k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantReadWriteLock f30820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1094b f30821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f30822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.Handler f30823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.emoji2.text.c.a f30824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.emoji2.text.c.g f30825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.emoji2.text.c.d f30826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final R2.c f30828i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.emoji2.text.c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile R2.h f30829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile R2.l f30830c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.emoji2.text.c f30831a;

        public b(androidx.emoji2.text.c r1) {
                r0 = this;
                r0.<init>()
                r0.f30831a = r1
                return
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0355c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.emoji2.text.c.g f30832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final R2.c f30834c;

        public AbstractC0355c(androidx.emoji2.text.c.g r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f30833b = r0
                R2.c r0 = new R2.c
                r0.<init>()
                r1.f30834c = r0
                r1.f30832a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
        public e() {
                r0 = this;
                r0.<init>()
                return
        }

        public void a() {
                r0 = this;
                return
        }

        public void b() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f30835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30836b;

        public f(java.util.List r1, int r2, java.lang.Throwable r3) {
                r0 = this;
                r0.<init>()
                java.lang.String r3 = "initCallbacks cannot be null"
                p133g1.c.f(r1, r3)
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>(r1)
                r0.f30835a = r3
                r0.f30836b = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                java.util.ArrayList r0 = r4.f30835a
                int r1 = r0.size()
                int r4 = r4.f30836b
                r2 = 1
                r3 = 0
                if (r4 == r2) goto L1a
            Lc:
                if (r3 >= r1) goto L28
                java.lang.Object r4 = r0.get(r3)
                androidx.emoji2.text.c$e r4 = (androidx.emoji2.text.c.e) r4
                r4.a()
                int r3 = r3 + 1
                goto Lc
            L1a:
                if (r3 >= r1) goto L28
                java.lang.Object r4 = r0.get(r3)
                androidx.emoji2.text.c$e r4 = (androidx.emoji2.text.c.e) r4
                r4.b()
                int r3 = r3 + 1
                goto L1a
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a(androidx.emoji2.text.c.h r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h {
        public abstract void a(java.lang.Throwable r1);

        public abstract void b(R2.l r1);
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.emoji2.text.c.f30818j = r0
            return
    }

    public c(androidx.emoji2.text.EmojiCompatInitializer.a r5) {
            r4 = this;
            r4.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = new java.util.concurrent.locks.ReentrantReadWriteLock
            r0.<init>()
            r4.f30820a = r0
            r1 = 3
            r4.f30822c = r1
            androidx.emoji2.text.c$g r1 = r5.f30832a
            r4.f30825f = r1
            int r2 = r5.f30833b
            r4.f30827h = r2
            R2.c r5 = r5.f30834c
            r4.f30828i = r5
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r5.<init>(r3)
            r4.f30823d = r5
            F.b r5 = new F.b
            r3 = 0
            r5.<init>(r3)
            r4.f30821b = r5
            androidx.emoji2.text.c$d r5 = new androidx.emoji2.text.c$d
            r5.<init>()
            r4.f30826g = r5
            androidx.emoji2.text.c$a r5 = new androidx.emoji2.text.c$a
            r5.<init>(r4)
            r4.f30824e = r5
            java.util.concurrent.locks.Lock r3 = r0.writeLock()
            r3.lock()
            if (r2 != 0) goto L52
            r2 = 0
            r4.f30822c = r2     // Catch: java.lang.Throwable -> L47
            goto L52
        L47:
            r5 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = r4.f30820a
            java.util.concurrent.locks.Lock r4 = r4.writeLock()
            r4.unlock()
            throw r5
        L52:
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            int r0 = r4.c()
            if (r0 != 0) goto L6c
            androidx.emoji2.text.b r0 = new androidx.emoji2.text.b     // Catch: java.lang.Throwable -> L68
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L68
            r1.a(r0)     // Catch: java.lang.Throwable -> L68
            return
        L68:
            r5 = move-exception
            r4.f(r5)
        L6c:
            return
    }

    public static androidx.emoji2.text.c a() {
            java.lang.Object r0 = androidx.emoji2.text.c.f30818j
            monitor-enter(r0)
            androidx.emoji2.text.c r1 = androidx.emoji2.text.c.f30819k     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            java.lang.String r3 = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message."
            p133g1.c.g(r3, r2)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r1
        L11:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
    }

    public static boolean d() {
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.f30819k
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final int b(int r10, java.lang.CharSequence r11) {
            r9 = this;
            int r0 = r9.c()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L9
            goto La
        L9:
            r2 = r1
        La:
            java.lang.String r0 = "Not initialized yet"
            p133g1.c.g(r0, r2)
            java.lang.String r0 = "charSequence cannot be null"
            p133g1.c.f(r11, r0)
            androidx.emoji2.text.c$a r9 = r9.f30824e
            R2.h r2 = r9.f30829b
            r2.getClass()
            if (r10 < 0) goto L62
            int r9 = r11.length()
            if (r10 < r9) goto L24
            goto L62
        L24:
            boolean r9 = r11 instanceof android.text.Spanned
            if (r9 == 0) goto L3f
            r9 = r11
            android.text.Spanned r9 = (android.text.Spanned) r9
            int r0 = r10 + 1
            java.lang.Class<R2.i> r3 = R2.i.class
            java.lang.Object[] r0 = r9.getSpans(r10, r0, r3)
            R2.i[] r0 = (R2.i[]) r0
            int r3 = r0.length
            if (r3 <= 0) goto L3f
            r10 = r0[r1]
            int r9 = r9.getSpanStart(r10)
            return r9
        L3f:
            int r9 = r10 + (-16)
            int r4 = java.lang.Math.max(r1, r9)
            int r9 = r11.length()
            int r0 = r10 + 16
            int r5 = java.lang.Math.min(r9, r0)
            R2.h$c r8 = new R2.h$c
            r8.<init>(r10)
            r6 = 2147483647(0x7fffffff, float:NaN)
            r7 = 1
            r3 = r11
            java.lang.Object r9 = r2.c(r3, r4, r5, r6, r7, r8)
            R2.h$c r9 = (R2.h.c) r9
            int r9 = r9.f16448b
            return r9
        L62:
            r9 = -1
            return r9
    }

    public final int c() {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f30820a
            java.util.concurrent.locks.Lock r0 = r0.readLock()
            r0.lock()
            int r0 = r1.f30822c     // Catch: java.lang.Throwable -> L15
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r1.f30820a
            java.util.concurrent.locks.Lock r1 = r1.readLock()
            r1.unlock()
            return r0
        L15:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r1.f30820a
            java.util.concurrent.locks.Lock r1 = r1.readLock()
            r1.unlock()
            throw r0
    }

    public final void e() {
            r4 = this;
            int r0 = r4.f30827h
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            java.lang.String r3 = "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading"
            p133g1.c.g(r3, r0)
            int r0 = r4.c()
            if (r0 != r2) goto L15
            goto L4a
        L15:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r4.f30820a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.lock()
            int r0 = r4.f30822c     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L2c
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = r4.f30820a
            java.util.concurrent.locks.Lock r4 = r4.writeLock()
            r4.unlock()
            return
        L2c:
            r4.f30822c = r1     // Catch: java.lang.Throwable -> L4b
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r4.f30820a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            androidx.emoji2.text.c$a r4 = r4.f30824e
            androidx.emoji2.text.c r0 = r4.f30831a
            androidx.emoji2.text.b r1 = new androidx.emoji2.text.b     // Catch: java.lang.Throwable -> L46
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L46
            androidx.emoji2.text.c$g r4 = r0.f30825f     // Catch: java.lang.Throwable -> L46
            r4.a(r1)     // Catch: java.lang.Throwable -> L46
            return
        L46:
            r4 = move-exception
            r0.f(r4)
        L4a:
            return
        L4b:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = r4.f30820a
            java.util.concurrent.locks.Lock r4 = r4.writeLock()
            r4.unlock()
            throw r0
    }

    public final void f(java.lang.Throwable r4) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r3.f30820a
            java.util.concurrent.locks.Lock r1 = r1.writeLock()
            r1.lock()
            r1 = 2
            r3.f30822c = r1     // Catch: java.lang.Throwable -> L31
            F.b r1 = r3.f30821b     // Catch: java.lang.Throwable -> L31
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L31
            F.b r1 = r3.f30821b     // Catch: java.lang.Throwable -> L31
            r1.clear()     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r3.f30820a
            java.util.concurrent.locks.Lock r1 = r1.writeLock()
            r1.unlock()
            android.os.Handler r1 = r3.f30823d
            androidx.emoji2.text.c$f r2 = new androidx.emoji2.text.c$f
            int r3 = r3.f30822c
            r2.<init>(r0, r3, r4)
            r1.post(r2)
            return
        L31:
            r4 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r3 = r3.f30820a
            java.util.concurrent.locks.Lock r3 = r3.writeLock()
            r3.unlock()
            throw r4
    }

    public final java.lang.CharSequence g(int r12, int r13, int r14, java.lang.CharSequence r15) {
            r11 = this;
            int r0 = r11.c()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            java.lang.String r3 = "Not initialized yet"
            p133g1.c.g(r3, r0)
            if (r12 < 0) goto L114
            if (r13 < 0) goto L10c
            if (r12 > r13) goto L18
            r0 = r2
            goto L19
        L18:
            r0 = r1
        L19:
            java.lang.String r3 = "start should be <= than end"
            p133g1.c.d(r3, r0)
            r0 = 0
            if (r15 != 0) goto L22
            return r0
        L22:
            int r3 = r15.length()
            if (r12 > r3) goto L2a
            r3 = r2
            goto L2b
        L2a:
            r3 = r1
        L2b:
            java.lang.String r4 = "start should be < than charSequence length"
            p133g1.c.d(r4, r3)
            int r3 = r15.length()
            if (r13 > r3) goto L38
            r3 = r2
            goto L39
        L38:
            r3 = r1
        L39:
            java.lang.String r4 = "end should be < than charSequence length"
            p133g1.c.d(r4, r3)
            int r3 = r15.length()
            if (r3 == 0) goto L46
            if (r12 != r13) goto L49
        L46:
            r5 = r15
            goto L10b
        L49:
            if (r14 == r2) goto L4d
            r9 = r1
            goto L4e
        L4d:
            r9 = r2
        L4e:
            androidx.emoji2.text.c$a r11 = r11.f30824e
            R2.h r4 = r11.f30829b
            r4.getClass()
            boolean r11 = r15 instanceof R2.m
            if (r11 == 0) goto L5f
            r14 = r15
            R2.m r14 = (R2.m) r14
            r14.a()
        L5f:
            java.lang.Class<R2.i> r14 = R2.i.class
            if (r11 != 0) goto L8e
            boolean r2 = r15 instanceof android.text.Spannable     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L68
            goto L8e
        L68:
            boolean r2 = r15 instanceof android.text.Spanned     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L96
            r2 = r15
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch: java.lang.Throwable -> L8b
            int r3 = r12 + (-1)
            int r5 = r13 + 1
            int r2 = r2.nextSpanTransition(r3, r5, r14)     // Catch: java.lang.Throwable -> L8b
            if (r2 > r13) goto L96
            R2.p r0 = new R2.p     // Catch: java.lang.Throwable -> L8b
            r0.<init>()     // Catch: java.lang.Throwable -> L8b
            r0.f16478a = r1     // Catch: java.lang.Throwable -> L8b
            android.text.SpannableString r2 = new android.text.SpannableString     // Catch: java.lang.Throwable -> L8b
            r2.<init>(r15)     // Catch: java.lang.Throwable -> L8b
            r0.f16479b = r2     // Catch: java.lang.Throwable -> L8b
            goto L96
        L88:
            r5 = r15
            goto L102
        L8b:
            r0 = move-exception
            r12 = r0
            goto L88
        L8e:
            R2.p r0 = new R2.p     // Catch: java.lang.Throwable -> Lfc
            r2 = r15
            android.text.Spannable r2 = (android.text.Spannable) r2     // Catch: java.lang.Throwable -> Lfc
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lfc
        L96:
            if (r0 == 0) goto Lc6
            android.text.Spannable r2 = r0.f16479b     // Catch: java.lang.Throwable -> L8b
            java.lang.Object[] r14 = r2.getSpans(r12, r13, r14)     // Catch: java.lang.Throwable -> L8b
            R2.i[] r14 = (R2.i[]) r14     // Catch: java.lang.Throwable -> L8b
            if (r14 == 0) goto Lc6
            int r2 = r14.length     // Catch: java.lang.Throwable -> L8b
            if (r2 <= 0) goto Lc6
            int r2 = r14.length     // Catch: java.lang.Throwable -> L8b
        La6:
            if (r1 >= r2) goto Lc6
            r3 = r14[r1]     // Catch: java.lang.Throwable -> L8b
            android.text.Spannable r5 = r0.f16479b     // Catch: java.lang.Throwable -> L8b
            int r5 = r5.getSpanStart(r3)     // Catch: java.lang.Throwable -> L8b
            android.text.Spannable r6 = r0.f16479b     // Catch: java.lang.Throwable -> L8b
            int r6 = r6.getSpanEnd(r3)     // Catch: java.lang.Throwable -> L8b
            if (r5 == r13) goto Lbb
            r0.removeSpan(r3)     // Catch: java.lang.Throwable -> L8b
        Lbb:
            int r12 = java.lang.Math.min(r5, r12)     // Catch: java.lang.Throwable -> L8b
            int r13 = java.lang.Math.max(r6, r13)     // Catch: java.lang.Throwable -> L8b
            int r1 = r1 + 1
            goto La6
        Lc6:
            r6 = r12
            r7 = r13
            if (r6 == r7) goto Ld0
            int r12 = r15.length()     // Catch: java.lang.Throwable -> Lfc
            if (r6 < r12) goto Ld2
        Ld0:
            r5 = r15
            goto Lff
        Ld2:
            R2.h$a r10 = new R2.h$a     // Catch: java.lang.Throwable -> Lfc
            androidx.emoji2.text.c$d r12 = r4.f16442a     // Catch: java.lang.Throwable -> Lfc
            r10.<init>(r0, r12)     // Catch: java.lang.Throwable -> Lfc
            r8 = 2147483647(0x7fffffff, float:NaN)
            r5 = r15
            java.lang.Object r12 = r4.c(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lf9
            R2.p r12 = (R2.p) r12     // Catch: java.lang.Throwable -> Lf9
            if (r12 == 0) goto Lf0
            android.text.Spannable r12 = r12.f16479b     // Catch: java.lang.Throwable -> Lf9
            if (r11 == 0) goto Lef
            r15 = r5
            R2.m r15 = (R2.m) r15
            r15.b()
        Lef:
            return r12
        Lf0:
            if (r11 == 0) goto L10b
        Lf2:
            r15 = r5
            R2.m r15 = (R2.m) r15
            r15.b()
            return r5
        Lf9:
            r0 = move-exception
        Lfa:
            r12 = r0
            goto L102
        Lfc:
            r0 = move-exception
            r5 = r15
            goto Lfa
        Lff:
            if (r11 == 0) goto L10b
            goto Lf2
        L102:
            if (r11 == 0) goto L10a
            r15 = r5
            R2.m r15 = (R2.m) r15
            r15.b()
        L10a:
            throw r12
        L10b:
            return r5
        L10c:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "end cannot be negative"
            r11.<init>(r12)
            throw r11
        L114:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "start cannot be negative"
            r11.<init>(r12)
            throw r11
    }

    public final void h(androidx.emoji2.text.c.e r5) {
            r4 = this;
            java.lang.String r0 = "initCallback cannot be null"
            p133g1.c.f(r5, r0)
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r4.f30820a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.lock()
            int r0 = r4.f30822c     // Catch: java.lang.Throwable -> L1f
            r1 = 1
            if (r0 == r1) goto L21
            int r0 = r4.f30822c     // Catch: java.lang.Throwable -> L1f
            r1 = 2
            if (r0 != r1) goto L19
            goto L21
        L19:
            F.b r0 = r4.f30821b     // Catch: java.lang.Throwable -> L1f
            r0.add(r5)     // Catch: java.lang.Throwable -> L1f
            goto L38
        L1f:
            r5 = move-exception
            goto L42
        L21:
            android.os.Handler r0 = r4.f30823d     // Catch: java.lang.Throwable -> L1f
            androidx.emoji2.text.c$f r1 = new androidx.emoji2.text.c$f     // Catch: java.lang.Throwable -> L1f
            int r2 = r4.f30822c     // Catch: java.lang.Throwable -> L1f
            androidx.emoji2.text.c$e[] r5 = new androidx.emoji2.text.c.e[]{r5}     // Catch: java.lang.Throwable -> L1f
            java.util.List r5 = java.util.Arrays.asList(r5)     // Catch: java.lang.Throwable -> L1f
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            r1.<init>(r5, r2, r3)     // Catch: java.lang.Throwable -> L1f
            r0.post(r1)     // Catch: java.lang.Throwable -> L1f
        L38:
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = r4.f30820a
            java.util.concurrent.locks.Lock r4 = r4.writeLock()
            r4.unlock()
            return
        L42:
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = r4.f30820a
            java.util.concurrent.locks.Lock r4 = r4.writeLock()
            r4.unlock()
            throw r5
    }

    public final void i(android.view.inputmethod.EditorInfo r6) {
            r5 = this;
            int r0 = r5.c()
            r1 = 1
            if (r0 != r1) goto L44
            if (r6 != 0) goto La
            return
        La:
            android.os.Bundle r0 = r6.extras
            if (r0 != 0) goto L15
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r6.extras = r0
        L15:
            androidx.emoji2.text.c$a r5 = r5.f30824e
            r5.getClass()
            android.os.Bundle r0 = r6.extras
            R2.l r1 = r5.f30830c
            S2.b r1 = r1.f16463a
            r2 = 4
            int r2 = r1.a(r2)
            r3 = 0
            if (r2 == 0) goto L32
            java.nio.ByteBuffer r4 = r1.f19099b
            int r1 = r1.f19098a
            int r2 = r2 + r1
            int r1 = r4.getInt(r2)
            goto L33
        L32:
            r1 = r3
        L33:
            java.lang.String r2 = "android.support.text.emoji.emojiCompat_metadataVersion"
            r0.putInt(r2, r1)
            android.os.Bundle r6 = r6.extras
            androidx.emoji2.text.c r5 = r5.f30831a
            r5.getClass()
            java.lang.String r5 = "android.support.text.emoji.emojiCompat_replaceAll"
            r6.putBoolean(r5, r3)
        L44:
            return
    }
}
