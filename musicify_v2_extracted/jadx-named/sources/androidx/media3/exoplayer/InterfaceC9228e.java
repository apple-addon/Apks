package androidx.media3.exoplayer;

import p047C3.C0550x;
import p195J3.C2478R0;
import p360R3.InterfaceC4999v;
import p422U3.InterfaceC6600q;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: androidx.media3.exoplayer.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9228e {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C2478R0 f32454a;

        /* JADX INFO: renamed from: b */
        public final AbstractC25712M f32455b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC4999v.b f32456c;

        /* JADX INFO: renamed from: d */
        public final long f32457d;

        /* JADX INFO: renamed from: e */
        public final float f32458e;

        /* JADX INFO: renamed from: f */
        public final boolean f32459f;

        /* JADX INFO: renamed from: g */
        public final long f32460g;

        public a(C2478R0 c2478r0, AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar, long j10, long j11, float f10, boolean z10, long j12) {
            this.f32454a = c2478r0;
            this.f32455b = abstractC25712M;
            this.f32456c = bVar;
            this.f32457d = j11;
            this.f32458e = f10;
            this.f32459f = z10;
            this.f32460g = j12;
        }
    }

    /* JADX INFO: renamed from: a */
    default boolean mo12839a(a aVar) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    /* JADX INFO: renamed from: b */
    default void mo12840b(C2478R0 c2478r0) {
        throw new IllegalStateException("onPrepared not implemented");
    }

    /* JADX INFO: renamed from: c */
    default void mo12841c(C2478R0 c2478r0) {
        throw new IllegalStateException("onStopped not implemented");
    }

    /* JADX INFO: renamed from: d */
    default void mo12842d(C2478R0 c2478r0) {
        throw new IllegalStateException("onReleased not implemented");
    }

    /* JADX INFO: renamed from: e */
    default boolean mo12843e(a aVar) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    /* JADX INFO: renamed from: f */
    C9199b.a mo12844f(C2478R0 c2478r0);

    /* JADX INFO: renamed from: g */
    default boolean mo12845g() {
        C0550x.m1062g("shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    default long getBackBufferDurationUs() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    /* JADX INFO: renamed from: h */
    default void mo12846h(a aVar, InterfaceC6600q[] interfaceC6600qArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default boolean retainBackBufferFromKeyframe() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }
}
