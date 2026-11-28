package p298o8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p298o8.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f67084a;

        public a(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "positionUUID"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f67084a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof o8.f.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o8.f$a r4 = (o8.f.a) r4
                java.lang.String r3 = r3.f67084a
                java.lang.String r4 = r4.f67084a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f67084a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "After(positionUUID="
                r0.<init>(r1)
                java.lang.String r2 = r2.f67084a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p298o8.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o8.f.b f67085a = null;

        static {
                o8.f$b r0 = new o8.f$b
                r0.<init>()
                o8.f.b.f67085a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof o8.f.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1889264930(0xffffffff8f641ade, float:-1.1246442E-29)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Beginning"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p298o8.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o8.f.c f67086a = null;

        static {
                o8.f$c r0 = new o8.f$c
                r0.<init>()
                o8.f.c.f67086a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof o8.f.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 589620124(0x2324e39c, float:8.938656E-18)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "End"
                return r0
        }
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }
}
