package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B<Data> implements Oc.r<android.net.Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f14919b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.r<Oc.j, Data> f14920a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Oc.s<android.net.Uri, java.io.InputStream> {
        @Override // Oc.s
        public final Oc.r<android.net.Uri, java.io.InputStream> c(Oc.v r3) {
                r2 = this;
                Oc.B r2 = new Oc.B
                java.lang.Class<Oc.j> r0 = Oc.j.class
                java.lang.Class<java.io.InputStream> r1 = java.io.InputStream.class
                Oc.r r3 = r3.b(r0, r1)
                r2.<init>(r3)
                return r2
        }
    }

    static {
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r1 = "http"
            java.lang.String r2 = "https"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            Oc.B.f14919b = r0
            return
    }

    public B(Oc.r<Oc.j, Data> r1) {
            r0 = this;
            r0.<init>()
            r0.f14920a = r1
            return
    }

    @Override // Oc.r
    public final boolean a(android.net.Uri r1) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            java.util.Set<java.lang.String> r0 = Oc.B.f14919b
            java.lang.String r1 = r1.getScheme()
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a b(android.net.Uri r2, int r3, int r4, Ic.i r5) {
            r1 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            Oc.j r0 = new Oc.j
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            Oc.r<Oc.j, Data> r1 = r1.f14920a
            Oc.r$a r1 = r1.b(r0, r3, r4, r5)
            return r1
    }
}
