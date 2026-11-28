package F0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<E> extends p042bi.AbstractC3146j<E> implements C0.b<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F0.b f3694d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E0.d<E, F0.a> f3697c;

    static {
            F0.b r0 = new F0.b
            G0.b r1 = G0.b.f4531a
            E0.d r2 = E0.d.f3012c
            r0.<init>(r1, r1, r2)
            F0.b.f3694d = r0
            return
    }

    public b(java.lang.Object r1, java.lang.Object r2, E0.d<E, F0.a> r3) {
            r0 = this;
            r0.<init>()
            r0.f3695a = r1
            r0.f3696b = r2
            r0.f3697c = r3
            return
    }

    @Override // java.util.Collection, java.util.Set, C0.b
    public final F0.b add(java.lang.Object r5) {
            r4 = this;
            E0.d<E, F0.a> r0 = r4.f3697c
            boolean r1 = r0.containsKey(r5)
            if (r1 == 0) goto L9
            return r4
        L9:
            boolean r1 = r4.isEmpty()
            if (r1 == 0) goto L1e
            F0.a r4 = new F0.a
            r4.<init>()
            E0.d r4 = r0.h(r5, r4)
            F0.b r0 = new F0.b
            r0.<init>(r5, r5, r4)
            return r0
        L1e:
            java.lang.Object r1 = r4.f3696b
            java.lang.Object r2 = r0.get(r1)
            kotlin.jvm.internal.l.d(r2)
            F0.a r2 = (F0.a) r2
            F0.a r3 = new F0.a
            java.lang.Object r2 = r2.f3692a
            r3.<init>(r2, r5)
            E0.d r0 = r0.h(r1, r3)
            F0.a r2 = new F0.a
            G0.b r3 = G0.b.f4531a
            r2.<init>(r1, r3)
            E0.d r0 = r0.h(r5, r2)
            F0.b r1 = new F0.b
            java.lang.Object r4 = r4.f3695a
            r1.<init>(r4, r5, r0)
            return r1
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            E0.d<E, F0.a> r0 = r0.f3697c
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            E0.d<E, F0.a> r0 = r0.f3697c
            int r0 = r0.d()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<E> iterator() {
            r2 = this;
            F0.c r0 = new F0.c
            E0.d<E, F0.a> r1 = r2.f3697c
            java.lang.Object r2 = r2.f3695a
            r0.<init>(r2, r1)
            return r0
    }

    @Override // C0.b
    public final F0.b o0(z0.U0.c r6) {
            r5 = this;
            E0.d<E, F0.a> r0 = r5.f3697c
            java.lang.Object r1 = r0.get(r6)
            F0.a r1 = (F0.a) r1
            if (r1 != 0) goto Lb
            return r5
        Lb:
            r2 = 0
            if (r6 == 0) goto L13
            int r3 = r6.hashCode()
            goto L14
        L13:
            r3 = r2
        L14:
            E0.t<K, V> r4 = r0.f3013a
            E0.t r6 = r4.v(r3, r6, r2)
            r3 = 1
            if (r4 != r6) goto L1e
            goto L2c
        L1e:
            if (r6 != 0) goto L23
            E0.d r0 = E0.d.f3012c
            goto L2c
        L23:
            E0.d r4 = new E0.d
            int r0 = r0.f3014b
            int r0 = r0 - r3
            r4.<init>(r6, r0)
            r0 = r4
        L2c:
            G0.b r6 = G0.b.f4531a
            java.lang.Object r4 = r1.f3692a
            if (r4 == r6) goto L33
            r2 = r3
        L33:
            java.lang.Object r1 = r1.f3693b
            if (r2 == 0) goto L4b
            java.lang.Object r2 = r0.get(r4)
            kotlin.jvm.internal.l.d(r2)
            F0.a r2 = (F0.a) r2
            F0.a r3 = new F0.a
            java.lang.Object r2 = r2.f3692a
            r3.<init>(r2, r1)
            E0.d r0 = r0.h(r4, r3)
        L4b:
            if (r1 == r6) goto L61
            java.lang.Object r2 = r0.get(r1)
            kotlin.jvm.internal.l.d(r2)
            F0.a r2 = (F0.a) r2
            F0.a r3 = new F0.a
            java.lang.Object r2 = r2.f3693b
            r3.<init>(r4, r2)
            E0.d r0 = r0.h(r1, r3)
        L61:
            if (r4 == r6) goto L66
            java.lang.Object r2 = r5.f3695a
            goto L67
        L66:
            r2 = r1
        L67:
            if (r1 == r6) goto L6b
            java.lang.Object r4 = r5.f3696b
        L6b:
            F0.b r5 = new F0.b
            r5.<init>(r2, r4, r0)
            return r5
    }
}
