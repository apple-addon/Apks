package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Oa.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Oa.g f14901a;

        public a(Oa.g r2) {
                r1 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f14901a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof Oa.f.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Oa.f$a r4 = (Oa.f.a) r4
                Oa.g r3 = r3.f14901a
                Oa.g r4 = r4.f14901a
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                Oa.g r0 = r0.f14901a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Available(type="
                r0.<init>(r1)
                Oa.g r2 = r2.f14901a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Oa.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Oa.f.b f14902a = null;

        static {
                Oa.f$b r0 = new Oa.f$b
                r0.<init>()
                Oa.f.b.f14902a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof Oa.f.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1595902609(0xffffffffa0e0756f, float:-3.8024787E-19)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Unavailable"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Oa.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Oa.f.c f14903a = null;

        static {
                Oa.f$c r0 = new Oa.f$c
                r0.<init>()
                Oa.f.c.f14903a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof Oa.f.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 208777449(0xc71b0e9, float:1.8619202E-31)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Unknown"
                return r0
        }
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }
}
