package p443vg;

/* JADX INFO: renamed from: vg.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6353h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f77817a = null;

    /* JADX INFO: renamed from: vg.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<p443vg.C6353h.a> {
        private static final /* synthetic */ p443vg.C6353h.a[] $VALUES = null;
        public static final p443vg.C6353h.a ARM64 = null;
        public static final p443vg.C6353h.a ARMV6 = null;
        public static final p443vg.C6353h.a ARMV7 = null;
        public static final p443vg.C6353h.a ARMV7S = null;
        public static final p443vg.C6353h.a ARM_UNKNOWN = null;
        public static final p443vg.C6353h.a PPC = null;
        public static final p443vg.C6353h.a PPC64 = null;
        public static final p443vg.C6353h.a UNKNOWN = null;
        public static final p443vg.C6353h.a X86_32 = null;
        public static final p443vg.C6353h.a X86_64 = null;
        private static final java.util.Map<java.lang.String, p443vg.C6353h.a> matcher = null;

        static {
                vg.h$a r0 = new vg.h$a
                java.lang.String r1 = "X86_32"
                r2 = 0
                r0.<init>(r1, r2)
                p443vg.C6353h.a.X86_32 = r0
                vg.h$a r1 = new vg.h$a
                java.lang.String r2 = "X86_64"
                r3 = 1
                r1.<init>(r2, r3)
                p443vg.C6353h.a.X86_64 = r1
                vg.h$a r2 = new vg.h$a
                java.lang.String r3 = "ARM_UNKNOWN"
                r4 = 2
                r2.<init>(r3, r4)
                p443vg.C6353h.a.ARM_UNKNOWN = r2
                vg.h$a r3 = new vg.h$a
                java.lang.String r4 = "PPC"
                r5 = 3
                r3.<init>(r4, r5)
                p443vg.C6353h.a.PPC = r3
                vg.h$a r4 = new vg.h$a
                java.lang.String r5 = "PPC64"
                r10 = 4
                r4.<init>(r5, r10)
                p443vg.C6353h.a.PPC64 = r4
                vg.h$a r5 = new vg.h$a
                java.lang.String r6 = "ARMV6"
                r7 = 5
                r5.<init>(r6, r7)
                p443vg.C6353h.a.ARMV6 = r5
                vg.h$a r6 = new vg.h$a
                java.lang.String r7 = "ARMV7"
                r8 = 6
                r6.<init>(r7, r8)
                p443vg.C6353h.a.ARMV7 = r6
                vg.h$a r7 = new vg.h$a
                java.lang.String r8 = "UNKNOWN"
                r9 = 7
                r7.<init>(r8, r9)
                p443vg.C6353h.a.UNKNOWN = r7
                vg.h$a r8 = new vg.h$a
                java.lang.String r9 = "ARMV7S"
                r11 = 8
                r8.<init>(r9, r11)
                p443vg.C6353h.a.ARMV7S = r8
                vg.h$a r9 = new vg.h$a
                java.lang.String r11 = "ARM64"
                r12 = 9
                r9.<init>(r11, r12)
                p443vg.C6353h.a.ARM64 = r9
                vg.h$a[] r1 = new p443vg.C6353h.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                p443vg.C6353h.a.$VALUES = r1
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>(r10)
                p443vg.C6353h.a.matcher = r1
                java.lang.String r2 = "armeabi-v7a"
                r1.put(r2, r6)
                java.lang.String r2 = "armeabi"
                r1.put(r2, r5)
                java.lang.String r2 = "arm64-v8a"
                r1.put(r2, r9)
                java.lang.String r2 = "x86"
                r1.put(r2, r0)
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p443vg.C6353h.a a() {
                java.lang.String r0 = android.os.Build.CPU_ABI
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 == 0) goto L11
                java.lang.String r0 = "FirebaseCrashlytics"
                r1 = 2
                android.util.Log.isLoggable(r0, r1)
                vg.h$a r0 = p443vg.C6353h.a.UNKNOWN
                return r0
            L11:
                java.util.Locale r1 = java.util.Locale.US
                java.lang.String r0 = r0.toLowerCase(r1)
                java.util.Map<java.lang.String, vg.h$a> r1 = p443vg.C6353h.a.matcher
                java.lang.Object r0 = r1.get(r0)
                vg.h$a r0 = (p443vg.C6353h.a) r0
                if (r0 != 0) goto L23
                vg.h$a r0 = p443vg.C6353h.a.UNKNOWN
            L23:
                return r0
        }

        public static p443vg.C6353h.a valueOf(java.lang.String r1) {
                java.lang.Class<vg.h$a> r0 = p443vg.C6353h.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vg.h$a r1 = (p443vg.C6353h.a) r1
                return r1
        }

        public static p443vg.C6353h.a[] values() {
                vg.h$a[] r0 = p443vg.C6353h.a.$VALUES
                java.lang.Object r0 = r0.clone()
                vg.h$a[] r0 = (p443vg.C6353h.a[]) r0
                return r0
        }
    }

    static {
            r0 = 16
            char[] r0 = new char[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102} // fill-array
            p443vg.C6353h.f77817a = r0
            return
    }

    public static synchronized long a(android.content.Context r3) {
            java.lang.Class<vg.h> r0 = p443vg.C6353h.class
            monitor-enter(r0)
            android.app.ActivityManager$MemoryInfo r1 = new android.app.ActivityManager$MemoryInfo     // Catch: java.lang.Throwable -> L17
            r1.<init>()     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = "activity"
            java.lang.Object r3 = r3.getSystemService(r2)     // Catch: java.lang.Throwable -> L17
            android.app.ActivityManager r3 = (android.app.ActivityManager) r3     // Catch: java.lang.Throwable -> L17
            r3.getMemoryInfo(r1)     // Catch: java.lang.Throwable -> L17
            long r1 = r1.totalMem     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            return r1
        L17:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r3
    }

    public static void b(java.io.Closeable r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    public static void c(java.io.Closeable r0) {
            if (r0 == 0) goto L8
            r0.close()     // Catch: java.lang.RuntimeException -> L6 java.lang.Exception -> L8
            return
        L6:
            r0 = move-exception
            throw r0
        L8:
            return
    }

    public static int d() {
            boolean r0 = g()
            boolean r1 = h()
            if (r1 == 0) goto Lc
            r0 = r0 | 2
        Lc:
            boolean r1 = android.os.Debug.isDebuggerConnected()
            if (r1 != 0) goto L1a
            boolean r1 = android.os.Debug.waitingForDebugger()
            if (r1 == 0) goto L19
            goto L1a
        L19:
            return r0
        L1a:
            r0 = r0 | 4
            return r0
    }

    public static int e(android.content.Context r3, java.lang.String r4, java.lang.String r5) {
            android.content.res.Resources r0 = r3.getResources()
            android.content.Context r1 = r3.getApplicationContext()
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            int r1 = r1.icon
            if (r1 <= 0) goto L2a
            android.content.res.Resources r2 = r3.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L25
            java.lang.String r1 = r2.getResourcePackageName(r1)     // Catch: android.content.res.Resources.NotFoundException -> L25
            java.lang.String r2 = "android"
            boolean r2 = r2.equals(r1)     // Catch: android.content.res.Resources.NotFoundException -> L25
            if (r2 == 0) goto L2e
            java.lang.String r1 = r3.getPackageName()     // Catch: android.content.res.Resources.NotFoundException -> L25
            goto L2e
        L25:
            java.lang.String r1 = r3.getPackageName()
            goto L2e
        L2a:
            java.lang.String r1 = r3.getPackageName()
        L2e:
            int r3 = r0.getIdentifier(r4, r5, r1)
            return r3
    }

    public static java.lang.String f(byte[] r6) {
            int r0 = r6.length
            int r0 = r0 * 2
            char[] r0 = new char[r0]
            r1 = 0
        L6:
            int r2 = r6.length
            if (r1 >= r2) goto L22
            r2 = r6[r1]
            r3 = r2 & 255(0xff, float:3.57E-43)
            int r4 = r1 * 2
            char[] r5 = p443vg.C6353h.f77817a
            int r3 = r3 >>> 4
            char r3 = r5[r3]
            r0[r4] = r3
            int r4 = r4 + 1
            r2 = r2 & 15
            char r2 = r5[r2]
            r0[r4] = r2
            int r1 = r1 + 1
            goto L6
        L22:
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0)
            return r6
    }

    public static boolean g() {
            java.lang.String r0 = android.os.Build.PRODUCT
            java.lang.String r1 = "sdk"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L1f
            java.lang.String r0 = android.os.Build.HARDWARE
            java.lang.String r1 = "goldfish"
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto L1f
            java.lang.String r1 = "ranchu"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1d
            goto L1f
        L1d:
            r0 = 0
            return r0
        L1f:
            r0 = 1
            return r0
    }

    public static boolean h() {
            boolean r0 = g()
            java.lang.String r1 = android.os.Build.TAGS
            r2 = 1
            if (r0 != 0) goto L14
            if (r1 == 0) goto L14
            java.lang.String r3 = "test-keys"
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto L14
            return r2
        L14:
            java.io.File r1 = new java.io.File
            java.lang.String r3 = "/system/app/Superuser.apk"
            r1.<init>(r3)
            boolean r1 = r1.exists()
            if (r1 == 0) goto L22
            return r2
        L22:
            java.io.File r1 = new java.io.File
            java.lang.String r3 = "/system/xbin/su"
            r1.<init>(r3)
            if (r0 != 0) goto L32
            boolean r0 = r1.exists()
            if (r0 == 0) goto L32
            return r2
        L32:
            r0 = 0
            return r0
    }

    public static java.lang.String i(java.lang.String r1) {
            java.lang.String r0 = "SHA-1"
            byte[] r1 = r1.getBytes()
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L16
            r0.update(r1)
            byte[] r1 = r0.digest()
            java.lang.String r1 = f(r1)
            return r1
        L16:
            java.lang.String r1 = ""
            return r1
    }

    public static java.lang.String j(java.io.FileInputStream r1) {
            java.util.Scanner r0 = new java.util.Scanner
            r0.<init>(r1)
            java.lang.String r1 = "\\A"
            java.util.Scanner r1 = r0.useDelimiter(r1)
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.String r1 = r1.next()
            return r1
        L16:
            java.lang.String r1 = ""
            return r1
    }
}
