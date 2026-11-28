package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n implements Aj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f525a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Aj.n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Aj.n.a f526b = null;

        static {
                Aj.n$a r0 = new Aj.n$a
                java.lang.String r1 = "must be a member function"
                r0.<init>(r1)
                Aj.n.a.f526b = r0
                return
        }

        @Override // Aj.f
        public final boolean b(Pi.e r1) {
                r0 = this;
                Ei.X r0 = r1.f6357k
                if (r0 == 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Aj.n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Aj.n.b f527b = null;

        static {
                Aj.n$b r0 = new Aj.n$b
                java.lang.String r1 = "must be a member or an extension function"
                r0.<init>(r1)
                Aj.n.b.f527b = r0
                return
        }

        @Override // Aj.f
        public final boolean b(Pi.e r1) {
                r0 = this;
                Ei.X r0 = r1.f6357k
                if (r0 != 0) goto Lb
                Hi.W r0 = r1.f6356j
                if (r0 == 0) goto L9
                goto Lb
            L9:
                r0 = 0
                return r0
            Lb:
                r0 = 1
                return r0
        }
    }

    public n(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f525a = r1
            return
    }

    @Override // Aj.f
    public final java.lang.String a(Pi.e r1) {
            r0 = this;
            java.lang.String r0 = Aj.f.a.a(r0, r1)
            return r0
    }

    @Override // Aj.f
    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.f525a
            return r0
    }
}
