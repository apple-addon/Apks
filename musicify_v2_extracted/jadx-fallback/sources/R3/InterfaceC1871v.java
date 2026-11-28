package R3;

/* JADX INFO: renamed from: R3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1871v {

    /* JADX INFO: renamed from: R3.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default void a(p450w4.e r1) {
                r0 = this;
                return
        }

        R3.InterfaceC1871v b(p509z3.C7059w r1);

        @java.lang.Deprecated
        default void c(boolean r1) {
                r0 = this;
                return
        }

        default void d() {
                r0 = this;
                return
        }

        default void e(int r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: R3.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f16825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f16828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f16829e;

        public b(java.lang.Object r3) {
                r2 = this;
                r0 = -1
                r2.<init>(r3, r0)
                return
        }

        public b(java.lang.Object r1, int r2, int r3, long r4, int r6) {
                r0 = this;
                r0.<init>()
                r0.f16825a = r1
                r0.f16826b = r2
                r0.f16827c = r3
                r0.f16828d = r4
                r0.f16829e = r6
                return
        }

        public b(java.lang.Object r8, long r9) {
                r7 = this;
                r3 = -1
                r6 = -1
                r2 = -1
                r0 = r7
                r1 = r8
                r4 = r9
                r0.<init>(r1, r2, r3, r4, r6)
                return
        }

        public b(java.lang.Object r8, long r9, int r11) {
                r7 = this;
                r2 = -1
                r3 = -1
                r0 = r7
                r1 = r8
                r4 = r9
                r6 = r11
                r0.<init>(r1, r2, r3, r4, r6)
                return
        }

        public final R3.InterfaceC1871v.b a(java.lang.Object r9) {
                r8 = this;
                java.lang.Object r0 = r8.f16825a
                boolean r0 = r0.equals(r9)
                if (r0 == 0) goto L9
                return r8
            L9:
                R3.v$b r1 = new R3.v$b
                long r5 = r8.f16828d
                int r7 = r8.f16829e
                int r3 = r8.f16826b
                int r4 = r8.f16827c
                r2 = r9
                r1.<init>(r2, r3, r4, r5, r7)
                return r1
        }

        public final boolean b() {
                r1 = this;
                int r1 = r1.f16826b
                r0 = -1
                if (r1 == r0) goto L7
                r1 = 1
                return r1
            L7:
                r1 = 0
                return r1
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof R3.InterfaceC1871v.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                R3.v$b r8 = (R3.InterfaceC1871v.b) r8
                java.lang.Object r1 = r8.f16825a
                java.lang.Object r3 = r7.f16825a
                boolean r1 = r3.equals(r1)
                if (r1 == 0) goto L31
                int r1 = r7.f16826b
                int r3 = r8.f16826b
                if (r1 != r3) goto L31
                int r1 = r7.f16827c
                int r3 = r8.f16827c
                if (r1 != r3) goto L31
                long r3 = r7.f16828d
                long r5 = r8.f16828d
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 != 0) goto L31
                int r7 = r7.f16829e
                int r8 = r8.f16829e
                if (r7 != r8) goto L31
                return r0
            L31:
                return r2
        }

        public final int hashCode() {
                r3 = this;
                java.lang.Object r0 = r3.f16825a
                int r0 = r0.hashCode()
                int r0 = r0 + 527
                int r0 = r0 * 31
                int r1 = r3.f16826b
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r3.f16827c
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.f16828d
                int r1 = (int) r1
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r3 = r3.f16829e
                int r0 = r0 + r3
                return r0
        }
    }

    /* JADX INFO: renamed from: R3.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(R3.AbstractC1851a r1, p509z3.M r2);
    }

    void a(R3.InterfaceC1871v.c r1);

    p509z3.C7059w b();

    void c(R3.InterfaceC1871v.c r1, F3.C r2, J3.R0 r3);

    void d(R3.InterfaceC1871v.c r1);

    void e(android.os.Handler r1, androidx.media3.exoplayer.drm.j r2);

    void f(androidx.media3.exoplayer.drm.j r1);

    default boolean g(p509z3.C7059w r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    R3.InterfaceC1870u h(R3.InterfaceC1871v.b r1, V3.b r2, long r3);

    default void i(p509z3.C7059w r1) {
            r0 = this;
            return
    }

    void j(R3.InterfaceC1870u r1);

    default boolean k() {
            r0 = this;
            r0 = 1
            return r0
    }

    default p509z3.M l() {
            r0 = this;
            r0 = 0
            return r0
    }

    void m(R3.InterfaceC1871v.c r1);

    void maybeThrowSourceInfoRefreshError() throws java.io.IOException;

    void n(R3.z r1);

    void o(android.os.Handler r1, R3.z r2);
}
