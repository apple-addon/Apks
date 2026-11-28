package R3;

/* JADX INFO: renamed from: R3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1870u extends R3.K {

    /* JADX INFO: renamed from: R3.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends R3.K.a<R3.InterfaceC1870u> {
        void b(R3.InterfaceC1870u r1);
    }

    void d(R3.InterfaceC1870u.a r1, long r2);

    void discardBuffer(long r1, boolean r3);

    long g(U3.q[] r1, boolean[] r2, R3.J[] r3, boolean[] r4, long r5);

    R3.T getTrackGroups();

    default void h() {
            r0 = this;
            return
    }

    long i(long r1, I3.A0 r3);

    void maybeThrowPrepareError() throws java.io.IOException;

    long readDiscontinuity();

    long seekToUs(long r1);
}
