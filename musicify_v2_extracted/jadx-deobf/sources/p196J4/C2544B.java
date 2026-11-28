package p196J4;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.google.android.exoplayer2.C16311C;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p025B3.C0231c;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p118F9.C1363i;
import p434Uf.AbstractC6765E;
import p533Zf.C8293m;
import p533Zf.C8295o;
import p533Zf.InterfaceFutureC8297q;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25744w;
import p987z3.C25745x;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2544B implements InterfaceC25705F {

    /* JADX INFO: renamed from: a */
    public final AbstractC25712M.d f8085a;

    /* JADX INFO: renamed from: b */
    public boolean f8086b;

    /* JADX INFO: renamed from: c */
    public final b f8087c;

    /* JADX INFO: renamed from: d */
    public final a f8088d;

    /* JADX INFO: renamed from: e */
    public final Handler f8089e;

    /* JADX INFO: renamed from: f */
    public final long f8090f;

    /* JADX INFO: renamed from: g */
    public boolean f8091g;

    /* JADX INFO: renamed from: h */
    public final C2554D f8092h;

    /* JADX INFO: renamed from: J4.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: A */
        C25716Q mo4145A();

        /* JADX INFO: renamed from: B */
        boolean mo4146B();

        /* JADX INFO: renamed from: C */
        C0231c mo4147C();

        /* JADX INFO: renamed from: D */
        void mo4148D(boolean z10);

        /* JADX INFO: renamed from: E */
        void mo4149E(C25746y c25746y);

        /* JADX INFO: renamed from: F */
        void mo4150F();

        /* JADX INFO: renamed from: G */
        void mo4151G();

        /* JADX INFO: renamed from: H */
        C25715P mo4152H();

        /* JADX INFO: renamed from: I */
        void mo4153I();

        /* JADX INFO: renamed from: J */
        int mo4154J();

        /* JADX INFO: renamed from: K */
        long mo4155K();

        /* JADX INFO: renamed from: L */
        InterfaceC25705F.a mo4156L();

        /* JADX INFO: renamed from: M */
        void mo4157M(C25715P c25715p);

        /* JADX INFO: renamed from: N */
        long mo4158N();

        /* JADX INFO: renamed from: O */
        C25721W mo4159O();

        /* JADX INFO: renamed from: P */
        void mo4160P(C25744w c25744w, int i10);

        /* JADX INFO: renamed from: Q */
        C25736o mo4161Q();

        /* JADX INFO: renamed from: R */
        void mo4162R(int i10, int i11);

        /* JADX INFO: renamed from: S */
        void mo4163S(C25744w c25744w);

        /* JADX INFO: renamed from: T */
        void mo4164T(List<C25744w> list, int i10, long j10);

        /* JADX INFO: renamed from: U */
        long mo4165U();

        /* JADX INFO: renamed from: V */
        void mo4166V(int i10, List<C25744w> list);

        /* JADX INFO: renamed from: W */
        void mo4167W(C25744w c25744w, long j10);

        /* JADX INFO: renamed from: X */
        C25746y mo4168X();

        /* JADX INFO: renamed from: Y */
        void mo4169Y(InterfaceC25705F.c cVar);

        /* JADX INFO: renamed from: Z */
        int mo4170Z();

        /* JADX INFO: renamed from: a */
        C25703D mo4171a();

        /* JADX INFO: renamed from: a0 */
        void mo4172a0(int i10, int i11);

        /* JADX INFO: renamed from: b */
        void mo4173b(C25704E c25704e);

        /* JADX INFO: renamed from: b0 */
        void mo4174b0(int i10, int i11, int i12);

        /* JADX INFO: renamed from: c0 */
        void mo4175c0(List<C25744w> list);

        /* JADX INFO: renamed from: d0 */
        boolean mo4176d0();

        /* JADX INFO: renamed from: e0 */
        void mo4177e0(int i10);

        /* JADX INFO: renamed from: f0 */
        void mo4178f0(BinderC2721i4.g gVar);

        /* JADX INFO: renamed from: g0 */
        void mo4179g0();

        C25727f getAudioAttributes();

        int getBufferedPercentage();

        long getBufferedPosition();

        long getContentBufferedPosition();

        long getContentDuration();

        long getContentPosition();

        int getCurrentAdGroupIndex();

        int getCurrentAdIndexInAdGroup();

        int getCurrentPeriodIndex();

        long getCurrentPosition();

        AbstractC25712M getCurrentTimeline();

        long getDuration();

        boolean getPlayWhenReady();

        C25704E getPlaybackParameters();

        int getPlaybackState();

        int getPlaybackSuppressionReason();

        int getRepeatMode();

        boolean getShuffleModeEnabled();

        long getTotalBufferedDuration();

        float getVolume();

        /* JADX INFO: renamed from: h0 */
        void mo4180h0();

        /* JADX INFO: renamed from: i0 */
        C25746y mo4181i0();

        boolean isLoading();

        boolean isPlaying();

        boolean isPlayingAd();

        /* JADX INFO: renamed from: j */
        void mo4182j(float f10);

        /* JADX INFO: renamed from: j0 */
        void mo4183j0(List list);

        /* JADX INFO: renamed from: k */
        boolean mo4184k();

        /* JADX INFO: renamed from: k0 */
        long mo4185k0();

        /* JADX INFO: renamed from: l */
        void mo4186l();

        /* JADX INFO: renamed from: l0 */
        C2781s4 mo4054l0();

        /* JADX INFO: renamed from: m */
        void mo4187m(InterfaceC25705F.c cVar);

        /* JADX INFO: renamed from: m0 */
        Bundle mo4188m0();

        /* JADX INFO: renamed from: n */
        void mo4189n();

        /* JADX INFO: renamed from: n0 */
        void mo4190n0();

        /* JADX INFO: renamed from: o */
        void mo4191o(int i10, boolean z10);

        /* JADX INFO: renamed from: o0 */
        AbstractC6765E<C2698f> mo4192o0();

        /* JADX INFO: renamed from: p */
        void mo4193p();

        /* JADX INFO: renamed from: p0 */
        InterfaceFutureC8297q<C2799v4> mo4055p0(C2775r4 c2775r4, Bundle bundle);

        void pause();

        void play();

        void prepare();

        /* JADX INFO: renamed from: q */
        void mo4194q(int i10);

        /* JADX INFO: renamed from: q0 */
        Bundle mo4195q0();

        /* JADX INFO: renamed from: r */
        void mo4196r(C25744w c25744w);

        void release();

        /* JADX INFO: renamed from: s */
        void mo4197s(int i10, int i11, List<C25744w> list);

        void seekTo(int i10, long j10);

        void seekTo(long j10);

        void seekToDefaultPosition();

        void seekToDefaultPosition(int i10);

        void setPlayWhenReady(boolean z10);

        void setRepeatMode(int i10);

        void setShuffleModeEnabled(boolean z10);

        void setVideoSurface(Surface surface);

        void setVolume(float f10);

        void stop();

        /* JADX INFO: renamed from: t */
        void mo4198t(int i10);

        /* JADX INFO: renamed from: u */
        void mo4199u(C25727f c25727f, boolean z10);

        /* JADX INFO: renamed from: v */
        void mo4200v(int i10, int i11);

        /* JADX INFO: renamed from: w */
        void mo4201w();

        /* JADX INFO: renamed from: x */
        void mo4202x();

        /* JADX INFO: renamed from: y */
        void mo4203y();

        /* JADX INFO: renamed from: z */
        void mo4204z(int i10);
    }

    /* JADX INFO: renamed from: J4.B$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void m4205a();
    }

    public C2544B(Context context, C2805w4 c2805w4, Bundle bundle, a aVar, Looper looper, C2554D c2554d, C2692e c2692e) {
        C1255m.m2207u(context, "context must not be null");
        C1255m.m2207u(c2805w4, "token must not be null");
        C0550x.m1061f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + C0519d0.f1717e + "]");
        this.f8085a = new AbstractC25712M.d();
        this.f8090f = C16311C.TIME_UNSET;
        this.f8088d = aVar;
        this.f8089e = new Handler(looper);
        this.f8092h = c2554d;
        b bVarMo4102d = mo4102d(context, c2805w4, bundle, looper, c2692e);
        this.f8087c = bVarMo4102d;
        bVarMo4102d.mo4190n0();
    }

    /* JADX INFO: renamed from: o0 */
    public static void m4069o0(InterfaceFutureC8297q interfaceFutureC8297q) {
        if (interfaceFutureC8297q.cancel(false)) {
            return;
        }
        try {
            ((C2544B) C8293m.m10848i1(interfaceFutureC8297q)).release();
        } catch (CancellationException | ExecutionException e10) {
            C0550x.m1063h("MediaController future failed (so we couldn't release it)", e10);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: A */
    public final C25716Q mo4070A() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4145A() : C25716Q.f88600b;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: B */
    public final boolean mo4071B() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() && bVar.mo4146B();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: C */
    public final C0231c mo4072C() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4147C() : C0231c.f850d;
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: D */
    public final void mo4073D(boolean z10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4148D(z10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: E */
    public final void mo4074E(C25746y c25746y) {
        m4130r0();
        C1255m.m2207u(c25746y, "playlistMetadata must not be null");
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4149E(c25746y);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: F */
    public final void mo4075F() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4150F();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring mute().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: G */
    public final void mo4076G() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4151G();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: H */
    public final C25715P mo4077H() {
        m4130r0();
        b bVar = this.f8087c;
        return !bVar.mo4184k() ? C25715P.f88481J : bVar.mo4152H();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: I */
    public final void mo4078I() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4153I();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekToNext().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: J */
    public final int mo4079J() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.mo4154J();
        }
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: K */
    public final long mo4080K() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4155K() : C16311C.TIME_UNSET;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: L */
    public final InterfaceC25705F.a mo4081L() {
        m4130r0();
        b bVar = this.f8087c;
        return !bVar.mo4184k() ? InterfaceC25705F.a.f88375b : bVar.mo4156L();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: M */
    public final void mo4082M(C25715P c25715p) {
        m4130r0();
        b bVar = this.f8087c;
        if (!bVar.mo4184k()) {
            C0550x.m1062g("The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        bVar.mo4157M(c25715p);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: N */
    public final long mo4083N() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.mo4158N();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: O */
    public final C25721W mo4084O() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4159O() : C25721W.f88614d;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: P */
    public final void mo4085P(C25744w c25744w, int i10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4160P(c25744w, i10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Q */
    public final C25736o mo4086Q() {
        m4130r0();
        b bVar = this.f8087c;
        return !bVar.mo4184k() ? C25736o.f88738e : bVar.mo4161Q();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: R */
    public final void mo4087R(int i10, int i11) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4162R(i10, i11);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: S */
    public final void mo4088S(C25744w c25744w) {
        m4130r0();
        C1255m.m2207u(c25744w, "mediaItems must not be null");
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4163S(c25744w);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: T */
    public final void mo4089T(List<C25744w> list, int i10, long j10) {
        m4130r0();
        C1255m.m2207u(list, "mediaItems must not be null");
        for (int i11 = 0; i11 < list.size(); i11++) {
            C1255m.m2197k(i11, "items must not contain null, index=%s", list.get(i11) != null);
        }
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4164T(list, i10, j10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: U */
    public final long mo4090U() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.mo4165U();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: V */
    public final void mo4091V(int i10, List<C25744w> list) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4166V(i10, list);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: W */
    public final void mo4092W(C25744w c25744w, long j10) {
        m4130r0();
        C1255m.m2207u(c25744w, "mediaItems must not be null");
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4167W(c25744w, j10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: X */
    public final C25746y mo4093X() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4168X() : C25746y.f89063L;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Y */
    public final void mo4094Y(InterfaceC25705F.c cVar) {
        C1255m.m2207u(cVar, "listener must not be null");
        this.f8087c.mo4169Y(cVar);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Z */
    public final int mo4095Z() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.mo4170Z();
        }
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a */
    public final C25703D mo4096a() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.mo4171a();
        }
        return null;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a0 */
    public final void mo4097a0(int i10, int i11) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4172a0(i10, i11);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b */
    public final void mo4098b(C25704E c25704e) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4173b(c25704e);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b0 */
    public final void mo4099b0(int i10, int i11, int i12) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4174b0(i10, i11, i12);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c */
    public final C25744w mo4100c() {
        AbstractC25712M currentTimeline = getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            return null;
        }
        return currentTimeline.mo3571m(mo4095Z(), this.f8085a, 0L).f88455c;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c0 */
    public final void mo4101c0(List<C25744w> list) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4175c0(list);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring addMediaItems().");
        }
    }

    /* JADX INFO: renamed from: d */
    public b mo4102d(Context context, C2805w4 c2805w4, Bundle bundle, Looper looper, C2692e c2692e) {
        if (!c2805w4.f9207a.mo4659B()) {
            return new C2694e1(context, this, c2805w4, bundle, looper);
        }
        c2692e.getClass();
        return new C2754o1(context, this, c2805w4, bundle, looper, c2692e);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: d0 */
    public final boolean mo4103d0() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.mo4176d0();
        }
        return false;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: e */
    public final boolean mo4104e() {
        return false;
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: e0 */
    public final void mo4105e0(int i10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4177e0(i10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f */
    public final int mo4106f() {
        return getCurrentTimeline().mo3618o();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f0 */
    public final void mo4107f0(BinderC2721i4.g gVar) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4178f0(gVar);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setVideoSurfaceHolder().");
        }
    }

    /* JADX INFO: renamed from: g */
    public final Bundle m4108g() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4188m0() : Bundle.EMPTY;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: g0 */
    public final void mo4109g0() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4179g0();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final Looper getApplicationLooper() {
        return this.f8089e.getLooper();
    }

    @Override // p987z3.InterfaceC25705F
    public final C25727f getAudioAttributes() {
        m4130r0();
        b bVar = this.f8087c;
        return !bVar.mo4184k() ? C25727f.f88664i : bVar.getAudioAttributes();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getBufferedPercentage() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getBufferedPercentage();
        }
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getBufferedPosition() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getBufferedPosition();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentBufferedPosition() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getContentBufferedPosition();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentDuration() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.getContentDuration() : C16311C.TIME_UNSET;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentPosition() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getContentPosition();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdGroupIndex() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getCurrentAdGroupIndex();
        }
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdIndexInAdGroup() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getCurrentAdIndexInAdGroup();
        }
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentPeriodIndex() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getCurrentPeriodIndex();
        }
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getCurrentPosition() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final AbstractC25712M getCurrentTimeline() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.getCurrentTimeline() : AbstractC25712M.f88414a;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getDuration() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.getDuration() : C16311C.TIME_UNSET;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getPlayWhenReady() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() && bVar.getPlayWhenReady();
    }

    @Override // p987z3.InterfaceC25705F
    public final C25704E getPlaybackParameters() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.getPlaybackParameters() : C25704E.f88369d;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackState() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getPlaybackState();
        }
        return 1;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackSuppressionReason() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getPlaybackSuppressionReason();
        }
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getRepeatMode() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getRepeatMode();
        }
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getShuffleModeEnabled() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() && bVar.getShuffleModeEnabled();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getTotalBufferedDuration() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getTotalBufferedDuration();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final float getVolume() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.getVolume();
        }
        return 1.0f;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h */
    public final boolean mo4110h(int i10) {
        return mo4081L().m32077a(i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h0 */
    public final void mo4111h0() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4180h0();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i */
    public final boolean mo4112i() {
        m4130r0();
        AbstractC25712M currentTimeline = getCurrentTimeline();
        return !currentTimeline.m32091p() && currentTimeline.mo3571m(mo4095Z(), this.f8085a, 0L).f88462j;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i0 */
    public final C25746y mo4113i0() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4181i0() : C25746y.f89063L;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isLoading() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() && bVar.isLoading();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlaying() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() && bVar.isPlaying();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlayingAd() {
        m4130r0();
        b bVar = this.f8087c;
        return bVar.mo4184k() && bVar.isPlayingAd();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j */
    public final void mo4114j(float f10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4182j(f10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j0 */
    public final void mo4115j0(List list) {
        m4130r0();
        C1255m.m2207u(list, "mediaItems must not be null");
        for (int i10 = 0; i10 < list.size(); i10++) {
            C1255m.m2197k(i10, "items must not contain null, index=%s", list.get(i10) != null);
        }
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4183j0(list);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k */
    public final boolean mo4116k() {
        m4130r0();
        AbstractC25712M currentTimeline = getCurrentTimeline();
        return !currentTimeline.m32091p() && currentTimeline.mo3571m(mo4095Z(), this.f8085a, 0L).f88461i;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k0 */
    public final long mo4117k0() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            return bVar.mo4185k0();
        }
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l */
    public final void mo4118l() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4186l();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l0 */
    public final boolean mo4119l0() {
        m4130r0();
        AbstractC25712M currentTimeline = getCurrentTimeline();
        return !currentTimeline.m32091p() && currentTimeline.mo3571m(mo4095Z(), this.f8085a, 0L).m32101a();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: m */
    public final void mo4120m(InterfaceC25705F.c cVar) {
        m4130r0();
        C1255m.m2207u(cVar, "listener must not be null");
        this.f8087c.mo4187m(cVar);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m4121m0() {
        C1255m.m2211y(Looper.myLooper() == this.f8089e.getLooper());
        C1255m.m2211y(!this.f8091g);
        this.f8091g = true;
        C2554D c2554d = this.f8092h;
        c2554d.f8118k = true;
        T t9 = c2554d.f8117j;
        if (t9 != 0) {
            c2554d.m10833l(t9);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: n */
    public final void mo4122n() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4189n();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m4123n0(InterfaceC0540o<a> interfaceC0540o) {
        C1255m.m2211y(Looper.myLooper() == this.f8089e.getLooper());
        interfaceC0540o.accept(this.f8088d);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: o */
    public final void mo4124o(int i10, boolean z10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4191o(i10, z10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: p */
    public final void mo4125p() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4193p();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m4126p0(Runnable runnable) {
        C0519d0.m974S(this.f8089e, runnable);
    }

    @Override // p987z3.InterfaceC25705F
    public final void pause() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.pause();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring pause().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void play() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.play();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring play().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void prepare() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.prepare();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: q */
    public final void mo4127q(int i10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4194q(i10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceFutureC8297q<C2799v4> m4128q0(C2775r4 c2775r4, Bundle bundle) {
        m4130r0();
        C1255m.m2199m("command must be a custom command", c2775r4.f9097a == 0);
        b bVar = this.f8087c;
        return bVar.mo4184k() ? bVar.mo4055p0(c2775r4, bundle) : C1363i.m2294e(-100);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: r */
    public final void mo4129r(C25744w c25744w) {
        m4130r0();
        C1255m.m2207u(c25744w, "mediaItems must not be null");
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4196r(c25744w);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setMediaItem().");
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m4130r0() {
        C1255m.m2210x("MediaController method is called from a wrong thread. See javadoc of MediaController for details.", Looper.myLooper() == this.f8089e.getLooper());
    }

    public final void release() {
        String str;
        m4130r0();
        if (this.f8086b) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.10.1] [");
        sb2.append(C0519d0.f1717e);
        sb2.append("] [");
        HashSet<String> hashSet = C25745x.f89061a;
        synchronized (C25745x.class) {
            str = C25745x.f89062b;
        }
        sb2.append(str);
        sb2.append("]");
        C0550x.m1061f(sb2.toString());
        this.f8086b = true;
        this.f8089e.removeCallbacksAndMessages(null);
        try {
            this.f8087c.release();
        } catch (Exception e10) {
            C0550x.m1058c("Exception while releasing impl", e10);
        }
        if (this.f8091g) {
            C1255m.m2211y(Looper.myLooper() == this.f8089e.getLooper());
            this.f8088d.mo4142l(this);
        } else {
            this.f8091g = true;
            C2554D c2554d = this.f8092h;
            c2554d.getClass();
            c2554d.m10834m(new SecurityException("Session rejected the connection request."));
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: s */
    public final void mo4131s(int i10, int i11, List<C25744w> list) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4197s(i10, i11, list);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekTo(long j10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.seekTo(j10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekToDefaultPosition() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.seekToDefaultPosition();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void setPlayWhenReady(boolean z10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.setPlayWhenReady(z10);
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void setRepeatMode(int i10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.setRepeatMode(i10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void setShuffleModeEnabled(boolean z10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.setShuffleModeEnabled(z10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void setVideoSurface(Surface surface) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.setVideoSurface(surface);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void setVolume(float f10) {
        m4130r0();
        C1255m.m2199m("volume must be between 0 and 1", f10 >= 0.0f && f10 <= 1.0f);
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.setVolume(f10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void stop() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.stop();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring stop().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: t */
    public final void mo4132t(int i10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4198t(i10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: u */
    public final void mo4133u(C25727f c25727f, boolean z10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4199u(c25727f, z10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: v */
    public final void mo4134v(int i10, int i11) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4200v(i10, i11);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: w */
    public final void mo4135w() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4201w();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: x */
    public final void mo4136x() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4202x();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring unmute().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: y */
    public final void mo4137y() {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4203y();
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: z */
    public final void mo4138z(int i10) {
        m4130r0();
        b bVar = this.f8087c;
        if (bVar.mo4184k()) {
            bVar.mo4204z(i10);
        } else {
            C0550x.m1062g("The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekTo(int i10, long j10) {
        m4130r0();
        b bVar = this.f8087c;
        if (!bVar.mo4184k()) {
            C0550x.m1062g("The controller is not connected. Ignoring seekTo().");
        } else {
            bVar.seekTo(i10, j10);
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekToDefaultPosition(int i10) {
        m4130r0();
        b bVar = this.f8087c;
        if (!bVar.mo4184k()) {
            C0550x.m1062g("The controller is not connected. Ignoring seekTo().");
        } else {
            bVar.seekToDefaultPosition(i10);
        }
    }

    /* JADX INFO: renamed from: J4.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: m */
        static C8295o m4139m() {
            return C1363i.m2294e(-6);
        }

        /* JADX INFO: renamed from: i */
        default InterfaceFutureC8297q<C2799v4> mo4140i(C2544B c2544b, C2775r4 c2775r4, Bundle bundle) {
            return C1363i.m2294e(-6);
        }

        /* JADX INFO: renamed from: j */
        default void mo4141j() {
        }

        /* JADX INFO: renamed from: y */
        default void mo4144y() {
        }

        /* JADX INFO: renamed from: l */
        default void mo4142l(C2544B c2544b) {
        }

        /* JADX INFO: renamed from: u */
        default void mo4143u(C2544B c2544b, Bundle bundle) {
        }
    }
}
