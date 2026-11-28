package com.apple.android.music.playback.reporting;

import Nj.C;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.S;
import Nj.Y;
import Xj.b;
import Xj.c;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;", "", "<init>", "()V", "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;", "event", "", "enqueueWork", "(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V", "sendNow", "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "ensureHelper", "()Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "LNj/C;", "dispatcher", "LNj/C;", "getDispatcher$annotations", "LNj/G;", "scope", "LNj/G;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "helper", "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;", "LNj/r0;", "pendingSendJob", "LNj/r0;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportingServiceApi26 {
    public static final ReportingServiceApi26 INSTANCE = new ReportingServiceApi26();
    private static final String TAG = "ReportingServiceApi26";
    private static final C dispatcher;
    private static PlayActivityHelper helper;
    private static InterfaceC1721r0 pendingSendJob;
    private static MediaPlayerContext playerContext;
    private static final G scope;

    /* JADX INFO: renamed from: com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1", f = "ReportingServiceApi26.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PlayActivityEvent $event;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1$1", f = "ReportingServiceApi26.kt", l = {51}, m = "invokeSuspend")
        public static final class C05491 extends i implements p<G, Continuation<? super Unit>, Object> {
            final /* synthetic */ PlayActivityHelper $pafHelper;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05491(PlayActivityHelper playActivityHelper, Continuation<? super C05491> continuation) {
                super(2, continuation);
                this.$pafHelper = playActivityHelper;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C05491(this.$pafHelper, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C05491) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                try {
                    try {
                        if (i10 == 0) {
                            r.b(obj);
                            long postFrequency = this.$pafHelper.getPostFrequency();
                            this.label = 1;
                            if (S.b(postFrequency, this) == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r.b(obj);
                        }
                        ReportingServiceApi26.INSTANCE.sendNow();
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception unused) {
                        String unused2 = ReportingServiceApi26.TAG;
                    }
                    ReportingServiceApi26.pendingSendJob = null;
                    return Unit.f62964a;
                } catch (Throwable th2) {
                    ReportingServiceApi26.pendingSendJob = null;
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PlayActivityEvent playActivityEvent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = playActivityEvent;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$event, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            try {
                ReportingServiceApi26 reportingServiceApi26 = ReportingServiceApi26.INSTANCE;
                PlayActivityHelper playActivityHelperEnsureHelper = reportingServiceApi26.ensureHelper();
                playActivityHelperEnsureHelper.recordEvent(this.$event);
                if (playActivityHelperEnsureHelper.shouldSendEventsNow(this.$event)) {
                    InterfaceC1721r0 interfaceC1721r0 = ReportingServiceApi26.pendingSendJob;
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(null);
                    }
                    ReportingServiceApi26.pendingSendJob = null;
                    reportingServiceApi26.sendNow();
                } else {
                    InterfaceC1721r0 interfaceC1721r1 = ReportingServiceApi26.pendingSendJob;
                    if (interfaceC1721r1 == null || !interfaceC1721r1.isActive()) {
                        ReportingServiceApi26.pendingSendJob = C1699g.c(ReportingServiceApi26.scope, null, null, new C05491(playActivityHelperEnsureHelper, null), 3);
                    }
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = ReportingServiceApi26.TAG;
            }
            return Unit.f62964a;
        }
    }

    static {
        c cVar = Y.f13596a;
        C cV0 = b.f26480b.v0(1, null);
        dispatcher = cV0;
        scope = H.a(ei.e.a.C0675a.c(Gj.p.c(), cV0).plus(new ReportingServiceApi26$special$$inlined$CoroutineExceptionHandler$1(D.a.f13561a)));
    }

    private ReportingServiceApi26() {
    }

    public static final void enqueueWork(PlayActivityEvent event) {
        l.g(event, "event");
        C1699g.c(scope, null, null, new AnonymousClass1(event, null), 3);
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
