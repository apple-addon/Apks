package androidx.media3.exoplayer;

import C3.C1005x;
import J3.R0;
import R3.InterfaceC1871v;
import U3.q;
import p509z3.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R0 f31978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final M f31979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC1871v.b f31980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f31981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f31982e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31983f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f31984g;

        public a(R0 r10, M m10, InterfaceC1871v.b bVar, long j10, long j11, float f10, boolean z10, long j12) {
            this.f31978a = r10;
            this.f31979b = m10;
            this.f31980c = bVar;
            this.f31981d = j11;
            this.f31982e = f10;
            this.f31983f = z10;
            this.f31984g = j12;
        }
    }

    default boolean a(a aVar) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    default void b(R0 r10) {
        throw new IllegalStateException("onPrepared not implemented");
    }

    default void c(R0 r10) {
        throw new IllegalStateException("onStopped not implemented");
    }

    default void d(R0 r10) {
        throw new IllegalStateException("onReleased not implemented");
    }

    default boolean e(a aVar) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    b.a f(R0 r10);

    default boolean g() {
        C1005x.g("shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    default long getBackBufferDurationUs() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    default void h(a aVar, q[] qVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default boolean retainBackBufferFromKeyframe() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }
}
