package Pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Oc.r<android.net.Uri, java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f15374a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.s<android.net.Uri, java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f15375a;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f15375a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, java.io.InputStream> c(Oc.v r1) {
                r0 = this;
                Pc.c r1 = new Pc.c
                android.content.Context r0 = r0.f15375a
                r1.<init>(r0)
                return r1
        }
    }

    public c(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f15374a = r1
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
            if (r0 != 0) goto L16
            r0 = 1
            return r0
        L16:
            r0 = 0
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<java.io.InputStream> b(android.net.Uri r2, int r3, int r4, Ic.i r5) {
            r1 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r5) goto L2a
            if (r4 == r5) goto L2a
            r5 = 512(0x200, float:7.17E-43)
            if (r3 > r5) goto L2a
            r3 = 384(0x180, float:5.38E-43)
            if (r4 > r3) goto L2a
            Oc.r$a r3 = new Oc.r$a
            dd.d r4 = new dd.d
            r4.<init>(r2)
            Jc.b$a r5 = new Jc.b$a
            android.content.Context r1 = r1.f15374a
            android.content.ContentResolver r0 = r1.getContentResolver()
            r5.<init>(r0)
            Jc.b r1 = Jc.b.c(r1, r2, r5)
            r3.<init>(r4, r1)
            return r3
        L2a:
            r1 = 0
            return r1
    }
}
