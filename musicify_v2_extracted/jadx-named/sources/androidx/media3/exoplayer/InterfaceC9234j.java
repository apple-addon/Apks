package androidx.media3.exoplayer;

import java.io.IOException;
import p047C3.C0503Q;
import p174I3.C2226k;
import p174I3.C2251w0;
import p174I3.InterfaceC2211c0;
import p195J3.C2478R0;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC4999v;
import p987z3.AbstractC25712M;
import p987z3.C25739r;

/* JADX INFO: renamed from: androidx.media3.exoplayer.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9234j extends C9232i.b {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12956a();

        /* JADX INFO: renamed from: b */
        void mo12957b();
    }

    void disable();

    /* JADX INFO: renamed from: f */
    void mo12831f(C25739r[] c25739rArr, InterfaceC4966J interfaceC4966J, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k;

    AbstractC9198a getCapabilities();

    InterfaceC2211c0 getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    InterfaceC4966J getStream();

    int getTrackType();

    /* JADX INFO: renamed from: h */
    void mo12832h(C2251w0 c2251w0, C25739r[] c25739rArr, InterfaceC4966J interfaceC4966J, boolean z10, boolean z11, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k;

    boolean hasReadStreamToEnd();

    /* JADX INFO: renamed from: i */
    default boolean mo10159i(long j10) {
        return false;
    }

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    /* JADX INFO: renamed from: j */
    default long mo6628j(long j10, long j11) {
        if (getState() == 1) {
            return (isReady() || isEnded()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    /* JADX INFO: renamed from: k */
    void mo12833k(long j10, boolean z10) throws C2226k;

    /* JADX INFO: renamed from: m */
    void mo12834m(int i10, C2478R0 c2478r0, C0503Q c0503q);

    void maybeThrowStreamError() throws IOException;

    /* JADX INFO: renamed from: n */
    void mo12835n(AbstractC25712M abstractC25712M);

    void render(long j10, long j11) throws C2226k;

    void reset();

    void setCurrentStreamFinal();

    void start() throws C2226k;

    void stop();

    /* JADX INFO: renamed from: d */
    default void mo10158d() {
    }

    default void release() {
    }

    /* JADX INFO: renamed from: l */
    default void mo6630l(float f10, float f11) throws C2226k {
    }
}
