package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O2.j f14698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qj.y0 f14699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qj.y0 f14700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Qj.l0 f14702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Qj.l0 f14703f;

    public U() {
            r2 = this;
            r2.<init>()
            O2.j r0 = new O2.j
            r0.<init>()
            r2.f14698a = r0
            bi.x r0 = p042bi.x.f36258a
            Qj.y0 r0 = Qj.z0.a(r0)
            r2.f14699b = r0
            bi.z r1 = p042bi.z.f36260a
            Qj.y0 r1 = Qj.z0.a(r1)
            r2.f14700c = r1
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.f14702e = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r1)
            r2.f14703f = r0
            return
    }

    public abstract O4.C1808s a(O4.G r1, android.os.Bundle r2);

    public void b(O4.C1808s r2) {
            r1 = this;
            java.lang.String r0 = "entry"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.y0 r1 = r1.f14700c
            java.lang.Object r0 = r1.getValue()
            java.util.Set r0 = (java.util.Set) r0
            java.util.LinkedHashSet r2 = p042bi.L.r(r0, r2)
            r1.getClass()
            r0 = 0
            r1.j(r0, r2)
            return
    }

    public final void c(O4.C1808s r6) {
            r5 = this;
            O2.j r0 = r5.f14698a
            monitor-enter(r0)
            Qj.l0 r1 = r5.f14702e     // Catch: java.lang.Throwable -> L34
            Qj.j0 r1 = r1.f16135a     // Catch: java.lang.Throwable -> L34
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L34
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L34
            java.util.ArrayList r1 = p042bi.v.O0(r1)     // Catch: java.lang.Throwable -> L34
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L34
            java.util.ListIterator r2 = r1.listIterator(r2)     // Catch: java.lang.Throwable -> L34
        L19:
            boolean r3 = r2.hasPrevious()     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L36
            java.lang.Object r3 = r2.previous()     // Catch: java.lang.Throwable -> L34
            O4.s r3 = (O4.C1808s) r3     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = r3.f14725f     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = r6.f14725f     // Catch: java.lang.Throwable -> L34
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L19
            int r2 = r2.nextIndex()     // Catch: java.lang.Throwable -> L34
            goto L37
        L34:
            r5 = move-exception
            goto L47
        L36:
            r2 = -1
        L37:
            r1.set(r2, r6)     // Catch: java.lang.Throwable -> L34
            Qj.y0 r5 = r5.f14699b     // Catch: java.lang.Throwable -> L34
            r5.getClass()     // Catch: java.lang.Throwable -> L34
            r6 = 0
            r5.j(r6, r1)     // Catch: java.lang.Throwable -> L34
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L34
            monitor-exit(r0)
            return
        L47:
            monitor-exit(r0)
            throw r5
    }

    public final void d(O4.C1808s r5) {
            r4 = this;
            Qj.l0 r0 = r4.f14702e
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L12:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L43
            java.lang.Object r1 = r0.previous()
            O4.s r1 = (O4.C1808s) r1
            java.lang.String r2 = r1.f14725f
            java.lang.String r3 = r5.f14725f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L12
            Qj.y0 r0 = r4.f14700c
            java.lang.Object r2 = r0.getValue()
            java.util.Set r2 = (java.util.Set) r2
            java.util.LinkedHashSet r1 = p042bi.L.v(r2, r1)
            java.util.LinkedHashSet r1 = p042bi.L.v(r1, r5)
            r0.getClass()
            r2 = 0
            r0.j(r2, r1)
            r4.c(r5)
            return
        L43:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "List contains no element matching the predicate."
            r4.<init>(r5)
            throw r4
    }

    public void e(O4.C1808s r5, boolean r6) {
            r4 = this;
            O2.j r6 = r4.f14698a
            monitor-enter(r6)
            Qj.y0 r4 = r4.f14699b     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r0 = r4.getValue()     // Catch: java.lang.Throwable -> L2c
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L2c
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2c
            r1.<init>()     // Catch: java.lang.Throwable -> L2c
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2c
        L14:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2c
            r3 = r2
            O4.s r3 = (O4.C1808s) r3     // Catch: java.lang.Throwable -> L2c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)     // Catch: java.lang.Throwable -> L2c
            if (r3 == 0) goto L28
            goto L2e
        L28:
            r1.add(r2)     // Catch: java.lang.Throwable -> L2c
            goto L14
        L2c:
            r4 = move-exception
            goto L39
        L2e:
            r4.getClass()     // Catch: java.lang.Throwable -> L2c
            r5 = 0
            r4.j(r5, r1)     // Catch: java.lang.Throwable -> L2c
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r6)
            return
        L39:
            monitor-exit(r6)
            throw r4
    }

    public void f(O4.C1808s r8, boolean r9) {
            r7 = this;
            Qj.y0 r0 = r7.f14700c
            java.lang.Object r1 = r0.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            Qj.l0 r3 = r7.f14702e
            if (r2 == 0) goto L18
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L18
            goto L54
        L18:
            java.util.Iterator r1 = r1.iterator()
        L1c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L54
            java.lang.Object r2 = r1.next()
            O4.s r2 = (O4.C1808s) r2
            if (r2 != r8) goto L1c
            Qj.j0 r1 = r3.f16135a
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L40
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L40
            goto L53
        L40:
            java.util.Iterator r1 = r1.iterator()
        L44:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L53
            java.lang.Object r2 = r1.next()
            O4.s r2 = (O4.C1808s) r2
            if (r2 != r8) goto L44
            goto L54
        L53:
            return
        L54:
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.util.LinkedHashSet r1 = p042bi.L.v(r1, r8)
            r0.getClass()
            r2 = 0
            r0.j(r2, r1)
            Qj.j0 r1 = r3.f16135a
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            int r4 = r1.size()
            java.util.ListIterator r1 = r1.listIterator(r4)
        L75:
            boolean r4 = r1.hasPrevious()
            if (r4 == 0) goto La3
            java.lang.Object r4 = r1.previous()
            r5 = r4
            O4.s r5 = (O4.C1808s) r5
            boolean r6 = kotlin.jvm.internal.l.c(r5, r8)
            if (r6 != 0) goto L75
            Qj.j0 r6 = r3.f16135a
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            int r5 = r6.lastIndexOf(r5)
            Qj.j0 r6 = r3.f16135a
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.lastIndexOf(r8)
            if (r5 >= r6) goto L75
            goto La4
        La3:
            r4 = r2
        La4:
            O4.s r4 = (O4.C1808s) r4
            if (r4 == 0) goto Lb8
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.util.LinkedHashSet r1 = p042bi.L.v(r1, r4)
            r0.getClass()
            r0.j(r2, r1)
        Lb8:
            r7.e(r8, r9)
            return
    }

    public void g(O4.C1808s r2) {
            r1 = this;
            Qj.y0 r1 = r1.f14700c
            java.lang.Object r0 = r1.getValue()
            java.util.Set r0 = (java.util.Set) r0
            java.util.LinkedHashSet r2 = p042bi.L.v(r0, r2)
            r1.getClass()
            r0 = 0
            r1.j(r0, r2)
            return
    }

    public void h(O4.C1808s r3) {
            r2 = this;
            java.lang.String r0 = "backStackEntry"
            kotlin.jvm.internal.l.g(r3, r0)
            O2.j r0 = r2.f14698a
            monitor-enter(r0)
            Qj.y0 r2 = r2.f14699b     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = r2.getValue()     // Catch: java.lang.Throwable -> L1f
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L1f
            java.util.ArrayList r3 = p042bi.v.v0(r3, r1)     // Catch: java.lang.Throwable -> L1f
            r2.getClass()     // Catch: java.lang.Throwable -> L1f
            r1 = 0
            r2.j(r1, r3)     // Catch: java.lang.Throwable -> L1f
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            return
        L1f:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public final void i(O4.C1808s r5) {
            r4 = this;
            Qj.y0 r0 = r4.f14700c
            java.lang.Object r1 = r0.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            Qj.l0 r3 = r4.f14702e
            if (r2 == 0) goto L18
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L18
            goto L53
        L18:
            java.util.Iterator r1 = r1.iterator()
        L1c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L53
            java.lang.Object r2 = r1.next()
            O4.s r2 = (O4.C1808s) r2
            if (r2 != r5) goto L1c
            Qj.j0 r1 = r3.f16135a
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L40
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L40
            goto L53
        L40:
            java.util.Iterator r1 = r1.iterator()
        L44:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L53
            java.lang.Object r2 = r1.next()
            O4.s r2 = (O4.C1808s) r2
            if (r2 != r5) goto L44
            return
        L53:
            Qj.j0 r1 = r3.f16135a
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = p042bi.v.m0(r1)
            O4.s r1 = (O4.C1808s) r1
            r2 = 0
            if (r1 == 0) goto L74
            java.lang.Object r3 = r0.getValue()
            java.util.Set r3 = (java.util.Set) r3
            java.util.LinkedHashSet r1 = p042bi.L.v(r3, r1)
            r0.getClass()
            r0.j(r2, r1)
        L74:
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.util.LinkedHashSet r1 = p042bi.L.v(r1, r5)
            r0.getClass()
            r0.j(r2, r1)
            r4.h(r5)
            return
    }
}
