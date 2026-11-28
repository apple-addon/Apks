package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.ByteBuffer f201a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final A3.l.a f202e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f206d;

        static {
                A3.l$a r0 = new A3.l$a
                r1 = -1
                r0.<init>(r1, r1, r1)
                A3.l.a.f202e = r0
                return
        }

        public a(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f203a = r1
                r0.f204b = r2
                r0.f205c = r3
                boolean r1 = C3.d0.I(r3)
                if (r1 == 0) goto L15
                int r1 = C3.d0.s(r3)
                int r1 = r1 * r2
                goto L16
            L15:
                r1 = -1
            L16:
                r0.f206d = r1
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof A3.l.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                A3.l$a r5 = (A3.l.a) r5
                int r1 = r5.f203a
                int r3 = r4.f203a
                if (r3 != r1) goto L1f
                int r1 = r4.f204b
                int r3 = r5.f204b
                if (r1 != r3) goto L1f
                int r4 = r4.f205c
                int r5 = r5.f205c
                if (r4 != r5) goto L1f
                return r0
            L1f:
                return r2
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f203a
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r1 = r2.f204b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r2.f205c
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
                int r2 = java.util.Objects.hash(r2)
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AudioFormat[sampleRate="
                r0.<init>(r1)
                int r1 = r2.f203a
                r0.append(r1)
                java.lang.String r1 = ", channelCount="
                r0.append(r1)
                int r1 = r2.f204b
                r0.append(r1)
                java.lang.String r1 = ", encoding="
                r0.append(r1)
                int r2 = r2.f205c
                r1 = 93
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final A3.l.b f207b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f208a;

        static {
                A3.l$b r0 = new A3.l$b
                r1 = 0
                r0.<init>(r1)
                A3.l.b.f207b = r0
                return
        }

        public b(long r3) {
                r2 = this;
                r2.<init>()
                r0 = 0
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 < 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                F3.m.n(r0)
                r2.f208a = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends java.lang.Exception {
        public c(A3.l.a r2) {
                r1 = this;
                java.lang.String r0 = "Unhandled input format:"
                r1.<init>(r0, r2)
                return
        }

        public c(java.lang.String r2, A3.l.a r3) {
                r1 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r2)
                java.lang.String r2 = " "
                r0.append(r2)
                r0.append(r3)
                java.lang.String r2 = r0.toString()
                r1.<init>(r2)
                return
        }
    }

    static {
            r0 = 0
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocateDirect(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r0 = r0.order(r1)
            A3.l.f201a = r0
            return
    }

    A3.l.a a(A3.l.a r1) throws A3.l.c;

    default long b(long r1) {
            r0 = this;
            return r1
    }

    default void c(A3.l.b r1) {
            r0 = this;
            r0.flush()
            return
    }

    @java.lang.Deprecated
    default void flush() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "AudioProcessor must implement at least one #flush() overload."
            r1.<init>(r0)
            throw r1
    }

    java.nio.ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(java.nio.ByteBuffer r1);

    void reset();
}
