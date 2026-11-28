package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface j extends androidx.media3.exoplayer.i.b {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();

        void b();
    }

    default void d() {
            r0 = this;
            return
    }

    void disable();

    void f(p509z3.r[] r1, R3.J r2, long r3, long r5, R3.InterfaceC1871v.b r7) throws I3.C1290k;

    androidx.media3.exoplayer.a getCapabilities();

    I3.c0 getMediaClock();

    java.lang.String getName();

    long getReadingPositionUs();

    int getState();

    R3.J getStream();

    int getTrackType();

    void h(I3.w0 r1, p509z3.r[] r2, R3.J r3, boolean r4, boolean r5, long r6, long r8, R3.InterfaceC1871v.b r10) throws I3.C1290k;

    boolean hasReadStreamToEnd();

    default boolean i(long r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    default long j(long r1, long r3) {
            r0 = this;
            int r1 = r0.getState()
            r2 = 1
            if (r1 != r2) goto L17
            boolean r1 = r0.isReady()
            if (r1 != 0) goto L13
            boolean r0 = r0.isEnded()
            if (r0 == 0) goto L17
        L13:
            r0 = 1000000(0xf4240, double:4.940656E-318)
            return r0
        L17:
            r0 = 10000(0x2710, double:4.9407E-320)
            return r0
    }

    void k(long r1, boolean r3) throws I3.C1290k;

    default void l(float r1, float r2) throws I3.C1290k {
            r0 = this;
            return
    }

    void m(int r1, J3.R0 r2, C3.Q r3);

    void maybeThrowStreamError() throws java.io.IOException;

    void n(p509z3.M r1);

    default void release() {
            r0 = this;
            return
    }

    void render(long r1, long r3) throws I3.C1290k;

    void reset();

    void setCurrentStreamFinal();

    void start() throws I3.C1290k;

    void stop();
}
