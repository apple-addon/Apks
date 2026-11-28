package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Oc.v.c f14989e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Oc.v.a f14990f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f14991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oc.v.c f14992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashSet f14993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.a.c f14994d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.r<java.lang.Object, java.lang.Object> {
        @Override // Oc.r
        public final boolean a(java.lang.Object r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Oc.r
        public final Oc.r.a<java.lang.Object> b(java.lang.Object r1, int r2, int r3, Ic.i r4) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<Model> f14995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<Data> f14996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Oc.s<? extends Model, ? extends Data> f14997c;

        public b(java.lang.Class<Model> r1, java.lang.Class<Data> r2, Oc.s<? extends Model, ? extends Data> r3) {
                r0 = this;
                r0.<init>()
                r0.f14995a = r1
                r0.f14996b = r2
                r0.f14997c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    static {
            Oc.v$c r0 = new Oc.v$c
            r0.<init>()
            Oc.v.f14989e = r0
            Oc.v$a r0 = new Oc.v$a
            r0.<init>()
            Oc.v.f14990f = r0
            return
    }

    public v(fd.a.c r3) {
            r2 = this;
            Oc.v$c r0 = Oc.v.f14989e
            r2.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f14991a = r1
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r2.f14993c = r1
            r2.f14994d = r3
            r2.f14992b = r0
            return
    }

    public final synchronized <Model, Data> void a(java.lang.Class<Model> r2, java.lang.Class<Data> r3, Oc.s<? extends Model, ? extends Data> r4) {
            r1 = this;
            monitor-enter(r1)
            Oc.v$b r0 = new Oc.v$b     // Catch: java.lang.Throwable -> L13
            r0.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L13
            java.util.ArrayList r2 = r1.f14991a     // Catch: java.lang.Throwable -> L13
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L13
            r2.add(r3, r0)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)
            return
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r2
        L13:
            r2 = move-exception
            goto L11
    }

    public final synchronized <Model, Data> Oc.r<Model, Data> b(java.lang.Class<Model> r8, java.lang.Class<Data> r9) {
            r7 = this;
            monitor-enter(r7)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4d
            r0.<init>()     // Catch: java.lang.Throwable -> L4d
            java.util.ArrayList r1 = r7.f14991a     // Catch: java.lang.Throwable -> L4d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4d
            r2 = 0
            r3 = r2
        Le:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L4d
            r5 = 1
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L4d
            Oc.v$b r4 = (Oc.v.b) r4     // Catch: java.lang.Throwable -> L4d
            java.util.HashSet r6 = r7.f14993c     // Catch: java.lang.Throwable -> L4d
            boolean r6 = r6.contains(r4)     // Catch: java.lang.Throwable -> L4d
            if (r6 == 0) goto L25
            r3 = r5
            goto Le
        L25:
            java.lang.Class<Model> r6 = r4.f14995a     // Catch: java.lang.Throwable -> L4d
            boolean r6 = r6.isAssignableFrom(r8)     // Catch: java.lang.Throwable -> L4d
            if (r6 == 0) goto L36
            java.lang.Class<Data> r6 = r4.f14996b     // Catch: java.lang.Throwable -> L4d
            boolean r6 = r6.isAssignableFrom(r9)     // Catch: java.lang.Throwable -> L4d
            if (r6 == 0) goto L36
            goto L37
        L36:
            r5 = r2
        L37:
            if (r5 == 0) goto Le
            java.util.HashSet r5 = r7.f14993c     // Catch: java.lang.Throwable -> L4d
            r5.add(r4)     // Catch: java.lang.Throwable -> L4d
            Oc.s<? extends Model, ? extends Data> r5 = r4.f14997c     // Catch: java.lang.Throwable -> L4d
            Oc.r r5 = r5.c(r7)     // Catch: java.lang.Throwable -> L4d
            r0.add(r5)     // Catch: java.lang.Throwable -> L4d
            java.util.HashSet r5 = r7.f14993c     // Catch: java.lang.Throwable -> L4d
            r5.remove(r4)     // Catch: java.lang.Throwable -> L4d
            goto Le
        L4d:
            r8 = move-exception
            goto L93
        L4f:
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L4d
            if (r1 <= r5) goto L63
            Oc.v$c r8 = r7.f14992b     // Catch: java.lang.Throwable -> L4d
            fd.a$c r9 = r7.f14994d     // Catch: java.lang.Throwable -> L4d
            r8.getClass()     // Catch: java.lang.Throwable -> L4d
            Oc.u r8 = new Oc.u     // Catch: java.lang.Throwable -> L4d
            r8.<init>(r0, r9)     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r7)
            return r8
        L63:
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L4d
            if (r1 != r5) goto L71
            java.lang.Object r8 = r0.get(r2)     // Catch: java.lang.Throwable -> L4d
            Oc.r r8 = (Oc.r) r8     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r7)
            return r8
        L71:
            if (r3 == 0) goto L77
            Oc.v$a r8 = Oc.v.f14990f     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r7)
            return r8
        L77:
            com.bumptech.glide.h$c r0 = new com.bumptech.glide.h$c     // Catch: java.lang.Throwable -> L4d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4d
            java.lang.String r2 = "Failed to find any ModelLoaders for model: "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4d
            r1.append(r8)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r8 = " and data: "
            r1.append(r8)     // Catch: java.lang.Throwable -> L4d
            r1.append(r9)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Throwable -> L4d
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L4d
            throw r0     // Catch: java.lang.Throwable -> L4d
        L93:
            java.util.HashSet r9 = r7.f14993c     // Catch: java.lang.Throwable -> L99
            r9.clear()     // Catch: java.lang.Throwable -> L99
            throw r8     // Catch: java.lang.Throwable -> L99
        L99:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L99
            throw r8
    }

    public final synchronized java.util.ArrayList c(java.lang.Class r5) {
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3d
            r0.<init>()     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList r1 = r4.f14991a     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3d
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3d
            Oc.v$b r2 = (Oc.v.b) r2     // Catch: java.lang.Throwable -> L3d
            java.util.HashSet r3 = r4.f14993c     // Catch: java.lang.Throwable -> L3d
            boolean r3 = r3.contains(r2)     // Catch: java.lang.Throwable -> L3d
            if (r3 == 0) goto L21
            goto Lc
        L21:
            java.lang.Class<Model> r3 = r2.f14995a     // Catch: java.lang.Throwable -> L3d
            boolean r3 = r3.isAssignableFrom(r5)     // Catch: java.lang.Throwable -> L3d
            if (r3 == 0) goto Lc
            java.util.HashSet r3 = r4.f14993c     // Catch: java.lang.Throwable -> L3d
            r3.add(r2)     // Catch: java.lang.Throwable -> L3d
            Oc.s<? extends Model, ? extends Data> r3 = r2.f14997c     // Catch: java.lang.Throwable -> L3d
            Oc.r r3 = r3.c(r4)     // Catch: java.lang.Throwable -> L3d
            r0.add(r3)     // Catch: java.lang.Throwable -> L3d
            java.util.HashSet r3 = r4.f14993c     // Catch: java.lang.Throwable -> L3d
            r3.remove(r2)     // Catch: java.lang.Throwable -> L3d
            goto Lc
        L3d:
            r5 = move-exception
            goto L41
        L3f:
            monitor-exit(r4)
            return r0
        L41:
            java.util.HashSet r0 = r4.f14993c     // Catch: java.lang.Throwable -> L47
            r0.clear()     // Catch: java.lang.Throwable -> L47
            throw r5     // Catch: java.lang.Throwable -> L47
        L47:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            throw r5
    }

    public final synchronized java.util.ArrayList d(java.lang.Class r5) {
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2e
            r0.<init>()     // Catch: java.lang.Throwable -> L2e
            java.util.ArrayList r1 = r4.f14991a     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2e
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L30
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2e
            Oc.v$b r2 = (Oc.v.b) r2     // Catch: java.lang.Throwable -> L2e
            java.lang.Class<Data> r3 = r2.f14996b     // Catch: java.lang.Throwable -> L2e
            boolean r3 = r0.contains(r3)     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto Lc
            java.lang.Class<Model> r3 = r2.f14995a     // Catch: java.lang.Throwable -> L2e
            boolean r3 = r3.isAssignableFrom(r5)     // Catch: java.lang.Throwable -> L2e
            if (r3 == 0) goto Lc
            java.lang.Class<Data> r2 = r2.f14996b     // Catch: java.lang.Throwable -> L2e
            r0.add(r2)     // Catch: java.lang.Throwable -> L2e
            goto Lc
        L2e:
            r5 = move-exception
            goto L32
        L30:
            monitor-exit(r4)
            return r0
        L32:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
            throw r5
    }

    public final synchronized java.util.ArrayList e() {
            r6 = this;
            java.lang.Class<Oc.j> r0 = Oc.j.class
            java.lang.Class<java.io.InputStream> r1 = java.io.InputStream.class
            monitor-enter(r6)
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3a
            r2.<init>()     // Catch: java.lang.Throwable -> L3a
            java.util.ArrayList r3 = r6.f14991a     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L3a
        L10:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L3a
            Oc.v$b r4 = (Oc.v.b) r4     // Catch: java.lang.Throwable -> L3a
            java.lang.Class<Model> r5 = r4.f14995a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.isAssignableFrom(r0)     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L2e
            java.lang.Class<Data> r5 = r4.f14996b     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L2e
            r5 = 1
            goto L2f
        L2e:
            r5 = 0
        L2f:
            if (r5 == 0) goto L10
            r3.remove()     // Catch: java.lang.Throwable -> L3a
            Oc.s<? extends Model, ? extends Data> r4 = r4.f14997c     // Catch: java.lang.Throwable -> L3a
            r2.add(r4)     // Catch: java.lang.Throwable -> L3a
            goto L10
        L3a:
            r0 = move-exception
            goto L3e
        L3c:
            monitor-exit(r6)
            return r2
        L3e:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L3a
            throw r0
    }
}
