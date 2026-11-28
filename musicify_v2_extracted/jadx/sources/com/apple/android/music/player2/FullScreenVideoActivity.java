package com.apple.android.music.player2;

import C3.C0993k;
import J4.C1483x;
import J4.r4;
import J4.v4;
import Nj.C1699g;
import Qj.InterfaceC1833h;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.Surface;
import android.view.Window;
import android.view.accessibility.CaptioningManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.C2916n;
import androidx.media3.ui.SubtitleView;
import com.apple.android.music.R;
import com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.model.notifications.PushType;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.f1;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5258b;
import p202ja.C5125l;
import p252m1.C5461o;
import p312p1.i1;
import p468x2.C6777v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/player2/FullScreenVideoActivity;", "Lk/d;", "Lia/a$a;", "Lia/a$c;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullScreenVideoActivity extends p212k.d implements p182ia.a.InterfaceC0705a, ia.a.c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f47214n0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f47217f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f47218g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f47219h0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public p338q8.G f47221j0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p020ai.t f47215d0 = p020ai.l.b(new Aa.e(this, 6));

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p020ai.t f47216e0 = p020ai.l.b(new Aa.f(this, 7));

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f47220i0 = new androidx.lifecycle.d0(kotlin.jvm.internal.G.f62970a.b(FullScreenVideoViewModel.class), new h(), new g(), new i());

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p020ai.t f47222k0 = p020ai.l.b(new Ba.A(this, 4));

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final p020ai.t f47223l0 = p020ai.l.b(new G5.d(this, 3));

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f47224m0 = new b();

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements z3.F.c {
        public a() {
        }

        @Override // z3.F.c
        public final void onCues(B3.c cueGroup) {
            kotlin.jvm.internal.l.g(cueGroup, "cueGroup");
            p338q8.G g10 = FullScreenVideoActivity.this.f47221j0;
            if (g10 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            g10.f69965Z.setCues(cueGroup.f872a);
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F player, z3.F.b bVar) {
            kotlin.jvm.internal.l.g(player, "player");
            if (bVar.f86462a.a(4, 5)) {
                int iB = f1.b(player.getPlaybackState(), player.getPlayWhenReady());
                int i10 = FullScreenVideoActivity.f47214n0;
                FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
                boolean z10 = iB != 2;
                if (z10 != fullScreenVideoActivity.U().isPauseDisplayed()) {
                    fullScreenVideoActivity.U().setPauseDisplayed(z10);
                }
                fullScreenVideoActivity.U().resetFadePlayerControlsJob();
                if (z10) {
                    Window window = fullScreenVideoActivity.getWindow();
                    if (window != null) {
                        window.addFlags(128);
                    }
                } else {
                    Window window2 = fullScreenVideoActivity.getWindow();
                    if (window2 != null) {
                        window2.clearFlags(128);
                    }
                }
                if (z10) {
                    fullScreenVideoActivity.U().resetIncrementPlaybackPositionJob(new G5.e(fullScreenVideoActivity, 5));
                } else {
                    fullScreenVideoActivity.U().cancelIncrementPlaybackPositionJob();
                    FullScreenVideoViewModel fullScreenVideoViewModelU = fullScreenVideoActivity.U();
                    C1483x mediaBrowser = fullScreenVideoActivity.getMediaBrowser();
                    fullScreenVideoViewModelU.notifyPlaybackPosition(mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L);
                }
                C1483x mediaBrowser2 = fullScreenVideoActivity.getMediaBrowser();
                fullScreenVideoActivity.X(mediaBrowser2 != null ? mediaBrowser2.O() : null);
            }
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y metadata) {
            String string;
            p338q8.G g10;
            String string2;
            String string3;
            String string4;
            kotlin.jvm.internal.l.g(metadata, "metadata");
            int i10 = FullScreenVideoActivity.f47214n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            FullScreenVideoViewModel fullScreenVideoViewModelU = fullScreenVideoActivity.U();
            CharSequence charSequence = metadata.f87169a;
            String str = "";
            if (charSequence == null || (string4 = charSequence.toString()) == null || (string = Gj.A.k0(string4).toString()) == null) {
                string = "";
            }
            fullScreenVideoViewModelU.setMediaTitle(string);
            FullScreenVideoViewModel fullScreenVideoViewModelU2 = fullScreenVideoActivity.U();
            CharSequence charSequence2 = metadata.f87170b;
            if (charSequence2 != null && (string2 = charSequence2.toString()) != null && (string3 = Gj.A.k0(string2).toString()) != null) {
                str = string3;
            }
            fullScreenVideoViewModelU2.setMediaSubtitle(str);
            long totalDurationMillis = fullScreenVideoActivity.U().getTotalDurationMillis();
            FullScreenVideoViewModel fullScreenVideoViewModelU3 = fullScreenVideoActivity.U();
            C1483x mediaBrowser = fullScreenVideoActivity.getMediaBrowser();
            fullScreenVideoViewModelU3.setTotalDurationMillis(mediaBrowser != null ? mediaBrowser.getDuration() : 0L);
            if (totalDurationMillis != fullScreenVideoActivity.U().getTotalDurationMillis() && totalDurationMillis == 0 && (g10 = fullScreenVideoActivity.f47221j0) != null && !g10.f69968c0) {
                fullScreenVideoActivity.U().setArePlayerControlsVisible(true);
            }
            Bundle bundle = metadata.f87167J;
            Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE)) : null;
            if (numValueOf == null) {
                C0993k.e();
                return;
            }
            if (numValueOf.intValue() == 2 || numValueOf.intValue() == 7 || numValueOf.intValue() == 6 || numValueOf.intValue() == 3 || numValueOf.intValue() == 4) {
                return;
            }
            if (numValueOf.intValue() != 0) {
                fullScreenVideoActivity.finish();
            } else {
                if (fullScreenVideoActivity.f47217f0) {
                    return;
                }
                fullScreenVideoActivity.finish();
            }
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W videoSize) {
            kotlin.jvm.internal.l.g(videoSize, "videoSize");
            int i10 = FullScreenVideoActivity.f47214n0;
            FullScreenVideoActivity.this.X(videoSize);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public b() {
        }

        public final void onEventMainThread(FuseEvictionAlertCustomMessageEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            PushNotificationsService.saveFuseDialogEvent(PushType.FuseSlotEvictionAlertCustomMessage, e10.f43081a);
            int i10 = FullScreenVideoActivity.f47214n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            fullScreenVideoActivity.setResult(R.id.full_screen_video_activity_fuse_slot_eviction);
            fullScreenVideoActivity.finish();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$localeChangedFlow$2$1", f = "FullScreenVideoActivity.kt", l = {188}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Pj.t<? super Locale>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47228b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<Configuration> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Locale f47230a = Locale.getDefault();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Pj.t<Locale> f47231b;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Pj.t<? super Locale> tVar) {
                this.f47231b = tVar;
            }

            @Override // p448w2.a
            public final void accept(Configuration configuration) {
                Configuration value = configuration;
                kotlin.jvm.internal.l.g(value, "value");
                Locale locale = value.getLocales().get(0);
                if (kotlin.jvm.internal.l.c(this.f47230a, locale)) {
                    return;
                }
                int i10 = FullScreenVideoActivity.f47214n0;
                Objects.toString(this.f47230a);
                Objects.toString(locale);
                this.f47230a = locale;
                this.f47231b.e(locale);
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = FullScreenVideoActivity.this.new c(continuation);
            cVar.f47228b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pj.t<? super Locale> tVar, Continuation<? super Unit> continuation) {
            return ((c) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47227a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.t tVar = (Pj.t) this.f47228b;
                a aVar2 = new a(tVar);
                FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
                fullScreenVideoActivity.F(aVar2);
                Ba.F f10 = new Ba.F(fullScreenVideoActivity, 6, aVar2);
                this.f47227a = 1;
                if (Pj.r.a(tVar, f10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$localeChangedFlow$2$2", f = "FullScreenVideoActivity.kt", l = {BR.impressionIds}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Locale>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47233b;

        public d() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(2, continuation);
            dVar.f47233b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Locale> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47232a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f47233b;
                Locale locale = Locale.getDefault();
                this.f47232a = 1;
                if (interfaceC1833h.emit(locale, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public e() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(true, H0.i.c(-1750232665, true, new C3984c(FullScreenVideoActivity.this), interfaceC6988n2), interfaceC6988n2, 54, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements C1483x.a {
        public f() {
        }

        @Override // J4.B.a
        public final Zf.q<v4> i(J4.B controller, r4 r4Var, Bundle args) {
            kotlin.jvm.internal.l.g(controller, "controller");
            kotlin.jvm.internal.l.g(args, "args");
            if (kotlin.jvm.internal.l.c(r4Var.f8990b, MediaSessionConstants.EVENT_TRACKS_CHANGED)) {
                int i10 = FullScreenVideoActivity.f47214n0;
                FullScreenVideoActivity.this.Y(args);
            }
            return F9.i.e(0);
        }

        @Override // J4.B.a
        public final void l(J4.B controller) {
            kotlin.jvm.internal.l.g(controller, "controller");
            int i10 = FullScreenVideoActivity.f47214n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            C3890e.H((C1483x.a) fullScreenVideoActivity.f47216e0.getValue());
            controller.m((z3.F.c) fullScreenVideoActivity.f47215d0.getValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return FullScreenVideoActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return FullScreenVideoActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return FullScreenVideoActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$updateTracks$2", f = "FullScreenVideoActivity.kt", l = {572}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47239a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$updateTracks$2$ccLanguage$1", f = "FullScreenVideoActivity.kt", l = {573}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super MediaPlayerTrackInfo>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f47241a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super MediaPlayerTrackInfo> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f47241a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                O2.e.a<String> aVar2 = C5125l.f60868a;
                this.f47241a = 1;
                Object objV = Q0.v(C5125l.a(), this);
                return objV == aVar ? aVar : objV;
            }
        }

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenVideoActivity.this.new j(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47239a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Xj.c cVar = Nj.Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                a aVar2 = new a(2, null);
                this.f47239a = 1;
                obj = C1699g.f(bVar, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            int i11 = FullScreenVideoActivity.f47214n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            fullScreenVideoActivity.W(fullScreenVideoActivity.U().getAvailableTrack((MediaPlayerTrackInfo) obj));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioManager f47242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f47243b;

        public k(Handler handler) {
            super(handler);
            Object systemService = FullScreenVideoActivity.this.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            this.f47242a = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            this.f47243b = -1;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return false;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            AudioManager audioManager = this.f47242a;
            Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getStreamVolume(3)) : null;
            if (kotlin.jvm.internal.l.c(numValueOf, this.f47243b)) {
                return;
            }
            this.f47243b = numValueOf;
            if (audioManager != null) {
                int i10 = FullScreenVideoActivity.f47214n0;
                FullScreenVideoActivity.this.T(audioManager);
            }
        }
    }

    public static final boolean S(FullScreenVideoActivity fullScreenVideoActivity, G5.b bVar) {
        return kotlin.jvm.internal.l.c(bVar != null ? bVar.getState() : null, G5.b.C0055b.f5021c) && bVar.a().equals(G5.b.a.f5018c);
    }

    public final void T(AudioManager audioManager) {
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMinVolume = audioManager.getStreamMinVolume(3);
        U().setVolumeVectorResId(U().getVolumeAsset(streamVolume, streamMinVolume, audioManager.getStreamMaxVolume(3)));
        boolean z10 = streamVolume == streamMinVolume || audioManager.isStreamMute(3);
        if (z10 != U().isMuteDisplayed()) {
            U().setMuteDisplayed(z10);
        }
    }

    public final FullScreenVideoViewModel U() {
        return (FullScreenVideoViewModel) this.f47220i0.getValue();
    }

    public final void V(C1483x c1483x) {
        p020ai.t tVar = this.f47215d0;
        c1483x.Y((z3.F.c) tVar.getValue());
        C3890e.F((C1483x.a) this.f47216e0.getValue());
        ((z3.F.c) tVar.getValue()).onEvents(c1483x, f1.c(4));
        ((z3.F.c) tVar.getValue()).onMediaMetadataChanged(c1483x.i0());
        Y(c1483x.g());
    }

    public final void W(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        Objects.toString(mediaPlayerTrackInfo);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable(MediaSessionConstants.COMMAND_ARGUMENT_SET_TEXT_TRACK, mediaPlayerTrackInfo);
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.q0(new r4(MediaSessionConstants.COMMAND_SET_TEXT_TRACK, bundle), bundle);
        }
        U().setSelectedSubtitleTrack(mediaPlayerTrackInfo);
    }

    public final void X(p509z3.W w) {
        int i10;
        String str;
        if (w != null) {
            try {
                i10 = w.f86692a;
            } catch (Exception e10) {
                p080dc.c.c(e10);
                this.f47217f0 = false;
                return;
            }
        } else {
            i10 = 0;
        }
        int i11 = w != null ? w.f86693b : 0;
        float f10 = w != null ? w.f86694c : 1.0f;
        boolean z10 = (i10 == 0 || i11 == 0) ? false : true;
        this.f47217f0 = z10;
        if (z10) {
            str = p347qi.a.b(i10 * f10) + ":" + i11;
        } else {
            str = null;
        }
        if (str != null) {
            p338q8.G g10 = this.f47221j0;
            if (g10 != null) {
                g10.o0(str);
            } else {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
        }
    }

    public final void Y(Bundle bundle) {
        MediaPlayerTrackInfo[] availableTracks;
        if (bundle != null) {
            try {
                availableTracks = PlaybackExtras.readAvailableTracks(bundle);
            } catch (Exception e10) {
                p080dc.c.c(e10);
                availableTracks = null;
            }
        } else {
            availableTracks = null;
        }
        if (availableTracks == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C5258b c5258bS = D1.c.s(availableTracks);
        while (c5258bS.hasNext()) {
            MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) c5258bS.next();
            int type = mediaPlayerTrackInfo.getType();
            if (type == 1) {
                String displayName = mediaPlayerTrackInfo.getDisplayName();
                if (displayName != null && displayName.length() != 0) {
                    arrayList.add(mediaPlayerTrackInfo);
                }
            } else if (type == 3 || type == 4) {
                C5461o c5461o = ExtensionsKt.f51081a;
                if ((mediaPlayerTrackInfo.getRoleFlags() & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 16384) {
                    arrayList2.add(mediaPlayerTrackInfo);
                }
            }
        }
        U().setSubtitleTracks(arrayList2);
        U().setLanguageTracks(arrayList);
        C1699g.c(E.a.g(this), null, null, new j(null), 3);
    }

    public final void Z(Surface surface) {
        if (getMediaBrowser() != null) {
            MediaPlayerController mediaPlayerController = com.apple.android.music.player.X.a().f46290b;
            if (mediaPlayerController != null) {
                mediaPlayerController.setVideoOutputSurface(surface);
            }
            this.f47219h0 = surface != null;
        }
    }

    @Override // p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(C1483x mediaBrowser) {
        kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
        V(mediaBrowser);
        if (this.f47218g0) {
            p338q8.G g10 = this.f47221j0;
            if (g10 != null) {
                Z(g10.f69967b0.getHolder().getSurface());
            } else {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        p089e.E e10 = p089e.E.f56982a;
        p089e.n.a(this, new p089e.G(0, 0, 2, e10), new p089e.G(0, 0, 2, e10));
        super.onCreate(bundle);
        p338q8.G g10 = (p338q8.G) androidx.databinding.g.e(this, R.layout.activity_full_screen_video);
        g10.f69967b0.setSecure(true);
        i1.b bVar = new i1.b(this);
        ComposeView composeView = g10.f69964Y;
        composeView.setViewCompositionStrategy(bVar);
        composeView.setContent(new H0.h(687349397, new e(), true));
        SubtitleView subtitlesView = g10.f69965Z;
        kotlin.jvm.internal.l.f(subtitlesView, "subtitlesView");
        try {
            subtitlesView.setViewType(2);
        } catch (Throwable unused) {
            subtitlesView.setViewType(1);
        }
        subtitlesView.setCustomTypefaceUris(p036bc.g.f35687K);
        float f10 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_start);
        float f11 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_end);
        float f12 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_top);
        float f13 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_bottom);
        subtitlesView.f32075f = f10;
        subtitlesView.f32076g = f11;
        subtitlesView.f32077h = f12;
        subtitlesView.f32078j = f13;
        subtitlesView.a();
        subtitlesView.setBackgroundRadius(subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_radius));
        this.f47221j0 = g10;
        g10.f69967b0.getHolder().addCallback(new SurfaceHolderCallbackC3986d(this));
        getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, (k) this.f47222k0.getValue());
        C1699g.c(E.a.g(this), null, null, new C3988e(this, null), 3);
        p338q8.G g11 = this.f47221j0;
        if (g11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        g11.f69963X.setOnClickListener(new Gf.m(this, 2));
        Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            T(audioManager);
        }
        C2916n.b(C5125l.a(), null, 3).observe(this, new FullScreenVideoActivity$sam$androidx_lifecycle_Observer$0(new U5.N(this, 6)));
        C1699g.c(E.a.g(this), null, null, new C3989f(this, null), 3);
        p248lh.b.b().j(0, this.f47224m0, false);
        Window window = getWindow();
        C6777v c6777v = new C6777v(getWindow().getDecorView());
        x2.W.a cVar = Build.VERSION.SDK_INT >= 35 ? new x2.W.c(window, c6777v) : new x2.W.a(window, c6777v);
        cVar.c();
        cVar.f82835a.hide(519);
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1483x mediaBrowser = getMediaBrowser();
        C3890e.H((C1483x.a) this.f47216e0.getValue());
        if (mediaBrowser != null) {
            mediaBrowser.m((z3.F.c) this.f47215d0.getValue());
        }
        getContentResolver().unregisterContentObserver((k) this.f47222k0.getValue());
        p248lh.b.b().l(this.f47224m0);
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.f47219h0) {
            Z(null);
        }
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f47218g0) {
            p338q8.G g10 = this.f47221j0;
            if (g10 != null) {
                Z(g10.f69967b0.getHolder().getSurface());
            } else {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
        }
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
        super.onStart();
        p182ia.a.f59741a.getClass();
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            V(c1483x);
            if (this.f47218g0) {
                p338q8.G g10 = this.f47221j0;
                if (g10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                Z(g10.f69967b0.getHolder().getSurface());
            }
        } else {
            p182ia.a.a(this);
            p182ia.a.b();
        }
        Object systemService = getSystemService("captioning");
        CaptioningManager captioningManager = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
        if (captioningManager != null) {
            FullScreenVideoViewModel fullScreenVideoViewModelU = U();
            CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
            kotlin.jvm.internal.l.f(userStyle, "getUserStyle(...)");
            fullScreenVideoViewModelU.setCaptionStyle(userStyle, Float.valueOf(captioningManager.getFontScale()));
        }
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
        super.onStop();
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.m((z3.F.c) this.f47215d0.getValue());
        }
        p182ia.a.f(this);
    }
}
