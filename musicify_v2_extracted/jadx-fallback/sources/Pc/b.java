package Pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Oc.r<Oc.j, java.io.InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ic.h<java.lang.Integer> f15371b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.q<Oc.j, Oc.j> f15372a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.s<Oc.j, java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Oc.q<Oc.j, Oc.j> f15373a;

        public a() {
                r1 = this;
                r1.<init>()
                Oc.q r0 = new Oc.q
                r0.<init>()
                r1.f15373a = r0
                return
        }

        @Override // Oc.s
        public final Oc.r<Oc.j, java.io.InputStream> c(Oc.v r1) {
                r0 = this;
                Pc.b r1 = new Pc.b
                Oc.q<Oc.j, Oc.j> r0 = r0.f15373a
                r1.<init>(r0)
                return r1
        }
    }

    static {
            r0 = 2500(0x9c4, float:3.503E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout"
            Ic.h r0 = Ic.h.a(r0, r1)
            Pc.b.f15371b = r0
            return
    }

    public b(Oc.q<Oc.j, Oc.j> r1) {
            r0 = this;
            r0.<init>()
            r0.f15372a = r1
            return
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(Oc.j r1) {
            r0 = this;
            Oc.j r1 = (Oc.j) r1
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<java.io.InputStream> b(Oc.j r3, int r4, int r5, Ic.i r6) {
            r2 = this;
            Oc.j r3 = (Oc.j) r3
            Oc.q<Oc.j, Oc.j> r2 = r2.f15372a
            if (r2 == 0) goto L2b
            r4 = 0
            Oc.q$a r5 = Oc.q.a.a(r4, r4, r3)
            Oc.p r0 = r2.f14968a
            java.lang.Object r0 = r0.a(r5)
            java.util.ArrayDeque r1 = Oc.q.a.f14969d
            monitor-enter(r1)
            r1.offer(r5)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L28
            Oc.j r0 = (Oc.j) r0
            if (r0 != 0) goto L26
            Oc.q$a r4 = Oc.q.a.a(r4, r4, r3)
            Oc.p r2 = r2.f14968a
            r2.d(r4, r3)
            goto L2b
        L26:
            r3 = r0
            goto L2b
        L28:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L28
            throw r2
        L2b:
            Ic.h<java.lang.Integer> r2 = Pc.b.f15371b
            java.lang.Object r2 = r6.c(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            Oc.r$a r4 = new Oc.r$a
            com.bumptech.glide.load.data.j r5 = new com.bumptech.glide.load.data.j
            r5.<init>(r3, r2)
            r4.<init>(r3, r5)
            return r4
    }
}
