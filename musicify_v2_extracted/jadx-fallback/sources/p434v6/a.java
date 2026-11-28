package p434v6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<M6.d, java.util.Vector<p434v6.a.C0853a>> f77394a;

    /* JADX INFO: renamed from: v6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0853a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f77395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f77396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.model.ArtworkVariantType f77397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f77398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f77399e;

        public C0853a(java.lang.String r1, java.lang.String r2, com.apple.android.music.model.ArtworkVariantType r3, long r4) {
                r0 = this;
                r0.<init>()
                r0.f77395a = r1
                r0.f77396b = r2
                r0.f77398d = r4
                r0.f77397c = r3
                return
        }
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f77394a = r0
            return
    }

    public final java.util.Vector<p434v6.a.C0853a> a(M6.d r1) {
            r0 = this;
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r0.f77394a
            java.lang.Object r0 = r0.get(r1)
            java.util.Vector r0 = (java.util.Vector) r0
            return r0
    }
}
