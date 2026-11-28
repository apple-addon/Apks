package Hc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.bumptech.glide.load.data.d<java.io.InputStream>, jk.InterfaceC5167f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.y f6219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oc.j f6220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p103ed.c f6221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jk.F f6222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.data.d.a<? super java.io.InputStream> f6223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile jk.InterfaceC5166e f6224f;

    public a(jk.y r1, Oc.j r2) {
            r0 = this;
            r0.<init>()
            r0.f6219a = r1
            r0.f6220b = r2
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<java.io.InputStream> a() {
            r0 = this;
            java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
            r1 = this;
            ed.c r0 = r1.f6221c     // Catch: java.io.IOException -> L7
            if (r0 == 0) goto L7
            r0.close()     // Catch: java.io.IOException -> L7
        L7:
            jk.F r0 = r1.f6222d
            if (r0 == 0) goto Le
            r0.close()
        Le:
            r0 = 0
            r1.f6223e = r0
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
            r0 = this;
            jk.e r0 = r0.f6224f
            if (r0 == 0) goto L7
            r0.cancel()
        L7:
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
            r0 = this;
            Ic.a r0 = Ic.a.REMOTE
            return r0
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.g r4, com.bumptech.glide.load.data.d.a<? super java.io.InputStream> r5) {
            r3 = this;
            jk.A$a r4 = new jk.A$a
            r4.<init>()
            Oc.j r0 = r3.f6220b
            java.lang.String r0 = r0.d()
            r4.h(r0)
            Oc.j r0 = r3.f6220b
            Oc.m r0 = r0.f14951b
            java.util.Map r0 = r0.b()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r4.a(r2, r1)
            goto L1e
        L3a:
            jk.A r4 = r4.b()
            r3.f6223e = r5
            jk.y r5 = r3.f6219a
            nk.e r4 = r5.a(r4)
            r3.f6224f = r4
            jk.e r4 = r3.f6224f
            r4.z0(r3)
            return
    }

    @Override // jk.InterfaceC5167f
    public final void onFailure(jk.InterfaceC5166e r2, java.io.IOException r3) {
            r1 = this;
            java.lang.String r2 = "OkHttpFetcher"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)
            com.bumptech.glide.load.data.d$a<? super java.io.InputStream> r1 = r1.f6223e
            r1.c(r3)
            return
    }

    @Override // jk.InterfaceC5167f
    public final void onResponse(jk.InterfaceC5166e r3, jk.D r4) {
            r2 = this;
            jk.F r3 = r4.f61299g
            r2.f6222d = r3
            boolean r3 = r4.c()
            if (r3 == 0) goto L28
            jk.F r3 = r2.f6222d
            java.lang.String r4 = "Argument must not be null"
            P0.o.h(r3, r4)
            long r3 = r3.b()
            jk.F r0 = r2.f6222d
            java.io.InputStream r0 = r0.a()
            ed.c r1 = new ed.c
            r1.<init>(r0, r3)
            r2.f6221c = r1
            com.bumptech.glide.load.data.d$a<? super java.io.InputStream> r2 = r2.f6223e
            r2.f(r1)
            return
        L28:
            com.bumptech.glide.load.data.d$a<? super java.io.InputStream> r2 = r2.f6223e
            Ic.e r3 = new Ic.e
            java.lang.String r0 = r4.f61295c
            int r4 = r4.f61296d
            r1 = 0
            r3.<init>(r4, r1, r0)
            r2.c(r3)
            return
    }
}
