package p342qd;

import p342qd.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<T extends p342qd.f<T>> implements java.io.Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p164hd.InterfaceC5015i.d f74281c = null;
    private static final long serialVersionUID = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p342qd.a f74283b;

    static {
            hd.p$b r0 = hd.p.b.f59216e
            hd.i$d r0 = p164hd.InterfaceC5015i.d.f59202h
            p342qd.f.f74281c = r0
            return
    }

    public f(p342qd.a r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f74283b = r1
            r0.f74282a = r2
            return
    }

    public f(p342qd.g r1, int r2) {
            r0 = this;
            r0.<init>()
            qd.a r1 = r1.f74283b
            r0.f74283b = r1
            r0.f74282a = r2
            return
    }

    public static <F extends java.lang.Enum<F> & p342qd.b> int a(java.lang.Class<F> r5) {
            java.lang.Object[] r5 = r5.getEnumConstants()
            java.lang.Enum[] r5 = (java.lang.Enum[]) r5
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L9:
            if (r1 >= r0) goto L1d
            r3 = r5[r1]
            qd.b r3 = (p342qd.b) r3
            boolean r4 = r3.a()
            if (r4 == 0) goto L1a
            int r3 = r3.e()
            r2 = r2 | r3
        L1a:
            int r1 = r1 + 1
            goto L9
        L1d:
            return r2
    }

    public final p303od.g b(java.lang.Class<?> r3) {
            r2 = this;
            qd.a r2 = r2.f74283b
            Ad.n r2 = r2.f74271c
            r0 = 0
            Ad.m r1 = Ad.n.f464d
            od.g r2 = r2.b(r0, r3, r1)
            return r2
    }

    public final p303od.a c() {
            r1 = this;
            od.n r0 = p303od.n.USE_ANNOTATIONS
            boolean r0 = r1.g(r0)
            if (r0 == 0) goto Ld
            qd.a r1 = r1.f74283b
            ud.s r1 = r1.f74270b
            return r1
        Ld:
            ud.u$a r1 = p422ud.u.f76827a
            return r1
    }

    public abstract p164hd.InterfaceC5015i.d d(java.lang.Class<?> r1);

    public final void e() {
            r0 = this;
            qd.a r0 = r0.f74283b
            r0.getClass()
            return
    }

    public final p422ud.n f(p303od.g r3) {
            r2 = this;
            qd.a r0 = r2.f74283b
            ud.o r0 = r0.f74269a
            r0.getClass()
            ud.n r1 = p422ud.o.h1(r3)
            if (r1 != 0) goto L25
            Bd.j<od.g, ud.n> r0 = r0.f76811b
            java.util.concurrent.ConcurrentHashMap<K, V> r1 = r0.f1257b
            java.lang.Object r1 = r1.get(r3)
            ud.n r1 = (p422ud.n) r1
            if (r1 != 0) goto L25
            ud.a r1 = p422ud.o.i1(r2, r3, r2)
            ud.n r2 = p422ud.n.d(r2, r3, r1)
            r0.a(r3, r2)
            return r2
        L25:
            return r1
    }

    public final boolean g(p303od.n r1) {
            r0 = this;
            int r0 = r0.f74282a
            int r1 = r1.e()
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }
}
