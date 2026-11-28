package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Q5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Q5.b.a f15658a = null;

        static {
                Q5.b$a r0 = new Q5.b$a
                r0.<init>()
                Q5.b.a.f15658a = r0
                return
        }
    }

    /* JADX INFO: renamed from: Q5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0167b extends Q5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15659a;

        public C0167b(int r1) {
                r0 = this;
                r0.<init>()
                r0.f15659a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof Q5.b.C0167b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Q5.b$b r4 = (Q5.b.C0167b) r4
                int r3 = r3.f15659a
                int r4 = r4.f15659a
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f15659a
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ConstraintsNotMet(reason="
                r0.<init>(r1)
                int r2 = r2.f15659a
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }
}
