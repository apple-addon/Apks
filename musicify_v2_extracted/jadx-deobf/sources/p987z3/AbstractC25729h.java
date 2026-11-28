package p987z3;

import androidx.media3.exoplayer.C9200c;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import p047C3.C0519d0;
import p434Uf.AbstractC6765E;

/* JADX INFO: renamed from: z3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25729h implements InterfaceC25705F {

    /* JADX INFO: renamed from: a */
    public final AbstractC25712M.d f88680a = new AbstractC25712M.d();

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: B */
    public final boolean mo4071B() {
        int iMo3566e;
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            iMo3566e = -1;
        } else {
            int iMo4095Z = c9200c.mo4095Z();
            c9200c.m12864M0();
            int i10 = c9200c.f32160H;
            if (i10 == 1) {
                i10 = 0;
            }
            c9200c.m12864M0();
            iMo3566e = currentTimeline.mo3566e(iMo4095Z, i10, c9200c.f32161I);
        }
        return iMo3566e != -1;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: I */
    public final void mo4078I() {
        int iMo3566e;
        C9200c c9200c = (C9200c) this;
        if (c9200c.getCurrentTimeline().m32091p() || c9200c.isPlayingAd()) {
            m32133g();
            return;
        }
        if (!mo4071B()) {
            if (mo4119l0() && mo4112i()) {
                mo12865m0(c9200c.mo4095Z(), 9, C16311C.TIME_UNSET, false);
                return;
            } else {
                m32133g();
                return;
            }
        }
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            iMo3566e = -1;
        } else {
            int iMo4095Z = c9200c.mo4095Z();
            c9200c.m12864M0();
            int i10 = c9200c.f32160H;
            if (i10 == 1) {
                i10 = 0;
            }
            c9200c.m12864M0();
            iMo3566e = currentTimeline.mo3566e(iMo4095Z, i10, c9200c.f32161I);
        }
        if (iMo3566e == -1) {
            m32133g();
        } else if (iMo3566e == c9200c.mo4095Z()) {
            mo12865m0(c9200c.mo4095Z(), 9, C16311C.TIME_UNSET, true);
        } else {
            mo12865m0(iMo3566e, 9, C16311C.TIME_UNSET, false);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: K */
    public final long mo4080K() {
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            return C16311C.TIME_UNSET;
        }
        int iMo4095Z = c9200c.mo4095Z();
        AbstractC25712M.d dVar = this.f88680a;
        return currentTimeline.mo3571m(iMo4095Z, dVar, 0L).f88459g == C16311C.TIME_UNSET ? C16311C.TIME_UNSET : (C0519d0.m1012z(dVar.f88460h) - dVar.f88459g) - c9200c.getContentPosition();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: P */
    public final void mo4085P(C25744w c25744w, int i10) {
        ((C9200c) this).mo4131s(i10, i10 + 1, AbstractC6765E.m9119E(c25744w));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: S */
    public final void mo4088S(C25744w c25744w) {
        ((C9200c) this).mo4115j0(AbstractC6765E.m9119E(c25744w));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: W */
    public final void mo4092W(C25744w c25744w, long j10) {
        ((C9200c) this).mo4089T(AbstractC6765E.m9119E(c25744w), 0, j10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a0 */
    public final void mo4097a0(int i10, int i11) {
        if (i10 != i11) {
            ((C9200c) this).mo4099b0(i10, i10 + 1, i11);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c */
    public final C25744w mo4100c() {
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            return null;
        }
        return currentTimeline.mo3571m(c9200c.mo4095Z(), this.f88680a, 0L).f88455c;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c0 */
    public final void mo4101c0(List<C25744w> list) {
        ((C9200c) this).mo4091V(Log.LOG_LEVEL_OFF, list);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m32132d() {
        int iMo3569k;
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            iMo3569k = -1;
        } else {
            int iMo4095Z = c9200c.mo4095Z();
            c9200c.m12864M0();
            int i10 = c9200c.f32160H;
            if (i10 == 1) {
                i10 = 0;
            }
            c9200c.m12864M0();
            iMo3569k = currentTimeline.mo3569k(iMo4095Z, i10, c9200c.f32161I);
        }
        return iMo3569k != -1;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: e */
    public final boolean mo4104e() {
        return true;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f */
    public final int mo4106f() {
        return ((C9200c) this).getCurrentTimeline().mo3618o();
    }

    /* JADX INFO: renamed from: g */
    public final void m32133g() {
        ((C9200c) this).m12864M0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: g0 */
    public final void mo4109g0() {
        C9200c c9200c = (C9200c) this;
        c9200c.m12864M0();
        m32134n0(12, c9200c.f32201l0);
    }

    @Override // p987z3.InterfaceC25705F
    public final int getBufferedPercentage() {
        if (!mo4110h(16)) {
            return 0;
        }
        C9200c c9200c = (C9200c) this;
        long bufferedPosition = c9200c.getBufferedPosition();
        long duration = c9200c.getDuration();
        if (bufferedPosition == C16311C.TIME_UNSET || duration == C16311C.TIME_UNSET) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return C0519d0.m996j(C0519d0.m973R(bufferedPosition, duration), 0, 100);
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentDuration() {
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        return currentTimeline.m32091p() ? C16311C.TIME_UNSET : C0519d0.m991e0(currentTimeline.mo3571m(c9200c.mo4095Z(), this.f88680a, 0L).f88466n);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h */
    public final boolean mo4110h(int i10) {
        C9200c c9200c = (C9200c) this;
        c9200c.m12864M0();
        return c9200c.f32169Q.m32077a(i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h0 */
    public final void mo4111h0() {
        C9200c c9200c = (C9200c) this;
        c9200c.m12864M0();
        m32134n0(11, -c9200c.f32199k0);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i */
    public final boolean mo4112i() {
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        return !currentTimeline.m32091p() && currentTimeline.mo3571m(c9200c.mo4095Z(), this.f88680a, 0L).f88462j;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlaying() {
        C9200c c9200c = (C9200c) this;
        return c9200c.getPlaybackState() == 3 && c9200c.getPlayWhenReady() && c9200c.getPlaybackSuppressionReason() == 0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j */
    public final void mo4114j(float f10) {
        C9200c c9200c = (C9200c) this;
        c9200c.mo4098b(new C25704E(f10, c9200c.getPlaybackParameters().f88373b));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k */
    public final boolean mo4116k() {
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        return !currentTimeline.m32091p() && currentTimeline.mo3571m(c9200c.mo4095Z(), this.f88680a, 0L).f88461i;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l */
    public final void mo4118l() {
        ((C9200c) this).mo4134v(0, Log.LOG_LEVEL_OFF);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l0 */
    public final boolean mo4119l0() {
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        return !currentTimeline.m32091p() && currentTimeline.mo3571m(c9200c.mo4095Z(), this.f88680a, 0L).m32101a();
    }

    /* JADX INFO: renamed from: m0 */
    public abstract void mo12865m0(int i10, int i11, long j10, boolean z10);

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: n */
    public final void mo4122n() {
        m32135o0(6);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m32134n0(int i10, long j10) {
        C9200c c9200c = (C9200c) this;
        long currentPosition = c9200c.getCurrentPosition() + j10;
        long duration = c9200c.getDuration();
        if (duration != C16311C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        mo12865m0(c9200c.mo4095Z(), i10, Math.max(currentPosition, 0L), false);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m32135o0(int i10) {
        int iMo3569k;
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            iMo3569k = -1;
        } else {
            int iMo4095Z = c9200c.mo4095Z();
            c9200c.m12864M0();
            int i11 = c9200c.f32160H;
            if (i11 == 1) {
                i11 = 0;
            }
            c9200c.m12864M0();
            iMo3569k = currentTimeline.mo3569k(iMo4095Z, i11, c9200c.f32161I);
        }
        if (iMo3569k == -1) {
            m32133g();
        } else if (iMo3569k == c9200c.mo4095Z()) {
            mo12865m0(c9200c.mo4095Z(), i10, C16311C.TIME_UNSET, true);
        } else {
            mo12865m0(iMo3569k, i10, C16311C.TIME_UNSET, false);
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void pause() {
        ((C9200c) this).setPlayWhenReady(false);
    }

    @Override // p987z3.InterfaceC25705F
    public final void play() {
        ((C9200c) this).setPlayWhenReady(true);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: r */
    public final void mo4129r(C25744w c25744w) {
        ((C9200c) this).mo4115j0(AbstractC6765E.m9119E(c25744w));
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekTo(int i10, long j10) {
        mo12865m0(i10, 10, j10, false);
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekToDefaultPosition() {
        mo12865m0(((C9200c) this).mo4095Z(), 4, C16311C.TIME_UNSET, false);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: t */
    public final void mo4132t(int i10) {
        ((C9200c) this).mo4134v(i10, i10 + 1);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: w */
    public final void mo4135w() {
        C9200c c9200c = (C9200c) this;
        if (c9200c.getCurrentTimeline().m32091p() || c9200c.isPlayingAd()) {
            m32133g();
            return;
        }
        boolean zM32132d = m32132d();
        if (mo4119l0() && !mo4116k()) {
            if (zM32132d) {
                m32135o0(7);
                return;
            } else {
                m32133g();
                return;
            }
        }
        if (zM32132d) {
            long currentPosition = c9200c.getCurrentPosition();
            c9200c.m12864M0();
            if (currentPosition <= c9200c.f32203m0) {
                m32135o0(7);
                return;
            }
        }
        mo12865m0(c9200c.mo4095Z(), 7, 0L, false);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: y */
    public final void mo4137y() {
        int iMo3566e;
        C9200c c9200c = (C9200c) this;
        AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            iMo3566e = -1;
        } else {
            int iMo4095Z = c9200c.mo4095Z();
            c9200c.m12864M0();
            int i10 = c9200c.f32160H;
            if (i10 == 1) {
                i10 = 0;
            }
            c9200c.m12864M0();
            iMo3566e = currentTimeline.mo3566e(iMo4095Z, i10, c9200c.f32161I);
        }
        if (iMo3566e == -1) {
            m32133g();
        } else if (iMo3566e == c9200c.mo4095Z()) {
            mo12865m0(c9200c.mo4095Z(), 8, C16311C.TIME_UNSET, true);
        } else {
            mo12865m0(iMo3566e, 8, C16311C.TIME_UNSET, false);
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekTo(long j10) {
        mo12865m0(((C9200c) this).mo4095Z(), 5, j10, false);
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekToDefaultPosition(int i10) {
        mo12865m0(i10, 10, C16311C.TIME_UNSET, false);
    }
}
