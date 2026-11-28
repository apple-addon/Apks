package com.apple.android.music.playback.player.recorder;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15327c;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20307b;
import p067D1.C0767v;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;", "", "<init>", "()V", "getPostFrequency", "", "getPostFrequencyKT", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldPostAllPlayStartEvents", "", "shouldPostAllPlayStartEventsKT", "getFeedRequestPostUrl", "", "getFeedRequestPostUrlKT", "sendEventData", "eventData", "", "sendEventDataKT", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayActivityEventRecorder {
    private static final long DEFAULT_POST_FREQUENCY_MS = 90000;
    private static final String FEED_REQUEST_POST_URL_KEY = "play-activity-feed-request-post-url";
    private static final String POST_ALL_PLAY_STARTS_KEY = "play-activity-feed-post-all-play-starts";
    private static final String POST_FREQUENCY_KEY = "play-activity-feed-post-frequency";
    private static final String TAG = "SVPlayActivityEventRecorder";

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1", m24904f = "PlayActivityEventRecorder.kt", m24905l = {88}, m24906m = "invokeSuspend")
    public static final class C135431 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {
        int label;

        public C135431(Continuation<? super C135431> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new C135431(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((C135431) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            this.label = 1;
            Object feedRequestPostUrlKT = playActivityEventRecorder.getFeedRequestPostUrlKT(this);
            return feedRequestPostUrlKT == enumC18475a ? enumC18475a : feedRequestPostUrlKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrlKT$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", m24904f = "PlayActivityEventRecorder.kt", m24905l = {98}, m24906m = "getFeedRequestPostUrlKT")
    public static final class C135441 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C135441(Continuation<? super C135441> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayActivityEventRecorder.this.getFeedRequestPostUrlKT(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)J"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1", m24904f = "PlayActivityEventRecorder.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class C135451 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Long>, Object> {
        int label;

        public C135451(Continuation<? super C135451> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new C135451(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Long> continuation) {
            return ((C135451) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            this.label = 1;
            Object postFrequencyKT = playActivityEventRecorder.getPostFrequencyKT(this);
            return postFrequencyKT == enumC18475a ? enumC18475a : postFrequencyKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequencyKT$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", m24904f = "PlayActivityEventRecorder.kt", m24905l = {52}, m24906m = "getPostFrequencyKT")
    public static final class C135461 extends AbstractC18775c {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C135461(Continuation<? super C135461> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayActivityEventRecorder.this.getPostFrequencyKT(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1", m24904f = "PlayActivityEventRecorder.kt", m24905l = {111}, m24906m = "invokeSuspend")
    public static final class C135471 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Map<String, Object> $eventData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135471(Map<String, ? extends Object> map, Continuation<? super C135471> continuation) {
            super(2, continuation);
            this.$eventData = map;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new C135471(this.$eventData, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((C135471) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            Map<String, ? extends Object> map = this.$eventData;
            this.label = 1;
            Object objSendEventDataKT = playActivityEventRecorder.sendEventDataKT(map, this);
            return objSendEventDataKT == enumC18475a ? enumC18475a : objSendEventDataKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2", m24904f = "PlayActivityEventRecorder.kt", m24905l = {127, C13449BR.footnote}, m24906m = "invokeSuspend")
    public static final class C135482 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Map<String, Object> $eventData;
        Object L$0;
        int label;
        final /* synthetic */ PlayActivityEventRecorder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135482(Map<String, ? extends Object> map, PlayActivityEventRecorder playActivityEventRecorder, Continuation<? super C135482> continuation) {
            super(2, continuation);
            this.$eventData = map;
            this.this$0 = playActivityEventRecorder;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135482(this.$eventData, this.this$0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((C135482) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            PlayActivityEventRecorderResponse.Companion companion;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        companion = (PlayActivityEventRecorderResponse.Companion) this.L$0;
                        C8541r.m11034b(obj);
                    }
                    return Boolean.valueOf(companion.toEventRecorderResponse((C23313f) obj));
                }
                C8541r.m11034b(obj);
                if (this.$eventData.isEmpty()) {
                    return Boolean.FALSE;
                }
                PlayActivityEventRecorder playActivityEventRecorder = this.this$0;
                this.label = 1;
                obj = playActivityEventRecorder.getFeedRequestPostUrlKT(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
                String str = (String) obj;
                if (str == null || str.length() == 0) {
                    return Boolean.FALSE;
                }
                C15325a c15325a = new C15325a();
                c15325a.m19187a(this.$eventData);
                byte[] bArrM19202h = C15327c.m19202h(c15325a);
                PlayActivityEventRecorderResponse.Companion companion2 = PlayActivityEventRecorderResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29622e(Request.Method.POST);
                aVar.m29623f(str);
                aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
                aVar.m29620c("X-Guid", C20236f0.m26744z().m6894a().m16345a());
                C19981l.m26522d(bArrM19202h);
                aVar.m29619b(bArrM19202h);
                C23309b c23309bM29618a = aVar.m29618a();
                this.L$0 = companion2;
                this.label = 2;
                obj = AbstractC23310c.m29616a(c23309bM29618a, this);
                if (obj != enumC18475a) {
                    companion = companion2;
                    return Boolean.valueOf(companion.toEventRecorderResponse((C23313f) obj));
                }
                return enumC18475a;
            } catch (IOException unused) {
                return Boolean.FALSE;
            } catch (Exception unused2) {
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1", m24904f = "PlayActivityEventRecorder.kt", m24905l = {66}, m24906m = "invokeSuspend")
    public static final class C135491 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
        int label;

        public C135491(Continuation<? super C135491> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new C135491(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((C135491) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            this.label = 1;
            Object objShouldPostAllPlayStartEventsKT = playActivityEventRecorder.shouldPostAllPlayStartEventsKT(this);
            return objShouldPostAllPlayStartEventsKT == enumC18475a ? enumC18475a : objShouldPostAllPlayStartEventsKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", m24904f = "PlayActivityEventRecorder.kt", m24905l = {76}, m24906m = "shouldPostAllPlayStartEventsKT")
    public static final class C135501 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C135501(Continuation<? super C135501> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayActivityEventRecorder.this.shouldPostAllPlayStartEventsKT(this);
        }
    }

    public final String getFeedRequestPostUrl() {
        Thread.currentThread().getName();
        C7858c c7858c = C4087Y.f13770a;
        String str = (String) C4101g.m6222d(ExecutorC7857b.f26834b, new C135431(null));
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFeedRequestPostUrlKT(Continuation<? super String> continuation) {
        C135441 c135441;
        if (continuation instanceof C135441) {
            c135441 = (C135441) continuation;
            int i10 = c135441.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135441.label = i10 - Integer.MIN_VALUE;
            } else {
                c135441 = new C135441(continuation);
            }
        } else {
            c135441 = new C135441(continuation);
        }
        Object objM26789b = c135441.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135441.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM26789b);
                C20307b c20307bM1394e = C0767v.m1394e();
                c135441.label = 1;
                objM26789b = C20307b.m26789b(c20307bM1394e, null, c135441, 3);
                if (objM26789b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM26789b);
            }
            return (String) ((Bag) objM26789b).valueFromPath("", FEED_REQUEST_POST_URL_KEY);
        } catch (Exception unused) {
            return null;
        }
    }

    public final long getPostFrequency() {
        Thread.currentThread().getName();
        C7858c c7858c = C4087Y.f13770a;
        return ((Number) C4101g.m6222d(ExecutorC7857b.f26834b, new C135451(null))).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPostFrequencyKT(Continuation<? super Long> continuation) {
        C135461 c135461;
        long j10;
        long jDoubleValue;
        if (continuation instanceof C135461) {
            c135461 = (C135461) continuation;
            int i10 = c135461.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135461.label = i10 - Integer.MIN_VALUE;
            } else {
                c135461 = new C135461(continuation);
            }
        } else {
            c135461 = new C135461(continuation);
        }
        Object objM26789b = c135461.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135461.label;
        if (i11 == 0) {
            C8541r.m11034b(objM26789b);
            try {
                C20307b c20307bM1394e = C0767v.m1394e();
                c135461.J$0 = DEFAULT_POST_FREQUENCY_MS;
                c135461.label = 1;
                objM26789b = C20307b.m26789b(c20307bM1394e, null, c135461, 3);
                if (objM26789b == enumC18475a) {
                    return enumC18475a;
                }
                j10 = 90000;
            } catch (Exception e10) {
                e = e10;
                j10 = 90000;
                e.toString();
                jDoubleValue = j10;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c135461.J$0;
            try {
                C8541r.m11034b(objM26789b);
            } catch (Exception e11) {
                e = e11;
                e.toString();
                jDoubleValue = j10;
            }
        }
        jDoubleValue = ((long) ((Number) ((Bag) objM26789b).valueFromPath(new Double(0.0d), POST_FREQUENCY_KEY)).doubleValue()) * 1000;
        return new Long(jDoubleValue);
    }

    public final boolean sendEventData(Map<String, ? extends Object> eventData) {
        C19981l.m26525g(eventData, "eventData");
        Thread.currentThread().getName();
        C7858c c7858c = C4087Y.f13770a;
        return ((Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C135471(eventData, null))).booleanValue();
    }

    public final Object sendEventDataKT(Map<String, ? extends Object> map, Continuation<? super Boolean> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C135482(map, this, null), continuation);
    }

    public final boolean shouldPostAllPlayStartEvents() {
        Thread.currentThread().getName();
        C7858c c7858c = C4087Y.f13770a;
        Boolean bool = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C135491(null));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object shouldPostAllPlayStartEventsKT(Continuation<? super Boolean> continuation) {
        C135501 c135501;
        if (continuation instanceof C135501) {
            c135501 = (C135501) continuation;
            int i10 = c135501.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135501.label = i10 - Integer.MIN_VALUE;
            } else {
                c135501 = new C135501(continuation);
            }
        } else {
            c135501 = new C135501(continuation);
        }
        Object objM26789b = c135501.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135501.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM26789b);
                C20307b c20307bM1394e = C0767v.m1394e();
                c135501.label = 1;
                objM26789b = C20307b.m26789b(c20307bM1394e, null, c135501, 3);
                if (objM26789b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM26789b);
            }
            Boolean bool = (Boolean) ((Bag) objM26789b).valueFromPath(Boolean.FALSE, POST_ALL_PLAY_STARTS_KEY);
            bool.booleanValue();
            return bool;
        } catch (Exception unused) {
            return null;
        }
    }
}
