package com.apple.android.music.player;

import ai.C8541r;
import ai.InterfaceC8527d;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Layout;
import android.util.SparseBooleanArray;
import android.view.Surface;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.figarometrics.events.DownloadCompleteEvent;
import com.apple.android.music.figarometrics.events.PlaybackErrorEvent;
import com.apple.android.music.figarometrics.events.PlaybackSessionEvent;
import com.apple.android.music.figarometrics.events.PlaybackStartEvent;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.PlayerTimedTextItem;
import com.apple.android.music.playback.player.MediaPlayer;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.player.TimedTextOutput;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.playback.util.FailedActionException;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p025B3.C0229a;
import p025B3.C0231c;
import p035Bd.C0354c;
import p112F3.C1255m;
import p118F9.C1357c;
import p149Gj.C1725p;
import p196J4.AbstractServiceC2541A1;
import p196J4.BinderC2721i4;
import p196J4.C2775r4;
import p259M6.C3651d;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p313Oj.C4537d;
import p436Uj.C6877d;
import p507Y9.C7955f;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;
import p902ui.C23535f;
import p902ui.C23539j;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import pa.C21546a;
import pa.C21550e;

/* JADX INFO: renamed from: com.apple.android.music.player.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13622Q implements InterfaceC25705F, MediaPlayerController.Listener, C13834m0.c, TimedTextOutput {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f47371k = 0;

    /* JADX INFO: renamed from: a */
    public final C13834m0 f47372a;

    /* JADX INFO: renamed from: b */
    public final Handler f47373b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f47374c;

    /* JADX INFO: renamed from: d */
    public C13640Z0 f47375d;

    /* JADX INFO: renamed from: e */
    public C25721W f47376e;

    /* JADX INFO: renamed from: f */
    public C0231c f47377f;

    /* JADX INFO: renamed from: g */
    public final C6877d f47378g;

    /* JADX INFO: renamed from: h */
    public final C6877d f47379h;

    /* JADX INFO: renamed from: i */
    public final C6877d f47380i;

    /* JADX INFO: renamed from: j */
    public C25744w f47381j;

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$A */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$setPlayWhenReady$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f47383b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(boolean z10, Continuation<? super A> continuation) {
            super(2, continuation);
            this.f47383b = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new A(this.f47383b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Iterator it = C13622Q.this.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlayWhenReadyChanged(this.f47383b, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$B */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$setRepeatMode$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47385b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(int i10, Continuation<? super B> continuation) {
            super(2, continuation);
            this.f47385b = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new B(this.f47385b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Iterator it = C13622Q.this.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onRepeatModeChanged(this.f47385b);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$C */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$setShuffleModeEnabled$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f47387b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(boolean z10, Continuation<? super C> continuation) {
            super(2, continuation);
            this.f47387b = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new C(this.f47387b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Iterator it = C13622Q.this.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onShuffleModeEnabledChanged(this.f47387b);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$D */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$skipToNext$2", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C25744w f47389b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f47390c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(C25744w c25744w, int i10, Continuation<? super D> continuation) {
            super(2, continuation);
            this.f47389b = c25744w;
            this.f47390c = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new D(this.f47389b, this.f47390c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            for (InterfaceC25705F.c cVar : c13622q.f47374c) {
                cVar.onTimelineChanged(c13622q.f47375d, 0);
                cVar.onMediaMetadataChanged(this.f47389b.f88928d);
                cVar.onPlaybackStateChanged(this.f47390c);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            Objects.toString(interfaceC18310e);
            Objects.toString(th2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$F */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$stop$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class F extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public F(Continuation<? super F> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new F(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((F) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            for (InterfaceC25705F.c cVar : C13622Q.this.f47374c) {
                cVar.onPlaybackStateChanged(1);
                cVar.onPlayWhenReadyChanged(false, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26323a {
        /* JADX INFO: renamed from: a */
        public static final int m17267a(int i10, boolean z10) {
            if (i10 != 0) {
                if (i10 == 1) {
                    return z10 ? 2 : 3;
                }
                if (i10 == 2) {
                    return 3;
                }
            }
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$clearMediaItems$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C26324b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C26324b(Continuation<? super C26324b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new C26324b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C26324b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            for (InterfaceC25705F.c cVar : c13622q.f47374c) {
                cVar.onTimelineChanged(c13622q.f47375d, 0);
                cVar.onMediaItemTransition(null, 3);
                cVar.onMediaMetadataChanged(C25746y.f89063L);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onAvailableTracksChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C26325c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set<MediaPlayerTrackInfo> f47394b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26325c(Set<MediaPlayerTrackInfo> set, Continuation<? super C26325c> continuation) {
            super(2, continuation);
            this.f47394b = set;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new C26325c(this.f47394b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C26325c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Bundle bundle = new Bundle();
            Set<MediaPlayerTrackInfo> set = this.f47394b;
            PlaybackExtras.putAvailableTracks(bundle, (MediaPlayerTrackInfo[]) set.toArray(new MediaPlayerTrackInfo[0]));
            C13622Q c13622q = C13622Q.this;
            AbstractServiceC2541A1.b bVar = c13622q.f47372a.f48261b;
            if (bVar != null) {
                bVar.m4589a(new C2775r4(MediaSessionConstants.EVENT_TRACKS_CHANGED, Bundle.EMPTY), bundle);
            }
            C13834m0 c13834m0 = c13622q.f47372a;
            Bundle bundle2 = new Bundle();
            PlaybackExtras.putAvailableTracks(bundle2, (MediaPlayerTrackInfo[]) set.toArray(new MediaPlayerTrackInfo[0]));
            c13834m0.m17473j(bundle2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onBufferingStateChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C26326d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaPlayerController f47395a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f47396b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13622Q f47397c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26326d(MediaPlayerController mediaPlayerController, boolean z10, C13622Q c13622q, Continuation<? super C26326d> continuation) {
            super(2, continuation);
            this.f47395a = mediaPlayerController;
            this.f47396b = z10;
            this.f47397c = c13622q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26326d(this.f47395a, this.f47396b, this.f47397c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C26326d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaPlayerController mediaPlayerController = this.f47395a;
            mediaPlayerController.getPlaybackState();
            int i10 = this.f47396b ? 2 : (mediaPlayerController.getPlaybackState() == 1 || mediaPlayerController.getPlaybackState() == 2) ? 3 : 1;
            C13622Q c13622q = this.f47397c;
            for (InterfaceC25705F.c cVar : c13622q.f47374c) {
                cVar.onPlaybackStateChanged(i10);
                cVar.onPlayWhenReadyChanged(c13622q.getPlayWhenReady(), 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onCurrentItemChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C26327e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlayerQueueItem f47398a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlayerQueueItem f47399b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13622Q f47400c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaPlayerController f47401d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26327e(PlayerQueueItem playerQueueItem, PlayerQueueItem playerQueueItem2, C13622Q c13622q, MediaPlayerController mediaPlayerController, Continuation<? super C26327e> continuation) {
            super(2, continuation);
            this.f47398a = playerQueueItem;
            this.f47399b = playerQueueItem2;
            this.f47400c = c13622q;
            this.f47401d = mediaPlayerController;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26327e(this.f47398a, this.f47399b, this.f47400c, this.f47401d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C26327e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaLibrary mediaLibraryM15114d0;
            Long lValueOf;
            C25746y c25746y;
            C25746y c25746y2;
            Bundle bundle;
            C25746y c25746y3;
            Bundle bundle2;
            C25746y c25746y4;
            PlayerMediaItem item;
            PlayerMediaItem item2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            PlayerQueueItem playerQueueItem = this.f47398a;
            if (playerQueueItem != null && (item2 = playerQueueItem.getItem()) != null) {
                item2.getTitle();
            }
            PlayerQueueItem playerQueueItem2 = this.f47399b;
            if (playerQueueItem2 != null && (item = playerQueueItem2.getItem()) != null) {
                item.getTitle();
            }
            if (playerQueueItem != null) {
                new Long(playerQueueItem.getPlaybackQueueId());
            }
            if (playerQueueItem2 != null) {
                new Long(playerQueueItem2.getPlaybackQueueId());
            }
            C13622Q c13622q = this.f47400c;
            c13622q.f47372a.m17473j(new Bundle());
            c13622q.f47376e = C25721W.f88614d;
            if (playerQueueItem2 != null) {
                C13616P c13616p = C13616P.f47357a;
                MediaPlayerController mediaPlayerController = this.f47401d;
                c13616p.getClass();
                C25744w c25744wM17262e = C13616P.m17262e(mediaPlayerController, playerQueueItem2);
                CharSequence charSequence = (c25744wM17262e == null || (c25746y4 = c25744wM17262e.f88928d) == null) ? null : c25746y4.f89110a;
                if (c25744wM17262e != null) {
                    c25744wM17262e.hashCode();
                }
                if (c25744wM17262e != null && (c25746y3 = c25744wM17262e.f88928d) != null && (bundle2 = c25746y3.f89108J) != null) {
                    new Integer(bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -999));
                }
                if (c25744wM17262e != null && (c25746y2 = c25744wM17262e.f88928d) != null && (bundle = c25746y2.f89108J) != null) {
                    new Integer(bundle.getInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, -999));
                }
                Objects.toString(charSequence);
                if (c25744wM17262e != null) {
                    c13622q.mo4085P(c25744wM17262e, 0);
                    C25744w c25744w = c13622q.f47381j;
                    Bundle bundle3 = (c25744w == null || (c25746y = c25744w.f88928d) == null) ? null : c25746y.f89108J;
                    Long lValueOf2 = bundle3 != null ? Long.valueOf(bundle3.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID)) : null;
                    String string = bundle3 != null ? bundle3.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID) : null;
                    if (bundle3 != null && ((lValueOf2 == null || lValueOf2.longValue() != 0 || string != null) && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null)) {
                        if (lValueOf2 != null && lValueOf2.longValue() == 0) {
                            lValueOf = string != null ? Long.valueOf(Long.parseLong(string)) : null;
                        } else {
                            lValueOf = lValueOf2;
                        }
                        if (lValueOf != null) {
                            C3651d.b bVar = (lValueOf2 != null && lValueOf2.longValue() == 0) ? C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID : C3651d.b.ID_TYPE_PID;
                            C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, bVar, lValueOf.longValue());
                            if (((C10503a) mediaLibraryM15114d0).isReady()) {
                                C4101g.m6221c(c13622q.f47380i, null, null, new C13627T(mediaLibraryM15114d0, c3651d, c13622q, bVar, lValueOf, null), 3);
                            }
                        }
                    }
                    if (playerQueueItem == null || playerQueueItem.getPlaybackQueueId() != playerQueueItem2.getPlaybackQueueId()) {
                        c13622q.f47372a.m17471g();
                    }
                }
            }
            AbstractServiceC2541A1.a aVar = new AbstractServiceC2541A1.a(Bundle.EMPTY, true, false, false);
            int i10 = (playerQueueItem2 == null && playerQueueItem == null) ? 0 : 1;
            AbstractServiceC2541A1.b bVar2 = c13622q.f47372a.f48261b;
            if (bVar2 != null) {
                bVar2.m4061f(i10, aVar);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onMediaPlayerControllerChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C26328f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C26328f(Continuation<? super C26328f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new C26328f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C26328f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            Iterator it = c13622q.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onDeviceInfoChanged(c13622q.mo4086Q());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onMetadataUpdated$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlayerQueueItem f47403a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13622Q f47404b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaPlayerController f47405c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(PlayerQueueItem playerQueueItem, C13622Q c13622q, MediaPlayerController mediaPlayerController, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f47403a = playerQueueItem;
            this.f47404b = c13622q;
            this.f47405c = mediaPlayerController;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f47403a, this.f47404b, this.f47405c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            PlayerQueueItem playerQueueItem = this.f47403a;
            playerQueueItem.getPlaybackQueueId();
            C13622Q c13622q = this.f47404b;
            C25744w c25744w = c13622q.f47381j;
            if (c25744w != null) {
                C25744w.b bVarM32161a = c25744w.m32161a();
                C13616P c13616p = C13616P.f47357a;
                MediaPlayerController mediaPlayerController = this.f47405c;
                c13616p.getClass();
                bVarM32161a.f88947k = C13616P.m17263f(mediaPlayerController, playerQueueItem);
                c13622q.mo4085P(bVarM32161a.m32163a(), 0);
            }
            AbstractServiceC2541A1.a aVar = new AbstractServiceC2541A1.a(Bundle.EMPTY, true, false, false);
            AbstractServiceC2541A1.b bVar = c13622q.f47372a.f48261b;
            if (bVar != null) {
                bVar.m4061f(1, aVar);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackAudioVariantChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47407b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PlaybackFormat f47408c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i10, PlaybackFormat playbackFormat, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f47407b = i10;
            this.f47408c = playbackFormat;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new h(this.f47407b, this.f47408c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Bundle bundle = new Bundle();
            bundle.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT, this.f47407b);
            PlaybackExtras.putPlaybackFormat(bundle, this.f47408c);
            C13622Q c13622q = C13622Q.this;
            AbstractServiceC2541A1.b bVar = c13622q.f47372a.f48261b;
            if (bVar != null) {
                bVar.m4589a(new C2775r4(MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED, Bundle.EMPTY), bundle);
            }
            c13622q.f47372a.m17473j(bundle);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackError$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new i(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            AbstractServiceC2541A1.b bVar = C13622Q.this.f47372a.f48261b;
            if (bVar != null) {
                Bundle bundle = Bundle.EMPTY;
                bVar.m4589a(new C2775r4(MediaSessionConstants.EVENT_OVERWRITE_CAST_REMOTE_QUEUE, bundle), bundle);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackError$2", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaPlayerException f47410a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13622Q f47411b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MediaPlayerException mediaPlayerException, C13622Q c13622q, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f47410a = mediaPlayerException;
            this.f47411b = c13622q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f47410a, this.f47411b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaPlayerException mediaPlayerException;
            C25744w c25744w;
            C25746y c25746y;
            Bundle bundle;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaPlayerException mediaPlayerException2 = this.f47410a;
            mediaPlayerException2.getType();
            Throwable cause = mediaPlayerException2.getCause();
            mediaPlayerException2.getMessage();
            Map<String, String> extraParams = mediaPlayerException2.getExtraParams();
            Objects.toString(cause);
            Objects.toString(extraParams);
            Throwable cause2 = mediaPlayerException2.getCause();
            boolean z10 = cause2 instanceof PlaybackQueueReplaceException;
            C13622Q c13622q = this.f47411b;
            if (z10) {
                AbstractServiceC2541A1.b bVar = c13622q.f47372a.f48261b;
                Bundle bundle2 = new Bundle();
                PlaybackQueueReplaceException playbackQueueReplaceException = (PlaybackQueueReplaceException) cause2;
                bundle2.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, playbackQueueReplaceException.getQueueItemProvider());
                bundle2.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_REPLACE_REMAINING_COUNT, playbackQueueReplaceException.getRemainingItemCount());
                if (bVar != null) {
                    bVar.m4589a(new C2775r4(MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION, Bundle.EMPTY), bundle2);
                }
            }
            if (mediaPlayerException2.getType() != 14 || (c25744w = c13622q.f47381j) == null || (c25746y = c25744w.f88928d) == null || (bundle = c25746y.f89108J) == null || !bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_LIVE_RADIO_STATION, false)) {
                mediaPlayerException = mediaPlayerException2;
            } else {
                int type = mediaPlayerException2.getType();
                String message = mediaPlayerException2.getMessage();
                if (message == null) {
                    message = "Radio station playback failed";
                }
                mediaPlayerException = new MediaPlayerException(type, new FailedActionException(message, mediaPlayerException2.getCause()));
            }
            C25703D c25703d = new C25703D(MediaSessionConstants.EVENT_PLAYBACK_ERROR, mediaPlayerException, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, Bundle.EMPTY, SystemClock.elapsedRealtime());
            ArrayList arrayList = c13622q.f47374c;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlayerError(c25703d);
            }
            if (mediaPlayerException2.getType() == 14 && c13622q.f47372a.f48267h.getCurrentItem() == null) {
                c13622q.f47381j = null;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC25705F.c) it2.next()).onMediaMetadataChanged(C25746y.f89063L);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackModeChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaybackModeContainer f47413b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(PlaybackModeContainer playbackModeContainer, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f47413b = playbackModeContainer;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new k(this.f47413b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0047  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            PlayerQueueItem currentItem;
            int i10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            for (InterfaceC25705F.c cVar : c13622q.f47374c) {
                PlaybackModeContainer playbackModeContainer = this.f47413b;
                if (playbackModeContainer != null && playbackModeContainer.didShuffleModeChange()) {
                    cVar.onShuffleModeEnabledChanged(playbackModeContainer.getShuffleMode() == 1);
                }
                if (playbackModeContainer != null && playbackModeContainer.didRepeatModeChanged()) {
                    int repeatMode = playbackModeContainer.getRepeatMode();
                    if (repeatMode == 0) {
                        i10 = 0;
                    } else if (repeatMode != 1) {
                        i10 = 2;
                        if (repeatMode != 2) {
                            i10 = 0;
                        }
                    } else {
                        i10 = 1;
                    }
                    cVar.onRepeatModeChanged(i10);
                }
                if (playbackModeContainer != null && playbackModeContainer.didContinuousPlaybackModeChanged() && playbackModeContainer.getContinuousPlaybackMode() == 1 && (currentItem = c13622q.f47372a.f48267h.getCurrentItem()) != null) {
                    C13640Z0 c13640z0 = new C13640Z0();
                    List listM568l = C0354c.m568l(currentItem);
                    C13834m0 c13834m0 = c13622q.f47372a;
                    List<PlayerQueueItem> queueItems = c13834m0.f48267h.getQueueItems();
                    C19981l.m26524f(queueItems, "getQueueItems(...)");
                    ArrayList<PlayerQueueItem> arrayListM14465u0 = C10083v.m14465u0(queueItems, listM568l);
                    ArrayList arrayList = new ArrayList();
                    for (PlayerQueueItem playerQueueItem : arrayListM14465u0) {
                        C13616P c13616p = C13616P.f47357a;
                        MediaPlayerController mediaPlayerController = c13834m0.f48267h;
                        c13616p.getClass();
                        C25744w c25744wM17262e = C13616P.m17262e(mediaPlayerController, playerQueueItem);
                        if (c25744wM17262e != null) {
                            arrayList.add(c25744wM17262e);
                        }
                    }
                    c13640z0.f47588e = arrayList;
                    c13622q.f47375d = c13640z0;
                    cVar.onTimelineChanged(c13640z0, 0);
                }
            }
            c13622q.f47372a.m17471g();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackQueueChanged$1$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlayerQueueItem f47415b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List<PlayerQueueItem> f47416c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaPlayerController f47417d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(PlayerQueueItem playerQueueItem, List<PlayerQueueItem> list, MediaPlayerController mediaPlayerController, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f47415b = playerQueueItem;
            this.f47416c = list;
            this.f47417d = mediaPlayerController;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new l(this.f47415b, this.f47416c, this.f47417d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13640Z0 c13640z0 = new C13640Z0();
            ArrayList<PlayerQueueItem> arrayListM14465u0 = C10083v.m14465u0(this.f47416c, C0354c.m568l(this.f47415b));
            ArrayList arrayList = new ArrayList();
            for (PlayerQueueItem playerQueueItem : arrayListM14465u0) {
                C13616P c13616p = C13616P.f47357a;
                MediaPlayerController mediaPlayerController = this.f47417d;
                c13616p.getClass();
                C25744w c25744wM17262e = C13616P.m17262e(mediaPlayerController, playerQueueItem);
                if (c25744wM17262e != null) {
                    arrayList.add(c25744wM17262e);
                }
            }
            c13640z0.f47588e = arrayList;
            C13622Q c13622q = C13622Q.this;
            c13622q.f47375d = c13640z0;
            Iterator it = c13622q.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onTimelineChanged(c13622q.f47375d, 0);
            }
            c13622q.f47372a.m17471g();
            c13622q.f47372a.m17473j(new Bundle());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackStateChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47419b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaPlayerController f47420c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i10, MediaPlayerController mediaPlayerController, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f47419b = i10;
            this.f47420c = mediaPlayerController;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new m(this.f47419b, this.f47420c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            for (InterfaceC25705F.c cVar : c13622q.f47374c) {
                c13622q.isPlaying();
                cVar.onPlaybackStateChanged(C26323a.m17267a(this.f47419b, this.f47420c.isBuffering()));
                cVar.onPlayWhenReadyChanged(c13622q.getPlayWhenReady(), 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackStateUpdated$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13622Q f47421a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaPlayerController f47422b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(MediaPlayerController mediaPlayerController, C13622Q c13622q, Continuation continuation) {
            super(2, continuation);
            this.f47421a = c13622q;
            this.f47422b = mediaPlayerController;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f47422b, this.f47421a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            for (InterfaceC25705F.c cVar : this.f47421a.f47374c) {
                MediaPlayerController mediaPlayerController = this.f47422b;
                cVar.onPlaybackStateChanged(C26323a.m17267a(mediaPlayerController.getPlaybackState(), mediaPlayerController.isBuffering()));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onPlayerStateRestored$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new o(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Iterator it = C13622Q.this.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlaybackStateChanged(3);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onReadyToAddContinuousProvider$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25746y f47424a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaybackQueueItemProvider.CancellationContext f47425b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13622Q f47426c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaPlayerController f47427d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C25746y c25746y, PlaybackQueueItemProvider.CancellationContext cancellationContext, C13622Q c13622q, MediaPlayerController mediaPlayerController, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f47424a = c25746y;
            this.f47425b = cancellationContext;
            this.f47426c = c13622q;
            this.f47427d = mediaPlayerController;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.f47424a, this.f47425b, this.f47426c, this.f47427d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            PlaybackQueueItemProvider.CancellationContext cancellationContext = this.f47425b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            try {
                PlaybackItem playbackItemM17259b = C13616P.m17259b(this.f47424a);
                C13622Q c13622q = this.f47426c;
                C4101g.m6221c(c13622q.f47380i, null, null, new C13625S(new C13629U(cancellationContext, c13622q, playbackItemM17259b, this.f47427d), cancellationContext, null), 3);
                return Unit.f64582a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable unused) {
                if (cancellationContext != null) {
                    cancellationContext.cancel();
                }
                return Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onRemoteSessionFullyLoaded$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaPlayerController f47428a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13622Q f47429b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(MediaPlayerController mediaPlayerController, C13622Q c13622q, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f47428a = mediaPlayerController;
            this.f47429b = c13622q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f47428a, this.f47429b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0020  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C21546a c21546a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaPlayerController mediaPlayerController = this.f47428a;
            String str = null;
            C7955f c7955f = mediaPlayerController instanceof C7955f ? (C7955f) mediaPlayerController : null;
            if (c7955f == null) {
                str = "";
            } else {
                C21550e c21550e = c7955f.f27190f;
                if (c21550e != null && (c21546a = c21550e.f69917e.f77246j) != null) {
                    str = c21546a.f69889h;
                }
                if (str == null) {
                    str = "";
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED, true);
            bundle.putString(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE, str);
            bundle.putBoolean(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK, true);
            C13622Q c13622q = this.f47429b;
            c13622q.f47372a.m17473j(bundle);
            Iterator it = c13622q.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlayWhenReadyChanged(c13622q.getPlayWhenReady(), 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$r */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onTimedText$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0231c f47431b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C0231c c0231c, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f47431b = c0231c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new r(this.f47431b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Iterator it = C13622Q.this.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onCues(this.f47431b);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$s */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$onVideoSizeChanged$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f47432a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13622Q f47433b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f47434c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f47435d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(float f10, C13622Q c13622q, int i10, int i11, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f47432a = f10;
            this.f47433b = c13622q;
            this.f47434c = i10;
            this.f47435d = i11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.f47432a, this.f47433b, this.f47434c, this.f47435d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            float f10 = this.f47432a;
            if (f10 > 0.0d) {
                C25721W c25721w = new C25721W(f10, this.f47434c, this.f47435d);
                C13622Q c13622q = this.f47433b;
                c13622q.f47376e = c25721w;
                Iterator it = c13622q.f47374c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC25705F.c) it.next()).onVideoSizeChanged(c13622q.f47376e);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$t */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$pause$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class t extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new t(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((t) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Iterator it = C13622Q.this.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlayWhenReadyChanged(false, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$u */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$play$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new u(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((u) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Iterator it = C13622Q.this.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlayWhenReadyChanged(true, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$v */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$replaceMediaItem$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f47439b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13640Z0 f47440c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C25744w f47441d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z10, C13640Z0 c13640z0, C25744w c25744w, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f47439b = z10;
            this.f47440c = c13640z0;
            this.f47441d = c25744w;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new v(this.f47439b, this.f47440c, this.f47441d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            c13622q.f47374c.size();
            for (InterfaceC25705F.c cVar : c13622q.f47374c) {
                if (this.f47439b) {
                    cVar.onTimelineChanged(this.f47440c, 0);
                }
                cVar.onMediaMetadataChanged(this.f47441d.f88928d);
            }
            c13622q.f47372a.m17471g();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$w */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$seekTo$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public w(Continuation<? super w> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new w(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            int playbackState = c13622q.getPlaybackState();
            Iterator it = c13622q.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlaybackStateChanged(playbackState);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$x */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$seekToPrevious$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public x(Continuation<? super x> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C13622Q.this.new x(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13622Q c13622q = C13622Q.this;
            int playbackState = c13622q.getPlaybackState();
            Iterator it = c13622q.f47374c.iterator();
            while (it.hasNext()) {
                ((InterfaceC25705F.c) it.next()).onPlaybackStateChanged(playbackState);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$y */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceMuted$1$1", m24904f = "MediaPlaybackManager.kt", m24905l = {853}, m24906m = "invokeSuspend")
    public static final class y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47444a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CastMediaPlayerController f47445b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f47446c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C13622Q f47447d;

        /* JADX INFO: renamed from: com.apple.android.music.player.Q$y$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceMuted$1$1$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13622Q f47448a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f47449b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f47450c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13622Q c13622q, int i10, boolean z10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f47448a = c13622q;
                this.f47449b = i10;
                this.f47450c = z10;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f47448a, this.f47449b, this.f47450c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                Iterator it = this.f47448a.f47374c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC25705F.c) it.next()).onDeviceVolumeChanged(this.f47449b, this.f47450c);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(CastMediaPlayerController castMediaPlayerController, boolean z10, C13622Q c13622q, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f47445b = castMediaPlayerController;
            this.f47446c = z10;
            this.f47447d = c13622q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.f47445b, this.f47446c, this.f47447d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47444a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                CastMediaPlayerController castMediaPlayerController = this.f47445b;
                boolean z10 = this.f47446c;
                castMediaPlayerController.setMute(z10);
                int volume = castMediaPlayerController.getVolume();
                C13622Q c13622q = this.f47447d;
                C4537d c4537d = c13622q.f47372a.f48284y;
                a aVar = new a(c13622q, volume, z10, null);
                this.f47444a = 1;
                if (C4101g.m6224f(c4537d, aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$z */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceVolume$1$1", m24904f = "MediaPlaybackManager.kt", m24905l = {811}, m24906m = "invokeSuspend")
    public static final class z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f47451a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47452b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CastMediaPlayerController f47453c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C13622Q f47454d;

        /* JADX INFO: renamed from: com.apple.android.music.player.Q$z$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceVolume$1$1$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13622Q f47455a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f47456b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13622Q c13622q, int i10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f47455a = c13622q;
                this.f47456b = i10;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f47455a, this.f47456b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C13622Q c13622q = this.f47455a;
                Iterator it = c13622q.f47374c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC25705F.c) it.next()).onDeviceVolumeChanged(this.f47456b, c13622q.mo4103d0());
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(int i10, CastMediaPlayerController castMediaPlayerController, C13622Q c13622q, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f47452b = i10;
            this.f47453c = castMediaPlayerController;
            this.f47454d = c13622q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new z(this.f47452b, this.f47453c, this.f47454d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((z) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f47451a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                int iM29861i = C23539j.m29861i(this.f47452b, new C23535f(0, 20, 1));
                CastMediaPlayerController castMediaPlayerController = this.f47453c;
                if (castMediaPlayerController.getVolume() != iM29861i) {
                    castMediaPlayerController.setVolume(new Float(iM29861i / 20.0f));
                    C13622Q c13622q = this.f47454d;
                    C4537d c4537d = c13622q.f47372a.f48284y;
                    a aVar = new a(c13622q, iM29861i, null);
                    this.f47451a = 1;
                    if (C4101g.m6224f(c4537d, aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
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

    public C13622Q(C13834m0 sessionManager, Handler serviceHandler) {
        C19981l.m26525g(sessionManager, "sessionManager");
        C19981l.m26525g(serviceHandler, "serviceHandler");
        this.f47372a = sessionManager;
        this.f47373b = serviceHandler;
        this.f47374c = new ArrayList();
        this.f47375d = new C13640Z0();
        this.f47376e = C25721W.f88614d;
        C0231c EMPTY_TIME_ZERO = C0231c.f850d;
        C19981l.m26524f(EMPTY_TIME_ZERO, "EMPTY_TIME_ZERO");
        this.f47377f = EMPTY_TIME_ZERO;
        sessionManager.f48267h.setTimedTextOutputHandler(this, serviceHandler);
        this.f47378g = sessionManager.f48285z;
        this.f47379h = C4054H.m6143b();
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f47380i = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, new C4108j0(executorServiceNewSingleThreadExecutor)).plus(new E(InterfaceC4046D.a.f13735a)));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: A */
    public final C25716Q mo4070A() {
        C25716Q EMPTY = C25716Q.f88600b;
        C19981l.m26524f(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: B */
    public final boolean mo4071B() {
        return this.f47372a.f48267h.canSkipToNextItem();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: C */
    public final C0231c mo4072C() {
        return this.f47377f;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: E */
    public final void mo4074E(C25746y mediaMetadata) {
        C19981l.m26525g(mediaMetadata, "mediaMetadata");
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: H */
    public final C25715P mo4077H() {
        C25715P DEFAULT = C25715P.f88481J;
        C19981l.m26524f(DEFAULT, "DEFAULT");
        return DEFAULT;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: I */
    public final void mo4078I() {
        m17266m0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: J */
    public final int mo4079J() {
        MediaPlayerController mediaPlayerController = this.f47372a.f48267h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            return castMediaPlayerController.getVolume();
        }
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: K */
    public final long mo4080K() {
        return C16311C.TIME_UNSET;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: L */
    public final InterfaceC25705F.a mo4081L() {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i10 : InterfaceC25705F.a.C26306a.f88378b) {
            C1255m.m2211y(!false);
            sparseBooleanArray.append(i10, true);
        }
        C1255m.m2211y(!false);
        return new InterfaceC25705F.a(new C25738q(sparseBooleanArray));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: M */
    public final void mo4082M(C25715P parameters) {
        C19981l.m26525g(parameters, "parameters");
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: N */
    public final long mo4083N() {
        return 10L;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: O */
    public final C25721W mo4084O() {
        return this.f47376e;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: P */
    public final void mo4085P(C25744w mediaItem, int i10) {
        boolean z10;
        C19981l.m26525g(mediaItem, "mediaItem");
        if (i10 == 0) {
            C25744w c25744w = this.f47381j;
            if (c25744w != null) {
                c25744w.hashCode();
            }
            mediaItem.hashCode();
            C25746y c25746y = mediaItem.f88928d;
            Bundle bundle = c25746y.f89108J;
            if (bundle != null) {
                bundle.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -999);
            }
            Bundle bundle2 = c25746y.f89108J;
            if (bundle2 != null) {
                bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, -999);
            }
            this.f47381j = mediaItem;
            if (this.f47375d.f47588e.isEmpty()) {
                z10 = false;
            } else {
                C13640Z0 c13640z0 = new C13640Z0();
                z10 = true;
                c13640z0.f47588e = C10083v.m14465u0(C10083v.m14440V(this.f47375d.f47588e, 1), C0354c.m568l(mediaItem));
                this.f47375d = c13640z0;
            }
            C4101g.m6221c(this.f47378g, null, null, new v(z10, this.f47375d, mediaItem, null), 3);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Q */
    public final C25736o mo4086Q() {
        if (!(this.f47372a.f48267h instanceof CastMediaPlayerController)) {
            return new C25736o.a(0).m32145a();
        }
        C25736o.a aVar = new C25736o.a(1);
        aVar.f88748b = 0;
        aVar.f88749c = 20;
        return aVar.m32145a();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: R */
    public final void mo4087R(int i10, int i11) {
        MediaPlayerController mediaPlayerController = this.f47372a.f48267h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            C4101g.m6221c(this.f47379h, null, null, new z(i10, castMediaPlayerController, this, null), 3);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: S */
    public final void mo4088S(C25744w mediaItem) {
        C19981l.m26525g(mediaItem, "mediaItem");
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: T */
    public final void mo4089T(List<C25744w> mediaItems, int i10, long j10) {
        C19981l.m26525g(mediaItems, "mediaItems");
        mediaItems.size();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: U */
    public final long mo4090U() {
        return 10L;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: V */
    public final void mo4091V(int i10, List<C25744w> mediaItems) {
        C19981l.m26525g(mediaItems, "mediaItems");
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: W */
    public final void mo4092W(C25744w mediaItem, long j10) {
        C19981l.m26525g(mediaItem, "mediaItem");
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: X */
    public final C25746y mo4093X() {
        C25746y EMPTY = C25746y.f89063L;
        C19981l.m26524f(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Y */
    public final void mo4094Y(InterfaceC25705F.c cVar) {
        C19965G.f64588a.mo26494b(cVar.getClass()).mo26515i();
        ArrayList arrayList = this.f47374c;
        arrayList.size();
        arrayList.add(cVar);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Z */
    public final int mo4095Z() {
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a */
    public final C25703D mo4096a() {
        return null;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c */
    public final C25744w mo4100c() {
        C25744w c25744w = this.f47381j;
        if (c25744w != null) {
            C25746y c25746y = c25744w.f88928d;
            CharSequence charSequence = c25746y != null ? c25746y.f89110a : null;
            c25744w.hashCode();
            Objects.toString(charSequence);
            return this.f47381j;
        }
        C13616P c13616p = C13616P.f47357a;
        C13834m0 c13834m0 = this.f47372a;
        PlayerQueueItem currentItem = c13834m0.f48267h.getCurrentItem();
        MediaPlayerController mediaPlayerController = c13834m0.f48267h;
        c13616p.getClass();
        return C13616P.m17262e(mediaPlayerController, currentItem);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c0 */
    public final void mo4101c0(List<C25744w> mediaItems) {
        C19981l.m26525g(mediaItems, "mediaItems");
    }

    @Override // com.apple.android.music.player.C13834m0.c
    /* JADX INFO: renamed from: d */
    public final void mo17264d(MediaPlayerController oldPlayerController, MediaPlayerController newPlayerController) {
        C19981l.m26525g(oldPlayerController, "oldPlayerController");
        C19981l.m26525g(newPlayerController, "newPlayerController");
        oldPlayerController.removeListener(this);
        newPlayerController.removeListener(this);
        newPlayerController.addListener(this);
        newPlayerController.setTimedTextOutputHandler(this, this.f47373b);
        if (oldPlayerController.getClass() != newPlayerController.getClass()) {
            C4101g.m6221c(this.f47378g, null, null, new C26328f(null), 3);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: d0 */
    public final boolean mo4103d0() {
        MediaPlayerController mediaPlayerController = this.f47372a.f48267h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            return castMediaPlayerController.isMute();
        }
        return false;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: e */
    public final boolean mo4104e() {
        return true;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f */
    public final int mo4106f() {
        return this.f47372a.f48267h.getPlaybackQueueItemCount();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f0 */
    public final void mo4107f0(BinderC2721i4.g gVar) {
        this.f47372a.f48267h.setVideoOutputSurface(gVar != null ? gVar.f8733a : null);
    }

    @Override // com.apple.android.music.player.C13834m0.c
    /* JADX INFO: renamed from: g */
    public final void mo17265g(C7955f c7955f) {
        c7955f.addListener(this);
    }

    @Override // p987z3.InterfaceC25705F
    public final Looper getApplicationLooper() {
        Looper looper = this.f47373b.getLooper();
        C19981l.m26524f(looper, "getLooper(...)");
        return looper;
    }

    @Override // p987z3.InterfaceC25705F
    public final C25727f getAudioAttributes() {
        return C25727f.f88664i;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getBufferedPercentage() {
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getBufferedPosition() {
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentBufferedPosition() {
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentDuration() {
        return this.f47372a.f48267h.getDuration();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentPosition() {
        return this.f47372a.f48267h.getCurrentPosition();
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentPeriodIndex() {
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getCurrentPosition() {
        return this.f47372a.f48267h.getCurrentPosition();
    }

    @Override // p987z3.InterfaceC25705F
    public final AbstractC25712M getCurrentTimeline() {
        return this.f47375d;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getDuration() {
        return this.f47372a.f48267h.getDuration();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getPlayWhenReady() {
        return this.f47372a.f48267h.getPlaybackState() == 1;
    }

    @Override // p987z3.InterfaceC25705F
    public final C25704E getPlaybackParameters() {
        C25704E DEFAULT = C25704E.f88369d;
        C19981l.m26524f(DEFAULT, "DEFAULT");
        return DEFAULT;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackState() {
        C13834m0 c13834m0 = this.f47372a;
        return C26323a.m17267a(c13834m0.f48267h.getPlaybackState(), c13834m0.f48267h.isBuffering());
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getRepeatMode() {
        int repeatMode = this.f47372a.f48267h.getRepeatMode();
        if (repeatMode == 0) {
            return 0;
        }
        int i10 = 1;
        if (repeatMode != 1) {
            i10 = 2;
            if (repeatMode != 2) {
                return 0;
            }
        }
        return i10;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getShuffleModeEnabled() {
        return this.f47372a.f48267h.getShuffleMode() == 1;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getTotalBufferedDuration() {
        return 0L;
    }

    @Override // p987z3.InterfaceC25705F
    public final float getVolume() {
        return 0.0f;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h */
    public final boolean mo4110h(int i10) {
        return true;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i */
    public final boolean mo4112i() {
        return false;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i0 */
    public final C25746y mo4113i0() {
        C25746y c25746y;
        C25746y c25746y2;
        C25744w c25744w = this.f47381j;
        Objects.toString((c25744w == null || (c25746y2 = c25744w.f88928d) == null) ? null : c25746y2.f89110a);
        C25744w c25744w2 = this.f47381j;
        if (c25744w2 != null && (c25746y = c25744w2.f88928d) != null) {
            return c25746y;
        }
        C25746y EMPTY = C25746y.f89063L;
        C19981l.m26524f(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isLoading() {
        return this.f47372a.f48267h.isBuffering();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlaying() {
        C13834m0 c13834m0 = this.f47372a;
        return c13834m0.f48267h.getPlaybackState() == 1 && !c13834m0.f48267h.isBuffering();
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlayingAd() {
        return false;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j0 */
    public final void mo4115j0(List mediaItems) {
        C19981l.m26525g(mediaItems, "mediaItems");
        mediaItems.size();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k */
    public final boolean mo4116k() {
        return this.f47372a.f48267h.canSeek();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k0 */
    public final long mo4117k0() {
        return 10L;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l */
    public final void mo4118l() {
        this.f47381j = null;
        this.f47375d = new C13640Z0();
        C4101g.m6221c(this.f47378g, null, null, new C26324b(null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l0 */
    public final boolean mo4119l0() {
        return this.f47372a.f48267h.isLiveStream();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: m */
    public final void mo4120m(InterfaceC25705F.c listener) {
        C19981l.m26525g(listener, "listener");
        this.f47374c.remove(listener);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m17266m0() {
        if (this.f47375d.f47588e.size() > 1) {
            C25744w c25744w = this.f47375d.f47588e.get(1);
            this.f47381j = c25744w;
            C13640Z0 c13640z0 = new C13640Z0();
            c13640z0.f47588e = C10083v.m14440V(this.f47375d.f47588e, 1);
            this.f47375d = c13640z0;
            C4101g.m6221c(this.f47378g, null, null, new D(c25744w, getPlaybackState(), null), 3);
        }
        this.f47372a.f48267h.skipToNextItem();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: n */
    public final void mo4122n() {
        this.f47372a.f48267h.skipToPreviousItem();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: o */
    public final void mo4124o(int i10, boolean z10) {
        MediaPlayerController mediaPlayerController = this.f47372a.f48267h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            C4101g.m6221c(this.f47379h, null, null, new y(castMediaPlayerController, z10, this, null), 3);
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onAvailableTracksChanged(MediaPlayerController playerController, Set<MediaPlayerTrackInfo> tracks) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(tracks, "tracks");
        C4101g.m6221c(this.f47378g, null, null, new C26325c(tracks, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onBufferingStateChanged(MediaPlayerController playerController, boolean z10) {
        C19981l.m26525g(playerController, "playerController");
        C4101g.m6221c(this.f47378g, null, null, new C26326d(playerController, z10, this, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onCurrentItemChanged(MediaPlayerController playerController, PlayerQueueItem playerQueueItem, PlayerQueueItem playerQueueItem2) {
        C19981l.m26525g(playerController, "playerController");
        C4101g.m6221c(this.f47378g, null, null, new C26327e(playerQueueItem, playerQueueItem2, this, playerController, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onItemEnded(MediaPlayerController playerController, PlayerQueueItem queueItem, long j10) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(queueItem, "queueItem");
        queueItem.getPlaybackQueueId();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onMetadataUpdated(MediaPlayerController playerController, PlayerQueueItem currentItem) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(currentItem, "currentItem");
        C4101g.m6221c(this.f47378g, null, null, new g(currentItem, this, playerController, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformanceDownloadCompleteEvent(Object eventData) {
        C19981l.m26525g(eventData, "eventData");
        eventData.toString();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13335f.m16940f().m6046d(new DownloadCompleteEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlayBackStartEvent(Object eventData) {
        C19981l.m26525g(eventData, "eventData");
        eventData.toString();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13335f.m16940f().m6046d(new PlaybackStartEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackErrorEvent(Object eventData) {
        C19981l.m26525g(eventData, "eventData");
        eventData.toString();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13335f.m16940f().m6046d(new PlaybackErrorEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackSessionEvent(Object eventData) {
        C19981l.m26525g(eventData, "eventData");
        eventData.toString();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13335f.m16940f().m6046d(new PlaybackSessionEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackAudioVariantChanged(MediaPlayer player, int i10, long j10, PlaybackFormat playbackFormat, PlaybackFormat playbackFormat2) {
        C19981l.m26525g(player, "player");
        C4101g.m6221c(this.f47378g, null, null, new h(i10, playbackFormat2, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackError(MediaPlayerController playerController, MediaPlayerException error) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(error, "error");
        error.toString();
        int type = error.getType();
        if (type == 7) {
            C13834m0.m17465i(this.f47372a, false);
            C13834m0 c13834m0 = this.f47372a;
            c13834m0.getClass();
            C4101g.m6221c(c13834m0.f48283x, null, null, new C13872n0(c13834m0, false, null), 3);
            return;
        }
        C6877d c6877d = this.f47378g;
        if (type == 9) {
            if (playerController instanceof CastMediaPlayerController) {
                C4101g.m6221c(c6877d, null, null, new i(null), 3);
            }
        } else {
            if (type != 12) {
                C4101g.m6221c(c6877d, null, null, new j(error, this, null), 3);
                return;
            }
            Throwable cause = error.getCause();
            if (!(cause instanceof C7955f.c)) {
                error.toString();
            } else if (((C7955f.c) cause).f27209a == C7955f.c.a.RemoteEndDisconnected) {
                C13834m0.m17465i(this.f47372a, false);
            }
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackModeChanged(MediaPlayerController playerController, PlaybackModeContainer playbackModeContainer) {
        C19981l.m26525g(playerController, "playerController");
        if (playbackModeContainer != null) {
            playbackModeContainer.getContinuousPlaybackMode();
        }
        if (playbackModeContainer != null) {
            playbackModeContainer.getShuffleMode();
        }
        if (playbackModeContainer != null) {
            playbackModeContainer.getRepeatMode();
        }
        C4101g.m6221c(this.f47378g, null, null, new k(playbackModeContainer, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueChanged(MediaPlayerController playerController, List<PlayerQueueItem> playbackQueueItems) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(playbackQueueItems, "playbackQueueItems");
        playbackQueueItems.size();
        PlayerQueueItem currentItem = playerController.getCurrentItem();
        if (currentItem != null) {
            C4101g.m6221c(this.f47378g, null, null, new l(currentItem, playbackQueueItems, playerController, null), 3);
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueItemsAdded(MediaPlayerController playerController, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(playbackQueueItemsAdded, "playbackQueueItemsAdded");
        playbackQueueItemsAdded.getNumOfItems();
        Bundle bundle = new Bundle(5);
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_TYPE, playbackQueueItemsAdded.getInsertionType());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_CONTAINER_TYPE, playbackQueueItemsAdded.getContainerType());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_ITEM_TYPE, playbackQueueItemsAdded.getItemType());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE, playbackQueueItemsAdded.getInsertionNotificationMode());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_ENABLE_CONTINUOUS_PLAYBACK, playerController.getContinuousPlaybackState());
        AbstractServiceC2541A1.b bVar = this.f47372a.f48261b;
        if (bVar != null) {
            bVar.m4589a(new C2775r4(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, Bundle.EMPTY), bundle);
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackRepeatModeChanged(MediaPlayerController playerController, int i10) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackShuffleModeChanged(MediaPlayerController playerController, int i10) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateChanged(MediaPlayerController playerController, int i10, int i11) {
        C19981l.m26525g(playerController, "playerController");
        if (i11 == 1) {
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62289E, null);
        }
        C4101g.m6221c(this.f47378g, null, null, new m(i11, playerController, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateUpdated(MediaPlayerController playerController) {
        C19981l.m26525g(playerController, "playerController");
        playerController.getPlaybackState();
        playerController.getContinuousPlaybackState();
        C4101g.m6221c(this.f47378g, null, null, new n(playerController, this, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlayerStateRestored(MediaPlayerController playerController) {
        C19981l.m26525g(playerController, "playerController");
        C4101g.m6221c(this.f47378g, null, null, new o(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onReadyToAddContinuousProvider(MediaPlayerController playerController, PlaybackQueueItemProvider.CancellationContext cancellationContext) {
        C25746y c25746y;
        C25746y c25746y2;
        C19981l.m26525g(playerController, "playerController");
        playerController.getCurrentContainerType();
        C13616P c13616p = C13616P.f47357a;
        PlayerQueueItem currentItem = playerController.getCurrentItem();
        c13616p.getClass();
        C25744w c25744wM17262e = C13616P.m17262e(playerController, currentItem);
        this.f47381j = c25744wM17262e == null ? this.f47381j : c25744wM17262e;
        CharSequence charSequence = (c25744wM17262e == null || (c25746y2 = c25744wM17262e.f88928d) == null) ? null : c25746y2.f89110a;
        if (c25744wM17262e != null) {
            c25744wM17262e.hashCode();
        }
        C25744w c25744w = this.f47381j;
        CharSequence charSequence2 = (c25744w == null || (c25746y = c25744w.f88928d) == null) ? null : c25746y.f89110a;
        if (c25744w != null) {
            c25744w.hashCode();
        }
        Objects.toString(charSequence);
        Objects.toString(charSequence2);
        C25744w c25744w2 = this.f47381j;
        C25746y c25746y3 = c25744w2 != null ? c25744w2.f88928d : null;
        if (c25746y3 == null) {
            if (cancellationContext != null) {
                cancellationContext.cancel();
                return;
            }
            return;
        }
        CastMediaPlayerController castMediaPlayerController = playerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) playerController : null;
        if (castMediaPlayerController == null || !castMediaPlayerController.isAssistantQueue()) {
            C4101g.m6221c(this.f47379h, null, null, new p(c25746y3, cancellationContext, this, playerController, null), 3);
        } else if (cancellationContext != null) {
            cancellationContext.cancel();
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onRemoteSessionFullyLoaded(MediaPlayerController controller) {
        C19981l.m26525g(controller, "controller");
        C4101g.m6221c(this.f47378g, null, null, new q(controller, this, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onRemoteSessionJoined(MediaPlayerController controller) {
        C19981l.m26525g(controller, "controller");
        C7955f c7955f = controller instanceof C7955f ? (C7955f) controller : null;
        if (c7955f != null) {
            C13834m0 c13834m0 = this.f47372a;
            c13834m0.getClass();
            C4101g.m6221c(c13834m0.f48285z, null, null, new C13886u0(c13834m0, c7955f, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0012 A[SYNTHETIC] */
    @Override // com.apple.android.music.playback.player.TimedTextOutput
    public final void onTimedText(List<PlayerTimedTextItem> textItems) {
        int i10;
        int i11;
        C19981l.m26525g(textItems, "textItems");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = textItems.iterator();
        while (true) {
            C0229a c0229aM477a = null;
            if (!it.hasNext()) {
                C0231c c0231c = new C0231c(0L, arrayList);
                this.f47377f = c0231c;
                C4101g.m6221c(this.f47378g, null, null, new r(c0231c, null), 3);
                return;
            }
            PlayerTimedTextItem playerTimedTextItem = (PlayerTimedTextItem) it.next();
            C0229a.a aVar = new C0229a.a();
            CharSequence text = playerTimedTextItem.getText();
            if (text != null) {
                aVar.f831a = text;
                aVar.f832b = null;
            } else {
                Bitmap image = playerTimedTextItem.getImage();
                if (image != null) {
                    aVar.f832b = image;
                    aVar.f831a = null;
                }
                if (c0229aM477a != null) {
                    arrayList.add(c0229aM477a);
                }
            }
            int i12 = 1;
            if (playerTimedTextItem.hasBackgroundColor()) {
                aVar.f845o = playerTimedTextItem.getBackgroundColor();
                aVar.f844n = true;
            }
            Layout.Alignment textAlignment = playerTimedTextItem.getTextAlignment();
            if (textAlignment == null) {
                textAlignment = Layout.Alignment.ALIGN_CENTER;
            }
            aVar.f833c = textAlignment;
            aVar.f843m = playerTimedTextItem.getImageHeight();
            aVar.f842l = playerTimedTextItem.getSize();
            aVar.f838h = playerTimedTextItem.getPosition();
            int anchorType = playerTimedTextItem.getAnchorType();
            if (anchorType == Integer.MIN_VALUE) {
                i10 = Integer.MIN_VALUE;
            } else if (anchorType == 0) {
                i10 = 0;
            } else if (anchorType == 1) {
                i10 = 1;
            } else {
                if (anchorType != 2) {
                    throw new IllegalArgumentException(C1357c.m2282a(playerTimedTextItem.getAnchorType(), "Unrecognized PlayerTimedTextItem.AnchorType: "));
                }
                i10 = 2;
            }
            aVar.f837g = i10;
            float linePosition = playerTimedTextItem.getLinePosition();
            int lineType = playerTimedTextItem.getLineType();
            if (lineType == Integer.MIN_VALUE) {
                i11 = Integer.MIN_VALUE;
            } else if (lineType == 0) {
                i11 = 0;
            } else {
                if (lineType != 1) {
                    throw new IllegalArgumentException(C1357c.m2282a(playerTimedTextItem.getLineType(), "Unrecognized PlayerTimedTextItem.LineType: "));
                }
                i11 = 1;
            }
            aVar.f835e = linePosition;
            aVar.f836f = i11;
            int lineAnchorType = playerTimedTextItem.getLineAnchorType();
            if (lineAnchorType != Integer.MIN_VALUE) {
                if (lineAnchorType == 0) {
                    i12 = 0;
                } else if (lineAnchorType != 1) {
                    if (lineAnchorType != 2) {
                        throw new IllegalArgumentException(C1357c.m2282a(playerTimedTextItem.getLineAnchorType(), "Unrecognized PlayerTimedTextItem.AnchorType: "));
                    }
                    i12 = 2;
                }
            }
            aVar.f839i = i12;
            c0229aM477a = aVar.m477a();
            if (c0229aM477a != null) {
                arrayList.add(c0229aM477a);
            }
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onVideoSizeChanged(MediaPlayerController playerController, int i10, int i11, float f10) {
        C19981l.m26525g(playerController, "playerController");
        C4101g.m6221c(this.f47378g, null, null, new s(f10, this, i10, i11, null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    public final void pause() {
        this.f47372a.f48267h.pause();
        C4101g.m6221c(this.f47378g, null, null, new t(null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    public final void play() {
        this.f47372a.f48267h.play();
        C4101g.m6221c(this.f47378g, null, null, new u(null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: q */
    public final void mo4127q(int i10) {
        MediaPlayerController mediaPlayerController = this.f47372a.f48267h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            mo4087R(C23539j.m29861i(castMediaPlayerController.getVolume() + 1, new C23535f(0, 20, 1)), i10);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: r */
    public final void mo4129r(C25744w mediaItem) {
        C19981l.m26525g(mediaItem, "mediaItem");
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: s */
    public final void mo4131s(int i10, int i11, List<C25744w> mediaItems) {
        C19981l.m26525g(mediaItems, "mediaItems");
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekTo(int i10, long j10) {
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekToDefaultPosition() {
    }

    @Override // p987z3.InterfaceC25705F
    public final void setPlayWhenReady(boolean z10) {
        C13834m0 c13834m0 = this.f47372a;
        if (z10) {
            c13834m0.f48267h.play();
        } else {
            c13834m0.f48267h.pause();
        }
        C4101g.m6221c(this.f47378g, null, null, new A(z10, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000c  */
    @Override // p987z3.InterfaceC25705F
    public final void setRepeatMode(int i10) {
        int i11;
        MediaPlayerController mediaPlayerController = this.f47372a.f48267h;
        if (i10 != 0) {
            i11 = 1;
            if (i10 != 1) {
                i11 = 2;
                if (i10 != 2) {
                    i11 = 0;
                }
            }
        } else {
            i11 = 0;
        }
        mediaPlayerController.setRepeatMode(i11);
        C4101g.m6221c(this.f47378g, null, null, new B(i10, null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    public final void setShuffleModeEnabled(boolean z10) {
        C13834m0 c13834m0 = this.f47372a;
        if (z10) {
            c13834m0.f48267h.setShuffleMode(1);
        } else {
            c13834m0.f48267h.setShuffleMode(0);
        }
        C4101g.m6221c(this.f47378g, null, null, new C(z10, null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    public final void setVideoSurface(Surface surface) {
        this.f47372a.f48267h.setVideoOutputSurface(surface);
    }

    @Override // p987z3.InterfaceC25705F
    public final void stop() {
        this.f47372a.f48267h.stop();
        C4101g.m6221c(this.f47378g, null, null, new F(null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: w */
    public final void mo4135w() {
        C13834m0 c13834m0 = this.f47372a;
        if (c13834m0.f48267h.getCurrentPosition() >= 4000 || !c13834m0.f48267h.canSkipToPreviousItem()) {
            c13834m0.f48267h.seekToPosition(0L);
        } else {
            c13834m0.f48267h.skipToPreviousItem();
        }
        C4101g.m6221c(this.f47378g, null, null, new x(null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: y */
    public final void mo4137y() {
        m17266m0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: z */
    public final void mo4138z(int i10) {
        MediaPlayerController mediaPlayerController = this.f47372a.f48267h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            mo4087R(C23539j.m29861i(castMediaPlayerController.getVolume() - 1, new C23535f(0, 20, 1)), i10);
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekTo(long j10) {
        this.f47372a.f48267h.seekToPosition(j10);
        C4101g.m6221c(this.f47378g, null, null, new w(null), 3);
    }

    @Override // p987z3.InterfaceC25705F
    public final void seekToDefaultPosition(int i10) {
        C25746y c25746y;
        Bundle bundle;
        C13834m0 c13834m0 = this.f47372a;
        if (i10 == 0) {
            c13834m0.f48267h.seekToPosition(0L);
        } else {
            C25744w c25744w = (C25744w) C10083v.m14449e0(i10, this.f47375d.f47588e);
            long j10 = (c25744w == null || (c25746y = c25744w.f88928d) == null || (bundle = c25746y.f89108J) == null) ? -1L : bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID, -1L);
            if (j10 == -1) {
                return;
            } else {
                c13834m0.f48267h.skipToQueueItemWithId(j10);
            }
        }
        c13834m0.f48267h.play();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: F */
    public final void mo4075F() {
    }

    @Override // p987z3.InterfaceC25705F
    @InterfaceC8527d
    /* JADX INFO: renamed from: G */
    public final void mo4076G() {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: g0 */
    public final void mo4109g0() {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h0 */
    public final void mo4111h0() {
    }

    @Override // p987z3.InterfaceC25705F
    @InterfaceC8527d
    /* JADX INFO: renamed from: p */
    public final void mo4125p() {
    }

    @Override // p987z3.InterfaceC25705F
    public final void prepare() {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: x */
    public final void mo4136x() {
    }

    @Override // p987z3.InterfaceC25705F
    @InterfaceC8527d
    /* JADX INFO: renamed from: D */
    public final void mo4073D(boolean z10) {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b */
    public final void mo4098b(C25704E c25704e) {
    }

    @Override // p987z3.InterfaceC25705F
    @InterfaceC8527d
    /* JADX INFO: renamed from: e0 */
    public final void mo4105e0(int i10) {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j */
    public final void mo4114j(float f10) {
    }

    @Override // p987z3.InterfaceC25705F
    public final void setVolume(float f10) {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: t */
    public final void mo4132t(int i10) {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a0 */
    public final void mo4097a0(int i10, int i11) {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: u */
    public final void mo4133u(C25727f c25727f, boolean z10) {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: v */
    public final void mo4134v(int i10, int i11) {
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b0 */
    public final void mo4099b0(int i10, int i11, int i12) {
    }
}
