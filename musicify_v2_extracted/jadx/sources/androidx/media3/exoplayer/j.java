package androidx.media3.exoplayer;

import C3.Q;
import I3.C1290k;
import I3.c0;
import I3.w0;
import J3.R0;
import R3.InterfaceC1871v;
import R3.J;
import java.io.IOException;
import p509z3.M;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface j extends i.b {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();

        void b();
    }

    void disable();

    void f(r[] rVarArr, J j10, long j11, long j12, InterfaceC1871v.b bVar) throws C1290k;

    androidx.media3.exoplayer.a getCapabilities();

    c0 getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    J getStream();

    int getTrackType();

    void h(w0 w0Var, r[] rVarArr, J j10, boolean z10, boolean z11, long j11, long j12, InterfaceC1871v.b bVar) throws C1290k;

    boolean hasReadStreamToEnd();

    default boolean i(long j10) {
        return false;
    }

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    default long j(long j10, long j11) {
        if (getState() == 1) {
            return (isReady() || isEnded()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    void k(long j10, boolean z10) throws C1290k;

    void m(int i10, R0 r10, Q q2);

    void maybeThrowStreamError() throws IOException;

    void n(M m10);

    void render(long j10, long j11) throws C1290k;

    void reset();

    void setCurrentStreamFinal();

    void start() throws C1290k;

    void stop();

    default void d() {
    }

    default void release() {
    }

    default void l(float f10, float f11) throws C1290k {
    }
}
