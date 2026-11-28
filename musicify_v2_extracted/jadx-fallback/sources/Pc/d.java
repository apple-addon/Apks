package Pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Oc.r<android.net.Uri, java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f15376a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.s<android.net.Uri, java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f15377a;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f15377a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, java.io.InputStream> c(Oc.v r1) {
                r0 = this;
                Pc.d r1 = new Pc.d
                android.content.Context r0 = r0.f15377a
                r1.<init>(r0)
                return r1
        }
    }

    public d(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f15376a = r1
            return
    }

    @Override // Oc.r
    public final boolean a(android.net.Uri r1) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            boolean r0 = D1.v.g(r1)
            if (r0 == 0) goto L16
            java.util.List r0 = r1.getPathSegments()
            java.lang.String r1 = "video"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L16
            r0 = 1
            return r0
        L16:
            r0 = 0
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<java.io.InputStream> b(android.net.Uri r3, int r4, int r5, Ic.i r6) {
            r2 = this;
            android.net.Uri r3 = (android.net.Uri) r3
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 == r0) goto L3e
            if (r5 == r0) goto L3e
            r0 = 512(0x200, float:7.17E-43)
            if (r4 > r0) goto L3e
            r4 = 384(0x180, float:5.38E-43)
            if (r5 > r4) goto L3e
            Ic.h<java.lang.Long> r4 = Rc.D.f17089d
            java.lang.Object r4 = r6.c(r4)
            java.lang.Long r4 = (java.lang.Long) r4
            if (r4 == 0) goto L3e
            long r4 = r4.longValue()
            r0 = -1
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L3e
            Oc.r$a r4 = new Oc.r$a
            dd.d r5 = new dd.d
            r5.<init>(r3)
            Jc.b$b r6 = new Jc.b$b
            android.content.Context r2 = r2.f15376a
            android.content.ContentResolver r0 = r2.getContentResolver()
            r6.<init>(r0)
            Jc.b r2 = Jc.b.c(r2, r3, r6)
            r4.<init>(r5, r2)
            return r4
        L3e:
            r2 = 0
            return r2
    }
}
