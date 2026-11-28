package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bd.n.b f1263a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Bd.n implements java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bd.n f1264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bd.n f1265c;

        public a(Bd.n r1, Bd.n r2) {
                r0 = this;
                r0.<init>()
                r0.f1264b = r1
                r0.f1265c = r2
                return
        }

        @Override // Bd.n
        public final java.lang.String a(java.lang.String r2) {
                r1 = this;
                Bd.n r0 = r1.f1265c
                java.lang.String r2 = r0.a(r2)
                Bd.n r1 = r1.f1264b
                java.lang.String r1 = r1.a(r2)
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "[ChainedTransformer("
                r0.<init>(r1)
                Bd.n r1 = r2.f1264b
                r0.append(r1)
                java.lang.String r1 = ", "
                r0.append(r1)
                Bd.n r2 = r2.f1265c
                r0.append(r2)
                java.lang.String r2 = ")]"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Bd.n implements java.io.Serializable {
        private static final long serialVersionUID = 1;

        @Override // Bd.n
        public final java.lang.String a(java.lang.String r1) {
                r0 = this;
                return r1
        }
    }

    static {
            Bd.n$b r0 = new Bd.n$b
            r0.<init>()
            Bd.n.f1263a = r0
            return
    }

    public n() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.lang.String a(java.lang.String r1);
}
