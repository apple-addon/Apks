package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J3.R0 f31978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.M f31979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final R3.InterfaceC1871v.b f31980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f31981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f31982e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31983f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f31984g;

        public a(J3.R0 r1, p509z3.M r2, R3.InterfaceC1871v.b r3, long r4, long r6, float r8, boolean r9, long r10) {
                r0 = this;
                r0.<init>()
                r0.f31978a = r1
                r0.f31979b = r2
                r0.f31980c = r3
                r0.f31981d = r6
                r0.f31982e = r8
                r0.f31983f = r9
                r0.f31984g = r10
                return
        }
    }

    default boolean a(androidx.media3.exoplayer.e.a r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "shouldStartPlayback not implemented"
            r0.<init>(r1)
            throw r0
    }

    default void b(J3.R0 r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "onPrepared not implemented"
            r0.<init>(r1)
            throw r0
    }

    default void c(J3.R0 r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "onStopped not implemented"
            r0.<init>(r1)
            throw r0
    }

    default void d(J3.R0 r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "onReleased not implemented"
            r0.<init>(r1)
            throw r0
    }

    default boolean e(androidx.media3.exoplayer.e.a r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "shouldContinueLoading not implemented"
            r0.<init>(r1)
            throw r0
    }

    androidx.media3.exoplayer.b.a f(J3.R0 r1);

    default boolean g() {
            r0 = this;
            java.lang.String r0 = "shouldContinuePreloading needs to be implemented when playlist preloading is enabled"
            C3.C1005x.g(r0)
            r0 = 0
            return r0
    }

    default long getBackBufferDurationUs() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "getBackBufferDurationUs not implemented"
            r1.<init>(r0)
            throw r1
    }

    default void h(androidx.media3.exoplayer.e.a r1, U3.q[] r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "onTracksSelected not implemented"
            r0.<init>(r1)
            throw r0
    }

    default boolean retainBackBufferFromKeyframe() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "retainBackBufferFromKeyframe not implemented"
            r1.<init>(r0)
            throw r1
    }
}
