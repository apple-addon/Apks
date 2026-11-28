package Kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Jg.b<Kg.d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Kg.a f11010e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Kg.b f11011f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Kg.c f11012g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Kg.d.a f11013h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f11014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f11015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kg.a f11016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11017d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ig.f<java.util.Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.text.SimpleDateFormat f11018a = null;

        static {
                java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
                java.lang.String r1 = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
                java.util.Locale r2 = java.util.Locale.US
                r0.<init>(r1, r2)
                Kg.d.a.f11018a = r0
                java.lang.String r1 = "UTC"
                java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
                r0.setTimeZone(r1)
                return
        }

        @Override // Ig.a
        public final void encode(java.lang.Object r1, Ig.g r2) throws java.io.IOException {
                r0 = this;
                java.util.Date r1 = (java.util.Date) r1
                Ig.g r2 = (Ig.g) r2
                java.text.SimpleDateFormat r0 = Kg.d.a.f11018a
                java.lang.String r0 = r0.format(r1)
                r2.f(r0)
                return
        }
    }

    static {
            Kg.a r0 = new Kg.a
            r0.<init>()
            Kg.d.f11010e = r0
            Kg.b r0 = new Kg.b
            r0.<init>()
            Kg.d.f11011f = r0
            Kg.c r0 = new Kg.c
            r0.<init>()
            Kg.d.f11012g = r0
            Kg.d$a r0 = new Kg.d$a
            r0.<init>()
            Kg.d.f11013h = r0
            return
    }

    public d() {
            r3 = this;
            r3.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.f11014a = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r3.f11015b = r1
            Kg.a r2 = Kg.d.f11010e
            r3.f11016c = r2
            r2 = 0
            r3.f11017d = r2
            Kg.b r3 = Kg.d.f11011f
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r1.put(r2, r3)
            r0.remove(r2)
            Kg.c r3 = Kg.d.f11012g
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            r1.put(r2, r3)
            r0.remove(r2)
            java.lang.Class<java.util.Date> r3 = java.util.Date.class
            Kg.d$a r2 = Kg.d.f11013h
            r1.put(r3, r2)
            r0.remove(r3)
            return
    }

    @Override // Jg.b
    public final Jg.b a(java.lang.Class r2, Ig.d r3) {
            r1 = this;
            java.util.HashMap r0 = r1.f11014a
            r0.put(r2, r3)
            java.util.HashMap r3 = r1.f11015b
            r3.remove(r2)
            return r1
    }
}
