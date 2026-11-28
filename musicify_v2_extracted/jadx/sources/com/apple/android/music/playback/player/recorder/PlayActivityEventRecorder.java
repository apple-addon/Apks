package com.apple.android.music.playback.player.recorder;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p242la.C5335f0;
import p308oi.p;
import p400tb.b;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;", "", "<init>", "()V", "getPostFrequency", "", "getPostFrequencyKT", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldPostAllPlayStartEvents", "", "shouldPostAllPlayStartEventsKT", "getFeedRequestPostUrl", "", "getFeedRequestPostUrlKT", "sendEventData", "eventData", "", "sendEventDataKT", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayActivityEventRecorder {
    private static final long DEFAULT_POST_FREQUENCY_MS = 90000;
    private static final String FEED_REQUEST_POST_URL_KEY = "play-activity-feed-request-post-url";
    private static final String POST_ALL_PLAY_STARTS_KEY = "play-activity-feed-post-all-play-starts";
    private static final String POST_FREQUENCY_KEY = "play-activity-feed-post-frequency";
    private static final String TAG = "SVPlayActivityEventRecorder";

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrl$1", f = "PlayActivityEventRecorder.kt", l = {88}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super String>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new AnonymousClass1(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            this.label = 1;
            Object feedRequestPostUrlKT = playActivityEventRecorder.getFeedRequestPostUrlKT(this);
            return feedRequestPostUrlKT == aVar ? aVar : feedRequestPostUrlKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getFeedRequestPostUrlKT$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", f = "PlayActivityEventRecorder.kt", l = {98}, m = "getFeedRequestPostUrlKT")
    public static final class C38671 extends c {
        int label;
        /* synthetic */ Object result;

        public C38671(Continuation<? super C38671> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayActivityEventRecorder.this.getFeedRequestPostUrlKT(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)J"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequency$1", f = "PlayActivityEventRecorder.kt", l = {40}, m = "invokeSuspend")
    public static final class C38681 extends i implements p<G, Continuation<? super Long>, Object> {
        int label;

        public C38681(Continuation<? super C38681> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new C38681(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Long> continuation) {
            return ((C38681) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            this.label = 1;
            Object postFrequencyKT = playActivityEventRecorder.getPostFrequencyKT(this);
            return postFrequencyKT == aVar ? aVar : postFrequencyKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$getPostFrequencyKT$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", f = "PlayActivityEventRecorder.kt", l = {52}, m = "getPostFrequencyKT")
    public static final class C38691 extends c {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C38691(Continuation<? super C38691> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayActivityEventRecorder.this.getPostFrequencyKT(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventData$1", f = "PlayActivityEventRecorder.kt", l = {111}, m = "invokeSuspend")
    public static final class C38701 extends i implements p<G, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Map<String, Object> $eventData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38701(Map<String, ? extends Object> map, Continuation<? super C38701> continuation) {
            super(2, continuation);
            this.$eventData = map;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new C38701(this.$eventData, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((C38701) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            Map<String, ? extends Object> map = this.$eventData;
            this.label = 1;
            Object objSendEventDataKT = playActivityEventRecorder.sendEventDataKT(map, this);
            return objSendEventDataKT == aVar ? aVar : objSendEventDataKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$sendEventDataKT$2", f = "PlayActivityEventRecorder.kt", l = {127, BR.footnote}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Map<String, Object> $eventData;
        Object L$0;
        int label;
        final /* synthetic */ PlayActivityEventRecorder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<String, ? extends Object> map, PlayActivityEventRecorder playActivityEventRecorder, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$eventData = map;
            this.this$0 = playActivityEventRecorder;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$eventData, this.this$0, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            PlayActivityEventRecorderResponse.Companion companion;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        r.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        companion = (PlayActivityEventRecorderResponse.Companion) this.L$0;
                        r.b(obj);
                    }
                    return Boolean.valueOf(companion.toEventRecorderResponse((f) obj));
                }
                r.b(obj);
                if (this.$eventData.isEmpty()) {
                    return Boolean.FALSE;
                }
                PlayActivityEventRecorder playActivityEventRecorder = this.this$0;
                this.label = 1;
                obj = playActivityEventRecorder.getFeedRequestPostUrlKT(this);
                if (obj != aVar) {
                }
                return aVar;
                String str = (String) obj;
                if (str == null || str.length() == 0) {
                    return Boolean.FALSE;
                }
                com.apple.android.music.storeapi.bplist.a aVar2 = new com.apple.android.music.storeapi.bplist.a();
                aVar2.a(this.$eventData);
                byte[] bArrH = com.apple.android.music.storeapi.bplist.c.h(aVar2);
                PlayActivityEventRecorderResponse.Companion companion2 = PlayActivityEventRecorderResponse.INSTANCE;
                tb.c.a aVar3 = new tb.c.a();
                aVar3.e(Request.Method.POST);
                aVar3.f(str);
                aVar3.c("Content-Type", AppleHeaderName.ContentTypePlist);
                aVar3.c("X-Guid", C5335f0.z().a().a());
                l.d(bArrH);
                aVar3.b(bArrH);
                b bVarA = aVar3.a();
                this.L$0 = companion2;
                this.label = 2;
                obj = p400tb.c.a(bVarA, this);
                if (obj != aVar) {
                    companion = companion2;
                    return Boolean.valueOf(companion.toEventRecorderResponse((f) obj));
                }
                return aVar;
            } catch (IOException unused) {
                return Boolean.FALSE;
            } catch (Exception unused2) {
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1", f = "PlayActivityEventRecorder.kt", l = {66}, m = "invokeSuspend")
    public static final class C38711 extends i implements p<G, Continuation<? super Boolean>, Object> {
        int label;

        public C38711(Continuation<? super C38711> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayActivityEventRecorder.this.new C38711(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((C38711) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            PlayActivityEventRecorder playActivityEventRecorder = PlayActivityEventRecorder.this;
            this.label = 1;
            Object objShouldPostAllPlayStartEventsKT = playActivityEventRecorder.shouldPostAllPlayStartEventsKT(this);
            return objShouldPostAllPlayStartEventsKT == aVar ? aVar : objShouldPostAllPlayStartEventsKT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder", f = "PlayActivityEventRecorder.kt", l = {76}, m = "shouldPostAllPlayStartEventsKT")
    public static final class C38721 extends c {
        int label;
        /* synthetic */ Object result;

        public C38721(Continuation<? super C38721> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayActivityEventRecorder.this.shouldPostAllPlayStartEventsKT(this);
        }
    }

    public final String getFeedRequestPostUrl() {
        Thread.currentThread().getName();
        Xj.c cVar = Y.f13596a;
        String str = (String) C1699g.d(Xj.b.f26480b, new AnonymousClass1(null));
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFeedRequestPostUrlKT(Continuation<? super String> continuation) {
        C38671 c38671;
        if (continuation instanceof C38671) {
            c38671 = (C38671) continuation;
            int i10 = c38671.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38671.label = i10 - Integer.MIN_VALUE;
            } else {
                c38671 = new C38671(continuation);
            }
        } else {
            c38671 = new C38671(continuation);
        }
        Object objB = c38671.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c38671.label;
        try {
            if (i11 == 0) {
                r.b(objB);
                p243lb.b bVarE = v.e();
                c38671.label = 1;
                objB = p243lb.b.b(bVarE, null, c38671, 3);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objB);
            }
            return (String) ((Bag) objB).valueFromPath("", FEED_REQUEST_POST_URL_KEY);
        } catch (Exception unused) {
            return null;
        }
    }

    public final long getPostFrequency() {
        Thread.currentThread().getName();
        Xj.c cVar = Y.f13596a;
        return ((Number) C1699g.d(Xj.b.f26480b, new C38681(null))).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPostFrequencyKT(Continuation<? super Long> continuation) {
        C38691 c38691;
        long j10;
        long jDoubleValue;
        if (continuation instanceof C38691) {
            c38691 = (C38691) continuation;
            int i10 = c38691.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38691.label = i10 - Integer.MIN_VALUE;
            } else {
                c38691 = new C38691(continuation);
            }
        } else {
            c38691 = new C38691(continuation);
        }
        Object objB = c38691.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c38691.label;
        if (i11 == 0) {
            r.b(objB);
            try {
                p243lb.b bVarE = v.e();
                c38691.J$0 = DEFAULT_POST_FREQUENCY_MS;
                c38691.label = 1;
                objB = p243lb.b.b(bVarE, null, c38691, 3);
                if (objB == aVar) {
                    return aVar;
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
            j10 = c38691.J$0;
            try {
                r.b(objB);
            } catch (Exception e11) {
                e = e11;
                e.toString();
                jDoubleValue = j10;
            }
        }
        jDoubleValue = ((long) ((Number) ((Bag) objB).valueFromPath(new Double(0.0d), POST_FREQUENCY_KEY)).doubleValue()) * 1000;
        return new Long(jDoubleValue);
    }

    public final boolean sendEventData(Map<String, ? extends Object> eventData) {
        l.g(eventData, "eventData");
        Thread.currentThread().getName();
        Xj.c cVar = Y.f13596a;
        return ((Boolean) C1699g.d(Xj.b.f26480b, new C38701(eventData, null))).booleanValue();
    }

    public final Object sendEventDataKT(Map<String, ? extends Object> map, Continuation<? super Boolean> continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new AnonymousClass2(map, this, null), continuation);
    }

    public final boolean shouldPostAllPlayStartEvents() {
        Thread.currentThread().getName();
        Xj.c cVar = Y.f13596a;
        Boolean bool = (Boolean) C1699g.d(Xj.b.f26480b, new C38711(null));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object shouldPostAllPlayStartEventsKT(Continuation<? super Boolean> continuation) {
        C38721 c38721;
        if (continuation instanceof C38721) {
            c38721 = (C38721) continuation;
            int i10 = c38721.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38721.label = i10 - Integer.MIN_VALUE;
            } else {
                c38721 = new C38721(continuation);
            }
        } else {
            c38721 = new C38721(continuation);
        }
        Object objB = c38721.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c38721.label;
        try {
            if (i11 == 0) {
                r.b(objB);
                p243lb.b bVarE = v.e();
                c38721.label = 1;
                objB = p243lb.b.b(bVarE, null, c38721, 3);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objB);
            }
            Boolean bool = (Boolean) ((Bag) objB).valueFromPath(Boolean.FALSE, POST_ALL_PLAY_STARTS_KEY);
            bool.booleanValue();
            return bool;
        } catch (Exception unused) {
            return null;
        }
    }
}
