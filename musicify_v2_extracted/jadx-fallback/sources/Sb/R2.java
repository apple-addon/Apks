package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface R2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Sb.R2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Sb.R2.a f19744a = null;

        static {
                Sb.R2$a r0 = new Sb.R2$a
                r0.<init>()
                Sb.R2.a.f19744a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof Sb.R2.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 392560763(0x1766007b, float:7.4317615E-25)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Sb.R2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V0.C2541g f19745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f19746b;

        public b(V0.C2541g r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f19745a = r1
                r0.f19746b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L1d
            L3:
                boolean r0 = r3 instanceof Sb.R2.b
                if (r0 != 0) goto L8
                goto L1b
            L8:
                Sb.R2$b r3 = (Sb.R2.b) r3
                V0.g r0 = r3.f19745a
                V0.g r1 = r2.f19745a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L1b
            L15:
                boolean r2 = r2.f19746b
                boolean r3 = r3.f19746b
                if (r2 == r3) goto L1d
            L1b:
                r2 = 0
                return r2
            L1d:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                V0.g r0 = r1.f19745a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                boolean r1 = r1.f19746b
                int r1 = java.lang.Boolean.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Ready(bitmap="
                r0.<init>(r1)
                V0.g r1 = r2.f19745a
                r0.append(r1)
                java.lang.String r1 = ", fromMemoryCache="
                r0.append(r1)
                boolean r2 = r2.f19746b
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Sb.R2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Sb.R2.c f19747a = null;

        static {
                Sb.R2$c r0 = new Sb.R2$c
                r0.<init>()
                Sb.R2.c.f19747a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof Sb.R2.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -512016369(0xffffffffe17b400f, float:-2.896718E20)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Unavailable"
                return r0
        }
    }
}
