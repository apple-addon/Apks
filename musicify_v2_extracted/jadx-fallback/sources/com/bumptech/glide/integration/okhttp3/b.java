package com.bumptech.glide.integration.okhttp3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Oc.r<Oc.j, java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.y f52393a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.s<Oc.j, java.io.InputStream> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static volatile jk.y f52394b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.y f52395a;

        public a() {
                r2 = this;
                jk.y r0 = com.bumptech.glide.integration.okhttp3.b.a.f52394b
                if (r0 != 0) goto L19
                java.lang.Class<com.bumptech.glide.integration.okhttp3.b$a> r0 = com.bumptech.glide.integration.okhttp3.b.a.class
                monitor-enter(r0)
                jk.y r1 = com.bumptech.glide.integration.okhttp3.b.a.f52394b     // Catch: java.lang.Throwable -> L13
                if (r1 != 0) goto L15
                jk.y r1 = new jk.y     // Catch: java.lang.Throwable -> L13
                r1.<init>()     // Catch: java.lang.Throwable -> L13
                com.bumptech.glide.integration.okhttp3.b.a.f52394b = r1     // Catch: java.lang.Throwable -> L13
                goto L15
            L13:
                r2 = move-exception
                goto L17
            L15:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
                goto L19
            L17:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
                throw r2
            L19:
                jk.y r0 = com.bumptech.glide.integration.okhttp3.b.a.f52394b
                r2.<init>(r0)
                return
        }

        public a(jk.y r1) {
                r0 = this;
                r0.<init>()
                r0.f52395a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<Oc.j, java.io.InputStream> c(Oc.v r1) {
                r0 = this;
                com.bumptech.glide.integration.okhttp3.b r1 = new com.bumptech.glide.integration.okhttp3.b
                jk.y r0 = r0.f52395a
                r1.<init>(r0)
                return r1
        }
    }

    public b(jk.y r1) {
            r0 = this;
            r0.<init>()
            r0.f52393a = r1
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
    public final Oc.r.a<java.io.InputStream> b(Oc.j r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            Oc.j r1 = (Oc.j) r1
            Oc.r$a r2 = new Oc.r$a
            Hc.a r3 = new Hc.a
            jk.y r0 = r0.f52393a
            r3.<init>(r0, r1)
            r2.<init>(r1, r3)
            return r2
    }
}
