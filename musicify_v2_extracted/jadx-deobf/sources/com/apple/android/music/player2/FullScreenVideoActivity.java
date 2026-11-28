package com.apple.android.music.player2;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.media3.p556ui.SubtitleView;
import com.apple.android.music.R;
import com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.notifications.PushType;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.player.C13635X;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0099e;
import p010Aa.C0100f;
import p025B3.C0231c;
import p032Ba.C0278A;
import p032Ba.C0283F;
import p047C3.C0532k;
import p067D1.C0748c;
import p087E.C0911a;
import p118F9.C1363i;
import p135G5.C1548d;
import p135G5.C1549e;
import p135G5.InterfaceC1546b;
import p145Gf.ViewOnClickListenerC1685m;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p196J4.C2544B;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2806x;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p355Qj.InterfaceC4866h;
import p424U5.C6630N;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p533Zf.InterfaceFutureC8297q;
import p568bc.C9920e;
import p568bc.C9922g;
import p603dc.C18088c;
import p609e.C18187E;
import p609e.C18189G;
import p609e.C18203n;
import p692ia.C19132a;
import p712ja.C19446l;
import p722k.ActivityC19609d;
import p753lh.C20390b;
import p757m1.C20535o;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC21971G;
import p837qi.C22829a;
import p865s3.AbstractC23015a;
import p922w2.InterfaceC24286a;
import p943x2.C24878W;
import p943x2.C24900v;
import p984z0.InterfaceC25604n;
import p987z3.C25721W;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/player2/FullScreenVideoActivity;", "Lk/d;", "Lia/a$a;", "Lia/a$c;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FullScreenVideoActivity extends ActivityC19609d implements C19132a.a, C19132a.c {

    /* JADX INFO: renamed from: n0 */
    public static final /* synthetic */ int f48494n0 = 0;

    /* JADX INFO: renamed from: f0 */
    public boolean f48497f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f48498g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f48499h0;

    /* JADX INFO: renamed from: j0 */
    public AbstractC21971G f48501j0;

    /* JADX INFO: renamed from: d0 */
    public final C8543t f48495d0 = C8535l.m11031b(new C0099e(this, 6));

    /* JADX INFO: renamed from: e0 */
    public final C8543t f48496e0 = C8535l.m11031b(new C0100f(this, 7));

    /* JADX INFO: renamed from: i0 */
    public final C9163d0 f48500i0 = new C9163d0(C19965G.f64588a.mo26494b(FullScreenVideoViewModel.class), new C13924h(), new C13923g(), new C13925i());

    /* JADX INFO: renamed from: k0 */
    public final C8543t f48502k0 = C8535l.m11031b(new C0278A(this, 4));

    /* JADX INFO: renamed from: l0 */
    public final C8543t f48503l0 = C8535l.m11031b(new C1548d(this, 3));

    /* JADX INFO: renamed from: m0 */
    public final C13918b f48504m0 = new C13918b();

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class C13917a implements InterfaceC25705F.c {
        public C13917a() {
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onCues(C0231c cueGroup) {
            C19981l.m26525g(cueGroup, "cueGroup");
            AbstractC21971G abstractC21971G = FullScreenVideoActivity.this.f48501j0;
            if (abstractC21971G == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            abstractC21971G.f71673Z.setCues(cueGroup.f853a);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F player, InterfaceC25705F.b bVar) {
            C19981l.m26525g(player, "player");
            if (bVar.f88380a.m32148a(4, 5)) {
                int iM17309b = C13658f1.m17309b(player.getPlaybackState(), player.getPlayWhenReady());
                int i10 = FullScreenVideoActivity.f48494n0;
                FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
                boolean z10 = iM17309b != 2;
                if (z10 != fullScreenVideoActivity.m17534U().isPauseDisplayed()) {
                    fullScreenVideoActivity.m17534U().setPauseDisplayed(z10);
                }
                fullScreenVideoActivity.m17534U().resetFadePlayerControlsJob();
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
                    fullScreenVideoActivity.m17534U().resetIncrementPlaybackPositionJob(new C1549e(fullScreenVideoActivity, 5));
                } else {
                    fullScreenVideoActivity.m17534U().cancelIncrementPlaybackPositionJob();
                    FullScreenVideoViewModel fullScreenVideoViewModelM17534U = fullScreenVideoActivity.m17534U();
                    C2806x mediaBrowser = fullScreenVideoActivity.getMediaBrowser();
                    fullScreenVideoViewModelM17534U.notifyPlaybackPosition(mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L);
                }
                C2806x mediaBrowser2 = fullScreenVideoActivity.getMediaBrowser();
                fullScreenVideoActivity.m17537X(mediaBrowser2 != null ? mediaBrowser2.mo4084O() : null);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y metadata) {
            String string;
            AbstractC21971G abstractC21971G;
            String string2;
            String string3;
            String string4;
            C19981l.m26525g(metadata, "metadata");
            int i10 = FullScreenVideoActivity.f48494n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            FullScreenVideoViewModel fullScreenVideoViewModelM17534U = fullScreenVideoActivity.m17534U();
            CharSequence charSequence = metadata.f89110a;
            String str = "";
            if (charSequence == null || (string4 = charSequence.toString()) == null || (string = C1708A.m2880k0(string4).toString()) == null) {
                string = "";
            }
            fullScreenVideoViewModelM17534U.setMediaTitle(string);
            FullScreenVideoViewModel fullScreenVideoViewModelM17534U2 = fullScreenVideoActivity.m17534U();
            CharSequence charSequence2 = metadata.f89111b;
            if (charSequence2 != null && (string2 = charSequence2.toString()) != null && (string3 = C1708A.m2880k0(string2).toString()) != null) {
                str = string3;
            }
            fullScreenVideoViewModelM17534U2.setMediaSubtitle(str);
            long totalDurationMillis = fullScreenVideoActivity.m17534U().getTotalDurationMillis();
            FullScreenVideoViewModel fullScreenVideoViewModelM17534U3 = fullScreenVideoActivity.m17534U();
            C2806x mediaBrowser = fullScreenVideoActivity.getMediaBrowser();
            fullScreenVideoViewModelM17534U3.setTotalDurationMillis(mediaBrowser != null ? mediaBrowser.getDuration() : 0L);
            if (totalDurationMillis != fullScreenVideoActivity.m17534U().getTotalDurationMillis() && totalDurationMillis == 0 && (abstractC21971G = fullScreenVideoActivity.f48501j0) != null && !abstractC21971G.f71676c0) {
                fullScreenVideoActivity.m17534U().setArePlayerControlsVisible(true);
            }
            Bundle bundle = metadata.f89108J;
            Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE)) : null;
            if (numValueOf == null) {
                C0532k.m1028e();
                return;
            }
            if (numValueOf.intValue() == 2 || numValueOf.intValue() == 7 || numValueOf.intValue() == 6 || numValueOf.intValue() == 3 || numValueOf.intValue() == 4) {
                return;
            }
            if (numValueOf.intValue() != 0) {
                fullScreenVideoActivity.finish();
            } else {
                if (fullScreenVideoActivity.f48497f0) {
                    return;
                }
                fullScreenVideoActivity.finish();
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVideoSizeChanged(C25721W videoSize) {
            C19981l.m26525g(videoSize, "videoSize");
            int i10 = FullScreenVideoActivity.f48494n0;
            FullScreenVideoActivity.this.m17537X(videoSize);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13918b {
        public C13918b() {
        }

        public final void onEventMainThread(FuseEvictionAlertCustomMessageEvent e10) {
            C19981l.m26525g(e10, "e");
            PushNotificationsService.saveFuseDialogEvent(PushType.FuseSlotEvictionAlertCustomMessage, e10.f44293a);
            int i10 = FullScreenVideoActivity.f48494n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            fullScreenVideoActivity.setResult(R.id.full_screen_video_activity_fuse_slot_eviction);
            fullScreenVideoActivity.finish();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$localeChangedFlow$2$1", m24904f = "FullScreenVideoActivity.kt", m24905l = {188}, m24906m = "invokeSuspend")
    public static final class C13919c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Locale>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48507a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48508b;

        /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC24286a<Configuration> {

            /* JADX INFO: renamed from: a */
            public Locale f48510a = Locale.getDefault();

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4694t<Locale> f48511b;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC4694t<? super Locale> interfaceC4694t) {
                this.f48511b = interfaceC4694t;
            }

            @Override // p922w2.InterfaceC24286a
            public final void accept(Configuration configuration) {
                Configuration value = configuration;
                C19981l.m26525g(value, "value");
                Locale locale = value.getLocales().get(0);
                if (C19981l.m26521c(this.f48510a, locale)) {
                    return;
                }
                int i10 = FullScreenVideoActivity.f48494n0;
                Objects.toString(this.f48510a);
                Objects.toString(locale);
                this.f48510a = locale;
                this.f48511b.mo6950e(locale);
            }
        }

        public C13919c(Continuation<? super C13919c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13919c c13919c = FullScreenVideoActivity.this.new C13919c(continuation);
            c13919c.f48508b = obj;
            return c13919c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4694t<? super Locale> interfaceC4694t, Continuation<? super Unit> continuation) {
            return ((C13919c) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48507a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f48508b;
                a aVar = new a(interfaceC4694t);
                FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
                fullScreenVideoActivity.mo12339F(aVar);
                C0283F c0283f = new C0283F(fullScreenVideoActivity, 6, aVar);
                this.f48507a = 1;
                if (C4692r.m6982a(interfaceC4694t, c0283f, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$localeChangedFlow$2$2", m24904f = "FullScreenVideoActivity.kt", m24905l = {C13449BR.impressionIds}, m24906m = "invokeSuspend")
    public static final class C13920d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Locale>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48512a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48513b;

        public C13920d() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13920d c13920d = new C13920d(2, continuation);
            c13920d.f48513b = obj;
            return c13920d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Locale> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C13920d) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48512a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f48513b;
                Locale locale = Locale.getDefault();
                this.f48512a = 1;
                if (interfaceC4866h.emit(locale, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13921e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C13921e() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(true, C1853i.m3073c(-1750232665, true, new C13957c(FullScreenVideoActivity.this), interfaceC25604n2), interfaceC25604n2, 54, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13922f implements C2806x.a {
        public C13922f() {
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: i */
        public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B controller, C2775r4 c2775r4, Bundle args) {
            C19981l.m26525g(controller, "controller");
            C19981l.m26525g(args, "args");
            if (C19981l.m26521c(c2775r4.f9098b, MediaSessionConstants.EVENT_TRACKS_CHANGED)) {
                int i10 = FullScreenVideoActivity.f48494n0;
                FullScreenVideoActivity.this.m17538Y(args);
            }
            return C1363i.m2294e(0);
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: l */
        public final void mo4142l(C2544B controller) {
            C19981l.m26525g(controller, "controller");
            int i10 = FullScreenVideoActivity.f48494n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            C13653e.m17285H((C2806x.a) fullScreenVideoActivity.f48496e0.getValue());
            controller.mo4120m((InterfaceC25705F.c) fullScreenVideoActivity.f48495d0.getValue());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13923g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13923g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return FullScreenVideoActivity.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13924h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13924h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return FullScreenVideoActivity.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13925i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13925i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return FullScreenVideoActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$updateTracks$2", m24904f = "FullScreenVideoActivity.kt", m24905l = {572}, m24906m = "invokeSuspend")
    public static final class C13926j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48519a;

        /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$j$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$updateTracks$2$ccLanguage$1", m24904f = "FullScreenVideoActivity.kt", m24905l = {573}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaPlayerTrackInfo>, Object> {

            /* JADX INFO: renamed from: a */
            public int f48521a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaPlayerTrackInfo> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f48521a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                AbstractC4310e.a<String> aVar = C19446l.f62452a;
                this.f48521a = 1;
                Object objM16692v = C12947Q0.m16692v(C19446l.m25804a(), this);
                return objM16692v == enumC18475a ? enumC18475a : objM16692v;
            }
        }

        public C13926j(Continuation<? super C13926j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenVideoActivity.this.new C13926j(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13926j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48519a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(2, null);
                this.f48519a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            int i11 = FullScreenVideoActivity.f48494n0;
            FullScreenVideoActivity fullScreenVideoActivity = FullScreenVideoActivity.this;
            fullScreenVideoActivity.m17536W(fullScreenVideoActivity.m17534U().getAvailableTrack((MediaPlayerTrackInfo) obj));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoActivity$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13927k extends ContentObserver {

        /* JADX INFO: renamed from: a */
        public final AudioManager f48522a;

        /* JADX INFO: renamed from: b */
        public Integer f48523b;

        public C13927k(Handler handler) {
            super(handler);
            Object systemService = FullScreenVideoActivity.this.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            this.f48522a = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            this.f48523b = -1;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return false;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            AudioManager audioManager = this.f48522a;
            Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getStreamVolume(3)) : null;
            if (C19981l.m26521c(numValueOf, this.f48523b)) {
                return;
            }
            this.f48523b = numValueOf;
            if (audioManager != null) {
                int i10 = FullScreenVideoActivity.f48494n0;
                FullScreenVideoActivity.this.m17533T(audioManager);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static final boolean m17532S(FullScreenVideoActivity fullScreenVideoActivity, InterfaceC1546b interfaceC1546b) {
        return C19981l.m26521c(interfaceC1546b != null ? interfaceC1546b.getState() : null, InterfaceC1546b.b.f5059c) && interfaceC1546b.mo2658a().equals(InterfaceC1546b.a.f5056c);
    }

    /* JADX INFO: renamed from: T */
    public final void m17533T(AudioManager audioManager) {
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMinVolume = audioManager.getStreamMinVolume(3);
        m17534U().setVolumeVectorResId(m17534U().getVolumeAsset(streamVolume, streamMinVolume, audioManager.getStreamMaxVolume(3)));
        boolean z10 = streamVolume == streamMinVolume || audioManager.isStreamMute(3);
        if (z10 != m17534U().isMuteDisplayed()) {
            m17534U().setMuteDisplayed(z10);
        }
    }

    /* JADX INFO: renamed from: U */
    public final FullScreenVideoViewModel m17534U() {
        return (FullScreenVideoViewModel) this.f48500i0.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final void m17535V(C2806x c2806x) {
        C8543t c8543t = this.f48495d0;
        c2806x.mo4094Y((InterfaceC25705F.c) c8543t.getValue());
        C13653e.m17283F((C2806x.a) this.f48496e0.getValue());
        ((InterfaceC25705F.c) c8543t.getValue()).onEvents(c2806x, C13658f1.m17310c(4));
        ((InterfaceC25705F.c) c8543t.getValue()).onMediaMetadataChanged(c2806x.mo4113i0());
        m17538Y(c2806x.m4108g());
    }

    /* JADX INFO: renamed from: W */
    public final void m17536W(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        Objects.toString(mediaPlayerTrackInfo);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable(MediaSessionConstants.COMMAND_ARGUMENT_SET_TEXT_TRACK, mediaPlayerTrackInfo);
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_SET_TEXT_TRACK, bundle), bundle);
        }
        m17534U().setSelectedSubtitleTrack(mediaPlayerTrackInfo);
    }

    /* JADX INFO: renamed from: X */
    public final void m17537X(C25721W c25721w) {
        int i10;
        String str;
        if (c25721w != null) {
            try {
                i10 = c25721w.f88618a;
            } catch (Exception e10) {
                C18088c.m24076c(e10);
                this.f48497f0 = false;
                return;
            }
        } else {
            i10 = 0;
        }
        int i11 = c25721w != null ? c25721w.f88619b : 0;
        float f10 = c25721w != null ? c25721w.f88620c : 1.0f;
        boolean z10 = (i10 == 0 || i11 == 0) ? false : true;
        this.f48497f0 = z10;
        if (z10) {
            str = C22829a.m29134b(i10 * f10) + ":" + i11;
        } else {
            str = null;
        }
        if (str != null) {
            AbstractC21971G abstractC21971G = this.f48501j0;
            if (abstractC21971G != null) {
                abstractC21971G.mo28601o0(str);
            } else {
                C19981l.m26531m("binding");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m17538Y(Bundle bundle) {
        MediaPlayerTrackInfo[] availableTracks;
        if (bundle != null) {
            try {
                availableTracks = PlaybackExtras.readAvailableTracks(bundle);
            } catch (Exception e10) {
                C18088c.m24076c(e10);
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
        C19971b c19971bM1378s = C0748c.m1378s(availableTracks);
        while (c19971bM1378s.hasNext()) {
            MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) c19971bM1378s.next();
            int type = mediaPlayerTrackInfo.getType();
            if (type == 1) {
                String displayName = mediaPlayerTrackInfo.getDisplayName();
                if (displayName != null && displayName.length() != 0) {
                    arrayList.add(mediaPlayerTrackInfo);
                }
            } else if (type == 3 || type == 4) {
                C20535o c20535o = ExtensionsKt.f52459a;
                if ((mediaPlayerTrackInfo.getRoleFlags() & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 16384) {
                    arrayList2.add(mediaPlayerTrackInfo);
                }
            }
        }
        m17534U().setSubtitleTracks(arrayList2);
        m17534U().setLanguageTracks(arrayList);
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C13926j(null), 3);
    }

    /* JADX INFO: renamed from: Z */
    public final void m17539Z(Surface surface) {
        if (getMediaBrowser() != null) {
            MediaPlayerController mediaPlayerController = C13635X.m17273a().f47560b;
            if (mediaPlayerController != null) {
                mediaPlayerController.setVideoOutputSurface(surface);
            }
            this.f48499h0 = surface != null;
        }
    }

    @Override // p692ia.C19132a.a
    public final void onBrowserConnected(C2806x mediaBrowser) {
        C19981l.m26525g(mediaBrowser, "mediaBrowser");
        m17535V(mediaBrowser);
        if (this.f48498g0) {
            AbstractC21971G abstractC21971G = this.f48501j0;
            if (abstractC21971G != null) {
                m17539Z(abstractC21971G.f71675b0.getHolder().getSurface());
            } else {
                C19981l.m26531m("binding");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C18187E c18187e = C18187E.f58494a;
        C18203n.m24221a(this, new C18189G(0, 0, 2, c18187e), new C18189G(0, 0, 2, c18187e));
        super.onCreate(bundle);
        AbstractC21971G abstractC21971G = (AbstractC21971G) C8878g.m11716e(this, R.layout.activity_full_screen_video);
        abstractC21971G.f71675b0.setSecure(true);
        InterfaceC21454i1.b bVar = new InterfaceC21454i1.b(this);
        ComposeView composeView = abstractC21971G.f71672Y;
        composeView.setViewCompositionStrategy(bVar);
        composeView.setContent(new C1852h(687349397, new C13921e(), true));
        SubtitleView subtitlesView = abstractC21971G.f71673Z;
        C19981l.m26524f(subtitlesView, "subtitlesView");
        try {
            subtitlesView.setViewType(2);
        } catch (Throwable unused) {
            subtitlesView.setViewType(1);
        }
        subtitlesView.setCustomTypefaceUris(C9922g.f36236K);
        float f10 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_start);
        float f11 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_end);
        float f12 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_top);
        float f13 = subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_padding_bottom);
        subtitlesView.f32555f = f10;
        subtitlesView.f32556g = f11;
        subtitlesView.f32557h = f12;
        subtitlesView.f32558j = f13;
        subtitlesView.m13041a();
        subtitlesView.setBackgroundRadius(subtitlesView.getResources().getFloat(R.dimen.video_player_subtitle_border_radius));
        this.f48501j0 = abstractC21971G;
        abstractC21971G.f71675b0.getHolder().addCallback(new SurfaceHolderCallbackC13959d(this));
        getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, (C13927k) this.f48502k0.getValue());
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C13961e(this, null), 3);
        AbstractC21971G abstractC21971G2 = this.f48501j0;
        if (abstractC21971G2 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21971G2.f71671X.setOnClickListener(new ViewOnClickListenerC1685m(this, 2));
        Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            m17533T(audioManager);
        }
        C9180n.m12819b(C19446l.m25804a(), null, 3).observe(this, new FullScreenVideoActivity$sam$androidx_lifecycle_Observer$0(new C6630N(this, 6)));
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C13963f(this, null), 3);
        C20390b.m26863b().m26871j(0, this.f48504m0, false);
        Window window = getWindow();
        C24900v c24900v = new C24900v(getWindow().getDecorView());
        C24878W.a cVar = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v) : new C24878W.a(window, c24900v);
        cVar.mo31026c();
        cVar.f84684a.hide(519);
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C2806x mediaBrowser = getMediaBrowser();
        C13653e.m17285H((C2806x.a) this.f48496e0.getValue());
        if (mediaBrowser != null) {
            mediaBrowser.mo4120m((InterfaceC25705F.c) this.f48495d0.getValue());
        }
        getContentResolver().unregisterContentObserver((C13927k) this.f48502k0.getValue());
        C20390b.m26863b().m26873l(this.f48504m0);
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.f48499h0) {
            m17539Z(null);
        }
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f48498g0) {
            AbstractC21971G abstractC21971G = this.f48501j0;
            if (abstractC21971G != null) {
                m17539Z(abstractC21971G.f71675b0.getHolder().getSurface());
            } else {
                C19981l.m26531m("binding");
                throw null;
            }
        }
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStart() {
        super.onStart();
        C19132a.f61309a.getClass();
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            m17535V(c2806x);
            if (this.f48498g0) {
                AbstractC21971G abstractC21971G = this.f48501j0;
                if (abstractC21971G == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                m17539Z(abstractC21971G.f71675b0.getHolder().getSurface());
            }
        } else {
            C19132a.m25372a(this);
            C19132a.m25373b();
        }
        Object systemService = getSystemService("captioning");
        CaptioningManager captioningManager = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
        if (captioningManager != null) {
            FullScreenVideoViewModel fullScreenVideoViewModelM17534U = m17534U();
            CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
            C19981l.m26524f(userStyle, "getUserStyle(...)");
            fullScreenVideoViewModelM17534U.setCaptionStyle(userStyle, Float.valueOf(captioningManager.getFontScale()));
        }
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStop() {
        super.onStop();
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.mo4120m((InterfaceC25705F.c) this.f48495d0.getValue());
        }
        C19132a.m25377f(this);
    }
}
