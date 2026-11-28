package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class J5 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p446w0.J5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O0.c.b f78312a;

        public a() {
                r1 = this;
                O0.e$a r0 = O0.c.a.f14350m
                r1.<init>()
                r1.f78312a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof w0.J5.a
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                w0.J5$a r2 = (w0.J5.a) r2
                O0.c$b r2 = r2.f78312a
                O0.c$b r1 = r1.f78312a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                return r1
        }

        public final int hashCode() {
                r0 = this;
                O0.c$b r0 = r0.f78312a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Above(alignment="
                r0.<init>(r1)
                O0.c$b r2 = r2.f78312a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p446w0.J5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O0.e.a f78313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final O0.e.a f78314b;

        public b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public b(int r1) {
                r0 = this;
                O0.e$a r1 = O0.c.a.f14350m
                r0.<init>()
                r0.f78313a = r1
                r0.f78314b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L24
            L3:
                boolean r0 = r3 instanceof w0.J5.b
                if (r0 != 0) goto L8
                goto L22
            L8:
                w0.J5$b r3 = (w0.J5.b) r3
                r3.getClass()
                O0.e$a r0 = r2.f78313a
                O0.e$a r1 = r3.f78313a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L18
                goto L22
            L18:
                O0.e$a r2 = r2.f78314b
                O0.e$a r3 = r3.f78314b
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L24
            L22:
                r2 = 0
                return r2
            L24:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                int r0 = java.lang.Boolean.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                O0.e$a r2 = r3.f78313a
                float r2 = r2.f14357a
                int r0 = F9.g.b(r2, r0, r1)
                O0.e$a r3 = r3.f78314b
                float r3 = r3.f14357a
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Attached(alwaysMinimize=false, minimizedAlignment="
                r0.<init>(r1)
                O0.e$a r1 = r2.f78313a
                r0.append(r1)
                java.lang.String r1 = ", expandedAlignment="
                r0.append(r1)
                O0.e$a r2 = r2.f78314b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public J5() {
            r0 = this;
            r0.<init>()
            return
    }
}
