package Ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ji.k f9420a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ti.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ki.x f9421b;

        public a(Ki.x r2) {
                r1 = this;
                java.lang.String r0 = "javaElement"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f9421b = r2
                return
        }

        @Override // Ti.a
        public final Ki.x a() {
                r0 = this;
                Ki.x r0 = r0.f9421b
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Class<Ji.k$a> r1 = Ji.k.a.class
                java.lang.String r2 = ": "
                J3.I.b(r1, r0, r2)
                Ki.x r3 = r3.f9421b
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    static {
            Ji.k r0 = new Ji.k
            r0.<init>()
            Ji.k.f9420a = r0
            return
    }

    public final Ji.k.a a(Ui.l r1) {
            r0 = this;
            java.lang.String r0 = "javaElement"
            kotlin.jvm.internal.l.g(r1, r0)
            Ji.k$a r0 = new Ji.k$a
            Ki.x r1 = (Ki.x) r1
            r0.<init>(r1)
            return r0
    }
}
