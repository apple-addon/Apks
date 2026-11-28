package com.apple.android.music.playback.reporting;

import ai.C8541r;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p292Nj.AbstractC4044C;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;", "", "<init>", "()V", "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;", "event", "", "enqueueWork", "(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V", "sendNow", "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "ensureHelper", "()Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "LNj/C;", "dispatcher", "LNj/C;", "getDispatcher$annotations", "LNj/G;", "scope", "LNj/G;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "helper", "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "LNj/r0;", "pendingSendJob", "LNj/r0;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReportingServiceApi26 {
    public static final ReportingServiceApi26 INSTANCE = new ReportingServiceApi26();
    private static final String TAG = "ReportingServiceApi26";
    private static final AbstractC4044C dispatcher;
    private static PlayActivityHelper helper;
    private static InterfaceC4124r0 pendingSendJob;
    private static MediaPlayerContext playerContext;
    private static final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1", m24904f = "ReportingServiceApi26.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C135811 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PlayActivityEvent $event;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
        @InterfaceC18777e(m24903c = "com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1", m24904f = "ReportingServiceApi26.kt", m24905l = {51}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            final /* synthetic */ PlayActivityHelper $pafHelper;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PlayActivityHelper playActivityHelper, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$pafHelper = playActivityHelper;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$pafHelper, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                try {
                    try {
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            long postFrequency = this.$pafHelper.getPostFrequency();
                            this.label = 1;
                            if (C4075S.m6178b(postFrequency, this) == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj);
                        }
                        ReportingServiceApi26.INSTANCE.sendNow();
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception unused) {
                        String unused2 = ReportingServiceApi26.TAG;
                    }
                    ReportingServiceApi26.pendingSendJob = null;
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    ReportingServiceApi26.pendingSendJob = null;
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135811(PlayActivityEvent playActivityEvent, Continuation<? super C135811> continuation) {
            super(2, continuation);
            this.$event = playActivityEvent;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135811(this.$event, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C135811) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            try {
                ReportingServiceApi26 reportingServiceApi26 = ReportingServiceApi26.INSTANCE;
                PlayActivityHelper playActivityHelperEnsureHelper = reportingServiceApi26.ensureHelper();
                playActivityHelperEnsureHelper.recordEvent(this.$event);
                if (playActivityHelperEnsureHelper.shouldSendEventsNow(this.$event)) {
                    InterfaceC4124r0 interfaceC4124r0 = ReportingServiceApi26.pendingSendJob;
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(null);
                    }
                    ReportingServiceApi26.pendingSendJob = null;
                    reportingServiceApi26.sendNow();
                } else {
                    InterfaceC4124r0 interfaceC4124r1 = ReportingServiceApi26.pendingSendJob;
                    if (interfaceC4124r1 == null || !interfaceC4124r1.isActive()) {
                        ReportingServiceApi26.pendingSendJob = C4101g.m6221c(ReportingServiceApi26.scope, null, null, new AnonymousClass1(playActivityHelperEnsureHelper, null), 3);
                    }
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = ReportingServiceApi26.TAG;
            }
            return Unit.f64582a;
        }
    }

    static {
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4044C abstractC4044CMo6127v0 = ExecutorC7857b.f26834b.mo6127v0(1, null);
        dispatcher = abstractC4044CMo6127v0;
        scope = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), abstractC4044CMo6127v0).plus(new C13582x8e6952fb(InterfaceC4046D.a.f13735a)));
    }

    private ReportingServiceApi26() {
    }

    public static final void enqueueWork(PlayActivityEvent event) {
        C19981l.m26525g(event, "event");
        C4101g.m6221c(scope, null, null, new C135811(event, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlayActivityHelper ensureHelper() {
        PlayActivityHelper playActivityHelper = helper;
        if (playActivityHelper != null) {
            return playActivityHelper;
        }
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        PlayActivityHelper playActivityHelper2 = new PlayActivityHelper(mediaPlayerContextCreatePlayerContext);
        playerContext = mediaPlayerContextCreatePlayerContext;
        helper = playActivityHelper2;
        return playActivityHelper2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendNow() {
        PlayActivityHelper playActivityHelper;
        MediaPlayerContext mediaPlayerContext = playerContext;
        if (mediaPlayerContext == null || (playActivityHelper = helper) == null || !mediaPlayerContext.canMakeNetworkRequestWithCurrentConditions()) {
            return;
        }
        playActivityHelper.sendEvents();
    }

    private static /* synthetic */ void getDispatcher$annotations() {
    }
}
