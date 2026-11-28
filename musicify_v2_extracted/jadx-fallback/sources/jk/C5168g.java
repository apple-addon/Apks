package jk;

/* JADX INFO: renamed from: jk.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5168g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jk.C5168g f61377c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<jk.C5168g.a> f61378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vk.c f61379b;

    /* JADX INFO: renamed from: jk.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof jk.C5168g.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                jk.g$a r2 = (jk.C5168g.a) r2
                r2.getClass()
                r2.getClass()
                r2.getClass()
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            jk.g r1 = new jk.g
            java.util.Set r0 = p042bi.v.R0(r0)
            r2 = 0
            r1.<init>(r0, r2)
            jk.C5168g.f61377c = r1
            return
    }

    public C5168g(java.util.Set<jk.C5168g.a> r1, vk.c r2) {
            r0 = this;
            r0.<init>()
            r0.f61378a = r1
            r0.f61379b = r2
            return
    }

    public final void a(java.lang.String r1, p308oi.a<? extends java.util.List<? extends java.security.cert.X509Certificate>> r2) {
            r0 = this;
            java.lang.String r2 = "hostname"
            kotlin.jvm.internal.l.g(r1, r2)
            java.util.Set<jk.g$a> r0 = r0.f61378a
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L14
            return
        L14:
            java.lang.Object r0 = r0.next()
            jk.g$a r0 = (jk.C5168g.a) r0
            r0.getClass()
            r0 = 0
            r1 = 0
            java.lang.String r2 = "**."
            Gj.w.E(r1, r2, r0)
            throw r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof jk.C5168g
            if (r0 == 0) goto L1c
            jk.g r3 = (jk.C5168g) r3
            java.util.Set<jk.g$a> r0 = r3.f61378a
            java.util.Set<jk.g$a> r1 = r2.f61378a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1c
            vk.c r3 = r3.f61379b
            vk.c r2 = r2.f61379b
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            java.util.Set<jk.g$a> r0 = r1.f61378a
            int r0 = r0.hashCode()
            int r0 = r0 + 1517
            int r0 = r0 * 41
            vk.c r1 = r1.f61379b
            if (r1 == 0) goto L13
            int r1 = r1.hashCode()
            goto L14
        L13:
            r1 = 0
        L14:
            int r0 = r0 + r1
            return r0
    }
}
