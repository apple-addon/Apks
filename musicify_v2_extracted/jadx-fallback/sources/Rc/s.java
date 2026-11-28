package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.io.File f17141d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Rc.s f17142e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17145c;

    static {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/proc/self/fd"
            r0.<init>(r1)
            Rc.s.f17141d = r0
            return
    }

    public s() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f17145c = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r0 = 20000(0x4e20, float:2.8026E-41)
            r2.f17143a = r0
            return
    }

    public static Rc.s a() {
            Rc.s r0 = Rc.s.f17142e
            if (r0 != 0) goto L19
            java.lang.Class<Rc.s> r0 = Rc.s.class
            monitor-enter(r0)
            Rc.s r1 = Rc.s.f17142e     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            Rc.s r1 = new Rc.s     // Catch: java.lang.Throwable -> L13
            r1.<init>()     // Catch: java.lang.Throwable -> L13
            Rc.s.f17142e = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r1 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            goto L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        L19:
            Rc.s r0 = Rc.s.f17142e
            return r0
    }

    public final boolean b(int r5, int r6, boolean r7, boolean r8) {
            r4 = this;
            r0 = 2
            r1 = 0
            if (r7 != 0) goto La
            java.lang.String r4 = "HardwareConfig"
            android.util.Log.isLoggable(r4, r0)
            return r1
        La:
            if (r8 == 0) goto L12
            java.lang.String r4 = "HardwareConfig"
            android.util.Log.isLoggable(r4, r0)
            return r1
        L12:
            if (r5 < 0) goto L51
            if (r6 >= 0) goto L17
            goto L51
        L17:
            monitor-enter(r4)
            int r5 = r4.f17144b     // Catch: java.lang.Throwable -> L41
            r6 = 1
            int r5 = r5 + r6
            r4.f17144b = r5     // Catch: java.lang.Throwable -> L41
            r7 = 50
            if (r5 < r7) goto L43
            r4.f17144b = r1     // Catch: java.lang.Throwable -> L41
            java.io.File r5 = Rc.s.f17141d     // Catch: java.lang.Throwable -> L41
            java.lang.String[] r5 = r5.list()     // Catch: java.lang.Throwable -> L41
            int r5 = r5.length     // Catch: java.lang.Throwable -> L41
            int r7 = r4.f17143a     // Catch: java.lang.Throwable -> L41
            long r7 = (long) r7     // Catch: java.lang.Throwable -> L41
            long r2 = (long) r5     // Catch: java.lang.Throwable -> L41
            int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r5 >= 0) goto L35
            r5 = r6
            goto L36
        L35:
            r5 = r1
        L36:
            r4.f17145c = r5     // Catch: java.lang.Throwable -> L41
            if (r5 != 0) goto L43
            java.lang.String r5 = "Downsampler"
            r7 = 5
            android.util.Log.isLoggable(r5, r7)     // Catch: java.lang.Throwable -> L41
            goto L43
        L41:
            r5 = move-exception
            goto L4f
        L43:
            boolean r5 = r4.f17145c     // Catch: java.lang.Throwable -> L41
            monitor-exit(r4)
            if (r5 != 0) goto L4e
            java.lang.String r4 = "HardwareConfig"
            android.util.Log.isLoggable(r4, r0)
            return r1
        L4e:
            return r6
        L4f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            throw r5
        L51:
            java.lang.String r4 = "HardwareConfig"
            android.util.Log.isLoggable(r4, r0)
            return r1
    }
}
