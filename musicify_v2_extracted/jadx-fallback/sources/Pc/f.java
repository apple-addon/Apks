package Pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Oc.r<java.net.URL, java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.r<Oc.j, java.io.InputStream> f15394a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.s<java.net.URL, java.io.InputStream> {
        @Override // Oc.s
        public final Oc.r<java.net.URL, java.io.InputStream> c(Oc.v r3) {
                r2 = this;
                Pc.f r2 = new Pc.f
                java.lang.Class<Oc.j> r0 = Oc.j.class
                java.lang.Class<java.io.InputStream> r1 = java.io.InputStream.class
                Oc.r r3 = r3.b(r0, r1)
                r2.<init>(r3)
                return r2
        }
    }

    public f(Oc.r<Oc.j, java.io.InputStream> r1) {
            r0 = this;
            r0.<init>()
            r0.f15394a = r1
            return
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(java.net.URL r1) {
            r0 = this;
            java.net.URL r1 = (java.net.URL) r1
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<java.io.InputStream> b(java.net.URL r2, int r3, int r4, Ic.i r5) {
            r1 = this;
            java.net.URL r2 = (java.net.URL) r2
            Oc.j r0 = new Oc.j
            r0.<init>(r2)
            Oc.r<Oc.j, java.io.InputStream> r1 = r1.f15394a
            Oc.r$a r1 = r1.b(r0, r3, r4, r5)
            return r1
    }
}
