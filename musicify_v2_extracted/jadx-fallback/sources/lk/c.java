package lk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.A f64556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.D f64557b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(jk.A r2, jk.D r3) {
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 200(0xc8, float:2.8E-43)
                int r1 = r3.f61296d
                if (r1 == r0) goto L55
                r0 = 410(0x19a, float:5.75E-43)
                if (r1 == r0) goto L55
                r0 = 414(0x19e, float:5.8E-43)
                if (r1 == r0) goto L55
                r0 = 501(0x1f5, float:7.02E-43)
                if (r1 == r0) goto L55
                r0 = 203(0xcb, float:2.84E-43)
                if (r1 == r0) goto L55
                r0 = 204(0xcc, float:2.86E-43)
                if (r1 == r0) goto L55
                r0 = 307(0x133, float:4.3E-43)
                if (r1 == r0) goto L33
                r0 = 308(0x134, float:4.32E-43)
                if (r1 == r0) goto L55
                r0 = 404(0x194, float:5.66E-43)
                if (r1 == r0) goto L55
                r0 = 405(0x195, float:5.68E-43)
                if (r1 == r0) goto L55
                switch(r1) {
                    case 300: goto L55;
                    case 301: goto L55;
                    case 302: goto L33;
                    default: goto L32;
                }
            L32:
                goto L67
            L33:
                java.lang.String r0 = "Expires"
                java.lang.String r0 = jk.D.b(r0, r3)
                if (r0 != 0) goto L55
                jk.d r0 = r3.a()
                r1 = -1
                int r0 = r0.f61363c
                if (r0 != r1) goto L55
                jk.d r0 = r3.a()
                boolean r0 = r0.f61366f
                if (r0 != 0) goto L55
                jk.d r0 = r3.a()
                boolean r0 = r0.f61365e
                if (r0 != 0) goto L55
                goto L67
            L55:
                jk.d r3 = r3.a()
                boolean r3 = r3.f61362b
                if (r3 != 0) goto L67
                jk.d r2 = r2.a()
                boolean r2 = r2.f61362b
                if (r2 != 0) goto L67
                r2 = 1
                return r2
            L67:
                r2 = 0
                return r2
        }
    }

    public c(jk.A r1, jk.D r2) {
            r0 = this;
            r0.<init>()
            r0.f64556a = r1
            r0.f64557b = r2
            return
    }
}
