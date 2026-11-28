package com.bumptech.glide;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.t f52379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zc.a f52380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zc.d f52381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zc.e f52382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.data.f f52383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Wc.d f52384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Jd.c f52385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Zc.c f52386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Zc.b f52387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final fd.a.c f52388j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.RuntimeException {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.bumptech.glide.h.a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends com.bumptech.glide.h.a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends com.bumptech.glide.h.a {
        public d(java.lang.Class<?> r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Failed to find result encoder for resource class: "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r3 = ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary."
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends com.bumptech.glide.h.a {
    }

    public h() {
            r5 = this;
            r5.<init>()
            Zc.c r0 = new Zc.c
            r0.<init>()
            r5.f52386h = r0
            Zc.b r0 = new Zc.b
            r0.<init>()
            r5.f52387i = r0
            w2.d r0 = new w2.d
            r1 = 20
            r0.<init>(r1)
            fd.b r1 = new fd.b
            r1.<init>()
            fd.c r2 = new fd.c
            r2.<init>()
            fd.a$c r3 = new fd.a$c
            r3.<init>(r0, r1, r2)
            r5.f52388j = r3
            Oc.t r0 = new Oc.t
            r0.<init>(r3)
            r5.f52379a = r0
            Zc.a r0 = new Zc.a
            r0.<init>()
            r5.f52380b = r0
            Zc.d r0 = new Zc.d
            r0.<init>()
            r5.f52381c = r0
            Zc.e r0 = new Zc.e
            r0.<init>()
            r5.f52382d = r0
            com.bumptech.glide.load.data.f r0 = new com.bumptech.glide.load.data.f
            r0.<init>()
            r5.f52383e = r0
            Wc.d r0 = new Wc.d
            r0.<init>()
            r5.f52384f = r0
            Jd.c r0 = new Jd.c
            r0.<init>()
            r5.f52385g = r0
            java.lang.String r0 = "Animation"
            java.lang.String r1 = "Bitmap"
            java.lang.String r2 = "BitmapDrawable"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.lang.String r2 = "legacy_prepend_all"
            r1.add(r2)
            java.util.Iterator r0 = r0.iterator()
        L7a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L8a
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            r1.add(r2)
            goto L7a
        L8a:
            java.lang.String r0 = "legacy_append"
            r1.add(r0)
            Zc.d r5 = r5.f52381c
            monitor-enter(r5)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb4
            java.util.ArrayList r2 = r5.f28323a     // Catch: java.lang.Throwable -> Lb4
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lb4
            java.util.ArrayList r2 = r5.f28323a     // Catch: java.lang.Throwable -> Lb4
            r2.clear()     // Catch: java.lang.Throwable -> Lb4
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> Lb4
        La2:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lb4
            if (r3 == 0) goto Lb6
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> Lb4
            java.util.ArrayList r4 = r5.f28323a     // Catch: java.lang.Throwable -> Lb4
            r4.add(r3)     // Catch: java.lang.Throwable -> Lb4
            goto La2
        Lb4:
            r0 = move-exception
            goto Ld4
        Lb6:
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Lb4
        Lba:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> Lb4
            if (r2 == 0) goto Ld2
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> Lb4
            boolean r3 = r1.contains(r2)     // Catch: java.lang.Throwable -> Lb4
            if (r3 != 0) goto Lba
            java.util.ArrayList r3 = r5.f28323a     // Catch: java.lang.Throwable -> Lb4
            r3.add(r2)     // Catch: java.lang.Throwable -> Lb4
            goto Lba
        Ld2:
            monitor-exit(r5)
            return
        Ld4:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            throw r0
    }

    public final void a(java.lang.Class r3, Ic.d r4) {
            r2 = this;
            Zc.a r2 = r2.f52380b
            monitor-enter(r2)
            java.util.ArrayList r0 = r2.f28315a     // Catch: java.lang.Throwable -> Lf
            Zc.a$a r1 = new Zc.a$a     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf
            r0.add(r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return
        Lf:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r3
    }

    public final void b(java.lang.Class r3, Ic.l r4) {
            r2 = this;
            Zc.e r2 = r2.f52382d
            monitor-enter(r2)
            java.util.ArrayList r0 = r2.f28328a     // Catch: java.lang.Throwable -> Lf
            Zc.e$a r1 = new Zc.e$a     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf
            r0.add(r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return
        Lf:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r3
    }

    public final void c(java.lang.Class r2, java.lang.Class r3, Oc.s r4) {
            r1 = this;
            Oc.t r1 = r1.f52379a
            monitor-enter(r1)
            Oc.v r0 = r1.f14976a     // Catch: java.lang.Throwable -> L11
            r0.a(r2, r3, r4)     // Catch: java.lang.Throwable -> L11
            Oc.t$a r2 = r1.f14977b     // Catch: java.lang.Throwable -> L11
            java.util.HashMap r2 = r2.f14978a     // Catch: java.lang.Throwable -> L11
            r2.clear()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)
            return
        L11:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    public final void d(java.lang.String r2, java.lang.Class r3, java.lang.Class r4, Ic.k r5) {
            r1 = this;
            Zc.d r1 = r1.f52381c
            monitor-enter(r1)
            java.util.List r2 = r1.a(r2)     // Catch: java.lang.Throwable -> L11
            Zc.d$a r0 = new Zc.d$a     // Catch: java.lang.Throwable -> L11
            r0.<init>(r3, r4, r5)     // Catch: java.lang.Throwable -> L11
            r2.add(r0)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)
            return
        L11:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    public final java.util.ArrayList e() {
            r1 = this;
            Jd.c r1 = r1.f52385g
            monitor-enter(r1)
            java.lang.Object r0 = r1.f9321a     // Catch: java.lang.Throwable -> L19
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r1)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto Lf
            return r0
        Lf:
            com.bumptech.glide.h$b r1 = new com.bumptech.glide.h$b
            java.lang.String r0 = "Failed to find image header parser."
            r1.<init>(r0)
            throw r1
        L17:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r0
        L19:
            r0 = move-exception
            goto L17
    }

    public final <Model> java.util.List<Oc.r<Model, ?>> f(Model r8) {
            r7 = this;
            Oc.t r7 = r7.f52379a
            r7.getClass()
            java.lang.Class r0 = r8.getClass()
            monitor-enter(r7)
            Oc.t$a r1 = r7.f14977b     // Catch: java.lang.Throwable -> L4c
            java.util.HashMap r1 = r1.f14978a     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L4c
            Oc.t$a$a r1 = (Oc.t.a.C0156a) r1     // Catch: java.lang.Throwable -> L4c
            if (r1 != 0) goto L18
            r1 = 0
            goto L1a
        L18:
            java.util.List<Oc.r<Model, ?>> r1 = r1.f14979a     // Catch: java.lang.Throwable -> L4c
        L1a:
            if (r1 != 0) goto L4e
            Oc.v r1 = r7.f14976a     // Catch: java.lang.Throwable -> L4c
            java.util.ArrayList r1 = r1.c(r0)     // Catch: java.lang.Throwable -> L4c
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)     // Catch: java.lang.Throwable -> L4c
            Oc.t$a r2 = r7.f14977b     // Catch: java.lang.Throwable -> L4c
            java.util.HashMap r2 = r2.f14978a     // Catch: java.lang.Throwable -> L4c
            Oc.t$a$a r3 = new Oc.t$a$a     // Catch: java.lang.Throwable -> L4c
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r2 = r2.put(r0, r3)     // Catch: java.lang.Throwable -> L4c
            Oc.t$a$a r2 = (Oc.t.a.C0156a) r2     // Catch: java.lang.Throwable -> L4c
            if (r2 != 0) goto L38
            goto L4e
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L4c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            java.lang.String r2 = "Already cached loaders for model: "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4c
            r1.append(r0)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L4c
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L4c
            throw r8     // Catch: java.lang.Throwable -> L4c
        L4c:
            r8 = move-exception
            goto Lb7
        L4e:
            monitor-exit(r7)
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto L9f
            int r7 = r1.size()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2 = 1
            r3 = 0
            r4 = r3
        L5e:
            if (r4 >= r7) goto L7c
            java.lang.Object r5 = r1.get(r4)
            Oc.r r5 = (Oc.r) r5
            boolean r6 = r5.a(r8)
            if (r6 == 0) goto L79
            if (r2 == 0) goto L76
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r7 - r4
            r0.<init>(r2)
            r2 = r3
        L76:
            r0.add(r5)
        L79:
            int r4 = r4 + 1
            goto L5e
        L7c:
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto L83
            return r0
        L83:
            com.bumptech.glide.h$c r7 = new com.bumptech.glide.h$c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Found ModelLoaders for model class: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = ", but none that handle this specific model instance: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L9f:
            com.bumptech.glide.h$c r7 = new com.bumptech.glide.h$c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to find any ModelLoaders registered for model class: "
            r0.<init>(r1)
            java.lang.Class r8 = r8.getClass()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        Lb7:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4c
            throw r8
    }

    public final <X> com.bumptech.glide.load.data.e<X> g(X r6) {
            r5 = this;
            com.bumptech.glide.load.data.f r5 = r5.f52383e
            monitor-enter(r5)
            P0.o.g(r6)     // Catch: java.lang.Throwable -> L3a
            java.util.HashMap r0 = r5.f52435a     // Catch: java.lang.Throwable -> L3a
            java.lang.Class r1 = r6.getClass()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L3a
            com.bumptech.glide.load.data.e$a r0 = (com.bumptech.glide.load.data.e.a) r0     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L3c
            java.util.HashMap r1 = r5.f52435a     // Catch: java.lang.Throwable -> L3a
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3a
        L1e:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3a
            com.bumptech.glide.load.data.e$a r2 = (com.bumptech.glide.load.data.e.a) r2     // Catch: java.lang.Throwable -> L3a
            java.lang.Class r3 = r2.a()     // Catch: java.lang.Throwable -> L3a
            java.lang.Class r4 = r6.getClass()     // Catch: java.lang.Throwable -> L3a
            boolean r3 = r3.isAssignableFrom(r4)     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L1e
            r0 = r2
            goto L3c
        L3a:
            r6 = move-exception
            goto L46
        L3c:
            if (r0 != 0) goto L40
            com.bumptech.glide.load.data.f$a r0 = com.bumptech.glide.load.data.f.f52434b     // Catch: java.lang.Throwable -> L3a
        L40:
            com.bumptech.glide.load.data.e r6 = r0.b(r6)     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r5)
            return r6
        L46:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3a
            throw r6
    }

    public final void h(com.bumptech.glide.load.data.e.a r3) {
            r2 = this;
            com.bumptech.glide.load.data.f r2 = r2.f52383e
            monitor-enter(r2)
            java.util.HashMap r0 = r2.f52435a     // Catch: java.lang.Throwable -> Le
            java.lang.Class r1 = r3.a()     // Catch: java.lang.Throwable -> Le
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)
            return
        Le:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
    }

    public final void i(java.lang.Class r3, java.lang.Class r4, Wc.c r5) {
            r2 = this;
            Wc.d r2 = r2.f52384f
            monitor-enter(r2)
            java.util.ArrayList r0 = r2.f24993a     // Catch: java.lang.Throwable -> Lf
            Wc.d$a r1 = new Wc.d$a     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r3, r4, r5)     // Catch: java.lang.Throwable -> Lf
            r0.add(r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return
        Lf:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r3
    }

    public final void j(com.bumptech.glide.integration.okhttp3.b.a r5) {
            r4 = this;
            java.lang.Class<Oc.j> r0 = Oc.j.class
            java.lang.Class<java.io.InputStream> r1 = java.io.InputStream.class
            Oc.t r4 = r4.f52379a
            monitor-enter(r4)
            Oc.v r2 = r4.f14976a     // Catch: java.lang.Throwable -> L2f
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L2f
            java.util.ArrayList r3 = r2.e()     // Catch: java.lang.Throwable -> L31
            r2.a(r0, r1, r5)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            java.util.Iterator r5 = r3.iterator()     // Catch: java.lang.Throwable -> L2f
        L16:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L26
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> L2f
            Oc.s r0 = (Oc.s) r0     // Catch: java.lang.Throwable -> L2f
            r0.getClass()     // Catch: java.lang.Throwable -> L2f
            goto L16
        L26:
            Oc.t$a r5 = r4.f14977b     // Catch: java.lang.Throwable -> L2f
            java.util.HashMap r5 = r5.f14978a     // Catch: java.lang.Throwable -> L2f
            r5.clear()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r4)
            return
        L2f:
            r5 = move-exception
            goto L34
        L31:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L2f
        L34:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            throw r5
    }
}
