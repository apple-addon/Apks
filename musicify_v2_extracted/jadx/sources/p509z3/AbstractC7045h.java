package p509z3;

import C3.d0;
import Uf.E;
import androidx.media3.exoplayer.c;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.util.List;

/* JADX INFO: renamed from: z3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7045h implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M.d f86751a = new M.d();

    @Override // p509z3.F
    public final boolean B() {
        int iE;
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        if (currentTimeline.p()) {
            iE = -1;
        } else {
            int iZ = cVar.Z();
            cVar.M0();
            int i10 = cVar.f31691H;
            if (i10 == 1) {
                i10 = 0;
            }
            cVar.M0();
            iE = currentTimeline.e(iZ, i10, cVar.f31692I);
        }
        return iE != -1;
    }

    @Override // p509z3.F
    public final void I() {
        int iE;
        c cVar = (c) this;
        if (cVar.getCurrentTimeline().p() || cVar.isPlayingAd()) {
            g();
            return;
        }
        if (!B()) {
            if (l0() && i()) {
                m0(cVar.Z(), 9, C.TIME_UNSET, false);
                return;
            } else {
                g();
                return;
            }
        }
        M currentTimeline = cVar.getCurrentTimeline();
        if (currentTimeline.p()) {
            iE = -1;
        } else {
            int iZ = cVar.Z();
            cVar.M0();
            int i10 = cVar.f31691H;
            if (i10 == 1) {
                i10 = 0;
            }
            cVar.M0();
            iE = currentTimeline.e(iZ, i10, cVar.f31692I);
        }
        if (iE == -1) {
            g();
        } else if (iE == cVar.Z()) {
            m0(cVar.Z(), 9, C.TIME_UNSET, true);
        } else {
            m0(iE, 9, C.TIME_UNSET, false);
        }
    }

    @Override // p509z3.F
    public final long K() {
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        if (currentTimeline.p()) {
            return C.TIME_UNSET;
        }
        int iZ = cVar.Z();
        M.d dVar = this.f86751a;
        return currentTimeline.m(iZ, dVar, 0L).f86538g == C.TIME_UNSET ? C.TIME_UNSET : (d0.z(dVar.f86539h) - dVar.f86538g) - cVar.getContentPosition();
    }

    @Override // p509z3.F
    public final void P(C7059w c7059w, int i10) {
        ((c) this).s(i10, i10 + 1, E.E(c7059w));
    }

    @Override // p509z3.F
    public final void S(C7059w c7059w) {
        ((c) this).j0(E.E(c7059w));
    }

    @Override // p509z3.F
    public final void W(C7059w c7059w, long j10) {
        ((c) this).T(E.E(c7059w), 0, j10);
    }

    @Override // p509z3.F
    public final void a0(int i10, int i11) {
        if (i10 != i11) {
            ((c) this).b0(i10, i10 + 1, i11);
        }
    }

    @Override // p509z3.F
    public final C7059w c() {
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        if (currentTimeline.p()) {
            return null;
        }
        return currentTimeline.m(cVar.Z(), this.f86751a, 0L).f86534c;
    }

    @Override // p509z3.F
    public final void c0(List<C7059w> list) {
        ((c) this).V(Log.LOG_LEVEL_OFF, list);
    }

    public final boolean d() {
        int iK;
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        if (currentTimeline.p()) {
            iK = -1;
        } else {
            int iZ = cVar.Z();
            cVar.M0();
            int i10 = cVar.f31691H;
            if (i10 == 1) {
                i10 = 0;
            }
            cVar.M0();
            iK = currentTimeline.k(iZ, i10, cVar.f31692I);
        }
        return iK != -1;
    }

    @Override // p509z3.F
    public final boolean e() {
        return true;
    }

    @Override // p509z3.F
    public final int f() {
        return ((c) this).getCurrentTimeline().o();
    }

    public final void g() {
        ((c) this).M0();
    }

    @Override // p509z3.F
    public final void g0() {
        c cVar = (c) this;
        cVar.M0();
        n0(12, cVar.f31731l0);
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
        if (!h(16)) {
            return 0;
        }
        c cVar = (c) this;
        long bufferedPosition = cVar.getBufferedPosition();
        long duration = cVar.getDuration();
        if (bufferedPosition == C.TIME_UNSET || duration == C.TIME_UNSET) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return d0.j(d0.R(bufferedPosition, duration), 0, 100);
    }

    @Override // p509z3.F
    public final long getContentDuration() {
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        return currentTimeline.p() ? C.TIME_UNSET : d0.e0(currentTimeline.m(cVar.Z(), this.f86751a, 0L).f86544n);
    }

    @Override // p509z3.F
    public final boolean h(int i10) {
        c cVar = (c) this;
        cVar.M0();
        return cVar.f31700Q.a(i10);
    }

    @Override // p509z3.F
    public final void h0() {
        c cVar = (c) this;
        cVar.M0();
        n0(11, -cVar.f31730k0);
    }

    @Override // p509z3.F
    public final boolean i() {
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(cVar.Z(), this.f86751a, 0L).f86541j;
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
        c cVar = (c) this;
        return cVar.getPlaybackState() == 3 && cVar.getPlayWhenReady() && cVar.getPlaybackSuppressionReason() == 0;
    }

    @Override // p509z3.F
    public final void j(float f10) {
        c cVar = (c) this;
        cVar.b(new E(f10, cVar.getPlaybackParameters().f86455b));
    }

    @Override // p509z3.F
    public final boolean k() {
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(cVar.Z(), this.f86751a, 0L).f86540i;
    }

    @Override // p509z3.F
    public final void l() {
        ((c) this).v(0, Log.LOG_LEVEL_OFF);
    }

    @Override // p509z3.F
    public final boolean l0() {
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(cVar.Z(), this.f86751a, 0L).a();
    }

    public abstract void m0(int i10, int i11, long j10, boolean z10);

    @Override // p509z3.F
    public final void n() {
        o0(6);
    }

    public final void n0(int i10, long j10) {
        c cVar = (c) this;
        long currentPosition = cVar.getCurrentPosition() + j10;
        long duration = cVar.getDuration();
        if (duration != C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        m0(cVar.Z(), i10, Math.max(currentPosition, 0L), false);
    }

    public final void o0(int i10) {
        int iK;
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        if (currentTimeline.p()) {
            iK = -1;
        } else {
            int iZ = cVar.Z();
            cVar.M0();
            int i11 = cVar.f31691H;
            if (i11 == 1) {
                i11 = 0;
            }
            cVar.M0();
            iK = currentTimeline.k(iZ, i11, cVar.f31692I);
        }
        if (iK == -1) {
            g();
        } else if (iK == cVar.Z()) {
            m0(cVar.Z(), i10, C.TIME_UNSET, true);
        } else {
            m0(iK, i10, C.TIME_UNSET, false);
        }
    }

    @Override // p509z3.F
    public final void pause() {
        ((c) this).setPlayWhenReady(false);
    }

    @Override // p509z3.F
    public final void play() {
        ((c) this).setPlayWhenReady(true);
    }

    @Override // p509z3.F
    public final void r(C7059w c7059w) {
        ((c) this).j0(E.E(c7059w));
    }

    @Override // p509z3.F
    public final void seekTo(int i10, long j10) {
        m0(i10, 10, j10, false);
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition() {
        m0(((c) this).Z(), 4, C.TIME_UNSET, false);
    }

    @Override // p509z3.F
    public final void t(int i10) {
        ((c) this).v(i10, i10 + 1);
    }

    @Override // p509z3.F
    public final void w() {
        c cVar = (c) this;
        if (cVar.getCurrentTimeline().p() || cVar.isPlayingAd()) {
            g();
            return;
        }
        boolean zD = d();
        if (l0() && !k()) {
            if (zD) {
                o0(7);
                return;
            } else {
                g();
                return;
            }
        }
        if (zD) {
            long currentPosition = cVar.getCurrentPosition();
            cVar.M0();
            if (currentPosition <= cVar.f31733m0) {
                o0(7);
                return;
            }
        }
        m0(cVar.Z(), 7, 0L, false);
    }

    @Override // p509z3.F
    public final void y() {
        int iE;
        c cVar = (c) this;
        M currentTimeline = cVar.getCurrentTimeline();
        if (currentTimeline.p()) {
            iE = -1;
        } else {
            int iZ = cVar.Z();
            cVar.M0();
            int i10 = cVar.f31691H;
            if (i10 == 1) {
                i10 = 0;
            }
            cVar.M0();
            iE = currentTimeline.e(iZ, i10, cVar.f31692I);
        }
        if (iE == -1) {
            g();
        } else if (iE == cVar.Z()) {
            m0(cVar.Z(), 8, C.TIME_UNSET, true);
        } else {
            m0(iE, 8, C.TIME_UNSET, false);
        }
    }

    @Override // p509z3.F
    public final void seekTo(long j10) {
        m0(((c) this).Z(), 5, j10, false);
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition(int i10) {
        m0(i10, 10, C.TIME_UNSET, false);
    }
}
