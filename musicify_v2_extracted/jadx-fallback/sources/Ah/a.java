package Ah;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Ah.b, Ah.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rh.h<Ah.b> f491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f492b;

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void f(Rh.h r6) {
            if (r6 != 0) goto L3
            goto L42
        L3:
            T[] r6 = r6.f18306d
            int r0 = r6.length
            r1 = 0
            r2 = 0
            r3 = r1
        L9:
            if (r3 >= r0) goto L28
            r4 = r6[r3]
            boolean r5 = r4 instanceof Ah.b
            if (r5 == 0) goto L25
            Ah.b r4 = (Ah.b) r4     // Catch: java.lang.Throwable -> L17
            r4.dispose()     // Catch: java.lang.Throwable -> L17
            goto L25
        L17:
            r4 = move-exception
            Bh.b.j(r4)
            if (r2 != 0) goto L22
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L22:
            r2.add(r4)
        L25:
            int r3 = r3 + 1
            goto L9
        L28:
            if (r2 == 0) goto L42
            int r6 = r2.size()
            r0 = 1
            if (r6 != r0) goto L3c
            java.lang.Object r6 = r2.get(r1)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.RuntimeException r6 = Rh.f.c(r6)
            throw r6
        L3c:
            Bh.a r6 = new Bh.a
            r6.<init>(r2)
            throw r6
        L42:
            return
    }

    @Override // Ah.c
    public final boolean a(Ah.b r1) {
            r0 = this;
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto Lb
            r1.dispose()
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // Ah.c
    public final boolean b(Ah.b r8) {
            r7 = this;
            java.lang.String r0 = "disposable is null"
            java.util.Objects.requireNonNull(r8, r0)
            boolean r0 = r7.f492b
            r1 = 0
            if (r0 == 0) goto Lb
            return r1
        Lb:
            monitor-enter(r7)
            boolean r0 = r7.f492b     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L12
            return r1
        L12:
            r8 = move-exception
            goto L4c
        L14:
            Rh.h<Ah.b> r0 = r7.f491a     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L4a
            T[] r2 = r0.f18306d     // Catch: java.lang.Throwable -> L12
            int r3 = r0.f18303a     // Catch: java.lang.Throwable -> L12
            int r4 = r8.hashCode()     // Catch: java.lang.Throwable -> L12
            r5 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r4 = r4 * r5
            int r5 = r4 >>> 16
            r4 = r4 ^ r5
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L12
            if (r5 != 0) goto L2d
            goto L4a
        L2d:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L12
            r6 = 1
            if (r5 == 0) goto L38
            r0.b(r2, r4, r3)     // Catch: java.lang.Throwable -> L12
            goto L48
        L38:
            int r4 = r4 + r6
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L12
            if (r5 != 0) goto L3f
            goto L4a
        L3f:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L38
            r0.b(r2, r4, r3)     // Catch: java.lang.Throwable -> L12
        L48:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L12
            return r6
        L4a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L12
            return r1
        L4c:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L12
            throw r8
    }

    @Override // Ah.c
    public final boolean c(Ah.b r6) {
            r5 = this;
            java.lang.String r0 = "disposable is null"
            java.util.Objects.requireNonNull(r6, r0)
            boolean r0 = r5.f492b
            if (r0 != 0) goto L3f
            monitor-enter(r5)
            boolean r0 = r5.f492b     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto L3b
            Rh.h<Ah.b> r0 = r5.f491a     // Catch: java.lang.Throwable -> L34
            r1 = 1
            if (r0 != 0) goto L36
            Rh.h r0 = new Rh.h     // Catch: java.lang.Throwable -> L34
            r0.<init>()     // Catch: java.lang.Throwable -> L34
            r2 = 15
            int r2 = java.lang.Integer.numberOfLeadingZeros(r2)     // Catch: java.lang.Throwable -> L34
            int r2 = 32 - r2
            int r2 = r1 << r2
            int r3 = r2 + (-1)
            r0.f18303a = r3     // Catch: java.lang.Throwable -> L34
            float r3 = (float) r2     // Catch: java.lang.Throwable -> L34
            r4 = 1061158912(0x3f400000, float:0.75)
            float r4 = r4 * r3
            int r3 = (int) r4     // Catch: java.lang.Throwable -> L34
            r0.f18305c = r3     // Catch: java.lang.Throwable -> L34
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L34
            r0.f18306d = r2     // Catch: java.lang.Throwable -> L34
            r5.f491a = r0     // Catch: java.lang.Throwable -> L34
            goto L36
        L34:
            r6 = move-exception
            goto L3d
        L36:
            r0.a(r6)     // Catch: java.lang.Throwable -> L34
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            return r1
        L3b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            goto L3f
        L3d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            throw r6
        L3f:
            r6.dispose()
            r5 = 0
            return r5
    }

    public final void d() {
            r2 = this;
            boolean r0 = r2.f492b
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r2)
            boolean r0 = r2.f492b     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            goto L18
        Le:
            Rh.h<Ah.b> r0 = r2.f491a     // Catch: java.lang.Throwable -> Lc
            r1 = 0
            r2.f491a = r1     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            f(r0)
            return
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // Ah.b
    public final void dispose() {
            r2 = this;
            boolean r0 = r2.f492b
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r2)
            boolean r0 = r2.f492b     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            goto L1b
        Le:
            r0 = 1
            r2.f492b = r0     // Catch: java.lang.Throwable -> Lc
            Rh.h<Ah.b> r0 = r2.f491a     // Catch: java.lang.Throwable -> Lc
            r1 = 0
            r2.f491a = r1     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            f(r0)
            return
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            boolean r0 = r0.f492b
            return r0
    }

    public final void g() {
            r1 = this;
            boolean r0 = r1.f492b
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r1)
            boolean r0 = r1.f492b     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            goto L10
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            return
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }
}
