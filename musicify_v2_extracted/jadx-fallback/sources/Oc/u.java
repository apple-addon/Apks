package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u<Model, Data> implements Oc.r<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f14980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.a.c f14981b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f14982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fd.a.c f14983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14984c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.bumptech.glide.g f14985d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.bumptech.glide.load.data.d.a<? super Data> f14986e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.List<java.lang.Throwable> f14987f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f14988g;

        public a(java.util.ArrayList r1, fd.a.c r2) {
                r0 = this;
                r0.<init>()
                r0.f14983b = r2
                boolean r2 = r1.isEmpty()
                if (r2 != 0) goto L11
                r0.f14982a = r1
                r1 = 0
                r0.f14984c = r1
                return
            L11:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Must not be empty."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<Data> a() {
                r1 = this;
                java.util.ArrayList r1 = r1.f14982a
                r0 = 0
                java.lang.Object r1 = r1.get(r0)
                com.bumptech.glide.load.data.d r1 = (com.bumptech.glide.load.data.d) r1
                java.lang.Class r1 = r1.a()
                return r1
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r2 = this;
                java.util.List<java.lang.Throwable> r0 = r2.f14987f
                if (r0 == 0) goto L9
                fd.a$c r1 = r2.f14983b
                r1.b(r0)
            L9:
                r0 = 0
                r2.f14987f = r0
                java.util.ArrayList r2 = r2.f14982a
                java.util.Iterator r2 = r2.iterator()
            L12:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L22
                java.lang.Object r0 = r2.next()
                com.bumptech.glide.load.data.d r0 = (com.bumptech.glide.load.data.d) r0
                r0.b()
                goto L12
            L22:
                return
        }

        @Override // com.bumptech.glide.load.data.d.a
        public final void c(java.lang.Exception r3) {
                r2 = this;
                java.util.List<java.lang.Throwable> r0 = r2.f14987f
                java.lang.String r1 = "Argument must not be null"
                P0.o.h(r0, r1)
                java.util.List r0 = (java.util.List) r0
                r0.add(r3)
                r2.g()
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
                r1 = this;
                r0 = 1
                r1.f14988g = r0
                java.util.ArrayList r1 = r1.f14982a
                java.util.Iterator r1 = r1.iterator()
            L9:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L19
                java.lang.Object r0 = r1.next()
                com.bumptech.glide.load.data.d r0 = (com.bumptech.glide.load.data.d) r0
                r0.cancel()
                goto L9
            L19:
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
                r1 = this;
                java.util.ArrayList r1 = r1.f14982a
                r0 = 0
                java.lang.Object r1 = r1.get(r0)
                com.bumptech.glide.load.data.d r1 = (com.bumptech.glide.load.data.d) r1
                Ic.a r1 = r1.d()
                return r1
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g r2, com.bumptech.glide.load.data.d.a<? super Data> r3) {
                r1 = this;
                r1.f14985d = r2
                r1.f14986e = r3
                fd.a$c r3 = r1.f14983b
                java.lang.Object r3 = r3.a()
                java.util.List r3 = (java.util.List) r3
                r1.f14987f = r3
                java.util.ArrayList r3 = r1.f14982a
                int r0 = r1.f14984c
                java.lang.Object r3 = r3.get(r0)
                com.bumptech.glide.load.data.d r3 = (com.bumptech.glide.load.data.d) r3
                r3.e(r2, r1)
                boolean r2 = r1.f14988g
                if (r2 == 0) goto L22
                r1.cancel()
            L22:
                return
        }

        @Override // com.bumptech.glide.load.data.d.a
        public final void f(Data r1) {
                r0 = this;
                if (r1 == 0) goto L8
                com.bumptech.glide.load.data.d$a<? super Data> r0 = r0.f14986e
                r0.f(r1)
                return
            L8:
                r0.g()
                return
        }

        public final void g() {
                r3 = this;
                boolean r0 = r3.f14988g
                if (r0 == 0) goto L5
                return
            L5:
                int r0 = r3.f14984c
                java.util.ArrayList r1 = r3.f14982a
                int r1 = r1.size()
                int r1 = r1 + (-1)
                if (r0 >= r1) goto L1f
                int r0 = r3.f14984c
                int r0 = r0 + 1
                r3.f14984c = r0
                com.bumptech.glide.g r0 = r3.f14985d
                com.bumptech.glide.load.data.d$a<? super Data> r1 = r3.f14986e
                r3.e(r0, r1)
                return
            L1f:
                java.util.List<java.lang.Throwable> r0 = r3.f14987f
                P0.o.g(r0)
                com.bumptech.glide.load.data.d$a<? super Data> r0 = r3.f14986e
                Kc.q r1 = new Kc.q
                java.util.ArrayList r2 = new java.util.ArrayList
                java.util.List<java.lang.Throwable> r3 = r3.f14987f
                r2.<init>(r3)
                java.lang.String r3 = "Fetch failed"
                r1.<init>(r3, r2)
                r0.c(r1)
                return
        }
    }

    public u(java.util.ArrayList r1, fd.a.c r2) {
            r0 = this;
            r0.<init>()
            r0.f14980a = r1
            r0.f14981b = r2
            return
    }

    @Override // Oc.r
    public final boolean a(Model r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f14980a
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            Oc.r r0 = (Oc.r) r0
            boolean r0 = r0.a(r2)
            if (r0 == 0) goto L6
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    @Override // Oc.r
    public final Oc.r.a<Data> b(Model r9, int r10, int r11, Ic.i r12) {
            r8 = this;
            java.util.ArrayList r0 = r8.f14980a
            int r1 = r0.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            r3 = 0
            r4 = 0
            r5 = r3
        Le:
            if (r4 >= r1) goto L2c
            java.lang.Object r6 = r0.get(r4)
            Oc.r r6 = (Oc.r) r6
            boolean r7 = r6.a(r9)
            if (r7 == 0) goto L29
            Oc.r$a r6 = r6.b(r9, r10, r11, r12)
            if (r6 == 0) goto L29
            com.bumptech.glide.load.data.d<Data> r5 = r6.f14975c
            r2.add(r5)
            Ic.f r5 = r6.f14973a
        L29:
            int r4 = r4 + 1
            goto Le
        L2c:
            boolean r9 = r2.isEmpty()
            if (r9 != 0) goto L41
            if (r5 == 0) goto L41
            Oc.r$a r9 = new Oc.r$a
            Oc.u$a r10 = new Oc.u$a
            fd.a$c r8 = r8.f14981b
            r10.<init>(r2, r8)
            r9.<init>(r5, r10)
            return r9
        L41:
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiModelLoader{modelLoaders="
            r0.<init>(r1)
            java.util.ArrayList r2 = r2.f14980a
            java.lang.Object[] r2 = r2.toArray()
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
