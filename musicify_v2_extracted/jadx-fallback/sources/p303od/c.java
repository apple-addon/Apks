package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final p164hd.InterfaceC5015i.d f67366J = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p303od.c, java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p303od.g f67367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p422ud.g f67368b;

        public a(p303od.g r1, p422ud.g r2, p303od.q r3) {
                r0 = this;
                r0.<init>()
                r0.f67367a = r1
                r0.f67368b = r2
                return
        }

        @Override // p303od.c
        public final p422ud.g a() {
                r0 = this;
                ud.g r0 = r0.f67368b
                return r0
        }

        @Override // p303od.c
        public final p164hd.InterfaceC5015i.d b(p342qd.f<?> r1, java.lang.Class<?> r2) {
                r0 = this;
                hd.i$d r2 = r1.d(r2)
                od.a r1 = r1.c()
                ud.g r0 = r0.f67368b
                if (r0 != 0) goto Ld
                goto L13
            Ld:
                hd.i$d r0 = r1.h(r0)
                if (r0 != 0) goto L14
            L13:
                return r2
            L14:
                hd.i$d r0 = r2.d(r0)
                return r0
        }

        @Override // p303od.c
        public final hd.p.b c(p342qd.f<?> r3, java.lang.Class<?> r4) {
                r2 = this;
                od.g r0 = r2.f67367a
                java.lang.Class<?> r0 = r0.f67370b
                r1 = r3
                qd.g r1 = (p342qd.g) r1
                qd.c r0 = r1.h(r0)
                r0.getClass()
                qd.c r4 = r1.h(r4)
                r4.getClass()
                qd.d r4 = r1.f74290h
                hd.p$b r4 = r4.f74276a
                r0 = 0
                if (r4 != 0) goto L1d
                r4 = r0
            L1d:
                if (r4 != 0) goto L20
                goto L21
            L20:
                r0 = r4
            L21:
                od.a r3 = r3.c()
                ud.g r2 = r2.f67368b
                if (r2 != 0) goto L2a
                goto L30
            L2a:
                hd.p$b r2 = r3.y(r2)
                if (r2 != 0) goto L31
            L30:
                return r0
            L31:
                hd.p$b r2 = r0.a(r2)
                return r2
        }
    }

    static {
            hd.i$d r0 = new hd.i$d
            r0.<init>()
            p303od.c.f67366J = r0
            hd.p$b r0 = hd.p.b.f59216e
            return
    }

    p422ud.g a();

    p164hd.InterfaceC5015i.d b(p342qd.f<?> r1, java.lang.Class<?> r2);

    hd.p.b c(p342qd.f<?> r1, java.lang.Class<?> r2);
}
