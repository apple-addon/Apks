package R3;

import I3.A0;
import java.io.IOException;

/* JADX INFO: renamed from: R3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1870u extends K {

    /* JADX INFO: renamed from: R3.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends K.a<InterfaceC1870u> {
        void b(InterfaceC1870u interfaceC1870u);
    }

    void d(a aVar, long j10);

    void discardBuffer(long j10, boolean z10);

    long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10);

    T getTrackGroups();

    long i(long j10, A0 a10);

    void maybeThrowPrepareError() throws IOException;

    long readDiscontinuity();

    long seekToUs(long j10);

    default void h() {
    }
}
