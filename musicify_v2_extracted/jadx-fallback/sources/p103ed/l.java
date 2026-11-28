package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f57242a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f57243b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile android.os.Handler f57244c;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57245a = null;

        static {
                android.graphics.Bitmap$Config[] r0 = android.graphics.Bitmap.Config.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ed.l.a.f57245a = r0
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = ed.l.a.f57245a     // Catch: java.lang.NoSuchFieldError -> L1d
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = ed.l.a.f57245a     // Catch: java.lang.NoSuchFieldError -> L28
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_4444     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = ed.l.a.f57245a     // Catch: java.lang.NoSuchFieldError -> L33
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGBA_F16     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = ed.l.a.f57245a     // Catch: java.lang.NoSuchFieldError -> L3e
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    static {
            java.lang.String r0 = "0123456789abcdef"
            char[] r0 = r0.toCharArray()
            p103ed.l.f57242a = r0
            r0 = 64
            char[] r0 = new char[r0]
            p103ed.l.f57243b = r0
            return
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void a() {
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto Lb
            return
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "You must call this method on the main thread"
            r0.<init>(r1)
            throw r0
    }

    public static boolean b(java.lang.Object r0, java.lang.Object r1) {
            if (r0 != 0) goto L8
            if (r1 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
        L8:
            boolean r0 = r0.equals(r1)
            return r0
    }

    @android.annotation.TargetApi(19)
    public static int c(android.graphics.Bitmap r3) {
            boolean r0 = r3.isRecycled()
            if (r0 != 0) goto L15
            int r3 = r3.getAllocationByteCount()     // Catch: java.lang.NullPointerException -> Lb
            return r3
        Lb:
            int r0 = r3.getHeight()
            int r3 = r3.getRowBytes()
            int r3 = r3 * r0
            return r3
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot obtain size for recycled Bitmap: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = "["
            r1.append(r2)
            int r2 = r3.getWidth()
            r1.append(r2)
            java.lang.String r2 = "x"
            r1.append(r2)
            int r2 = r3.getHeight()
            r1.append(r2)
            java.lang.String r2 = "] "
            r1.append(r2)
            android.graphics.Bitmap$Config r3 = r3.getConfig()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static int d(android.graphics.Bitmap.Config r2) {
            if (r2 != 0) goto L4
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L4:
            int[] r0 = ed.l.a.f57245a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L1c
            r0 = 2
            if (r2 == r0) goto L1c
            r1 = 3
            if (r2 == r1) goto L1c
            r0 = 4
            if (r2 == r0) goto L19
            return r0
        L19:
            r2 = 8
            return r2
        L1c:
            return r0
    }

    public static java.util.ArrayList e(java.util.Collection r2) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r2.size()
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        Ld:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = r2.next()
            if (r1 == 0) goto Ld
            r0.add(r1)
            goto Ld
        L1d:
            return r0
    }

    public static android.os.Handler f() {
            android.os.Handler r0 = p103ed.l.f57244c
            if (r0 != 0) goto L1d
            java.lang.Class<ed.l> r0 = p103ed.l.class
            monitor-enter(r0)
            android.os.Handler r1 = p103ed.l.f57244c     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L19
            android.os.Handler r1 = new android.os.Handler     // Catch: java.lang.Throwable -> L17
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L17
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L17
            p103ed.l.f57244c = r1     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r1 = move-exception
            goto L1b
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            goto L1d
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r1
        L1d:
            android.os.Handler r0 = p103ed.l.f57244c
            return r0
    }

    public static int g(int r0, int r1) {
            int r1 = r1 * 31
            int r1 = r1 + r0
            return r1
    }

    public static int h(int r0, java.lang.Object r1) {
            if (r1 != 0) goto L4
            r1 = 0
            goto L8
        L4:
            int r1 = r1.hashCode()
        L8:
            int r0 = g(r1, r0)
            return r0
    }

    public static boolean i(int r1, int r2) {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 > 0) goto L6
            if (r1 != r0) goto Lb
        L6:
            if (r2 > 0) goto Ld
            if (r2 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }
}
