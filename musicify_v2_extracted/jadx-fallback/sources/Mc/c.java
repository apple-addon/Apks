package Mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Mc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mc.f f12420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.File f12421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Mc.b f12423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Fc.a f12424e;

    @java.lang.Deprecated
    public c(java.io.File r3) {
            r2 = this;
            r2.<init>()
            Mc.b r0 = new Mc.b
            r0.<init>()
            r2.f12423d = r0
            r2.f12421b = r3
            r0 = 262144000(0xfa00000, double:1.295163447E-315)
            r2.f12422c = r0
            Mc.f r3 = new Mc.f
            r3.<init>()
            r2.f12420a = r3
            return
    }

    public final synchronized Fc.a a() throws java.io.IOException {
            r3 = this;
            monitor-enter(r3)
            Fc.a r0 = r3.f12424e     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            java.io.File r0 = r3.f12421b     // Catch: java.lang.Throwable -> L10
            long r1 = r3.f12422c     // Catch: java.lang.Throwable -> L10
            Fc.a r0 = Fc.a.l(r0, r1)     // Catch: java.lang.Throwable -> L10
            r3.f12424e = r0     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r0 = move-exception
            goto L16
        L12:
            Fc.a r0 = r3.f12424e     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r0
        L16:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    @Override // Mc.a
    public final java.io.File b(Ic.f r4) {
            r3 = this;
            Mc.f r0 = r3.f12420a
            java.lang.String r0 = r0.a(r4)
            r1 = 2
            java.lang.String r2 = "DiskLruCacheWrapper"
            boolean r1 = android.util.Log.isLoggable(r2, r1)
            if (r1 == 0) goto L12
            java.util.Objects.toString(r4)
        L12:
            Fc.a r3 = r3.a()     // Catch: java.io.IOException -> L22
            Fc.a$e r3 = r3.j(r0)     // Catch: java.io.IOException -> L22
            if (r3 == 0) goto L26
            java.io.File[] r3 = r3.f4365a     // Catch: java.io.IOException -> L22
            r4 = 0
            r3 = r3[r4]     // Catch: java.io.IOException -> L22
            return r3
        L22:
            r3 = 5
            android.util.Log.isLoggable(r2, r3)
        L26:
            r3 = 0
            return r3
    }

    @Override // Mc.a
    public final void c(Ic.f r7, Kc.g r8) {
            r6 = this;
            java.lang.String r0 = "Had two simultaneous puts for: "
            Mc.f r1 = r6.f12420a
            java.lang.String r1 = r1.a(r7)
            Mc.b r2 = r6.f12423d
            monitor-enter(r2)
            java.util.HashMap r3 = r2.f12415a     // Catch: java.lang.Throwable -> L30
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L30
            Mc.b$a r3 = (Mc.b.a) r3     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L36
            Mc.b$b r3 = r2.f12416b     // Catch: java.lang.Throwable -> L30
            java.util.ArrayDeque r4 = r3.f12419a     // Catch: java.lang.Throwable -> L30
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L30
            java.util.ArrayDeque r3 = r3.f12419a     // Catch: java.lang.Throwable -> L33
            java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L33
            Mc.b$a r3 = (Mc.b.a) r3     // Catch: java.lang.Throwable -> L33
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L33
            if (r3 != 0) goto L2a
            Mc.b$a r3 = new Mc.b$a     // Catch: java.lang.Throwable -> L30
            r3.<init>()     // Catch: java.lang.Throwable -> L30
        L2a:
            java.util.HashMap r4 = r2.f12415a     // Catch: java.lang.Throwable -> L30
            r4.put(r1, r3)     // Catch: java.lang.Throwable -> L30
            goto L36
        L30:
            r6 = move-exception
            goto Lab
        L33:
            r6 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L33
            throw r6     // Catch: java.lang.Throwable -> L30
        L36:
            int r4 = r3.f12418b     // Catch: java.lang.Throwable -> L30
            r5 = 1
            int r4 = r4 + r5
            r3.f12418b = r4     // Catch: java.lang.Throwable -> L30
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L30
            java.util.concurrent.locks.ReentrantLock r2 = r3.f12417a
            r2.lock()
            java.lang.String r2 = "DiskLruCacheWrapper"
            r3 = 2
            boolean r2 = android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L51
            java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r7 = move-exception
            goto La5
        L51:
            Fc.a r7 = r6.a()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            Fc.a$e r2 = r7.j(r1)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            if (r2 == 0) goto L61
            Mc.b r6 = r6.f12423d
            r6.a(r1)
            return
        L61:
            Fc.a$c r7 = r7.h(r1)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            if (r7 == 0) goto L8f
            java.io.File r0 = r7.b()     // Catch: java.lang.Throwable -> L86
            DataType r2 = r8.f10781b     // Catch: java.lang.Throwable -> L86
            Ic.i r3 = r8.f10782c     // Catch: java.lang.Throwable -> L86
            Ic.d<DataType> r8 = r8.f10780a     // Catch: java.lang.Throwable -> L86
            boolean r8 = r8.c(r2, r0, r3)     // Catch: java.lang.Throwable -> L86
            if (r8 == 0) goto L7e
            Fc.a r8 = r7.f4357d     // Catch: java.lang.Throwable -> L86
            Fc.a.a(r8, r7, r5)     // Catch: java.lang.Throwable -> L86
            r7.f4356c = r5     // Catch: java.lang.Throwable -> L86
        L7e:
            boolean r8 = r7.f4356c     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            if (r8 != 0) goto L9f
            r7.a()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L9f
            goto L9f
        L86:
            r8 = move-exception
            boolean r0 = r7.f4356c     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            if (r0 != 0) goto L8e
            r7.a()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L8e
        L8e:
            throw r8     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
        L8f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            java.lang.String r8 = r0.concat(r1)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
            throw r7     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L99
        L99:
            java.lang.String r7 = "DiskLruCacheWrapper"
            r8 = 5
            android.util.Log.isLoggable(r7, r8)     // Catch: java.lang.Throwable -> L4f
        L9f:
            Mc.b r6 = r6.f12423d
            r6.a(r1)
            return
        La5:
            Mc.b r6 = r6.f12423d
            r6.a(r1)
            throw r7
        Lab:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L30
            throw r6
    }
}
