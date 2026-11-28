package p196J4;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import p025B3.C0231c;
import p047C3.C0519d0;
import p112F3.C1255m;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25722a;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25740s;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.n4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2751n4 extends C25740s {

    /* JADX INFO: renamed from: J4.n4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25712M {

        /* JADX INFO: renamed from: j */
        public static final Object f8939j = new Object();

        /* JADX INFO: renamed from: e */
        public final C25744w f8940e;

        /* JADX INFO: renamed from: f */
        public final boolean f8941f;

        /* JADX INFO: renamed from: g */
        public final boolean f8942g;

        /* JADX INFO: renamed from: h */
        public final C25744w.f f8943h;

        /* JADX INFO: renamed from: i */
        public final long f8944i;

        public a(C2751n4 c2751n4) {
            this.f8940e = c2751n4.mo4100c();
            this.f8941f = c2751n4.mo4116k();
            this.f8942g = c2751n4.mo4112i();
            this.f8943h = c2751n4.mo4119l0() ? C25744w.f.f88998f : null;
            this.f8944i = C0519d0.m969N(c2751n4.getContentDuration());
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: b */
        public final int mo3564b(Object obj) {
            return f8939j.equals(obj) ? 0 : -1;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: f */
        public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
            Object obj = f8939j;
            bVar.getClass();
            bVar.m32100i(obj, obj, 0, this.f8944i, 0L, C25722a.f88621f, false);
            bVar.f88429f = false;
            return bVar;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: h */
        public final int mo3617h() {
            return 1;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: l */
        public final Object mo3570l(int i10) {
            return f8939j;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: m */
        public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
            dVar.m32102b(f8939j, this.f8940e, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, C16311C.TIME_UNSET, this.f8941f, this.f8942g, this.f8943h, 0L, this.f8944i, 0, 0, 0L);
            dVar.f88464l = false;
            return dVar;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: o */
        public final int mo3618o() {
            return 1;
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: A */
    public final C25716Q mo4070A() {
        m4529q0();
        return this.f88906a.mo4070A();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: B */
    public final boolean mo4071B() {
        m4529q0();
        return this.f88906a.mo4071B();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: C */
    public final C0231c mo4072C() {
        m4529q0();
        return super.mo4072C();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: D */
    public final void mo4073D(boolean z10) {
        m4529q0();
        super.mo4073D(z10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: E */
    public final void mo4074E(C25746y c25746y) {
        m4529q0();
        super.mo4074E(c25746y);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: F */
    public final void mo4075F() {
        m4529q0();
        super.mo4075F();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: G */
    public final void mo4076G() {
        m4529q0();
        super.mo4076G();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: H */
    public final C25715P mo4077H() {
        m4529q0();
        return super.mo4077H();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: I */
    public final void mo4078I() {
        m4529q0();
        super.mo4078I();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: J */
    public final int mo4079J() {
        m4529q0();
        return this.f88906a.mo4079J();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: K */
    public final long mo4080K() {
        m4529q0();
        return this.f88906a.mo4080K();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: L */
    public final InterfaceC25705F.a mo4081L() {
        m4529q0();
        return this.f88906a.mo4081L();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: M */
    public final void mo4082M(C25715P c25715p) {
        m4529q0();
        super.mo4082M(c25715p);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: N */
    public final long mo4083N() {
        m4529q0();
        return this.f88906a.mo4083N();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: O */
    public final C25721W mo4084O() {
        m4529q0();
        return this.f88906a.mo4084O();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: P */
    public final void mo4085P(C25744w c25744w, int i10) {
        m4529q0();
        super.mo4085P(c25744w, i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Q */
    public final C25736o mo4086Q() {
        m4529q0();
        return this.f88906a.mo4086Q();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: R */
    public final void mo4087R(int i10, int i11) {
        m4529q0();
        super.mo4087R(i10, i11);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: S */
    public final void mo4088S(C25744w c25744w) {
        m4529q0();
        super.mo4088S(c25744w);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: T */
    public final void mo4089T(List<C25744w> list, int i10, long j10) {
        m4529q0();
        this.f88906a.mo4089T(list, i10, j10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: U */
    public final long mo4090U() {
        m4529q0();
        return this.f88906a.mo4090U();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: V */
    public final void mo4091V(int i10, List<C25744w> list) {
        m4529q0();
        this.f88906a.mo4091V(i10, list);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: W */
    public final void mo4092W(C25744w c25744w, long j10) {
        m4529q0();
        super.mo4092W(c25744w, j10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: X */
    public final C25746y mo4093X() {
        m4529q0();
        return this.f88906a.mo4093X();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Y */
    public final void mo4094Y(InterfaceC25705F.c cVar) {
        m4529q0();
        synchronized (this.f88907b) {
            try {
                C25740s.a aVar = this.f88907b.get(cVar);
                if (aVar == null) {
                    aVar = new C25740s.a(this, cVar);
                }
                this.f88906a.mo4094Y(aVar);
                this.f88907b.put(cVar, aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Z */
    public final int mo4095Z() {
        m4529q0();
        return this.f88906a.mo4095Z();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a */
    public final C25703D mo4096a() {
        m4529q0();
        return this.f88906a.mo4096a();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a0 */
    public final void mo4097a0(int i10, int i11) {
        m4529q0();
        super.mo4097a0(i10, i11);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b */
    public final void mo4098b(C25704E c25704e) {
        m4529q0();
        this.f88906a.mo4098b(c25704e);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b0 */
    public final void mo4099b0(int i10, int i11, int i12) {
        m4529q0();
        this.f88906a.mo4099b0(i10, i11, i12);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c */
    public final C25744w mo4100c() {
        m4529q0();
        return this.f88906a.mo4100c();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c0 */
    public final void mo4101c0(List<C25744w> list) {
        m4529q0();
        super.mo4101c0(list);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC25705F.d m4523d() {
        boolean zMo4110h = mo4110h(16);
        boolean zMo4110h2 = mo4110h(17);
        int iMo4095Z = zMo4110h2 ? mo4095Z() : 0;
        C1255m.m2211y(iMo4095Z >= 0);
        int currentPeriodIndex = zMo4110h2 ? getCurrentPeriodIndex() : 0;
        C1255m.m2211y(currentPeriodIndex >= 0);
        if (zMo4110h2) {
            AbstractC25712M currentTimeline = getCurrentTimeline();
            if (!currentTimeline.m32091p()) {
                C1255m.m2211y(iMo4095Z < currentTimeline.mo3618o());
                AbstractC25712M.d dVarMo3571m = currentTimeline.mo3571m(iMo4095Z, new AbstractC25712M.d(), 0L);
                C1255m.m2211y(currentPeriodIndex == C0519d0.m996j(currentPeriodIndex, dVarMo3571m.f88467o, dVarMo3571m.f88468p));
            }
        }
        long contentPosition = 0;
        C25744w c25744wMo4100c = zMo4110h ? mo4100c() : null;
        long currentPosition = zMo4110h ? getCurrentPosition() : 0L;
        if (zMo4110h) {
            contentPosition = getContentPosition();
        }
        return new InterfaceC25705F.d(null, iMo4095Z, c25744wMo4100c, null, currentPeriodIndex, currentPosition, contentPosition, zMo4110h ? getCurrentAdGroupIndex() : -1, zMo4110h ? getCurrentAdIndexInAdGroup() : -1);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: d0 */
    public final boolean mo4103d0() {
        m4529q0();
        return super.mo4103d0();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: e0 */
    public final void mo4105e0(int i10) {
        m4529q0();
        super.mo4105e0(i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f */
    public final int mo4106f() {
        m4529q0();
        return this.f88906a.mo4106f();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f0 */
    public final void mo4107f0(BinderC2721i4.g gVar) {
        m4529q0();
        super.mo4107f0(gVar);
    }

    /* JADX INFO: renamed from: g */
    public final C2793u4 m4524g() {
        boolean zMo4110h = mo4110h(16);
        InterfaceC25705F.d dVarM4523d = m4523d();
        boolean z10 = zMo4110h && isPlayingAd();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long contentDuration = C16311C.TIME_UNSET;
        long duration = zMo4110h ? getDuration() : -9223372036854775807L;
        long bufferedPosition = zMo4110h ? getBufferedPosition() : 0L;
        int bufferedPercentage = zMo4110h ? getBufferedPercentage() : 0;
        long totalBufferedDuration = zMo4110h ? getTotalBufferedDuration() : 0L;
        long jMo4080K = zMo4110h ? mo4080K() : -9223372036854775807L;
        if (zMo4110h) {
            contentDuration = getContentDuration();
        }
        return new C2793u4(dVarM4523d, z10, jElapsedRealtime, duration, bufferedPosition, bufferedPercentage, totalBufferedDuration, jMo4080K, contentDuration, zMo4110h ? getContentBufferedPosition() : 0L);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: g0 */
    public final void mo4109g0() {
        m4529q0();
        super.mo4109g0();
    }

    @Override // p987z3.InterfaceC25705F
    public final C25727f getAudioAttributes() {
        m4529q0();
        return this.f88906a.getAudioAttributes();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getBufferedPercentage() {
        m4529q0();
        return this.f88906a.getBufferedPercentage();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getBufferedPosition() {
        m4529q0();
        return this.f88906a.getBufferedPosition();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentBufferedPosition() {
        m4529q0();
        return this.f88906a.getContentBufferedPosition();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentDuration() {
        m4529q0();
        return this.f88906a.getContentDuration();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentPosition() {
        m4529q0();
        return this.f88906a.getContentPosition();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdGroupIndex() {
        m4529q0();
        return this.f88906a.getCurrentAdGroupIndex();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdIndexInAdGroup() {
        m4529q0();
        return this.f88906a.getCurrentAdIndexInAdGroup();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentPeriodIndex() {
        m4529q0();
        return this.f88906a.getCurrentPeriodIndex();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getCurrentPosition() {
        m4529q0();
        return this.f88906a.getCurrentPosition();
    }

    @Override // p987z3.InterfaceC25705F
    public final AbstractC25712M getCurrentTimeline() {
        m4529q0();
        return this.f88906a.getCurrentTimeline();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getDuration() {
        m4529q0();
        return this.f88906a.getDuration();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getPlayWhenReady() {
        m4529q0();
        return this.f88906a.getPlayWhenReady();
    }

    @Override // p987z3.InterfaceC25705F
    public final C25704E getPlaybackParameters() {
        m4529q0();
        return this.f88906a.getPlaybackParameters();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackState() {
        m4529q0();
        return this.f88906a.getPlaybackState();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackSuppressionReason() {
        m4529q0();
        return this.f88906a.getPlaybackSuppressionReason();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getRepeatMode() {
        m4529q0();
        return this.f88906a.getRepeatMode();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getShuffleModeEnabled() {
        m4529q0();
        return this.f88906a.getShuffleModeEnabled();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getTotalBufferedDuration() {
        m4529q0();
        return this.f88906a.getTotalBufferedDuration();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final float getVolume() {
        m4529q0();
        return super.getVolume();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h */
    public final boolean mo4110h(int i10) {
        m4529q0();
        return this.f88906a.mo4110h(i10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h0 */
    public final void mo4111h0() {
        m4529q0();
        super.mo4111h0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i */
    public final boolean mo4112i() {
        m4529q0();
        return this.f88906a.mo4112i();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i0 */
    public final C25746y mo4113i0() {
        m4529q0();
        return this.f88906a.mo4113i0();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isLoading() {
        m4529q0();
        return this.f88906a.isLoading();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlaying() {
        m4529q0();
        return this.f88906a.isPlaying();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlayingAd() {
        m4529q0();
        return this.f88906a.isPlayingAd();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j */
    public final void mo4114j(float f10) {
        m4529q0();
        super.mo4114j(f10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j0 */
    public final void mo4115j0(List list) {
        m4529q0();
        this.f88906a.mo4115j0(list);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k */
    public final boolean mo4116k() {
        m4529q0();
        return this.f88906a.mo4116k();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k0 */
    public final long mo4117k0() {
        m4529q0();
        return this.f88906a.mo4117k0();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l */
    public final void mo4118l() {
        m4529q0();
        super.mo4118l();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l0 */
    public final boolean mo4119l0() {
        m4529q0();
        return this.f88906a.mo4119l0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: m */
    public final void mo4120m(InterfaceC25705F.c cVar) {
        m4529q0();
        synchronized (this.f88907b) {
            C25740s.a aVarRemove = this.f88907b.remove(cVar);
            InterfaceC25705F interfaceC25705F = this.f88906a;
            if (aVarRemove != null) {
                cVar = aVarRemove;
            }
            interfaceC25705F.mo4120m(cVar);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final C25744w m4525m0() {
        if (mo4110h(16)) {
            return mo4100c();
        }
        return null;
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: n */
    public final void mo4122n() {
        m4529q0();
        super.mo4122n();
    }

    /* JADX INFO: renamed from: n0 */
    public final AbstractC25712M m4526n0() {
        if (mo4110h(17)) {
            return getCurrentTimeline();
        }
        return m4525m0() != null ? new a(this) : AbstractC25712M.f88414a;
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: o */
    public final void mo4124o(int i10, boolean z10) {
        m4529q0();
        super.mo4124o(i10, z10);
    }

    /* JADX INFO: renamed from: o0 */
    public final C25746y m4527o0() {
        return mo4110h(18) ? mo4113i0() : C25746y.f89063L;
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: p */
    public final void mo4125p() {
        m4529q0();
        super.mo4125p();
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m4528p0() {
        return mo4110h(23) && mo4103d0();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void pause() {
        m4529q0();
        super.pause();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void play() {
        m4529q0();
        super.play();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void prepare() {
        m4529q0();
        super.prepare();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: q */
    public final void mo4127q(int i10) {
        m4529q0();
        super.mo4127q(i10);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m4529q0() {
        C1255m.m2211y(Looper.myLooper() == this.f88906a.getApplicationLooper());
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: r */
    public final void mo4129r(C25744w c25744w) {
        m4529q0();
        super.mo4129r(c25744w);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: s */
    public final void mo4131s(int i10, int i11, List<C25744w> list) {
        m4529q0();
        this.f88906a.mo4131s(i10, i11, list);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void seekTo(long j10) {
        m4529q0();
        super.seekTo(j10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void seekToDefaultPosition(int i10) {
        m4529q0();
        super.seekToDefaultPosition(i10);
    }

    @Override // p987z3.InterfaceC25705F
    public final void setPlayWhenReady(boolean z10) {
        m4529q0();
        this.f88906a.setPlayWhenReady(z10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void setRepeatMode(int i10) {
        m4529q0();
        super.setRepeatMode(i10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void setShuffleModeEnabled(boolean z10) {
        m4529q0();
        super.setShuffleModeEnabled(z10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void setVideoSurface(Surface surface) {
        m4529q0();
        super.setVideoSurface(surface);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void setVolume(float f10) {
        m4529q0();
        super.setVolume(f10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void stop() {
        m4529q0();
        super.stop();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: t */
    public final void mo4132t(int i10) {
        m4529q0();
        super.mo4132t(i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: v */
    public final void mo4134v(int i10, int i11) {
        m4529q0();
        this.f88906a.mo4134v(i10, i11);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: w */
    public final void mo4135w() {
        m4529q0();
        super.mo4135w();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: x */
    public final void mo4136x() {
        m4529q0();
        super.mo4136x();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: y */
    public final void mo4137y() {
        m4529q0();
        super.mo4137y();
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: z */
    public final void mo4138z(int i10) {
        m4529q0();
        super.mo4138z(i10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void seekTo(int i10, long j10) {
        m4529q0();
        super.seekTo(i10, j10);
    }

    @Override // p987z3.C25740s, p987z3.InterfaceC25705F
    public final void seekToDefaultPosition() {
        m4529q0();
        super.seekToDefaultPosition();
    }
}
