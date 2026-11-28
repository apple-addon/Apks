package Ta;

/* JADX INFO: renamed from: Ta.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2383h {

    /* JADX INFO: renamed from: Ta.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Ta.AbstractC2383h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V0.AbstractC2555v f21302a;

        public a(V0.AbstractC2555v r2) {
                r1 = this;
                java.lang.String r0 = "brush"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f21302a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof Ta.AbstractC2383h.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Ta.h$a r4 = (Ta.AbstractC2383h.a) r4
                V0.v r3 = r3.f21302a
                V0.v r4 = r4.f21302a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                V0.v r0 = r0.f21302a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Gradient(brush="
                r0.<init>(r1)
                V0.v r2 = r2.f21302a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: Ta.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Ta.AbstractC2383h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21303a;

        public b(long r1) {
                r0 = this;
                r0.<init>()
                r0.f21303a = r1
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof Ta.AbstractC2383h.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Ta.h$b r6 = (Ta.AbstractC2383h.b) r6
                long r3 = r5.f21303a
                long r5 = r6.f21303a
                boolean r5 = V0.C2558y.c(r3, r5)
                if (r5 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                int r0 = V0.C2558y.f23312j
                long r0 = r2.f21303a
                int r2 = java.lang.Long.hashCode(r0)
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                long r0 = r2.f21303a
                java.lang.String r2 = V0.C2558y.i(r0)
                java.lang.String r0 = "Solid(color="
                java.lang.String r1 = ")"
                java.lang.String r2 = F9.j.c(r0, r2, r1)
                return r2
        }
    }

    public AbstractC2383h() {
            r0 = this;
            r0.<init>()
            return
    }
}
