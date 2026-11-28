package p360R3;

import java.io.IOException;
import p174I3.C2180A0;
import p422U3.InterfaceC6600q;

/* JADX INFO: renamed from: R3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4998u extends InterfaceC4967K {

    /* JADX INFO: renamed from: R3.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC4967K.a<InterfaceC4998u> {
        /* JADX INFO: renamed from: b */
        void mo7197b(InterfaceC4998u interfaceC4998u);
    }

    /* JADX INFO: renamed from: d */
    void mo5354d(a aVar, long j10);

    void discardBuffer(long j10, boolean z10);

    /* JADX INFO: renamed from: g */
    long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10);

    C4975T getTrackGroups();

    /* JADX INFO: renamed from: i */
    long mo5357i(long j10, C2180A0 c2180a0);

    void maybeThrowPrepareError() throws IOException;

    long readDiscontinuity();

    long seekToUs(long j10);

    /* JADX INFO: renamed from: h */
    default void mo5356h() {
    }
}
