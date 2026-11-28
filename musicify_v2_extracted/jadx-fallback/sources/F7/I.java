package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface I {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F7.I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final F7.I.a f3983a = null;

        static {
                F7.I$a r0 = new F7.I$a
                r0.<init>()
                F7.I.a.f3983a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof F7.I.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1008806257(0x3c212971, float:0.009836541)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Container"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements F7.I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f3984a;

        public b(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "id"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f3984a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof F7.I.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                F7.I$b r4 = (F7.I.b) r4
                java.lang.String r3 = r3.f3984a
                java.lang.String r4 = r4.f3984a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f3984a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Track(id="
                r0.<init>(r1)
                java.lang.String r2 = r2.f3984a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }
}
