package com.apple.android.music.player;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BrowserMediaProvider;
import com.apple.android.music.playback.C13449BR;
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
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.C15590u0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p098Ea.C1043b;
import p1000zh.AbstractC25927m;
import p112F3.C1255m;
import p118F9.C1363i;
import p149Gj.C1708A;
import p149Gj.C1725p;
import p196J4.AbstractServiceC2541A1;
import p196J4.C2572G2;
import p196J4.C2635T1;
import p196J4.C2677b2;
import p196J4.C2767q2;
import p196J4.C2775r4;
import p196J4.C2781s4;
import p196J4.C2788u;
import p196J4.C2799v4;
import p217K4.C3203B;
import p259M6.C3651d;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p313Oj.C4537d;
import p388Sa.C5803h;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.C7865j;
import p496Xj.ExecutorC7857b;
import p533Zf.C8293m;
import p533Zf.C8295o;
import p533Zf.C8302v;
import p533Zf.InterfaceFutureC8297q;
import p565b7.C9821b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p869s7.C23116x;
import p987z3.AbstractC25706G;
import p987z3.C25741t;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: com.apple.android.music.player.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13654e0 implements AbstractServiceC2541A1.b.InterfaceC25967b {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f47644d = 0;

    /* JADX INFO: renamed from: a */
    public final C13834m0 f47645a;

    /* JADX INFO: renamed from: b */
    public final C8543t f47646b;

    /* JADX INFO: renamed from: c */
    public final C6877d f47647c;

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$onGetChildren$1$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {C13449BR.hideDivider}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C2788u<AbstractC6765E<C25744w>>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47648a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BrowserMediaProvider f47649b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f47650c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractServiceC2541A1.a f47651d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BrowserMediaProvider browserMediaProvider, String str, AbstractServiceC2541A1.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47649b = browserMediaProvider;
            this.f47650c = str;
            this.f47651d = aVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47649b, this.f47650c, this.f47651d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C2788u<AbstractC6765E<C25744w>>> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47648a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f47648a = 1;
                obj = this.f47649b.provideMediaForParentId(this.f47650c, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return C2788u.m4648d(C10083v.m14426M0((List) obj), this.f47651d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$onSearch$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {C13449BR.maskCornerRadiusTop}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C2788u<Void>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47652a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f47653b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractServiceC2541A1.a f47654c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractServiceC2541A1.b f47655d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2767q2.e f47656e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, AbstractServiceC2541A1.a aVar, AbstractServiceC2541A1.b bVar, C2767q2.e eVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f47653b = str;
            this.f47654c = aVar;
            this.f47655d = bVar;
            this.f47656e = eVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f47653b, this.f47654c, this.f47655d, this.f47656e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C2788u<Void>> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47652a;
            AbstractServiceC2541A1.a aVar = this.f47654c;
            String str = this.f47653b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String strM1780a = null;
                Bundle bundle = aVar != null ? aVar.f8076a : null;
                this.f47652a = 1;
                C1043b c1043b = C1043b.f3301a;
                c1043b.getClass();
                if (bundle != null) {
                    C1043b.m1775l(bundle);
                    C1043b.c.a aVar2 = C1043b.c.Companion;
                    String strM1773j = C1043b.m1773j(bundle);
                    if (strM1773j == null) {
                        strM1773j = "";
                    }
                    aVar2.getClass();
                    strM1780a = C1043b.c.a.m1780a(strM1773j);
                }
                obj = c1043b.m1776m(C1043b.m1770g(str, strM1780a, bundle), strM1780a, true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            int length = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? 0 : data.length;
            AbstractServiceC2541A1.b bVar = this.f47655d;
            String str2 = bVar.f9044a.f8176i;
            C1255m.m2200n(!TextUtils.isEmpty(str));
            C1255m.m2200n(length >= 0);
            C2677b2 c2677b2 = (C2677b2) bVar.f9044a;
            C2767q2.e eVarM4221k = this.f47656e;
            eVarM4221k.getClass();
            if (!c2677b2.f8164A || !c2677b2.m4225o(eVarM4221k) || (eVarM4221k = c2677b2.m4221k()) != null) {
                c2677b2.m4216f(eVarM4221k, new C2635T1(str, length, aVar));
            }
            return new C2788u(0, SystemClock.elapsedRealtime(), null, null, null, 1);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {465, 472}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47657a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaLibrary f47658b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3651d f47659c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseContentItem f47660d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C13654e0 f47661e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2767q2 f47662f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Integer f47663g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ MediaLibrary.EnumC10501f f47664h;

        /* JADX INFO: renamed from: com.apple.android.music.player.e0$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13654e0 f47665a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2767q2 f47666b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Integer f47667c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ MediaLibrary.EnumC10501f f47668d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13654e0 c13654e0, C2767q2 c2767q2, Integer num, MediaLibrary.EnumC10501f enumC10501f, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f47665a = c13654e0;
                this.f47666b = c2767q2;
                this.f47667c = num;
                this.f47668d = enumC10501f;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f47665a, this.f47666b, this.f47667c, this.f47668d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                MediaLibrary.EnumC10501f enumC10501f = this.f47668d;
                this.f47665a.m17289t(this.f47666b, new C11003m0(enumC10501f, 2));
                return new Integer(Log.d("e0", "toggleCurrentItemFavoriteState() Success: old=" + this.f47667c + " new=" + enumC10501f));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(MediaLibrary mediaLibrary, C3651d c3651d, PlaybackItem playbackItem, C13654e0 c13654e0, C2767q2 c2767q2, Integer num, MediaLibrary.EnumC10501f enumC10501f, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f47658b = mediaLibrary;
            this.f47659c = c3651d;
            this.f47660d = (BaseContentItem) playbackItem;
            this.f47661e = c13654e0;
            this.f47662f = c2767q2;
            this.f47663g = num;
            this.f47664h = enumC10501f;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f47658b, this.f47659c, this.f47660d, this.f47661e, this.f47662f, this.f47663g, this.f47664h, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            if (r10 == r0) goto L18;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47657a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC25927m abstractC25927mMo15079b = this.f47658b.mo15079b(Collections.singletonList(this.f47659c), C0354c.m568l(this.f47660d));
                    this.f47657a = 1;
                    if (C15515P0.m19376a(abstractC25927mMo15079b, this) == enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                ((Number) obj).intValue();
                return Unit.f64582a;
                C13654e0 c13654e0 = this.f47661e;
                C4537d c4537d = c13654e0.f47645a.f48284y;
                a aVar = new a(c13654e0, this.f47662f, this.f47663g, this.f47664h, null);
                this.f47657a = 2;
                obj = C4101g.m6224f(c4537d, aVar, this);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public C13654e0(C13834m0 sessionManager) {
        C19981l.m26525g(sessionManager, "sessionManager");
        this.f47645a = sessionManager;
        this.f47646b = C8535l.m11031b(new C5803h(3));
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        ExecutorC7857b.f26834b.getClass();
        this.f47647c = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C7865j.f26848b.mo6127v0(1, "MediaSessionCallback")).plus(new c(InterfaceC4046D.a.f13735a)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: a */
    public final C8295o mo4593a(C2767q2 session, C2767q2.e controller, C2775r4 c2775r4, Bundle args) {
        String subscriptionStoreId;
        MediaLibrary mediaLibraryM15114d0;
        PlayerQueueItem currentItem;
        C19981l.m26525g(session, "session");
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(args, "args");
        String str = session.f9044a.f8176i;
        String str2 = c2775r4.f9098b;
        int iHashCode = str2.hashCode();
        C6877d c6877d = this.f47647c;
        int i10 = 2;
        C13834m0 c13834m0 = this.f47645a;
        switch (iHashCode) {
            case -1877272885:
                if (str2.equals(MediaSessionConstants.ACTION_SHUFFLE)) {
                    if (!session.m4590c().getShuffleModeEnabled()) {
                        session.m4590c().setShuffleModeEnabled(true);
                    } else {
                        session.m4590c().setShuffleModeEnabled(false);
                    }
                }
                break;
            case -1595476124:
                if (str2.equals(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL)) {
                    c13834m0.f48267h.setVocalAttenuationLevel(args.getFloat(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL));
                }
                break;
            case -1387471149:
                if (str2.equals(MediaSessionConstants.ACTION_CROSSFADE_STATE)) {
                    c13834m0.f48267h.setCrossFadeState(args.getInt(MediaSessionConstants.ACTION_CROSSFADE_STATE_ARG, 0));
                }
                break;
            case -1344481529:
                if (str2.equals(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS)) {
                    PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) args.getParcelable(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER);
                    int i11 = args.getInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE);
                    if (playbackQueueItemProvider != null) {
                        c13834m0.f48267h.addQueueItems(playbackQueueItemProvider, i11);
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
                        c13834m0.getClass();
                        C4101g.m6221c(c13834m0.f48283x, null, null, new C13872n0(c13834m0, true, null), 3);
                        C4101g.m6221c(c13834m0.f48285z, null, null, new C13884t0(false, c13834m0, playbackQueueItemProvider2, i13, i12, null), 3);
                    } else if (playbackQueueItemProvider2 != null) {
                        if (i13 == -1) {
                            c13834m0.f48267h.prepare(playbackQueueItemProvider2, i12, true);
                        } else {
                            c13834m0.f48267h.prepare(playbackQueueItemProvider2, i12, true, i13);
                        }
                    }
                }
                break;
            case -1148627285:
                if (str2.equals(MediaSessionConstants.COMMAND_SET_PAUSE_REASON)) {
                    c13834m0.f48267h.setPauseReason(args.getInt(MediaSessionConstants.COMMAND_SET_PAUSE_REASON_ARGUMENT1, 0));
                }
                break;
            case -1127877654:
                if (str2.equals(MediaSessionConstants.ACTION_FAVORITE)) {
                    m17288s(session);
                    return C8293m.m10849j1(new C2799v4(0));
                }
                break;
            case -727696958:
                if (str2.equals(MediaSessionConstants.COMMAND_MOVE_QUEUE_ITEM)) {
                    c13834m0.f48267h.moveQueueItemWithId(args.getLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID), args.getLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID_TARGET), args.getInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE));
                }
                break;
            case -575279702:
                if (str2.equals(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK)) {
                    int i14 = args.getBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, false) ? 2 : 1;
                    c13834m0.f48267h.setContinuousPlaybackState(i14 == 2);
                    c13834m0.m17471g();
                    C4101g.m6221c(c13834m0.f48285z, null, null, new C13651d0(i14, this, null), 3);
                }
                break;
            case -372810689:
                if (str2.equals(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION)) {
                    c13834m0.f48267h.setVocalAttenuationMode(args.getInt(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE));
                }
                break;
            case 26032451:
                if (str2.equals(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE)) {
                    boolean z11 = args.getBoolean(MediaSessionConstants.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE, false);
                    MediaPlayerController mediaPlayerController = c13834m0.f48267h;
                    CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
                    if (castMediaPlayerController != null) {
                        if (!z11) {
                            C4101g.m6221c(c13834m0.f48283x, null, null, new C13872n0(c13834m0, false, null), 3);
                        } else {
                            castMediaPlayerController.restoreState(false, false);
                        }
                    }
                }
                break;
            case 155660911:
                if (str2.equals(MediaSessionConstants.COMMAND_REMOVE_QUEUE_ITEM)) {
                    c13834m0.f48267h.removeQueueItemWithId(args.getLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID));
                }
                break;
            case 251411855:
                if (str2.equals(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION)) {
                    c13834m0.f48267h.setCrossFadeDuration(args.getInt(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED));
                }
                break;
            case 600701395:
                if (str2.equals(MediaSessionConstants.ACTION_REMOVE_FROM_LIBRARY)) {
                    PlayerQueueItem currentItem2 = c13834m0.f48267h.getCurrentItem();
                    if (currentItem2 != null) {
                        PlayerMediaItem item = currentItem2.getItem();
                        C19981l.m26524f(item, "getItem(...)");
                        if (item.getPersistentId() == 0) {
                            item.getSubscriptionStoreId();
                        }
                        MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                        if (mediaLibraryM15114d1 != null) {
                            C3651d.b bVar = item.getPersistentId() != 0 ? C3651d.b.ID_TYPE_PID : C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
                            long persistentId = (bVar == C3651d.b.ID_TYPE_PID || (subscriptionStoreId = item.getSubscriptionStoreId()) == null) ? item.getPersistentId() : Long.parseLong(subscriptionStoreId);
                            C4101g.m6221c(c6877d, null, null, new C13822h0(session, new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, bVar, persistentId), mediaLibraryM15114d1, item, this, null), 3);
                        }
                    }
                    return C1363i.m2294e(0);
                }
                break;
            case 725069091:
                if (str2.equals(MediaSessionConstants.ACTION_ADD_TO_LIBRARY)) {
                    PlayerQueueItem currentItem3 = c13834m0.f48267h.getCurrentItem();
                    if (currentItem3 != null) {
                        PlayerMediaItem item2 = currentItem3.getItem();
                        C19981l.m26524f(item2, "getItem(...)");
                        if (item2.getSubscriptionStoreId() != null && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null) {
                            MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
                            C3651d.b bVar2 = C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
                            String subscriptionStoreId2 = item2.getSubscriptionStoreId();
                            if (subscriptionStoreId2 != null) {
                                C4101g.m6221c(c6877d, null, null, new C13642a0(session, new C3651d(enumC10500e, bVar2, Long.parseLong(subscriptionStoreId2)), mediaLibraryM15114d0, item2, this, null), 3);
                            }
                        }
                    }
                    return C1363i.m2294e(0);
                }
                break;
            case 819747723:
                if (str2.equals(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE)) {
                    final int i15 = args.getInt(MediaSessionConstants.COMMAND_ARGUMENT_RADIO_LIKE_STATE, 0);
                    c13834m0.f48267h.setRadioLikeState(i15);
                    m17289t(session, new InterfaceC21233l() { // from class: com.apple.android.music.player.Z
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            Bundle updateMediaItemExtras = (Bundle) obj;
                            C19981l.m26525g(updateMediaItemExtras, "$this$updateMediaItemExtras");
                            updateMediaItemExtras.putInt(MediaSessionConstants.METADATA_KEY_RADIO_LIKE_STATE, i15);
                            return Unit.f64582a;
                        }
                    });
                }
                break;
            case 854939235:
                if (str2.equals(MediaSessionConstants.COMMAND_SET_TEXT_TRACK)) {
                    args.setClassLoader(MediaPlayerTrackInfo.class.getClassLoader());
                    c13834m0.f48267h.setTimedTextTrackSelection((MediaPlayerTrackInfo) args.getParcelable(MediaSessionConstants.COMMAND_ARGUMENT_SET_TEXT_TRACK));
                }
                break;
            case 1230623903:
                if (str2.equals(MediaSessionConstants.ACTION_CREATE_STATION) && (currentItem = c13834m0.f48267h.getCurrentItem()) != null) {
                    PlayerMediaItem item3 = currentItem.getItem();
                    C19981l.m26524f(item3, "getItem(...)");
                    if (item3.getSubscriptionStoreId() != null) {
                        C25746y c25746yMo4113i0 = session.m4590c().mo4113i0();
                        C19981l.m26524f(c25746yMo4113i0, "getMediaMetadata(...)");
                        BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(C13616P.m17259b(c25746yMo4113i0)).continuePlayback(true).build();
                        C19981l.m26524f(baseRadioPlaybackQueueItemProviderBuild, "build(...)");
                        c13834m0.f48267h.prepare(baseRadioPlaybackQueueItemProviderBuild, 7, true);
                    }
                }
                break;
            case 1534614058:
                if (str2.equals(MediaSessionConstants.ACTION_CLEAR_QUEUE_SECTION)) {
                    c13834m0.f48267h.clearQueueSection();
                }
                break;
            case 1666218807:
                if (str2.equals(MediaSessionConstants.COMMAND_LYRICS_DISPLAYED)) {
                    boolean z12 = args.getBoolean(MediaSessionConstants.COMMAND_ARGUMENT_LYRICS_DISPLAYED, false);
                    MediaPlayerController mediaPlayerController2 = c13834m0.f48267h;
                    CastMediaPlayerController castMediaPlayerController2 = mediaPlayerController2 instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController2 : null;
                    if (castMediaPlayerController2 != null) {
                        castMediaPlayerController2.setLyricsDisplayed(z12);
                    }
                }
                break;
            case 2124650345:
                if (str2.equals(MediaSessionConstants.ACTION_REPEAT)) {
                    InterfaceC25705F interfaceC25705FM4590c = session.m4590c();
                    int repeatMode = session.m4590c().getRepeatMode();
                    if (repeatMode == 0) {
                        i10 = 1;
                    } else if (repeatMode != 1) {
                        i10 = 0;
                    }
                    interfaceC25705FM4590c.setRepeatMode(i10);
                }
                break;
        }
        return super.mo4593a(session, controller, c2775r4, args);
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: b */
    public final C8295o.a mo4595b(C2767q2 session, C2767q2.e controller) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(controller, "controller");
        String str = session.f9044a.f8176i;
        return super.mo4595b(session, controller);
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC8297q mo4597c(C2767q2 mediaSession, C2767q2.e controller, C6809l0 mediaItems) {
        C25744w.h hVar;
        C19981l.m26525g(mediaSession, "mediaSession");
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(mediaItems, "mediaItems");
        String str = mediaSession.f9044a.f8176i;
        C25744w c25744w = (C25744w) C10083v.m14448d0(mediaItems);
        if (c25744w == null || (hVar = c25744w.f88930f) == null) {
            return super.mo4597c(mediaSession, controller, mediaItems);
        }
        Uri uri = hVar.f89034a;
        if (uri != null) {
            uri.toString();
            C1043b.m1772i(uri, new C13645b0(this, uri));
        }
        String str2 = hVar.f89035b;
        return (str2 == null || C1708A.m2860Q(str2)) ? super.mo4597c(mediaSession, controller, mediaItems) : C23116x.m29404b(C4101g.m6219a(this.f47647c, null, null, new C13648c0(str2, ((C25744w) C10083v.m14446b0(mediaItems)).f88930f.f89036c, this, null), 3));
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: d */
    public final C8295o mo4598d(C2767q2 session, C2767q2.e controller, String mediaId, AbstractC25706G rating) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(mediaId, "mediaId");
        C19981l.m26525g(rating, "rating");
        String str = session.f9044a.f8176i;
        C25744w c25744wMo4100c = session.m4590c().mo4100c();
        if (C19981l.m26521c(c25744wMo4100c != null ? c25744wMo4100c.f88925a : null, mediaId)) {
            m17288s(session);
        }
        return super.mo4598d(session, controller, mediaId, rating);
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: e */
    public final C8295o mo4599e(C2767q2 session, C2767q2.e controller, AbstractC25706G rating) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(rating, "rating");
        String str = session.f9044a.f8176i;
        m17288s(session);
        return super.mo4599e(session, controller, rating);
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: f */
    public final C2767q2.c mo4600f(C2767q2 session, C2767q2.e controller) {
        AbstractC6765E abstractC6765EM9125y;
        C19981l.m26525g(session, "session");
        C19981l.m26525g(controller, "controller");
        C2572G2 c2572g2 = session.f9044a;
        c2572g2.getClass();
        boolean zEquals = controller.f9065a.f10624a.f10625a.equals("com.google.android.projection.gearhead");
        boolean zM4225o = c2572g2.m4225o(controller);
        C13834m0 c13834m0 = this.f47645a;
        InterfaceC25705F.a aVarM17468d = c13834m0.m17468d();
        ArrayList arrayListM17467c = c13834m0.m17467c();
        C2781s4 c2781s4 = c13834m0.f48281v;
        if (zEquals) {
            C2781s4 c2781s5 = C2767q2.c.f9058e;
            boolean z10 = session instanceof AbstractServiceC2541A1.b;
            c2781s4.getClass();
            return new C2767q2.c(c2781s4, aVarM17468d, null, AbstractC6765E.m9125y(arrayListM17467c));
        }
        if (!zM4225o) {
            C2781s4 c2781s6 = C2767q2.c.f9058e;
            boolean z11 = session instanceof AbstractServiceC2541A1.b;
            C2781s4 c2781s7 = c13834m0.f48282w;
            c2781s7.getClass();
            return new C2767q2.c(c2781s7, aVarM17468d, null, null);
        }
        InterfaceC25705F.a aVar = C2767q2.c.f9060g;
        C2781s4 c2781s8 = session instanceof AbstractServiceC2541A1.b ? C2767q2.c.f9059f : C2767q2.c.f9058e;
        if (c13834m0.m17470f()) {
            c2781s4 = c2781s8;
            aVarM17468d = aVar;
            abstractC6765EM9125y = null;
        } else {
            c2781s4.getClass();
            abstractC6765EM9125y = AbstractC6765E.m9125y(arrayListM17467c);
        }
        return new C2767q2.c(c2781s4, aVarM17468d, null, abstractC6765EM9125y);
    }

    @Override // p196J4.AbstractServiceC2541A1.b.InterfaceC25967b
    /* JADX INFO: renamed from: g */
    public final C8302v mo4062g(AbstractServiceC2541A1.a aVar, AbstractServiceC2541A1.b session, C2767q2.e browser, String parentId) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(browser, "browser");
        C19981l.m26525g(parentId, "parentId");
        String str = session.f9044a.f8176i;
        return super.mo4062g(aVar, session, browser, parentId);
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: h */
    public final InterfaceFutureC8297q mo4601h(C2767q2 mediaSession, C2767q2.e controller, C6809l0 mediaItems, int i10, long j10) {
        C19981l.m26525g(mediaSession, "mediaSession");
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(mediaItems, "mediaItems");
        String str = mediaSession.f9044a.f8176i;
        C25744w c25744w = (C25744w) C10083v.m14448d0(mediaItems);
        if (c25744w != null) {
            String mediaId = c25744w.f88925a;
            C19981l.m26524f(mediaId, "mediaId");
            if (mediaId.length() > 0) {
                Bundle bundle = c25744w.f88928d.f89108J;
                return C23116x.m29404b(C4101g.m6219a(this.f47647c, null, null, new C13819g0(this, c25744w, bundle != null ? bundle.getInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 1) : 1, i10, j10, null), 3));
            }
        }
        return super.mo4601h(mediaSession, controller, mediaItems, i10, j10);
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: i */
    public final void mo4602i(C2767q2 session, C2767q2.e eVar, Intent intent) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(intent, "intent");
        String str = session.f9044a.f8176i;
        intent.toString();
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: j */
    public final void mo4603j(C2767q2 session, C2767q2.e controller) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(controller, "controller");
        String str = session.f9044a.f8176i;
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: k */
    public final void mo4604k(C2767q2 session, C2767q2.e controllerInfo, InterfaceC25705F.a playerCommands) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(controllerInfo, "controllerInfo");
        C19981l.m26525g(playerCommands, "playerCommands");
        String str = session.f9044a.f8176i;
    }

    @Override // p196J4.AbstractServiceC2541A1.b.InterfaceC25967b
    /* JADX INFO: renamed from: l */
    public final InterfaceFutureC8297q mo4063l(AbstractServiceC2541A1.b session, C2767q2.e browser, String query, int i10, AbstractServiceC2541A1.a aVar) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(browser, "browser");
        C19981l.m26525g(query, "query");
        String str = session.f9044a.f8176i;
        return C23116x.m29404b(C4101g.m6219a(this.f47647c, null, null, new C13657f0(query, aVar, session, i10, null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    @Override // p196J4.AbstractServiceC2541A1.b.InterfaceC25967b
    /* JADX INFO: renamed from: m */
    public final C8295o mo4064m(AbstractServiceC2541A1.b session, C2767q2.e browser, AbstractServiceC2541A1.a aVar) throws PackageManager.NameNotFoundException {
        boolean z10;
        C15590u0.c cVar;
        C19981l.m26525g(session, "session");
        C19981l.m26525g(browser, "browser");
        C2572G2 c2572g2 = session.f9044a;
        String str = c2572g2.f8176i;
        C3203B.b bVar = browser.f9065a;
        C3203B.c cVar2 = bVar.f10624a;
        String str2 = cVar2.f10625a;
        int i10 = cVar2.f10627c;
        new Bundle(browser.f9069e).toString();
        Objects.toString(aVar);
        C13834m0 c13834m0 = this.f47645a;
        C15590u0 c15590u0 = c13834m0.f48262c;
        String str3 = bVar.f10624a.f10625a;
        C19981l.m26524f(str3, "getPackageName(...)");
        int i11 = bVar.f10624a.f10627c;
        c15590u0.getClass();
        LinkedHashMap linkedHashMap = c15590u0.f52826d;
        Pair pair = (Pair) linkedHashMap.get(str3);
        boolean z11 = false;
        if (pair == null) {
            pair = new Pair(0, Boolean.FALSE);
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        if (iIntValue != i11) {
            C15590u0.a aVarM19481a = c15590u0.m19481a(str3);
            if (aVarM19481a == null) {
                throw new IllegalStateException("Caller wasn't found in the system?");
            }
            if (aVarM19481a.f52829c != i11) {
                throw new IllegalStateException("Caller's package UID doesn't match caller's actual UID?");
            }
            C15590u0.b bVar2 = (C15590u0.b) c15590u0.f52824b.get(str3);
            String str4 = aVarM19481a.f52830d;
            if (bVar2 != null) {
                Iterator<T> it = bVar2.f52834c.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    cVar = (C15590u0.c) it.next();
                } while (!C19981l.m26521c(cVar.f52835a, str4));
            } else {
                cVar = null;
            }
            boolean z12 = cVar != null;
            if (i11 == Process.myUid() || z12 || i11 == 1000 || C19981l.m26521c(str4, c15590u0.f52825c)) {
                zBooleanValue = true;
            } else {
                Set<String> set = aVarM19481a.f52831e;
                if (set.contains("android.permission.MEDIA_CONTENT_CONTROL") || set.contains("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
            linkedHashMap.put(str3, new Pair(Integer.valueOf(i11), Boolean.valueOf(zBooleanValue)));
        }
        if (!zBooleanValue) {
            String str5 = bVar.f10624a.f10625a;
            return C8293m.m10849j1(C2788u.m4646b(-4));
        }
        c2572g2.getClass();
        if (bVar.f10624a.f10625a.equals("com.google.android.projection.gearhead")) {
            String str6 = bVar.f10624a.f10625a;
            C25746y.a aVar2 = new C25746y.a();
            AbstractServiceC2541A1.a aVar3 = aVar == null ? new AbstractServiceC2541A1.a(Bundle.EMPTY, false, false, false) : aVar;
            Bundle bundle = aVar3.f8076a;
            bundle.putBoolean("android.media.browse.SEARCH_SUPPORTED", false);
            bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", 2);
            bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", 1);
            aVar2.f89144I = bundle;
            aVar2.f89164s = Boolean.FALSE;
            aVar2.f89163r = Boolean.TRUE;
            C25744w.c.a aVar4 = new C25744w.c.a();
            C6811m0 c6811m0 = C6811m0.f23115g;
            AbstractC6765E.b bVar3 = AbstractC6765E.f22962b;
            C6809l0 c6809l0 = C6809l0.f23112e;
            List list = Collections.EMPTY_LIST;
            C6809l0 c6809l1 = C6809l0.f23112e;
            return C8293m.m10849j1(C2788u.m4647c(new C25744w("__AUTO_ROOT__", new C25744w.d(aVar4), null, new C25744w.f(new C25744w.f.a()), new C25746y(aVar2), C25744w.h.f89030d), aVar3));
        }
        String str7 = bVar.f10624a.f10625a;
        C19981l.m26524f(str7, "getPackageName(...)");
        if (c13834m0.f48262c.m19482d(bVar.f10624a.f10627c, str7)) {
            if (aVar != null) {
                z10 = true;
                if (aVar.f8077b) {
                    z11 = true;
                }
            } else {
                z10 = true;
            }
            if (z11) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("android.service.media.extra.RECENT", z10);
                C25744w.c.a aVar5 = new C25744w.c.a();
                C6811m0 c6811m1 = C6811m0.f23115g;
                AbstractC6765E.b bVar4 = AbstractC6765E.f22962b;
                C6809l0 c6809l2 = C6809l0.f23112e;
                List list2 = Collections.EMPTY_LIST;
                C6809l0 c6809l3 = C6809l0.f23112e;
                C25744w.f.a aVar6 = new C25744w.f.a();
                C25744w.h hVar = C25744w.h.f89030d;
                C25746y.a aVar7 = new C25746y.a();
                aVar7.f89164s = Boolean.TRUE;
                aVar7.f89163r = Boolean.FALSE;
                aVar7.f89144I = bundle2;
                return C8293m.m10849j1(C2788u.m4647c(new C25744w(RecentlyPlayedMediaProvider.MEDIA_ID_RECENTS_ROOT, new C25744w.d(aVar5), null, new C25744w.f(aVar6), new C25746y(aVar7), hVar), aVar));
            }
        }
        return C8293m.m10849j1(C2788u.m4647c((C25744w) this.f47646b.getValue(), aVar));
    }

    @Override // p196J4.AbstractServiceC2541A1.b.InterfaceC25967b
    /* JADX INFO: renamed from: n */
    public final InterfaceFutureC8297q<C2788u<AbstractC6765E<C25744w>>> mo4065n(AbstractServiceC2541A1.b session, C2767q2.e browser, String parentId, int i10, int i11, AbstractServiceC2541A1.a aVar) throws PackageManager.NameNotFoundException {
        boolean zM19482d;
        C19981l.m26525g(session, "session");
        C19981l.m26525g(browser, "browser");
        C19981l.m26525g(parentId, "parentId");
        C13834m0 c13834m0 = this.f47645a;
        for (BrowserMediaProvider browserMediaProvider : c13834m0.f48271l) {
            if (browserMediaProvider.canProvideMediaForParentId(parentId)) {
                String str = session.f9044a.f8176i;
                Objects.toString(aVar);
                if (browserMediaProvider instanceof C9821b) {
                    zM19482d = true;
                } else if (browserMediaProvider instanceof RecentlyPlayedMediaProvider) {
                    C3203B.b bVar = browser.f9065a;
                    String str2 = bVar.f10624a.f10625a;
                    C19981l.m26524f(str2, "getPackageName(...)");
                    zM19482d = c13834m0.f48262c.m19482d(bVar.f10624a.f10627c, str2);
                } else {
                    zM19482d = false;
                }
                if (zM19482d) {
                    return C23116x.m29404b(C4101g.m6219a(this.f47647c, null, null, new a(browserMediaProvider, parentId, aVar, null), 3));
                }
            }
        }
        return super.mo4065n(session, browser, parentId, i10, i11, aVar);
    }

    @Override // p196J4.AbstractServiceC2541A1.b.InterfaceC25967b
    /* JADX INFO: renamed from: o */
    public final C8295o mo4066o(AbstractServiceC2541A1.b session, C2767q2.e browser, String mediaId) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(browser, "browser");
        C19981l.m26525g(mediaId, "mediaId");
        String str = session.f9044a.f8176i;
        return super.mo4066o(session, browser, mediaId);
    }

    @Override // p196J4.C2767q2.b
    /* JADX INFO: renamed from: p */
    public final void mo4605p(C2767q2 session, C2767q2.e eVar) {
        C19981l.m26525g(session, "session");
        String str = session.f9044a.f8176i;
    }

    @Override // p196J4.AbstractServiceC2541A1.b.InterfaceC25967b
    /* JADX INFO: renamed from: q */
    public final C8295o mo4067q(AbstractServiceC2541A1.b session, C2767q2.e browser, String parentId) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(browser, "browser");
        C19981l.m26525g(parentId, "parentId");
        String str = session.f9044a.f8176i;
        return super.mo4067q(session, browser, parentId);
    }

    @Override // p196J4.AbstractServiceC2541A1.b.InterfaceC25967b
    /* JADX INFO: renamed from: r */
    public final InterfaceFutureC8297q mo4068r(AbstractServiceC2541A1.a aVar, AbstractServiceC2541A1.b session, C2767q2.e browser, String query) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(browser, "browser");
        C19981l.m26525g(query, "query");
        String str = session.f9044a.f8176i;
        Objects.toString(aVar != null ? aVar.f8076a : null);
        return C23116x.m29404b(C4101g.m6219a(this.f47647c, null, null, new b(query, aVar, session, browser, null), 3));
    }

    /* JADX INFO: renamed from: s */
    public final void m17288s(C2767q2 c2767q2) {
        MediaLibrary mediaLibraryM15114d0;
        Uri uri;
        C13834m0 c13834m0 = this.f47645a;
        PlayerQueueItem currentItem = c13834m0.f48267h.getCurrentItem();
        if (currentItem == null) {
            return;
        }
        PlayerMediaItem item = currentItem.getItem();
        C19981l.m26524f(item, "getItem(...)");
        if (item.getSubscriptionStoreId() == null || (mediaLibraryM15114d0 = C10503a.m15114d0()) == null) {
            return;
        }
        item.getTitle();
        item.getSubscriptionStoreId();
        item.getType();
        if (item.getType() != 1 && item.getType() != 2) {
            item.getType();
            return;
        }
        Integer numM17469e = c13834m0.m17469e(MediaSessionConstants.METADATA_KEY_LIKE_STATE);
        MediaLibrary.EnumC10501f enumC10501f = MediaLibrary.EnumC10501f.Liked;
        MediaLibrary.EnumC10501f enumC10501f2 = (numM17469e != null && numM17469e.intValue() == enumC10501f.m15110e()) ? MediaLibrary.EnumC10501f.None : enumC10501f;
        Objects.toString(enumC10501f2);
        MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
        C3651d.b bVar = C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID;
        String subscriptionStoreId = item.getSubscriptionStoreId();
        if (subscriptionStoreId != null) {
            C3651d c3651d = new C3651d(enumC10500e, bVar, Long.parseLong(subscriptionStoreId));
            c3651d.f12459a.get().setLikeState(enumC10501f2.m15110e());
            C13616P c13616p = C13616P.f47357a;
            MediaPlayerController mediaPlayerController = c13834m0.f48267h;
            c13616p.getClass();
            item.getTitle();
            item.getAlbumTitle();
            item.getAlbumArtistName();
            Bundle bundleM17260c = C13616P.m17260c(item, mediaPlayerController);
            boolean z10 = bundleM17260c.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, 0) == enumC10501f.m15110e();
            C25746y.a aVar = new C25746y.a();
            aVar.f89146a = item.getTitle();
            aVar.f89144I = bundleM17260c;
            aVar.f89143H = 1;
            aVar.f89148c = item.getAlbumTitle();
            String artworkUrl = item.getArtworkUrl();
            if (artworkUrl == null || (uri = Uri.parse(artworkUrl)) == null) {
                uri = Uri.EMPTY;
            }
            aVar.f89159n = uri;
            aVar.f89149d = item.getAlbumArtistName();
            aVar.f89154i = new C25741t(z10);
            C4101g.m6221c(this.f47647c, null, null, new d(mediaLibraryM15114d0, c3651d, C13616P.m17259b(new C25746y(aVar)), this, c2767q2, numM17469e, enumC10501f2, null), 3);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m17289t(C2767q2 c2767q2, InterfaceC21233l<? super Bundle, Unit> interfaceC21233l) {
        C25744w c25744wMo4100c = c2767q2.m4590c().mo4100c();
        if (c25744wMo4100c != null) {
            C25746y c25746y = c25744wMo4100c.f88928d;
            Bundle bundle = c25746y.f89108J;
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle(bundle);
            interfaceC21233l.invoke(bundle2);
            bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -999);
            bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, -999);
            Objects.toString(c25746y.f89110a);
            C13834m0 c13834m0 = this.f47645a;
            Integer numM17469e = c13834m0.m17469e(MediaSessionConstants.METADATA_KEY_LIKE_STATE);
            boolean z10 = numM17469e != null && numM17469e.intValue() == MediaLibrary.EnumC10501f.Liked.m15110e();
            C25746y.a aVarM32171a = c25746y.m32171a();
            aVarM32171a.f89144I = bundle2;
            aVarM32171a.f89154i = new C25741t(z10);
            C25746y c25746y2 = new C25746y(aVarM32171a);
            C25744w.b bVarM32161a = c25744wMo4100c.m32161a();
            bVarM32161a.f88947k = c25746y2;
            c2767q2.m4590c().mo4085P(bVarM32161a.m32163a(), c2767q2.m4590c().mo4095Z());
            c13834m0.m17471g();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        }
    }
}
