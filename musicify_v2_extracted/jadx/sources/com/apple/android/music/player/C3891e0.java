package com.apple.android.music.player;

import J4.A1;
import J4.C1377b2;
import J4.C1452q2;
import J4.C1468u;
import J4.G2;
import J4.T1;
import J4.r4;
import J4.s4;
import J4.v4;
import Nj.C1699g;
import Sa.C2134h;
import Uj.C2505d;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.BrowserMediaProvider;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.RecentlyPlayedMediaProvider;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import com.apple.android.music.utils.C4177u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p031b7.C3064b;
import p509z3.C7056t;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.player.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3891e0 implements A1.b.InterfaceC0072b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f46373d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3946m0 f46374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f46375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2505d f46376c;

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onGetChildren$1$1", f = "MediaSessionCallbacks.kt", l = {BR.hideDivider}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super C1468u<Uf.E<C7059w>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BrowserMediaProvider f46378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f46379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ A1.a f46380d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BrowserMediaProvider browserMediaProvider, String str, A1.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46378b = browserMediaProvider;
            this.f46379c = str;
            this.f46380d = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46378b, this.f46379c, this.f46380d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super C1468u<Uf.E<C7059w>>> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f46377a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f46377a = 1;
                obj = this.f46378b.provideMediaForParentId(this.f46379c, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return C1468u.d(p042bi.v.M0((List) obj), this.f46380d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onSearch$1", f = "MediaSessionCallbacks.kt", l = {BR.maskCornerRadiusTop}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super C1468u<Void>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f46382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ A1.a f46383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ A1.b f46384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C1452q2.e f46385e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, A1.a aVar, A1.b bVar, C1452q2.e eVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f46382b = str;
            this.f46383c = aVar;
            this.f46384d = bVar;
            this.f46385e = eVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f46382b, this.f46383c, this.f46384d, this.f46385e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super C1468u<Void>> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f46381a;
            A1.a aVar2 = this.f46383c;
            String str = this.f46382b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String strA = null;
                Bundle bundle = aVar2 != null ? aVar2.f7985a : null;
                this.f46381a = 1;
                Ea.b bVar = Ea.b.f3295a;
                bVar.getClass();
                if (bundle != null) {
                    Ea.b.l(bundle);
                    Ea.b.c.a aVar3 = Ea.b.c.Companion;
                    String strJ = Ea.b.j(bundle);
                    if (strJ == null) {
                        strJ = "";
                    }
                    aVar3.getClass();
                    strA = Ea.b.c.a.a(strJ);
                }
                obj = bVar.m(Ea.b.g(str, strA, bundle), strA, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            int length = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? 0 : data.length;
            A1.b bVar2 = this.f46384d;
            String str2 = bVar2.f8937a.f8085i;
            F3.m.n(!TextUtils.isEmpty(str));
            F3.m.n(length >= 0);
            C1377b2 c1377b2 = (C1377b2) bVar2.f8937a;
            C1452q2.e eVarK = this.f46385e;
            eVarK.getClass();
            if (!c1377b2.f8073A || !c1377b2.o(eVarK) || (eVarK = c1377b2.k()) != null) {
                c1377b2.f(eVarK, new T1(str, length, aVar2));
            }
            return new C1468u(0, SystemClock.elapsedRealtime(), null, null, null, 1);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1", f = "MediaSessionCallbacks.kt", l = {465, 472}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f46387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M6.d f46388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ BaseContentItem f46389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C3891e0 f46390e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ C1452q2 f46391f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Integer f46392g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary.f f46393h;

        /* JADX INFO: renamed from: com.apple.android.music.player.e0$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1$1", f = "MediaSessionCallbacks.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C3891e0 f46394a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1452q2 f46395b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Integer f46396c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ MediaLibrary.f f46397d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3891e0 c3891e0, C1452q2 c1452q2, Integer num, MediaLibrary.f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46394a = c3891e0;
                this.f46395b = c1452q2;
                this.f46396c = num;
                this.f46397d = fVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46394a, this.f46395b, this.f46396c, this.f46397d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Integer> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                MediaLibrary.f fVar = this.f46397d;
                this.f46394a.t(this.f46395b, new C3301m0(fVar, 2));
                return new Integer(Log.d("e0", "toggleCurrentItemFavoriteState() Success: old=" + this.f46396c + " new=" + fVar));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(MediaLibrary mediaLibrary, M6.d dVar, PlaybackItem playbackItem, C3891e0 c3891e0, C1452q2 c1452q2, Integer num, MediaLibrary.f fVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f46387b = mediaLibrary;
            this.f46388c = dVar;
            this.f46389d = (BaseContentItem) playbackItem;
            this.f46390e = c3891e0;
            this.f46391f = c1452q2;
            this.f46392g = num;
            this.f46393h = fVar;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f46387b, this.f46388c, this.f46389d, this.f46390e, this.f46391f, this.f46392g, this.f46393h, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            if (r10 == r0) goto L18;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f46386a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> L5b
                goto L55
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> L5b
                goto L3a
            L1c:
                p020ai.r.b(r10)
                com.apple.android.medialibrary.library.MediaLibrary r10 = r9.f46387b     // Catch: java.lang.Exception -> L5b
                M6.d r1 = r9.f46388c     // Catch: java.lang.Exception -> L5b
                java.util.List r1 = java.util.Collections.singletonList(r1)     // Catch: java.lang.Exception -> L5b
                com.apple.android.music.model.BaseContentItem r4 = r9.f46389d     // Catch: java.lang.Exception -> L5b
                java.util.List r4 = Bd.c.l(r4)     // Catch: java.lang.Exception -> L5b
                zh.m r10 = r10.b(r1, r4)     // Catch: java.lang.Exception -> L5b
                r9.f46386a = r3     // Catch: java.lang.Exception -> L5b
                java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r9)     // Catch: java.lang.Exception -> L5b
                if (r10 != r0) goto L3a
                goto L54
            L3a:
                com.apple.android.music.player.e0 r4 = r9.f46390e     // Catch: java.lang.Exception -> L5b
                com.apple.android.music.player.m0 r10 = r4.f46374a     // Catch: java.lang.Exception -> L5b
                Oj.d r10 = r10.f47007y     // Catch: java.lang.Exception -> L5b
                com.apple.android.music.player.e0$d$a r3 = new com.apple.android.music.player.e0$d$a     // Catch: java.lang.Exception -> L5b
                J4.q2 r5 = r9.f46391f     // Catch: java.lang.Exception -> L5b
                java.lang.Integer r6 = r9.f46392g     // Catch: java.lang.Exception -> L5b
                com.apple.android.medialibrary.library.MediaLibrary$f r7 = r9.f46393h     // Catch: java.lang.Exception -> L5b
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L5b
                r9.f46386a = r2     // Catch: java.lang.Exception -> L5b
                java.lang.Object r10 = Nj.C1699g.f(r10, r3, r9)     // Catch: java.lang.Exception -> L5b
                if (r10 != r0) goto L55
            L54:
                return r0
            L55:
                java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Exception -> L5b
                r10.intValue()     // Catch: java.lang.Exception -> L5b
                goto L60
            L5b:
                r0 = move-exception
                r9 = r0
                r9.getMessage()
            L60:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.C3891e0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C3891e0(C3946m0 sessionManager) {
        kotlin.jvm.internal.l.g(sessionManager, "sessionManager");
        this.f46374a = sessionManager;
        this.f46375b = p020ai.l.b(new C2134h(3));
        Nj.L0 l0C = Gj.p.c();
        Xj.c cVar = Nj.Y.f13596a;
        Xj.b.f26480b.getClass();
        this.f46376c = Nj.H.a(ei.e.a.C0675a.c(l0C, Xj.j.f26494b.v0(1, "MediaSessionCallback")).plus(new c(Nj.D.a.f13561a)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // J4.C1452q2.b
    public final Zf.o a(C1452q2 session, C1452q2.e controller, r4 r4Var, Bundle args) {
        String subscriptionStoreId;
        MediaLibrary mediaLibraryD0;
        PlayerQueueItem currentItem;
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(args, "args");
        String str = session.f8937a.f8085i;
        String str2 = r4Var.f8990b;
        int iHashCode = str2.hashCode();
        C2505d c2505d = this.f46376c;
        int i10 = 2;
        C3946m0 c3946m0 = this.f46374a;
        switch (iHashCode) {
            case -1877272885:
                if (str2.equals(MediaSessionConstants.ACTION_SHUFFLE)) {
                    if (!session.c().getShuffleModeEnabled()) {
                        session.c().setShuffleModeEnabled(true);
                    } else {
                        session.c().setShuffleModeEnabled(false);
                    }
                }
                break;
            case -1595476124:
                if (str2.equals(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL)) {
                    c3946m0.f46992h.setVocalAttenuationLevel(args.getFloat(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL));
                }
                break;
            case -1387471149:
                if (str2.equals(MediaSessionConstants.ACTION_CROSSFADE_STATE)) {
                    c3946m0.f46992h.setCrossFadeState(args.getInt(MediaSessionConstants.ACTION_CROSSFADE_STATE_ARG, 0));
                }
                break;
            case -1344481529:
                if (str2.equals(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS)) {
                    PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) args.getParcelable(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER);
                    int i11 = args.getInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE);
                    if (playbackQueueItemProvider != null) {
                        c3946m0.f46992h.addQueueItems(playbackQueueItemProvider, i11);
                    }
                }
                break;
            case -1276639986:
                if (str2.equals(MediaSessionConstants.ACTION_PLAY_PROVIDER)) {
                    PlaybackQueueItemProvider playbackQueueItemProvider2 = (PlaybackQueueItemProvider) args.getParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER);
                    int i12 = args.getInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 1);
                    int i13 = args.getInt(MediaSessionConstants.ACTION_ARGUMENT_START_PLAYBACK_POSITION, -1);
                    boolean z10 = args.getBoolean(MediaSessionConstants.ACTION_ARGUMENT_FORCE_PLAY_LOCALLY, false);
                    if (playbackQueueItemProvider2 != null) {
                        playbackQueueItemProvider2.getId();
                    }
                    if (z10) {
                        c3946m0.getClass();
                        C1699g.c(c3946m0.f47006x, null, null, new C3956n0(c3946m0, true, null), 3);
                        C1699g.c(c3946m0.f47008z, null, null, new C3967t0(false, c3946m0, playbackQueueItemProvider2, i13, i12, null), 3);
                    } else if (playbackQueueItemProvider2 != null) {
                        if (i13 == -1) {
                            c3946m0.f46992h.prepare(playbackQueueItemProvider2, i12, true);
                        } else {
                            c3946m0.f46992h.prepare(playbackQueueItemProvider2, i12, true, i13);
                        }
                    }
                }
                break;
            case -1148627285:
                if (str2.equals(MediaSessionConstants.COMMAND_SET_PAUSE_REASON)) {
                    c3946m0.f46992h.setPauseReason(args.getInt(MediaSessionConstants.COMMAND_SET_PAUSE_REASON_ARGUMENT1, 0));
                }
                break;
            case -1127877654:
                if (str2.equals(MediaSessionConstants.ACTION_FAVORITE)) {
                    s(session);
                    return Zf.m.j1(new v4(0));
                }
                break;
            case -727696958:
                if (str2.equals(MediaSessionConstants.COMMAND_MOVE_QUEUE_ITEM)) {
                    c3946m0.f46992h.moveQueueItemWithId(args.getLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID), args.getLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID_TARGET), args.getInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE));
                }
                break;
            case -575279702:
                if (str2.equals(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK)) {
                    int i14 = args.getBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, false) ? 2 : 1;
                    c3946m0.f46992h.setContinuousPlaybackState(i14 == 2);
                    c3946m0.g();
                    C1699g.c(c3946m0.f47008z, null, null, new C3889d0(i14, this, null), 3);
                }
                break;
            case -372810689:
                if (str2.equals(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION)) {
                    c3946m0.f46992h.setVocalAttenuationMode(args.getInt(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE));
                }
                break;
            case 26032451:
                if (str2.equals(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE)) {
                    boolean z11 = args.getBoolean(MediaSessionConstants.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE, false);
                    MediaPlayerController mediaPlayerController = c3946m0.f46992h;
                    CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
                    if (castMediaPlayerController != null) {
                        if (!z11) {
                            C1699g.c(c3946m0.f47006x, null, null, new C3956n0(c3946m0, false, null), 3);
                        } else {
                            castMediaPlayerController.restoreState(false, false);
                        }
                    }
                }
                break;
            case 155660911:
                if (str2.equals(MediaSessionConstants.COMMAND_REMOVE_QUEUE_ITEM)) {
                    c3946m0.f46992h.removeQueueItemWithId(args.getLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID));
                }
                break;
            case 251411855:
                if (str2.equals(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION)) {
                    c3946m0.f46992h.setCrossFadeDuration(args.getInt(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED));
                }
                break;
            case 600701395:
                if (str2.equals(MediaSessionConstants.ACTION_REMOVE_FROM_LIBRARY)) {
                    PlayerQueueItem currentItem2 = c3946m0.f46992h.getCurrentItem();
                    if (currentItem2 != null) {
                        PlayerMediaItem item = currentItem2.getItem();
                        kotlin.jvm.internal.l.f(item, "getItem(...)");
                        if (item.getPersistentId() == 0) {
                            item.getSubscriptionStoreId();
                        }
                        MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                        if (mediaLibraryD1 != null) {
                            M6.d.b bVar = item.getPersistentId() != 0 ? M6.d.b.ID_TYPE_PID : M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
                            long persistentId = (bVar == M6.d.b.ID_TYPE_PID || (subscriptionStoreId = item.getSubscriptionStoreId()) == null) ? item.getPersistentId() : Long.parseLong(subscriptionStoreId);
                            C1699g.c(c2505d, null, null, new C3936h0(session, new M6.d(MediaLibrary.e.EntityTypeTrack, bVar, persistentId), mediaLibraryD1, item, this, null), 3);
                        }
                    }
                    return F9.i.e(0);
                }
                break;
            case 725069091:
                if (str2.equals(MediaSessionConstants.ACTION_ADD_TO_LIBRARY)) {
                    PlayerQueueItem currentItem3 = c3946m0.f46992h.getCurrentItem();
                    if (currentItem3 != null) {
                        PlayerMediaItem item2 = currentItem3.getItem();
                        kotlin.jvm.internal.l.f(item2, "getItem(...)");
                        if (item2.getSubscriptionStoreId() != null && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null) {
                            MediaLibrary.e eVar = MediaLibrary.e.EntityTypeTrack;
                            M6.d.b bVar2 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
                            String subscriptionStoreId2 = item2.getSubscriptionStoreId();
                            if (subscriptionStoreId2 != null) {
                                C1699g.c(c2505d, null, null, new C3883a0(session, new M6.d(eVar, bVar2, Long.parseLong(subscriptionStoreId2)), mediaLibraryD0, item2, this, null), 3);
                            }
                        }
                    }
                    return F9.i.e(0);
                }
                break;
            case 819747723:
                if (str2.equals(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE)) {
                    final int i15 = args.getInt(MediaSessionConstants.COMMAND_ARGUMENT_RADIO_LIKE_STATE, 0);
                    c3946m0.f46992h.setRadioLikeState(i15);
                    t(session, new p308oi.l() { // from class: com.apple.android.music.player.Z
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            Bundle updateMediaItemExtras = (Bundle) obj;
                            kotlin.jvm.internal.l.g(updateMediaItemExtras, "$this$updateMediaItemExtras");
                            updateMediaItemExtras.putInt(MediaSessionConstants.METADATA_KEY_RADIO_LIKE_STATE, i15);
                            return Unit.f62964a;
                        }
                    });
                }
                break;
            case 854939235:
                if (str2.equals(MediaSessionConstants.COMMAND_SET_TEXT_TRACK)) {
                    args.setClassLoader(MediaPlayerTrackInfo.class.getClassLoader());
                    c3946m0.f46992h.setTimedTextTrackSelection((MediaPlayerTrackInfo) args.getParcelable(MediaSessionConstants.COMMAND_ARGUMENT_SET_TEXT_TRACK));
                }
                break;
            case 1230623903:
                if (str2.equals(MediaSessionConstants.ACTION_CREATE_STATION) && (currentItem = c3946m0.f46992h.getCurrentItem()) != null) {
                    PlayerMediaItem item3 = currentItem.getItem();
                    kotlin.jvm.internal.l.f(item3, "getItem(...)");
                    if (item3.getSubscriptionStoreId() != null) {
                        p509z3.y yVarI0 = session.c().i0();
                        kotlin.jvm.internal.l.f(yVarI0, "getMediaMetadata(...)");
                        BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(P.b(yVarI0)).continuePlayback(true).build();
                        kotlin.jvm.internal.l.f(baseRadioPlaybackQueueItemProviderBuild, "build(...)");
                        c3946m0.f46992h.prepare(baseRadioPlaybackQueueItemProviderBuild, 7, true);
                    }
                }
                break;
            case 1534614058:
                if (str2.equals(MediaSessionConstants.ACTION_CLEAR_QUEUE_SECTION)) {
                    c3946m0.f46992h.clearQueueSection();
                }
                break;
            case 1666218807:
                if (str2.equals(MediaSessionConstants.COMMAND_LYRICS_DISPLAYED)) {
                    boolean z12 = args.getBoolean(MediaSessionConstants.COMMAND_ARGUMENT_LYRICS_DISPLAYED, false);
                    MediaPlayerController mediaPlayerController2 = c3946m0.f46992h;
                    CastMediaPlayerController castMediaPlayerController2 = mediaPlayerController2 instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController2 : null;
                    if (castMediaPlayerController2 != null) {
                        castMediaPlayerController2.setLyricsDisplayed(z12);
                    }
                }
                break;
            case 2124650345:
                if (str2.equals(MediaSessionConstants.ACTION_REPEAT)) {
                    p509z3.F fC = session.c();
                    int repeatMode = session.c().getRepeatMode();
                    if (repeatMode == 0) {
                        i10 = 1;
                    } else if (repeatMode != 1) {
                        i10 = 0;
                    }
                    fC.setRepeatMode(i10);
                }
                break;
        }
        return super.a(session, controller, r4Var, args);
    }

    @Override // J4.C1452q2.b
    public final Zf.o.a b(C1452q2 session, C1452q2.e controller) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        String str = session.f8937a.f8085i;
        return super.b(session, controller);
    }

    @Override // J4.C1452q2.b
    public final Zf.q c(C1452q2 mediaSession, C1452q2.e controller, Uf.l0 mediaItems) {
        C7059w.h hVar;
        kotlin.jvm.internal.l.g(mediaSession, "mediaSession");
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(mediaItems, "mediaItems");
        String str = mediaSession.f8937a.f8085i;
        C7059w c7059w = (C7059w) p042bi.v.d0(mediaItems);
        if (c7059w == null || (hVar = c7059w.f86994f) == null) {
            return super.c(mediaSession, controller, mediaItems);
        }
        Uri uri = hVar.f87094a;
        if (uri != null) {
            uri.toString();
            Ea.b.i(uri, new C3885b0(this, uri));
        }
        String str2 = hVar.f87095b;
        return (str2 == null || Gj.A.Q(str2)) ? super.c(mediaSession, controller, mediaItems) : p378s7.x.b(C1699g.a(this.f46376c, null, null, new C3887c0(str2, ((C7059w) p042bi.v.b0(mediaItems)).f86994f.f87096c, this, null), 3));
    }

    @Override // J4.C1452q2.b
    public final Zf.o d(C1452q2 session, C1452q2.e controller, String mediaId, p509z3.G rating) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(mediaId, "mediaId");
        kotlin.jvm.internal.l.g(rating, "rating");
        String str = session.f8937a.f8085i;
        C7059w c7059wC = session.c().c();
        if (kotlin.jvm.internal.l.c(c7059wC != null ? c7059wC.f86989a : null, mediaId)) {
            s(session);
        }
        return super.d(session, controller, mediaId, rating);
    }

    @Override // J4.C1452q2.b
    public final Zf.o e(C1452q2 session, C1452q2.e controller, p509z3.G rating) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(rating, "rating");
        String str = session.f8937a.f8085i;
        s(session);
        return super.e(session, controller, rating);
    }

    @Override // J4.C1452q2.b
    public final C1452q2.c f(C1452q2 session, C1452q2.e controller) {
        Uf.E eY;
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        G2 g10 = session.f8937a;
        g10.getClass();
        boolean zEquals = controller.f8957a.f10503a.f10504a.equals("com.google.android.projection.gearhead");
        boolean zO = g10.o(controller);
        C3946m0 c3946m0 = this.f46374a;
        z3.F.a aVarD = c3946m0.d();
        ArrayList arrayListC = c3946m0.c();
        s4 s4Var = c3946m0.f47005v;
        if (zEquals) {
            s4 s4Var2 = C1452q2.c.f8950e;
            boolean z10 = session instanceof A1.b;
            s4Var.getClass();
            return new C1452q2.c(s4Var, aVarD, null, Uf.E.y(arrayListC));
        }
        if (!zO) {
            s4 s4Var3 = C1452q2.c.f8950e;
            boolean z11 = session instanceof A1.b;
            s4 s4Var4 = c3946m0.w;
            s4Var4.getClass();
            return new C1452q2.c(s4Var4, aVarD, null, null);
        }
        z3.F.a aVar = C1452q2.c.f8952g;
        s4 s4Var5 = session instanceof A1.b ? C1452q2.c.f8951f : C1452q2.c.f8950e;
        if (c3946m0.f()) {
            s4Var = s4Var5;
            aVarD = aVar;
            eY = null;
        } else {
            s4Var.getClass();
            eY = Uf.E.y(arrayListC);
        }
        return new C1452q2.c(s4Var, aVarD, null, eY);
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.v g(A1.a aVar, A1.b session, C1452q2.e browser, String parentId) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(browser, "browser");
        kotlin.jvm.internal.l.g(parentId, "parentId");
        String str = session.f8937a.f8085i;
        return super.g(aVar, session, browser, parentId);
    }

    @Override // J4.C1452q2.b
    public final Zf.q h(C1452q2 mediaSession, C1452q2.e controller, Uf.l0 mediaItems, int i10, long j10) {
        kotlin.jvm.internal.l.g(mediaSession, "mediaSession");
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(mediaItems, "mediaItems");
        String str = mediaSession.f8937a.f8085i;
        C7059w c7059w = (C7059w) p042bi.v.d0(mediaItems);
        if (c7059w != null) {
            String mediaId = c7059w.f86989a;
            kotlin.jvm.internal.l.f(mediaId, "mediaId");
            if (mediaId.length() > 0) {
                Bundle bundle = c7059w.f86992d.f87167J;
                return p378s7.x.b(C1699g.a(this.f46376c, null, null, new C3934g0(this, c7059w, bundle != null ? bundle.getInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 1) : 1, i10, j10, null), 3));
            }
        }
        return super.h(mediaSession, controller, mediaItems, i10, j10);
    }

    @Override // J4.C1452q2.b
    public final void i(C1452q2 session, C1452q2.e eVar, Intent intent) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(intent, "intent");
        String str = session.f8937a.f8085i;
        intent.toString();
    }

    @Override // J4.C1452q2.b
    public final void j(C1452q2 session, C1452q2.e controller) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        String str = session.f8937a.f8085i;
    }

    @Override // J4.C1452q2.b
    public final void k(C1452q2 session, C1452q2.e controllerInfo, z3.F.a playerCommands) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controllerInfo, "controllerInfo");
        kotlin.jvm.internal.l.g(playerCommands, "playerCommands");
        String str = session.f8937a.f8085i;
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.q l(A1.b session, C1452q2.e browser, String query, int i10, A1.a aVar) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(browser, "browser");
        kotlin.jvm.internal.l.g(query, "query");
        String str = session.f8937a.f8085i;
        return p378s7.x.b(C1699g.a(this.f46376c, null, null, new C3893f0(query, aVar, session, i10, null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.o m(A1.b session, C1452q2.e browser, A1.a aVar) throws PackageManager.NameNotFoundException {
        boolean z10;
        C4177u0.c cVar;
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(browser, "browser");
        G2 g10 = session.f8937a;
        String str = g10.f8085i;
        K4.B.b bVar = browser.f8957a;
        K4.B.c cVar2 = bVar.f10503a;
        String str2 = cVar2.f10504a;
        int i10 = cVar2.f10506c;
        new Bundle(browser.f8961e).toString();
        Objects.toString(aVar);
        C3946m0 c3946m0 = this.f46374a;
        C4177u0 c4177u0 = c3946m0.f46987c;
        String str3 = bVar.f10503a.f10504a;
        kotlin.jvm.internal.l.f(str3, "getPackageName(...)");
        int i11 = bVar.f10503a.f10506c;
        c4177u0.getClass();
        LinkedHashMap linkedHashMap = c4177u0.f51443d;
        Pair pair = (Pair) linkedHashMap.get(str3);
        boolean z11 = false;
        if (pair == null) {
            pair = new Pair(0, Boolean.FALSE);
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        if (iIntValue != i11) {
            C4177u0.a aVarA = c4177u0.a(str3);
            if (aVarA == null) {
                throw new IllegalStateException("Caller wasn't found in the system?");
            }
            if (aVarA.f51446c != i11) {
                throw new IllegalStateException("Caller's package UID doesn't match caller's actual UID?");
            }
            C4177u0.b bVar2 = (C4177u0.b) c4177u0.f51441b.get(str3);
            String str4 = aVarA.f51447d;
            if (bVar2 != null) {
                Iterator<T> it = bVar2.f51451c.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    cVar = (C4177u0.c) it.next();
                } while (!kotlin.jvm.internal.l.c(cVar.f51452a, str4));
            } else {
                cVar = null;
            }
            boolean z12 = cVar != null;
            if (i11 == Process.myUid() || z12 || i11 == 1000 || kotlin.jvm.internal.l.c(str4, c4177u0.f51442c)) {
                zBooleanValue = true;
            } else {
                Set<String> set = aVarA.f51448e;
                if (set.contains("android.permission.MEDIA_CONTENT_CONTROL") || set.contains("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
            linkedHashMap.put(str3, new Pair(Integer.valueOf(i11), Boolean.valueOf(zBooleanValue)));
        }
        if (!zBooleanValue) {
            String str5 = bVar.f10503a.f10504a;
            return Zf.m.j1(C1468u.b(-4));
        }
        g10.getClass();
        if (bVar.f10503a.f10504a.equals("com.google.android.projection.gearhead")) {
            String str6 = bVar.f10503a.f10504a;
            z3.y.a aVar2 = new z3.y.a();
            A1.a aVar3 = aVar == null ? new A1.a(Bundle.EMPTY, false, false, false) : aVar;
            Bundle bundle = aVar3.f7985a;
            bundle.putBoolean("android.media.browse.SEARCH_SUPPORTED", false);
            bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", 2);
            bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", 1);
            aVar2.f87201I = bundle;
            aVar2.f87220s = Boolean.FALSE;
            aVar2.f87219r = Boolean.TRUE;
            C7059w.c.a aVar4 = new C7059w.c.a();
            Uf.m0 m0Var = Uf.m0.f22823g;
            Uf.E.b bVar3 = Uf.E.f22670b;
            Uf.l0 l0Var = Uf.l0.f22820e;
            List list = Collections.EMPTY_LIST;
            Uf.l0 l0Var2 = Uf.l0.f22820e;
            return Zf.m.j1(C1468u.c(new C7059w("__AUTO_ROOT__", new C7059w.d(aVar4), null, new C7059w.f(new C7059w.f.a()), new p509z3.y(aVar2), C7059w.h.f87090d), aVar3));
        }
        String str7 = bVar.f10503a.f10504a;
        kotlin.jvm.internal.l.f(str7, "getPackageName(...)");
        if (c3946m0.f46987c.d(bVar.f10503a.f10506c, str7)) {
            if (aVar != null) {
                z10 = true;
                if (aVar.f7986b) {
                    z11 = true;
                }
            } else {
                z10 = true;
            }
            if (z11) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("android.service.media.extra.RECENT", z10);
                C7059w.c.a aVar5 = new C7059w.c.a();
                Uf.m0 m0Var2 = Uf.m0.f22823g;
                Uf.E.b bVar4 = Uf.E.f22670b;
                Uf.l0 l0Var3 = Uf.l0.f22820e;
                List list2 = Collections.EMPTY_LIST;
                Uf.l0 l0Var4 = Uf.l0.f22820e;
                C7059w.f.a aVar6 = new C7059w.f.a();
                C7059w.h hVar = C7059w.h.f87090d;
                z3.y.a aVar7 = new z3.y.a();
                aVar7.f87220s = Boolean.TRUE;
                aVar7.f87219r = Boolean.FALSE;
                aVar7.f87201I = bundle2;
                return Zf.m.j1(C1468u.c(new C7059w(RecentlyPlayedMediaProvider.MEDIA_ID_RECENTS_ROOT, new C7059w.d(aVar5), null, new C7059w.f(aVar6), new p509z3.y(aVar7), hVar), aVar));
            }
        }
        return Zf.m.j1(C1468u.c((C7059w) this.f46375b.getValue(), aVar));
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.q<C1468u<Uf.E<C7059w>>> n(A1.b session, C1452q2.e browser, String parentId, int i10, int i11, A1.a aVar) throws PackageManager.NameNotFoundException {
        boolean zD;
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(browser, "browser");
        kotlin.jvm.internal.l.g(parentId, "parentId");
        C3946m0 c3946m0 = this.f46374a;
        for (BrowserMediaProvider browserMediaProvider : c3946m0.l) {
            if (browserMediaProvider.canProvideMediaForParentId(parentId)) {
                String str = session.f8937a.f8085i;
                Objects.toString(aVar);
                if (browserMediaProvider instanceof C3064b) {
                    zD = true;
                } else if (browserMediaProvider instanceof RecentlyPlayedMediaProvider) {
                    K4.B.b bVar = browser.f8957a;
                    String str2 = bVar.f10503a.f10504a;
                    kotlin.jvm.internal.l.f(str2, "getPackageName(...)");
                    zD = c3946m0.f46987c.d(bVar.f10503a.f10506c, str2);
                } else {
                    zD = false;
                }
                if (zD) {
                    return p378s7.x.b(C1699g.a(this.f46376c, null, null, new a(browserMediaProvider, parentId, aVar, null), 3));
                }
            }
        }
        return super.n(session, browser, parentId, i10, i11, aVar);
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.o o(A1.b session, C1452q2.e browser, String mediaId) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(browser, "browser");
        kotlin.jvm.internal.l.g(mediaId, "mediaId");
        String str = session.f8937a.f8085i;
        return super.o(session, browser, mediaId);
    }

    @Override // J4.C1452q2.b
    public final void p(C1452q2 session, C1452q2.e eVar) {
        kotlin.jvm.internal.l.g(session, "session");
        String str = session.f8937a.f8085i;
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.o q(A1.b session, C1452q2.e browser, String parentId) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(browser, "browser");
        kotlin.jvm.internal.l.g(parentId, "parentId");
        String str = session.f8937a.f8085i;
        return super.q(session, browser, parentId);
    }

    @Override // J4.A1.b.InterfaceC0072b
    public final Zf.q r(A1.a aVar, A1.b session, C1452q2.e browser, String query) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(browser, "browser");
        kotlin.jvm.internal.l.g(query, "query");
        String str = session.f8937a.f8085i;
        Objects.toString(aVar != null ? aVar.f7985a : null);
        return p378s7.x.b(C1699g.a(this.f46376c, null, null, new b(query, aVar, session, browser, null), 3));
    }

    public final void s(C1452q2 c1452q2) {
        MediaLibrary mediaLibraryD0;
        Uri uri;
        C3946m0 c3946m0 = this.f46374a;
        PlayerQueueItem currentItem = c3946m0.f46992h.getCurrentItem();
        if (currentItem == null) {
            return;
        }
        PlayerMediaItem item = currentItem.getItem();
        kotlin.jvm.internal.l.f(item, "getItem(...)");
        if (item.getSubscriptionStoreId() == null || (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) == null) {
            return;
        }
        item.getTitle();
        item.getSubscriptionStoreId();
        item.getType();
        if (item.getType() != 1 && item.getType() != 2) {
            item.getType();
            return;
        }
        Integer numE = c3946m0.e(MediaSessionConstants.METADATA_KEY_LIKE_STATE);
        MediaLibrary.f fVar = MediaLibrary.f.Liked;
        MediaLibrary.f fVar2 = (numE != null && numE.intValue() == fVar.e()) ? MediaLibrary.f.None : fVar;
        Objects.toString(fVar2);
        MediaLibrary.e eVar = MediaLibrary.e.EntityTypeTrack;
        M6.d.b bVar = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
        String subscriptionStoreId = item.getSubscriptionStoreId();
        if (subscriptionStoreId != null) {
            M6.d dVar = new M6.d(eVar, bVar, Long.parseLong(subscriptionStoreId));
            dVar.f12307a.get().setLikeState(fVar2.e());
            P p8 = P.f46089a;
            MediaPlayerController mediaPlayerController = c3946m0.f46992h;
            p8.getClass();
            item.getTitle();
            item.getAlbumTitle();
            item.getAlbumArtistName();
            Bundle bundleC = P.c(item, mediaPlayerController);
            boolean z10 = bundleC.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, 0) == fVar.e();
            z3.y.a aVar = new z3.y.a();
            aVar.f87203a = item.getTitle();
            aVar.f87201I = bundleC;
            aVar.f87200H = 1;
            aVar.f87205c = item.getAlbumTitle();
            String artworkUrl = item.getArtworkUrl();
            if (artworkUrl == null || (uri = Uri.parse(artworkUrl)) == null) {
                uri = Uri.EMPTY;
            }
            aVar.f87215n = uri;
            aVar.f87206d = item.getAlbumArtistName();
            aVar.f87211i = new C7056t(z10);
            C1699g.c(this.f46376c, null, null, new d(mediaLibraryD0, dVar, P.b(new p509z3.y(aVar)), this, c1452q2, numE, fVar2, null), 3);
        }
    }

    public final void t(C1452q2 c1452q2, p308oi.l<? super Bundle, Unit> lVar) {
        C7059w c7059wC = c1452q2.c().c();
        if (c7059wC != null) {
            p509z3.y yVar = c7059wC.f86992d;
            Bundle bundle = yVar.f87167J;
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle(bundle);
            lVar.invoke(bundle2);
            bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -999);
            bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, -999);
            Objects.toString(yVar.f87169a);
            C3946m0 c3946m0 = this.f46374a;
            Integer numE = c3946m0.e(MediaSessionConstants.METADATA_KEY_LIKE_STATE);
            boolean z10 = numE != null && numE.intValue() == MediaLibrary.f.Liked.e();
            z3.y.a aVarA = yVar.a();
            aVarA.f87201I = bundle2;
            aVarA.f87211i = new C7056t(z10);
            p509z3.y yVar2 = new p509z3.y(aVarA);
            C7059w.b bVarA = c7059wC.a();
            bVarA.f87011k = yVar2;
            c1452q2.c().P(bVarA.a(), c1452q2.c().Z());
            c3946m0.g();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
        }
    }
}
