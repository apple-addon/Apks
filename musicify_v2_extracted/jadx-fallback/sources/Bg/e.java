package Bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.nio.charset.Charset f1424e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1425f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p521zg.a f1426g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bg.a f1427h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Bg.b f1428i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f1429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bg.g f1430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dg.h f1431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p443vg.C6357l f1432d;

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            Bg.e.f1424e = r0
            r0 = 15
            Bg.e.f1425f = r0
            zg.a r0 = new zg.a
            r0.<init>()
            Bg.e.f1426g = r0
            Bg.a r0 = new Bg.a
            r0.<init>()
            Bg.e.f1427h = r0
            Bg.b r0 = new Bg.b
            r0.<init>()
            Bg.e.f1428i = r0
            return
    }

    public e(Bg.g r3, Dg.h r4, p443vg.C6357l r5) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            r2.f1429a = r0
            r2.f1430b = r3
            r2.f1431c = r4
            r2.f1432d = r5
            return
    }

    public static void a(java.util.List r1) {
            java.util.Iterator r1 = r1.iterator()
        L4:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L14
            java.lang.Object r0 = r1.next()
            java.io.File r0 = (java.io.File) r0
            r0.delete()
            goto L4
        L14:
            return
    }

    public static java.lang.String e(java.io.File r4) throws java.io.IOException {
            r0 = 8192(0x2000, float:1.148E-41)
            byte[] r0 = new byte[r0]
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            java.io.FileInputStream r2 = new java.io.FileInputStream
            r2.<init>(r4)
        Le:
            int r4 = r2.read(r0)     // Catch: java.lang.Throwable -> L19
            if (r4 <= 0) goto L1b
            r3 = 0
            r1.write(r0, r3, r4)     // Catch: java.lang.Throwable -> L19
            goto Le
        L19:
            r4 = move-exception
            goto L2a
        L1b:
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L19
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Throwable -> L19
            java.nio.charset.Charset r1 = Bg.e.f1424e     // Catch: java.lang.Throwable -> L19
            r4.<init>(r0, r1)     // Catch: java.lang.Throwable -> L19
            r2.close()
            return r4
        L2a:
            r2.close()     // Catch: java.lang.Throwable -> L2e
            goto L32
        L2e:
            r0 = move-exception
            r4.addSuppressed(r0)
        L32:
            throw r4
    }

    public static void f(java.io.File r2, java.lang.String r3) throws java.io.IOException {
            java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter
            java.io.FileOutputStream r1 = new java.io.FileOutputStream
            r1.<init>(r2)
            java.nio.charset.Charset r2 = Bg.e.f1424e
            r0.<init>(r1, r2)
            r0.write(r3)     // Catch: java.lang.Throwable -> L13
            r0.close()
            return
        L13:
            r2 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L18
            goto L1c
        L18:
            r3 = move-exception
            r2.addSuppressed(r3)
        L1c:
            throw r2
    }

    public final java.util.ArrayList b() {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Bg.g r2 = r2.f1430b
            java.io.File r1 = r2.f1439f
            java.io.File[] r1 = r1.listFiles()
            java.util.List r1 = Bg.g.f(r1)
            r0.addAll(r1)
            java.io.File r1 = r2.f1440g
            java.io.File[] r1 = r1.listFiles()
            java.util.List r1 = Bg.g.f(r1)
            r0.addAll(r1)
            Bg.a r1 = Bg.e.f1427h
            java.util.Collections.sort(r0, r1)
            java.io.File r2 = r2.f1438e
            java.io.File[] r2 = r2.listFiles()
            java.util.List r2 = Bg.g.f(r2)
            java.util.Collections.sort(r2, r1)
            r0.addAll(r2)
            return r0
    }

    public final java.util.NavigableSet c() {
            r1 = this;
            java.util.TreeSet r0 = new java.util.TreeSet
            Bg.g r1 = r1.f1430b
            java.io.File r1 = r1.f1437d
            java.lang.String[] r1 = r1.list()
            java.util.List r1 = Bg.g.f(r1)
            r0.<init>(r1)
            java.util.NavigableSet r1 = r0.descendingSet()
            return r1
    }

    public final void d(yg.F.e.d r5, java.lang.String r6, boolean r7) {
            r4 = this;
            Bg.g r0 = r4.f1430b
            Dg.h r1 = r4.f1431c
            Dg.d r1 = r1.b()
            Dg.d$b r1 = r1.f2867a
            zg.a r2 = Bg.e.f1426g
            r2.getClass()
            Ck.q0 r2 = p521zg.a.f87518a
            java.lang.String r5 = r2.b(r5)
            java.util.concurrent.atomic.AtomicInteger r4 = r4.f1429a
            int r4 = r4.getAndIncrement()
            java.util.Locale r2 = java.util.Locale.US
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r3 = "%010d"
            java.lang.String r4 = java.lang.String.format(r2, r3, r4)
            if (r7 == 0) goto L30
            java.lang.String r7 = "_"
            goto L32
        L30:
            java.lang.String r7 = ""
        L32:
            java.lang.String r2 = "event"
            java.lang.String r4 = F9.j.c(r2, r4, r7)
            java.io.File r4 = r0.c(r6, r4)     // Catch: java.io.IOException -> L3f
            f(r4, r5)     // Catch: java.io.IOException -> L3f
        L3f:
            Bg.c r4 = new Bg.c
            r4.<init>()
            r0.getClass()
            java.io.File r5 = new java.io.File
            java.io.File r7 = r0.f1437d
            r5.<init>(r7, r6)
            r5.mkdirs()
            java.io.File[] r4 = r5.listFiles(r4)
            java.util.List r4 = Bg.g.f(r4)
            Bg.d r5 = new Bg.d
            r6 = 0
            r5.<init>(r6)
            java.util.Collections.sort(r4, r5)
            int r5 = r4.size()
            java.util.Iterator r4 = r4.iterator()
        L6a:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L81
            java.lang.Object r6 = r4.next()
            java.io.File r6 = (java.io.File) r6
            int r7 = r1.f2876a
            if (r5 > r7) goto L7b
            goto L81
        L7b:
            Bg.g.e(r6)
            int r5 = r5 + (-1)
            goto L6a
        L81:
            return
    }
}
