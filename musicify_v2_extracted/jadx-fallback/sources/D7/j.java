package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface j {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements D7.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<D7.s> f2704b;

        public a(int r2, java.util.List<D7.s> r3) {
                r1 = this;
                java.lang.String r0 = "rowIds"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f2703a = r2
                r1.f2704b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof D7.j.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.j$a r5 = (D7.j.a) r5
                int r1 = r5.f2703a
                int r3 = r4.f2703a
                if (r3 == r1) goto L13
                return r2
            L13:
                java.util.List<D7.s> r4 = r4.f2704b
                java.util.List<D7.s> r5 = r5.f2704b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f2703a
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                java.util.List<D7.s> r1 = r1.f2704b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Disc(number="
                r0.<init>(r1)
                int r1 = r2.f2703a
                r0.append(r1)
                java.lang.String r1 = ", rowIds="
                r0.append(r1)
                java.util.List<D7.s> r2 = r2.f2704b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements D7.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.a f2705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<D7.s> f2706b;

        public b(D7.a r2, java.util.List<D7.s> r3) {
                r1 = this;
                java.lang.String r0 = "work"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "rowIds"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f2705a = r2
                r1.f2706b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof D7.j.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.j$b r5 = (D7.j.b) r5
                D7.a r1 = r5.f2705a
                D7.a r3 = r4.f2705a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.List<D7.s> r4 = r4.f2706b
                java.util.List<D7.s> r5 = r5.f2706b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                D7.a r0 = r1.f2705a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.List<D7.s> r1 = r1.f2706b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Work(work="
                r0.<init>(r1)
                D7.a r1 = r2.f2705a
                r0.append(r1)
                java.lang.String r1 = ", rowIds="
                r0.append(r1)
                java.util.List<D7.s> r2 = r2.f2706b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
