package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.u f61278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f61279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jk.t f61280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jk.C f61281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Map<java.lang.Class<?>, java.lang.Object> f61282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public jk.C5165d f61283f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public jk.u f61284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f61285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public jk.t.a f61286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public jk.C f61287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.LinkedHashMap f61288e;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r1.f61288e = r0
                java.lang.String r0 = "GET"
                r1.f61285b = r0
                jk.t$a r0 = new jk.t$a
                r0.<init>()
                r1.f61286c = r0
                return
        }

        public final void a(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                jk.t$a r1 = r1.f61286c
                r1.a(r2, r3)
                return
        }

        public final jk.A b() {
                r6 = this;
                jk.u r1 = r6.f61284a
                if (r1 == 0) goto L36
                java.lang.String r2 = r6.f61285b
                jk.t$a r0 = r6.f61286c
                jk.t r3 = r0.e()
                jk.C r4 = r6.f61287d
                java.util.LinkedHashMap r6 = r6.f61288e
                byte[] r0 = kk.b.f62957a
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r6, r0)
                boolean r0 = r6.isEmpty()
                if (r0 == 0) goto L21
                bi.y r6 = p042bi.y.f36259a
            L1f:
                r5 = r6
                goto L30
            L21:
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>(r6)
                java.util.Map r6 = java.util.Collections.unmodifiableMap(r0)
                java.lang.String r0 = "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }"
                kotlin.jvm.internal.l.f(r6, r0)
                goto L1f
            L30:
                jk.A r0 = new jk.A
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
            L36:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "url == null"
                r6.<init>(r0)
                throw r6
        }

        public final void c(jk.C5165d r3) {
                r2 = this;
                java.lang.String r0 = "cacheControl"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r3 = r3.toString()
                int r0 = r3.length()
                java.lang.String r1 = "Cache-Control"
                if (r0 != 0) goto L17
                jk.t$a r2 = r2.f61286c
                r2.g(r1)
                return
            L17:
                r2.d(r1, r3)
                return
        }

        public final void d(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                jk.t$a r1 = r1.f61286c
                r1.getClass()
                jk.t.b.a(r2)
                jk.t.b.b(r3, r2)
                r1.g(r2)
                r1.c(r2, r3)
                return
        }

        public final void e(jk.t r2) {
                r1 = this;
                java.lang.String r0 = "headers"
                kotlin.jvm.internal.l.g(r2, r0)
                jk.t$a r2 = r2.f()
                r1.f61286c = r2
                return
        }

        public final void f(java.lang.String r3, jk.C r4) {
                r2 = this;
                java.lang.String r0 = "method"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = r3.length()
                if (r0 <= 0) goto L63
                java.lang.String r0 = "method "
                if (r4 != 0) goto L48
                java.lang.String r1 = "POST"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L38
                java.lang.String r1 = "PUT"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L38
                java.lang.String r1 = "PATCH"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L38
                java.lang.String r1 = "PROPPATCH"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L38
                java.lang.String r1 = "REPORT"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L38
                goto L4e
            L38:
                java.lang.String r2 = " must have a request body."
                java.lang.String r2 = F9.j.c(r0, r3, r2)
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r2.toString()
                r3.<init>(r2)
                throw r3
            L48:
                boolean r1 = G4.L.d(r3)
                if (r1 == 0) goto L53
            L4e:
                r2.f61285b = r3
                r2.f61287d = r4
                return
            L53:
                java.lang.String r2 = " must not have a request body."
                java.lang.String r2 = F9.j.c(r0, r3, r2)
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r2.toString()
                r3.<init>(r2)
                throw r3
            L63:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "method.isEmpty() == true"
                r2.<init>(r3)
                throw r2
        }

        public final void g(java.lang.Class r2, java.lang.Object r3) {
                r1 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r2, r0)
                if (r3 != 0) goto Ld
                java.util.LinkedHashMap r1 = r1.f61288e
                r1.remove(r2)
                return
            Ld:
                java.util.LinkedHashMap r0 = r1.f61288e
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L1c
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r1.f61288e = r0
            L1c:
                java.util.LinkedHashMap r1 = r1.f61288e
                java.lang.Object r3 = r2.cast(r3)
                kotlin.jvm.internal.l.d(r3)
                r1.put(r2, r3)
                return
        }

        public final void h(java.lang.String r4) {
                r3 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "ws:"
                r1 = 1
                boolean r0 = Gj.w.E(r4, r0, r1)
                java.lang.String r2 = "this as java.lang.String).substring(startIndex)"
                if (r0 == 0) goto L1f
                r0 = 3
                java.lang.String r4 = r4.substring(r0)
                kotlin.jvm.internal.l.f(r4, r2)
                java.lang.String r0 = "http:"
                java.lang.String r4 = r0.concat(r4)
                goto L35
            L1f:
                java.lang.String r0 = "wss:"
                boolean r0 = Gj.w.E(r4, r0, r1)
                if (r0 == 0) goto L35
                r0 = 4
                java.lang.String r4 = r4.substring(r0)
                kotlin.jvm.internal.l.f(r4, r2)
                java.lang.String r0 = "https:"
                java.lang.String r4 = r0.concat(r4)
            L35:
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r4, r0)
                jk.u$a r0 = new jk.u$a
                r0.<init>()
                r1 = 0
                r0.d(r1, r4)
                jk.u r4 = r0.b()
                r3.f61284a = r4
                return
        }
    }

    public A(jk.u r2, java.lang.String r3, jk.t r4, jk.C r5, java.util.Map<java.lang.Class<?>, ? extends java.lang.Object> r6) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "method"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f61278a = r2
            r1.f61279b = r3
            r1.f61280c = r4
            r1.f61281d = r5
            r1.f61282e = r6
            return
    }

    public final jk.C5165d a() {
            r1 = this;
            jk.d r0 = r1.f61283f
            if (r0 != 0) goto Le
            jk.d r0 = jk.C5165d.f61359n
            jk.t r0 = r1.f61280c
            jk.d r0 = jk.C5165d.b.a(r0)
            r1.f61283f = r0
        Le:
            return r0
    }

    public final jk.A.a b() {
            r3 = this;
            jk.A$a r0 = new jk.A$a
            r0.<init>()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f61288e = r1
            jk.u r1 = r3.f61278a
            r0.f61284a = r1
            java.lang.String r1 = r3.f61279b
            r0.f61285b = r1
            jk.C r1 = r3.f61281d
            r0.f61287d = r1
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r3.f61282e
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L26
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            goto L2a
        L26:
            java.util.LinkedHashMap r1 = p042bi.H.B(r1)
        L2a:
            r0.f61288e = r1
            jk.t r3 = r3.f61280c
            jk.t$a r3 = r3.f()
            r0.f61286c = r3
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Request{method="
            r0.<init>(r1)
            java.lang.String r1 = r6.f61279b
            r0.append(r1)
            java.lang.String r1 = ", url="
            r0.append(r1)
            jk.u r1 = r6.f61278a
            r0.append(r1)
            jk.t r1 = r6.f61280c
            int r2 = r1.size()
            if (r2 == 0) goto L62
            java.lang.String r2 = ", headers=["
            r0.append(r2)
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L28:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L5d
            java.lang.Object r3 = r1.next()
            int r4 = r2 + 1
            if (r2 < 0) goto L58
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r5 = r3.component1()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r3 = r3.component2()
            java.lang.String r3 = (java.lang.String) r3
            if (r2 <= 0) goto L4b
            java.lang.String r2 = ", "
            r0.append(r2)
        L4b:
            r0.append(r5)
            r2 = 58
            r0.append(r2)
            r0.append(r3)
            r2 = r4
            goto L28
        L58:
            p042bi.o.z()
            r6 = 0
            throw r6
        L5d:
            r1 = 93
            r0.append(r1)
        L62:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r6 = r6.f61282e
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L72
            java.lang.String r1 = ", tags="
            r0.append(r1)
            r0.append(r6)
        L72:
            r6 = 125(0x7d, float:1.75E-43)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.l.f(r6, r0)
            return r6
    }
}
