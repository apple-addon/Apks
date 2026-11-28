package p366rg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f75138a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.HashMap f75139a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.f75139a = r0
                return
        }

        public final void a(java.lang.String r1, boolean r2) {
                r0 = this;
                java.util.HashMap r0 = r0.f75139a
                java.lang.String r2 = java.lang.Boolean.toString(r2)
                r0.put(r1, r2)
                return
        }

        public final void b(java.lang.String r1, long r2) {
                r0 = this;
                java.util.HashMap r0 = r0.f75139a
                java.lang.String r2 = java.lang.Long.toString(r2)
                r0.put(r1, r2)
                return
        }

        public final void c(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                java.util.HashMap r0 = r0.f75139a
                r0.put(r1, r2)
                return
        }
    }

    public b(rg.b.a r1) {
            r0 = this;
            r0.<init>()
            java.util.HashMap r1 = r1.f75139a
            r0.f75138a = r1
            return
    }
}
