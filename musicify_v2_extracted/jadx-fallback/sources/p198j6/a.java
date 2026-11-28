package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: j6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0719a extends p198j6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60219a;

        public C0719a(int r1) {
                r0 = this;
                r0.<init>()
                r0.f60219a = r1
                if (r1 <= 0) goto L8
                return
            L8:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "px must be > 0."
                r0.<init>(r1)
                throw r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                r0 = 1
                if (r2 != r3) goto L4
                return r0
            L4:
                boolean r1 = r3 instanceof p198j6.a.C0719a
                if (r1 == 0) goto L11
                j6.a$a r3 = (p198j6.a.C0719a) r3
                int r3 = r3.f60219a
                int r2 = r2.f60219a
                if (r2 != r3) goto L11
                return r0
            L11:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f60219a
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                int r0 = r0.f60219a
                java.lang.String r0 = java.lang.String.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p198j6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j6.a.b f60220a = null;

        static {
                j6.a$b r0 = new j6.a$b
                r0.<init>()
                j6.a.b.f60220a = r0
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Dimension.Undefined"
                return r0
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }
}
