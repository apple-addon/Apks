package p013ab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p013ab.g {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r0 != r1) goto L3
                goto Le
            L3:
                boolean r0 = r1 instanceof ab.g.a
                if (r0 != 0) goto L9
                r0 = 0
                return r0
            L9:
                ab.g$a r1 = (ab.g.a) r1
                r1.getClass()
            Le:
                r0 = 1
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Error(error=null)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p013ab.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ab.g.b f28962a = null;

        static {
                ab.g$b r0 = new ab.g$b
                r0.<init>()
                ab.g.b.f28962a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p013ab.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f28963a;

        public c(java.util.ArrayList r1) {
                r0 = this;
                r0.<init>()
                r0.f28963a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof ab.g.c
                if (r0 != 0) goto L8
                goto L14
            L8:
                ab.g$c r2 = (ab.g.c) r2
                java.util.ArrayList r1 = r1.f28963a
                java.util.ArrayList r2 = r2.f28963a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L16
            L14:
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.util.ArrayList r0 = r0.f28963a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(sections="
                r0.<init>(r1)
                java.util.ArrayList r2 = r2.f28963a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }
}
