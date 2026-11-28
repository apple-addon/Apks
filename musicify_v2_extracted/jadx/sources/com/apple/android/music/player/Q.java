package com.apple.android.music.player;

import J4.A1;
import J4.i4;
import J4.r4;
import Nj.C1699g;
import Nj.C1706j0;
import Uj.C2505d;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Layout;
import android.util.SparseBooleanArray;
import android.view.Surface;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.figarometrics.events.DownloadCompleteEvent;
import com.apple.android.music.figarometrics.events.PlaybackErrorEvent;
import com.apple.android.music.figarometrics.events.PlaybackSessionEvent;
import com.apple.android.music.figarometrics.events.PlaybackStartEvent;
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
import p020ai.InterfaceC2824d;
import p202ja.C5107c;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7054q;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements p509z3.F, MediaPlayerController.Listener, C3946m0.c, TimedTextOutput {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f46103k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3946m0 f46104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f46105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f46106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Z0 f46107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p509z3.W f46108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B3.c f46109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2505d f46110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2505d f46111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2505d f46112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C7059w f46113j;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setPlayWhenReady$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class A extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46115b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(boolean z10, Continuation<? super A> continuation) {
            super(2, continuation);
            this.f46115b = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new A(this.f46115b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Iterator it = Q.this.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlayWhenReadyChanged(this.f46115b, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setRepeatMode$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class B extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46117b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(int i10, Continuation<? super B> continuation) {
            super(2, continuation);
            this.f46117b = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new B(this.f46117b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((B) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Iterator it = Q.this.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onRepeatModeChanged(this.f46117b);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setShuffleModeEnabled$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46119b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(boolean z10, Continuation<? super C> continuation) {
            super(2, continuation);
            this.f46119b = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new C(this.f46119b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Iterator it = Q.this.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onShuffleModeEnabledChanged(this.f46119b);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$skipToNext$2", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class D extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C7059w f46121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46122c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(C7059w c7059w, int i10, Continuation<? super D> continuation) {
            super(2, continuation);
            this.f46121b = c7059w;
            this.f46122c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new D(this.f46121b, this.f46122c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            for (z3.F.c cVar : q2.f46106c) {
                cVar.onTimelineChanged(q2.f46107d, 0);
                cVar.onMediaMetadataChanged(this.f46121b.f86992d);
                cVar.onPlaybackStateChanged(this.f46122c);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            Objects.toString(eVar);
            Objects.toString(th2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$stop$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class F extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public F(Continuation<? super F> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new F(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((F) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            for (z3.F.c cVar : Q.this.f46106c) {
                cVar.onPlaybackStateChanged(1);
                cVar.onPlayWhenReadyChanged(false, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3876a {
        public static final int a(int i10, boolean z10) {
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
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$clearMediaItems$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3877b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public C3877b(Continuation<? super C3877b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new C3877b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3877b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            for (z3.F.c cVar : q2.f46106c) {
                cVar.onTimelineChanged(q2.f46107d, 0);
                cVar.onMediaItemTransition(null, 3);
                cVar.onMediaMetadataChanged(p509z3.y.f87122L);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onAvailableTracksChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3878c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Set<MediaPlayerTrackInfo> f46126b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3878c(Set<MediaPlayerTrackInfo> set, Continuation<? super C3878c> continuation) {
            super(2, continuation);
            this.f46126b = set;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new C3878c(this.f46126b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3878c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Bundle bundle = new Bundle();
            Set<MediaPlayerTrackInfo> set = this.f46126b;
            PlaybackExtras.putAvailableTracks(bundle, (MediaPlayerTrackInfo[]) set.toArray(new MediaPlayerTrackInfo[0]));
            Q q2 = Q.this;
            A1.b bVar = q2.f46104a.f46986b;
            if (bVar != null) {
                bVar.a(new r4(MediaSessionConstants.EVENT_TRACKS_CHANGED, Bundle.EMPTY), bundle);
            }
            C3946m0 c3946m0 = q2.f46104a;
            Bundle bundle2 = new Bundle();
            PlaybackExtras.putAvailableTracks(bundle2, (MediaPlayerTrackInfo[]) set.toArray(new MediaPlayerTrackInfo[0]));
            c3946m0.j(bundle2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onBufferingStateChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3879d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q f46129c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3879d(MediaPlayerController mediaPlayerController, boolean z10, Q q2, Continuation<? super C3879d> continuation) {
            super(2, continuation);
            this.f46127a = mediaPlayerController;
            this.f46128b = z10;
            this.f46129c = q2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3879d(this.f46127a, this.f46128b, this.f46129c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3879d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaPlayerController mediaPlayerController = this.f46127a;
            mediaPlayerController.getPlaybackState();
            int i10 = this.f46128b ? 2 : (mediaPlayerController.getPlaybackState() == 1 || mediaPlayerController.getPlaybackState() == 2) ? 3 : 1;
            Q q2 = this.f46129c;
            for (z3.F.c cVar : q2.f46106c) {
                cVar.onPlaybackStateChanged(i10);
                cVar.onPlayWhenReadyChanged(q2.getPlayWhenReady(), 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onCurrentItemChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3880e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlayerQueueItem f46130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlayerQueueItem f46131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q f46132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46133d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3880e(PlayerQueueItem playerQueueItem, PlayerQueueItem playerQueueItem2, Q q2, MediaPlayerController mediaPlayerController, Continuation<? super C3880e> continuation) {
            super(2, continuation);
            this.f46130a = playerQueueItem;
            this.f46131b = playerQueueItem2;
            this.f46132c = q2;
            this.f46133d = mediaPlayerController;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3880e(this.f46130a, this.f46131b, this.f46132c, this.f46133d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3880e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaLibrary mediaLibraryD0;
            Long lValueOf;
            p509z3.y yVar;
            p509z3.y yVar2;
            Bundle bundle;
            p509z3.y yVar3;
            Bundle bundle2;
            p509z3.y yVar4;
            PlayerMediaItem item;
            PlayerMediaItem item2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            PlayerQueueItem playerQueueItem = this.f46130a;
            if (playerQueueItem != null && (item2 = playerQueueItem.getItem()) != null) {
                item2.getTitle();
            }
            PlayerQueueItem playerQueueItem2 = this.f46131b;
            if (playerQueueItem2 != null && (item = playerQueueItem2.getItem()) != null) {
                item.getTitle();
            }
            if (playerQueueItem != null) {
                new Long(playerQueueItem.getPlaybackQueueId());
            }
            if (playerQueueItem2 != null) {
                new Long(playerQueueItem2.getPlaybackQueueId());
            }
            Q q2 = this.f46132c;
            q2.f46104a.j(new Bundle());
            q2.f46108e = p509z3.W.f86688d;
            if (playerQueueItem2 != null) {
                P p8 = P.f46089a;
                MediaPlayerController mediaPlayerController = this.f46133d;
                p8.getClass();
                C7059w c7059wE = P.e(mediaPlayerController, playerQueueItem2);
                CharSequence charSequence = (c7059wE == null || (yVar4 = c7059wE.f86992d) == null) ? null : yVar4.f87169a;
                if (c7059wE != null) {
                    c7059wE.hashCode();
                }
                if (c7059wE != null && (yVar3 = c7059wE.f86992d) != null && (bundle2 = yVar3.f87167J) != null) {
                    new Integer(bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -999));
                }
                if (c7059wE != null && (yVar2 = c7059wE.f86992d) != null && (bundle = yVar2.f87167J) != null) {
                    new Integer(bundle.getInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, -999));
                }
                Objects.toString(charSequence);
                if (c7059wE != null) {
                    q2.P(c7059wE, 0);
                    C7059w c7059w = q2.f46113j;
                    Bundle bundle3 = (c7059w == null || (yVar = c7059w.f86992d) == null) ? null : yVar.f87167J;
                    Long lValueOf2 = bundle3 != null ? Long.valueOf(bundle3.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID)) : null;
                    String string = bundle3 != null ? bundle3.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID) : null;
                    if (bundle3 != null && ((lValueOf2 == null || lValueOf2.longValue() != 0 || string != null) && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null)) {
                        if (lValueOf2 != null && lValueOf2.longValue() == 0) {
                            lValueOf = string != null ? Long.valueOf(Long.parseLong(string)) : null;
                        } else {
                            lValueOf = lValueOf2;
                        }
                        if (lValueOf != null) {
                            M6.d.b bVar = (lValueOf2 != null && lValueOf2.longValue() == 0) ? M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID : M6.d.b.ID_TYPE_PID;
                            M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeTrack, bVar, lValueOf.longValue());
                            if (((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                                C1699g.c(q2.f46112i, null, null, new T(mediaLibraryD0, dVar, q2, bVar, lValueOf, null), 3);
                            }
                        }
                    }
                    if (playerQueueItem == null || playerQueueItem.getPlaybackQueueId() != playerQueueItem2.getPlaybackQueueId()) {
                        q2.f46104a.g();
                    }
                }
            }
            A1.a aVar2 = new A1.a(Bundle.EMPTY, true, false, false);
            int i10 = (playerQueueItem2 == null && playerQueueItem == null) ? 0 : 1;
            A1.b bVar2 = q2.f46104a.f46986b;
            if (bVar2 != null) {
                bVar2.f(i10, aVar2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onMediaPlayerControllerChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3881f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public C3881f(Continuation<? super C3881f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new C3881f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3881f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            Iterator it = q2.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onDeviceInfoChanged(q2.Q());
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onMetadataUpdated$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlayerQueueItem f46135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q f46136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46137c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(PlayerQueueItem playerQueueItem, Q q2, MediaPlayerController mediaPlayerController, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f46135a = playerQueueItem;
            this.f46136b = q2;
            this.f46137c = mediaPlayerController;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f46135a, this.f46136b, this.f46137c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            PlayerQueueItem playerQueueItem = this.f46135a;
            playerQueueItem.getPlaybackQueueId();
            Q q2 = this.f46136b;
            C7059w c7059w = q2.f46113j;
            if (c7059w != null) {
                C7059w.b bVarA = c7059w.a();
                P p8 = P.f46089a;
                MediaPlayerController mediaPlayerController = this.f46137c;
                p8.getClass();
                bVarA.f87011k = P.f(mediaPlayerController, playerQueueItem);
                q2.P(bVarA.a(), 0);
            }
            A1.a aVar2 = new A1.a(Bundle.EMPTY, true, false, false);
            A1.b bVar = q2.f46104a.f46986b;
            if (bVar != null) {
                bVar.f(1, aVar2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackAudioVariantChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PlaybackFormat f46140c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i10, PlaybackFormat playbackFormat, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f46139b = i10;
            this.f46140c = playbackFormat;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new h(this.f46139b, this.f46140c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Bundle bundle = new Bundle();
            bundle.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT, this.f46139b);
            PlaybackExtras.putPlaybackFormat(bundle, this.f46140c);
            Q q2 = Q.this;
            A1.b bVar = q2.f46104a.f46986b;
            if (bVar != null) {
                bVar.a(new r4(MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED, Bundle.EMPTY), bundle);
            }
            q2.f46104a.j(bundle);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackError$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new i(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            A1.b bVar = Q.this.f46104a.f46986b;
            if (bVar != null) {
                Bundle bundle = Bundle.EMPTY;
                bVar.a(new r4(MediaSessionConstants.EVENT_OVERWRITE_CAST_REMOTE_QUEUE, bundle), bundle);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackError$2", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerException f46142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q f46143b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MediaPlayerException mediaPlayerException, Q q2, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f46142a = mediaPlayerException;
            this.f46143b = q2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f46142a, this.f46143b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaPlayerException mediaPlayerException;
            C7059w c7059w;
            p509z3.y yVar;
            Bundle bundle;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaPlayerException mediaPlayerException2 = this.f46142a;
            mediaPlayerException2.getType();
            Throwable cause = mediaPlayerException2.getCause();
            mediaPlayerException2.getMessage();
            Map<String, String> extraParams = mediaPlayerException2.getExtraParams();
            Objects.toString(cause);
            Objects.toString(extraParams);
            Throwable cause2 = mediaPlayerException2.getCause();
            boolean z10 = cause2 instanceof PlaybackQueueReplaceException;
            Q q2 = this.f46143b;
            if (z10) {
                A1.b bVar = q2.f46104a.f46986b;
                Bundle bundle2 = new Bundle();
                PlaybackQueueReplaceException playbackQueueReplaceException = (PlaybackQueueReplaceException) cause2;
                bundle2.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, playbackQueueReplaceException.getQueueItemProvider());
                bundle2.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_REPLACE_REMAINING_COUNT, playbackQueueReplaceException.getRemainingItemCount());
                if (bVar != null) {
                    bVar.a(new r4(MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION, Bundle.EMPTY), bundle2);
                }
            }
            if (mediaPlayerException2.getType() != 14 || (c7059w = q2.f46113j) == null || (yVar = c7059w.f86992d) == null || (bundle = yVar.f87167J) == null || !bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_LIVE_RADIO_STATION, false)) {
                mediaPlayerException = mediaPlayerException2;
            } else {
                int type = mediaPlayerException2.getType();
                String message = mediaPlayerException2.getMessage();
                if (message == null) {
                    message = "Radio station playback failed";
                }
                mediaPlayerException = new MediaPlayerException(type, new FailedActionException(message, mediaPlayerException2.getCause()));
            }
            p509z3.D d10 = new p509z3.D(MediaSessionConstants.EVENT_PLAYBACK_ERROR, mediaPlayerException, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, Bundle.EMPTY, SystemClock.elapsedRealtime());
            ArrayList arrayList = q2.f46106c;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlayerError(d10);
            }
            if (mediaPlayerException2.getType() == 14 && q2.f46104a.f46992h.getCurrentItem() == null) {
                q2.f46113j = null;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((z3.F.c) it2.next()).onMediaMetadataChanged(p509z3.y.f87122L);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackModeChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaybackModeContainer f46145b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(PlaybackModeContainer playbackModeContainer, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f46145b = playbackModeContainer;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new k(this.f46145b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0047  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            PlayerQueueItem currentItem;
            int i10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            for (z3.F.c cVar : q2.f46106c) {
                PlaybackModeContainer playbackModeContainer = this.f46145b;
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
                if (playbackModeContainer != null && playbackModeContainer.didContinuousPlaybackModeChanged() && playbackModeContainer.getContinuousPlaybackMode() == 1 && (currentItem = q2.f46104a.f46992h.getCurrentItem()) != null) {
                    Z0 z10 = new Z0();
                    List listL = Bd.c.l(currentItem);
                    C3946m0 c3946m0 = q2.f46104a;
                    List<PlayerQueueItem> queueItems = c3946m0.f46992h.getQueueItems();
                    kotlin.jvm.internal.l.f(queueItems, "getQueueItems(...)");
                    ArrayList<PlayerQueueItem> arrayListU0 = p042bi.v.u0(queueItems, listL);
                    ArrayList arrayList = new ArrayList();
                    for (PlayerQueueItem playerQueueItem : arrayListU0) {
                        P p8 = P.f46089a;
                        MediaPlayerController mediaPlayerController = c3946m0.f46992h;
                        p8.getClass();
                        C7059w c7059wE = P.e(mediaPlayerController, playerQueueItem);
                        if (c7059wE != null) {
                            arrayList.add(c7059wE);
                        }
                    }
                    z10.f46317e = arrayList;
                    q2.f46107d = z10;
                    cVar.onTimelineChanged(z10, 0);
                }
            }
            q2.f46104a.g();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackQueueChanged$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlayerQueueItem f46147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<PlayerQueueItem> f46148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46149d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(PlayerQueueItem playerQueueItem, List<PlayerQueueItem> list, MediaPlayerController mediaPlayerController, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f46147b = playerQueueItem;
            this.f46148c = list;
            this.f46149d = mediaPlayerController;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new l(this.f46147b, this.f46148c, this.f46149d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Z0 z10 = new Z0();
            ArrayList<PlayerQueueItem> arrayListU0 = p042bi.v.u0(this.f46148c, Bd.c.l(this.f46147b));
            ArrayList arrayList = new ArrayList();
            for (PlayerQueueItem playerQueueItem : arrayListU0) {
                P p8 = P.f46089a;
                MediaPlayerController mediaPlayerController = this.f46149d;
                p8.getClass();
                C7059w c7059wE = P.e(mediaPlayerController, playerQueueItem);
                if (c7059wE != null) {
                    arrayList.add(c7059wE);
                }
            }
            z10.f46317e = arrayList;
            Q q2 = Q.this;
            q2.f46107d = z10;
            Iterator it = q2.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onTimelineChanged(q2.f46107d, 0);
            }
            q2.f46104a.g();
            q2.f46104a.j(new Bundle());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackStateChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46152c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i10, MediaPlayerController mediaPlayerController, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f46151b = i10;
            this.f46152c = mediaPlayerController;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new m(this.f46151b, this.f46152c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            for (z3.F.c cVar : q2.f46106c) {
                q2.isPlaying();
                cVar.onPlaybackStateChanged(C3876a.a(this.f46151b, this.f46152c.isBuffering()));
                cVar.onPlayWhenReadyChanged(q2.getPlayWhenReady(), 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackStateUpdated$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q f46153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46154b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(MediaPlayerController mediaPlayerController, Q q2, Continuation continuation) {
            super(2, continuation);
            this.f46153a = q2;
            this.f46154b = mediaPlayerController;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f46154b, this.f46153a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            for (z3.F.c cVar : this.f46153a.f46106c) {
                MediaPlayerController mediaPlayerController = this.f46154b;
                cVar.onPlaybackStateChanged(C3876a.a(mediaPlayerController.getPlaybackState(), mediaPlayerController.isBuffering()));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlayerStateRestored$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new o(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Iterator it = Q.this.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlaybackStateChanged(3);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onReadyToAddContinuousProvider$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p509z3.y f46156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaybackQueueItemProvider.CancellationContext f46157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q f46158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46159d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(p509z3.y yVar, PlaybackQueueItemProvider.CancellationContext cancellationContext, Q q2, MediaPlayerController mediaPlayerController, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f46156a = yVar;
            this.f46157b = cancellationContext;
            this.f46158c = q2;
            this.f46159d = mediaPlayerController;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.f46156a, this.f46157b, this.f46158c, this.f46159d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            PlaybackQueueItemProvider.CancellationContext cancellationContext = this.f46157b;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            try {
                PlaybackItem playbackItemB = P.b(this.f46156a);
                Q q2 = this.f46158c;
                C1699g.c(q2.f46112i, null, null, new S(new U(cancellationContext, q2, playbackItemB, this.f46159d), cancellationContext, null), 3);
                return Unit.f62964a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable unused) {
                if (cancellationContext != null) {
                    cancellationContext.cancel();
                }
                return Unit.f62964a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onRemoteSessionFullyLoaded$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerController f46160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q f46161b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(MediaPlayerController mediaPlayerController, Q q2, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f46160a = mediaPlayerController;
            this.f46161b = q2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f46160a, this.f46161b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0020  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p320pa.a aVar;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaPlayerController mediaPlayerController = this.f46160a;
            String str = null;
            Y9.f fVar = mediaPlayerController instanceof Y9.f ? (Y9.f) mediaPlayerController : null;
            if (fVar == null) {
                str = "";
            } else {
                p320pa.e eVar = fVar.f26825f;
                if (eVar != null && (aVar = eVar.f68229e.f75514j) != null) {
                    str = aVar.f68202h;
                }
                if (str == null) {
                    str = "";
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED, true);
            bundle.putString(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE, str);
            bundle.putBoolean(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK, true);
            Q q2 = this.f46161b;
            q2.f46104a.j(bundle);
            Iterator it = q2.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlayWhenReadyChanged(q2.getPlayWhenReady(), 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onTimedText$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B3.c f46163b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(B3.c cVar, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f46163b = cVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new r(this.f46163b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Iterator it = Q.this.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onCues(this.f46163b);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onVideoSizeChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f46164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q f46165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46167d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(float f10, Q q2, int i10, int i11, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f46164a = f10;
            this.f46165b = q2;
            this.f46166c = i10;
            this.f46167d = i11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.f46164a, this.f46165b, this.f46166c, this.f46167d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            float f10 = this.f46164a;
            if (f10 > 0.0d) {
                p509z3.W w = new p509z3.W(f10, this.f46166c, this.f46167d);
                Q q2 = this.f46165b;
                q2.f46108e = w;
                Iterator it = q2.f46106c.iterator();
                while (it.hasNext()) {
                    ((z3.F.c) it.next()).onVideoSizeChanged(q2.f46108e);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$pause$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class t extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new t(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((t) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Iterator it = Q.this.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlayWhenReadyChanged(false, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$play$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class u extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new u(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((u) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Iterator it = Q.this.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlayWhenReadyChanged(true, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$replaceMediaItem$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class v extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Z0 f46172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C7059w f46173d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z10, Z0 z11, C7059w c7059w, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f46171b = z10;
            this.f46172c = z11;
            this.f46173d = c7059w;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new v(this.f46171b, this.f46172c, this.f46173d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            q2.f46106c.size();
            for (z3.F.c cVar : q2.f46106c) {
                if (this.f46171b) {
                    cVar.onTimelineChanged(this.f46172c, 0);
                }
                cVar.onMediaMetadataChanged(this.f46173d.f86992d);
            }
            q2.f46104a.g();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$seekTo$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class w extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public w(Continuation<? super w> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new w(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            int playbackState = q2.getPlaybackState();
            Iterator it = q2.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlaybackStateChanged(playbackState);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$seekToPrevious$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public x(Continuation<? super x> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q.this.new x(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Q q2 = Q.this;
            int playbackState = q2.getPlaybackState();
            Iterator it = q2.f46106c.iterator();
            while (it.hasNext()) {
                ((z3.F.c) it.next()).onPlaybackStateChanged(playbackState);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceMuted$1$1", f = "MediaPlaybackManager.kt", l = {853}, m = "invokeSuspend")
    public static final class y extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CastMediaPlayerController f46177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f46178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Q f46179d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceMuted$1$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Q f46180a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f46181b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f46182c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Q q2, int i10, boolean z10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46180a = q2;
                this.f46181b = i10;
                this.f46182c = z10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46180a, this.f46181b, this.f46182c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                Iterator it = this.f46180a.f46106c.iterator();
                while (it.hasNext()) {
                    ((z3.F.c) it.next()).onDeviceVolumeChanged(this.f46181b, this.f46182c);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(CastMediaPlayerController castMediaPlayerController, boolean z10, Q q2, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f46177b = castMediaPlayerController;
            this.f46178c = z10;
            this.f46179d = q2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.f46177b, this.f46178c, this.f46179d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f46176a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                CastMediaPlayerController castMediaPlayerController = this.f46177b;
                boolean z10 = this.f46178c;
                castMediaPlayerController.setMute(z10);
                int volume = castMediaPlayerController.getVolume();
                Q q2 = this.f46179d;
                Oj.d dVar = q2.f46104a.f47007y;
                a aVar2 = new a(q2, volume, z10, null);
                this.f46176a = 1;
                if (C1699g.f(dVar, aVar2, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceVolume$1$1", f = "MediaPlaybackManager.kt", l = {811}, m = "invokeSuspend")
    public static final class z extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CastMediaPlayerController f46185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Q f46186d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceVolume$1$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Q f46187a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f46188b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Q q2, int i10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46187a = q2;
                this.f46188b = i10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46187a, this.f46188b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                Q q2 = this.f46187a;
                Iterator it = q2.f46106c.iterator();
                while (it.hasNext()) {
                    ((z3.F.c) it.next()).onDeviceVolumeChanged(this.f46188b, q2.d0());
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(int i10, CastMediaPlayerController castMediaPlayerController, Q q2, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f46184b = i10;
            this.f46185c = castMediaPlayerController;
            this.f46186d = q2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new z(this.f46184b, this.f46185c, this.f46186d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f46183a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                int i11 = p425ui.j.i(this.f46184b, new p425ui.f(0, 20, 1));
                CastMediaPlayerController castMediaPlayerController = this.f46185c;
                if (castMediaPlayerController.getVolume() != i11) {
                    castMediaPlayerController.setVolume(new Float(i11 / 20.0f));
                    Q q2 = this.f46186d;
                    Oj.d dVar = q2.f46104a.f47007y;
                    a aVar2 = new a(q2, i11, null);
                    this.f46183a = 1;
                    if (C1699g.f(dVar, aVar2, this) == aVar) {
                        return aVar;
                    }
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

    public Q(C3946m0 sessionManager, Handler serviceHandler) {
        kotlin.jvm.internal.l.g(sessionManager, "sessionManager");
        kotlin.jvm.internal.l.g(serviceHandler, "serviceHandler");
        this.f46104a = sessionManager;
        this.f46105b = serviceHandler;
        this.f46106c = new ArrayList();
        this.f46107d = new Z0();
        this.f46108e = p509z3.W.f86688d;
        B3.c EMPTY_TIME_ZERO = B3.c.f869d;
        kotlin.jvm.internal.l.f(EMPTY_TIME_ZERO, "EMPTY_TIME_ZERO");
        this.f46109f = EMPTY_TIME_ZERO;
        sessionManager.f46992h.setTimedTextOutputHandler(this, serviceHandler);
        this.f46110g = sessionManager.f47008z;
        this.f46111h = Nj.H.b();
        Nj.L0 l0C = Gj.p.c();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f46112i = Nj.H.a(ei.e.a.C0675a.c(l0C, new C1706j0(executorServiceNewSingleThreadExecutor)).plus(new E(Nj.D.a.f13561a)));
    }

    @Override // p509z3.F
    public final p509z3.Q A() {
        p509z3.Q EMPTY = p509z3.Q.f86674b;
        kotlin.jvm.internal.l.f(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // p509z3.F
    public final boolean B() {
        return this.f46104a.f46992h.canSkipToNextItem();
    }

    @Override // p509z3.F
    public final B3.c C() {
        return this.f46109f;
    }

    @Override // p509z3.F
    public final void E(p509z3.y mediaMetadata) {
        kotlin.jvm.internal.l.g(mediaMetadata, "mediaMetadata");
    }

    @Override // p509z3.F
    public final p509z3.P H() {
        p509z3.P DEFAULT = p509z3.P.f86559J;
        kotlin.jvm.internal.l.f(DEFAULT, "DEFAULT");
        return DEFAULT;
    }

    @Override // p509z3.F
    public final void I() {
        m0();
    }

    @Override // p509z3.F
    public final int J() {
        MediaPlayerController mediaPlayerController = this.f46104a.f46992h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            return castMediaPlayerController.getVolume();
        }
        return 0;
    }

    @Override // p509z3.F
    public final long K() {
        return com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // p509z3.F
    public final z3.F.a L() {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i10 : z3.F.a.C0915a.f86460b) {
            F3.m.y(!false);
            sparseBooleanArray.append(i10, true);
        }
        F3.m.y(!false);
        return new z3.F.a(new C7054q(sparseBooleanArray));
    }

    @Override // p509z3.F
    public final void M(p509z3.P parameters) {
        kotlin.jvm.internal.l.g(parameters, "parameters");
    }

    @Override // p509z3.F
    public final long N() {
        return 10L;
    }

    @Override // p509z3.F
    public final p509z3.W O() {
        return this.f46108e;
    }

    @Override // p509z3.F
    public final void P(C7059w mediaItem, int i10) {
        boolean z10;
        kotlin.jvm.internal.l.g(mediaItem, "mediaItem");
        if (i10 == 0) {
            C7059w c7059w = this.f46113j;
            if (c7059w != null) {
                c7059w.hashCode();
            }
            mediaItem.hashCode();
            p509z3.y yVar = mediaItem.f86992d;
            Bundle bundle = yVar.f87167J;
            if (bundle != null) {
                bundle.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -999);
            }
            Bundle bundle2 = yVar.f87167J;
            if (bundle2 != null) {
                bundle2.getInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, -999);
            }
            this.f46113j = mediaItem;
            if (this.f46107d.f46317e.isEmpty()) {
                z10 = false;
            } else {
                Z0 z11 = new Z0();
                z10 = true;
                z11.f46317e = p042bi.v.u0(p042bi.v.V(this.f46107d.f46317e, 1), Bd.c.l(mediaItem));
                this.f46107d = z11;
            }
            C1699g.c(this.f46110g, null, null, new v(z10, this.f46107d, mediaItem, null), 3);
        }
    }

    @Override // p509z3.F
    public final C7052o Q() {
        if (!(this.f46104a.f46992h instanceof CastMediaPlayerController)) {
            return new C7052o.a(0).a();
        }
        C7052o.a aVar = new C7052o.a(1);
        aVar.f86817b = 0;
        aVar.f86818c = 20;
        return aVar.a();
    }

    @Override // p509z3.F
    public final void R(int i10, int i11) {
        MediaPlayerController mediaPlayerController = this.f46104a.f46992h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            C1699g.c(this.f46111h, null, null, new z(i10, castMediaPlayerController, this, null), 3);
        }
    }

    @Override // p509z3.F
    public final void S(C7059w mediaItem) {
        kotlin.jvm.internal.l.g(mediaItem, "mediaItem");
    }

    @Override // p509z3.F
    public final void T(List<C7059w> mediaItems, int i10, long j10) {
        kotlin.jvm.internal.l.g(mediaItems, "mediaItems");
        mediaItems.size();
    }

    @Override // p509z3.F
    public final long U() {
        return 10L;
    }

    @Override // p509z3.F
    public final void V(int i10, List<C7059w> mediaItems) {
        kotlin.jvm.internal.l.g(mediaItems, "mediaItems");
    }

    @Override // p509z3.F
    public final void W(C7059w mediaItem, long j10) {
        kotlin.jvm.internal.l.g(mediaItem, "mediaItem");
    }

    @Override // p509z3.F
    public final p509z3.y X() {
        p509z3.y EMPTY = p509z3.y.f87122L;
        kotlin.jvm.internal.l.f(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // p509z3.F
    public final void Y(z3.F.c cVar) {
        kotlin.jvm.internal.G.f62970a.b(cVar.getClass()).i();
        ArrayList arrayList = this.f46106c;
        arrayList.size();
        arrayList.add(cVar);
    }

    @Override // p509z3.F
    public final int Z() {
        return 0;
    }

    @Override // p509z3.F
    public final p509z3.D a() {
        return null;
    }

    @Override // p509z3.F
    public final C7059w c() {
        C7059w c7059w = this.f46113j;
        if (c7059w != null) {
            p509z3.y yVar = c7059w.f86992d;
            CharSequence charSequence = yVar != null ? yVar.f87169a : null;
            c7059w.hashCode();
            Objects.toString(charSequence);
            return this.f46113j;
        }
        P p8 = P.f46089a;
        C3946m0 c3946m0 = this.f46104a;
        PlayerQueueItem currentItem = c3946m0.f46992h.getCurrentItem();
        MediaPlayerController mediaPlayerController = c3946m0.f46992h;
        p8.getClass();
        return P.e(mediaPlayerController, currentItem);
    }

    @Override // p509z3.F
    public final void c0(List<C7059w> mediaItems) {
        kotlin.jvm.internal.l.g(mediaItems, "mediaItems");
    }

    @Override // com.apple.android.music.player.C3946m0.c
    public final void d(MediaPlayerController oldPlayerController, MediaPlayerController newPlayerController) {
        kotlin.jvm.internal.l.g(oldPlayerController, "oldPlayerController");
        kotlin.jvm.internal.l.g(newPlayerController, "newPlayerController");
        oldPlayerController.removeListener(this);
        newPlayerController.removeListener(this);
        newPlayerController.addListener(this);
        newPlayerController.setTimedTextOutputHandler(this, this.f46105b);
        if (oldPlayerController.getClass() != newPlayerController.getClass()) {
            C1699g.c(this.f46110g, null, null, new C3881f(null), 3);
        }
    }

    @Override // p509z3.F
    public final boolean d0() {
        MediaPlayerController mediaPlayerController = this.f46104a.f46992h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            return castMediaPlayerController.isMute();
        }
        return false;
    }

    @Override // p509z3.F
    public final boolean e() {
        return true;
    }

    @Override // p509z3.F
    public final int f() {
        return this.f46104a.f46992h.getPlaybackQueueItemCount();
    }

    @Override // p509z3.F
    public final void f0(i4.g gVar) {
        this.f46104a.f46992h.setVideoOutputSurface(gVar != null ? gVar.f8634a : null);
    }

    @Override // com.apple.android.music.player.C3946m0.c
    public final void g(Y9.f fVar) {
        fVar.addListener(this);
    }

    @Override // p509z3.F
    public final Looper getApplicationLooper() {
        Looper looper = this.f46105b.getLooper();
        kotlin.jvm.internal.l.f(looper, "getLooper(...)");
        return looper;
    }

    @Override // p509z3.F
    public final C7043f getAudioAttributes() {
        return C7043f.f86736i;
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
        return 0;
    }

    @Override // p509z3.F
    public final long getBufferedPosition() {
        return 0L;
    }

    @Override // p509z3.F
    public final long getContentBufferedPosition() {
        return 0L;
    }

    @Override // p509z3.F
    public final long getContentDuration() {
        return this.f46104a.f46992h.getDuration();
    }

    @Override // p509z3.F
    public final long getContentPosition() {
        return this.f46104a.f46992h.getCurrentPosition();
    }

    @Override // p509z3.F
    public final int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // p509z3.F
    public final int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // p509z3.F
    public final int getCurrentPeriodIndex() {
        return 0;
    }

    @Override // p509z3.F
    public final long getCurrentPosition() {
        return this.f46104a.f46992h.getCurrentPosition();
    }

    @Override // p509z3.F
    public final p509z3.M getCurrentTimeline() {
        return this.f46107d;
    }

    @Override // p509z3.F
    public final long getDuration() {
        return this.f46104a.f46992h.getDuration();
    }

    @Override // p509z3.F
    public final boolean getPlayWhenReady() {
        return this.f46104a.f46992h.getPlaybackState() == 1;
    }

    @Override // p509z3.F
    public final p509z3.E getPlaybackParameters() {
        p509z3.E DEFAULT = p509z3.E.f86451d;
        kotlin.jvm.internal.l.f(DEFAULT, "DEFAULT");
        return DEFAULT;
    }

    @Override // p509z3.F
    public final int getPlaybackState() {
        C3946m0 c3946m0 = this.f46104a;
        return C3876a.a(c3946m0.f46992h.getPlaybackState(), c3946m0.f46992h.isBuffering());
    }

    @Override // p509z3.F
    public final int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // p509z3.F
    public final int getRepeatMode() {
        int repeatMode = this.f46104a.f46992h.getRepeatMode();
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

    @Override // p509z3.F
    public final boolean getShuffleModeEnabled() {
        return this.f46104a.f46992h.getShuffleMode() == 1;
    }

    @Override // p509z3.F
    public final long getTotalBufferedDuration() {
        return 0L;
    }

    @Override // p509z3.F
    public final float getVolume() {
        return 0.0f;
    }

    @Override // p509z3.F
    public final boolean h(int i10) {
        return true;
    }

    @Override // p509z3.F
    public final boolean i() {
        return false;
    }

    @Override // p509z3.F
    public final p509z3.y i0() {
        p509z3.y yVar;
        p509z3.y yVar2;
        C7059w c7059w = this.f46113j;
        Objects.toString((c7059w == null || (yVar2 = c7059w.f86992d) == null) ? null : yVar2.f87169a);
        C7059w c7059w2 = this.f46113j;
        if (c7059w2 != null && (yVar = c7059w2.f86992d) != null) {
            return yVar;
        }
        p509z3.y EMPTY = p509z3.y.f87122L;
        kotlin.jvm.internal.l.f(EMPTY, "EMPTY");
        return EMPTY;
    }

    @Override // p509z3.F
    public final boolean isLoading() {
        return this.f46104a.f46992h.isBuffering();
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
        C3946m0 c3946m0 = this.f46104a;
        return c3946m0.f46992h.getPlaybackState() == 1 && !c3946m0.f46992h.isBuffering();
    }

    @Override // p509z3.F
    public final boolean isPlayingAd() {
        return false;
    }

    @Override // p509z3.F
    public final void j0(List mediaItems) {
        kotlin.jvm.internal.l.g(mediaItems, "mediaItems");
        mediaItems.size();
    }

    @Override // p509z3.F
    public final boolean k() {
        return this.f46104a.f46992h.canSeek();
    }

    @Override // p509z3.F
    public final long k0() {
        return 10L;
    }

    @Override // p509z3.F
    public final void l() {
        this.f46113j = null;
        this.f46107d = new Z0();
        C1699g.c(this.f46110g, null, null, new C3877b(null), 3);
    }

    @Override // p509z3.F
    public final boolean l0() {
        return this.f46104a.f46992h.isLiveStream();
    }

    @Override // p509z3.F
    public final void m(z3.F.c listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        this.f46106c.remove(listener);
    }

    public final void m0() {
        if (this.f46107d.f46317e.size() > 1) {
            C7059w c7059w = this.f46107d.f46317e.get(1);
            this.f46113j = c7059w;
            Z0 z10 = new Z0();
            z10.f46317e = p042bi.v.V(this.f46107d.f46317e, 1);
            this.f46107d = z10;
            C1699g.c(this.f46110g, null, null, new D(c7059w, getPlaybackState(), null), 3);
        }
        this.f46104a.f46992h.skipToNextItem();
    }

    @Override // p509z3.F
    public final void n() {
        this.f46104a.f46992h.skipToPreviousItem();
    }

    @Override // p509z3.F
    public final void o(int i10, boolean z10) {
        MediaPlayerController mediaPlayerController = this.f46104a.f46992h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            C1699g.c(this.f46111h, null, null, new y(castMediaPlayerController, z10, this, null), 3);
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onAvailableTracksChanged(MediaPlayerController playerController, Set<MediaPlayerTrackInfo> tracks) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        kotlin.jvm.internal.l.g(tracks, "tracks");
        C1699g.c(this.f46110g, null, null, new C3878c(tracks, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onBufferingStateChanged(MediaPlayerController playerController, boolean z10) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        C1699g.c(this.f46110g, null, null, new C3879d(playerController, z10, this, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onCurrentItemChanged(MediaPlayerController playerController, PlayerQueueItem playerQueueItem, PlayerQueueItem playerQueueItem2) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        C1699g.c(this.f46110g, null, null, new C3880e(playerQueueItem, playerQueueItem2, this, playerController, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onItemEnded(MediaPlayerController playerController, PlayerQueueItem queueItem, long j10) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        kotlin.jvm.internal.l.g(queueItem, "queueItem");
        queueItem.getPlaybackQueueId();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onMetadataUpdated(MediaPlayerController playerController, PlayerQueueItem currentItem) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        kotlin.jvm.internal.l.g(currentItem, "currentItem");
        C1699g.c(this.f46110g, null, null, new g(currentItem, this, playerController, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformanceDownloadCompleteEvent(Object eventData) {
        kotlin.jvm.internal.l.g(eventData, "eventData");
        eventData.toString();
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.f.f().d(new DownloadCompleteEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlayBackStartEvent(Object eventData) {
        kotlin.jvm.internal.l.g(eventData, "eventData");
        eventData.toString();
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.f.f().d(new PlaybackStartEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackErrorEvent(Object eventData) {
        kotlin.jvm.internal.l.g(eventData, "eventData");
        eventData.toString();
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.f.f().d(new PlaybackErrorEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackSessionEvent(Object eventData) {
        kotlin.jvm.internal.l.g(eventData, "eventData");
        eventData.toString();
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.f.f().d(new PlaybackSessionEvent(eventData));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackAudioVariantChanged(MediaPlayer player, int i10, long j10, PlaybackFormat playbackFormat, PlaybackFormat playbackFormat2) {
        kotlin.jvm.internal.l.g(player, "player");
        C1699g.c(this.f46110g, null, null, new h(i10, playbackFormat2, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackError(MediaPlayerController playerController, MediaPlayerException error) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        kotlin.jvm.internal.l.g(error, "error");
        error.toString();
        int type = error.getType();
        if (type == 7) {
            C3946m0.i(this.f46104a, false);
            C3946m0 c3946m0 = this.f46104a;
            c3946m0.getClass();
            C1699g.c(c3946m0.f47006x, null, null, new C3956n0(c3946m0, false, null), 3);
            return;
        }
        C2505d c2505d = this.f46110g;
        if (type == 9) {
            if (playerController instanceof CastMediaPlayerController) {
                C1699g.c(c2505d, null, null, new i(null), 3);
            }
        } else {
            if (type != 12) {
                C1699g.c(c2505d, null, null, new j(error, this, null), 3);
                return;
            }
            Throwable cause = error.getCause();
            if (!(cause instanceof Y9.f.c)) {
                error.toString();
            } else if (((Y9.f.c) cause).f26843a == Y9.f.c.a.RemoteEndDisconnected) {
                C3946m0.i(this.f46104a, false);
            }
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackModeChanged(MediaPlayerController playerController, PlaybackModeContainer playbackModeContainer) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        if (playbackModeContainer != null) {
            playbackModeContainer.getContinuousPlaybackMode();
        }
        if (playbackModeContainer != null) {
            playbackModeContainer.getShuffleMode();
        }
        if (playbackModeContainer != null) {
            playbackModeContainer.getRepeatMode();
        }
        C1699g.c(this.f46110g, null, null, new k(playbackModeContainer, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueChanged(MediaPlayerController playerController, List<PlayerQueueItem> playbackQueueItems) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        kotlin.jvm.internal.l.g(playbackQueueItems, "playbackQueueItems");
        playbackQueueItems.size();
        PlayerQueueItem currentItem = playerController.getCurrentItem();
        if (currentItem != null) {
            C1699g.c(this.f46110g, null, null, new l(currentItem, playbackQueueItems, playerController, null), 3);
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueItemsAdded(MediaPlayerController playerController, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        kotlin.jvm.internal.l.g(playbackQueueItemsAdded, "playbackQueueItemsAdded");
        playbackQueueItemsAdded.getNumOfItems();
        Bundle bundle = new Bundle(5);
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_TYPE, playbackQueueItemsAdded.getInsertionType());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_CONTAINER_TYPE, playbackQueueItemsAdded.getContainerType());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_ITEM_TYPE, playbackQueueItemsAdded.getItemType());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE, playbackQueueItemsAdded.getInsertionNotificationMode());
        bundle.putInt(MediaSessionConstants.EVENT_EXTRA_QUEUE_ENABLE_CONTINUOUS_PLAYBACK, playerController.getContinuousPlaybackState());
        A1.b bVar = this.f46104a.f46986b;
        if (bVar != null) {
            bVar.a(new r4(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, Bundle.EMPTY), bundle);
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackRepeatModeChanged(MediaPlayerController playerController, int i10) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackShuffleModeChanged(MediaPlayerController playerController, int i10) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateChanged(MediaPlayerController playerController, int i10, int i11) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        if (i11 == 1) {
            C5107c.f60731a.getClass();
            C5107c.f().h(C5107c.f60709E, null);
        }
        C1699g.c(this.f46110g, null, null, new m(i11, playerController, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateUpdated(MediaPlayerController playerController) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        playerController.getPlaybackState();
        playerController.getContinuousPlaybackState();
        C1699g.c(this.f46110g, null, null, new n(playerController, this, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlayerStateRestored(MediaPlayerController playerController) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        C1699g.c(this.f46110g, null, null, new o(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onReadyToAddContinuousProvider(MediaPlayerController playerController, PlaybackQueueItemProvider.CancellationContext cancellationContext) {
        p509z3.y yVar;
        p509z3.y yVar2;
        kotlin.jvm.internal.l.g(playerController, "playerController");
        playerController.getCurrentContainerType();
        P p8 = P.f46089a;
        PlayerQueueItem currentItem = playerController.getCurrentItem();
        p8.getClass();
        C7059w c7059wE = P.e(playerController, currentItem);
        this.f46113j = c7059wE == null ? this.f46113j : c7059wE;
        CharSequence charSequence = (c7059wE == null || (yVar2 = c7059wE.f86992d) == null) ? null : yVar2.f87169a;
        if (c7059wE != null) {
            c7059wE.hashCode();
        }
        C7059w c7059w = this.f46113j;
        CharSequence charSequence2 = (c7059w == null || (yVar = c7059w.f86992d) == null) ? null : yVar.f87169a;
        if (c7059w != null) {
            c7059w.hashCode();
        }
        Objects.toString(charSequence);
        Objects.toString(charSequence2);
        C7059w c7059w2 = this.f46113j;
        p509z3.y yVar3 = c7059w2 != null ? c7059w2.f86992d : null;
        if (yVar3 == null) {
            if (cancellationContext != null) {
                cancellationContext.cancel();
                return;
            }
            return;
        }
        CastMediaPlayerController castMediaPlayerController = playerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) playerController : null;
        if (castMediaPlayerController == null || !castMediaPlayerController.isAssistantQueue()) {
            C1699g.c(this.f46111h, null, null, new p(yVar3, cancellationContext, this, playerController, null), 3);
        } else if (cancellationContext != null) {
            cancellationContext.cancel();
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onRemoteSessionFullyLoaded(MediaPlayerController controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        C1699g.c(this.f46110g, null, null, new q(controller, this, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onRemoteSessionJoined(MediaPlayerController controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        Y9.f fVar = controller instanceof Y9.f ? (Y9.f) controller : null;
        if (fVar != null) {
            C3946m0 c3946m0 = this.f46104a;
            c3946m0.getClass();
            C1699g.c(c3946m0.f47008z, null, null, new C3969u0(c3946m0, fVar, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0012 A[SYNTHETIC] */
    @Override // com.apple.android.music.playback.player.TimedTextOutput
    public final void onTimedText(List<PlayerTimedTextItem> textItems) {
        int i10;
        int i11;
        kotlin.jvm.internal.l.g(textItems, "textItems");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = textItems.iterator();
        while (true) {
            B3.a aVarA = null;
            if (!it.hasNext()) {
                B3.c cVar = new B3.c(0L, arrayList);
                this.f46109f = cVar;
                C1699g.c(this.f46110g, null, null, new r(cVar, null), 3);
                return;
            }
            PlayerTimedTextItem playerTimedTextItem = (PlayerTimedTextItem) it.next();
            B3.a.C0012a c0012a = new B3.a.C0012a();
            CharSequence text = playerTimedTextItem.getText();
            if (text != null) {
                c0012a.f851a = text;
                c0012a.f852b = null;
            } else {
                Bitmap image = playerTimedTextItem.getImage();
                if (image != null) {
                    c0012a.f852b = image;
                    c0012a.f851a = null;
                }
                if (aVarA != null) {
                    arrayList.add(aVarA);
                }
            }
            int i12 = 1;
            if (playerTimedTextItem.hasBackgroundColor()) {
                c0012a.f864o = playerTimedTextItem.getBackgroundColor();
                c0012a.f863n = true;
            }
            Layout.Alignment textAlignment = playerTimedTextItem.getTextAlignment();
            if (textAlignment == null) {
                textAlignment = Layout.Alignment.ALIGN_CENTER;
            }
            c0012a.f853c = textAlignment;
            c0012a.f862m = playerTimedTextItem.getImageHeight();
            c0012a.l = playerTimedTextItem.getSize();
            c0012a.f858h = playerTimedTextItem.getPosition();
            int anchorType = playerTimedTextItem.getAnchorType();
            if (anchorType == Integer.MIN_VALUE) {
                i10 = Integer.MIN_VALUE;
            } else if (anchorType == 0) {
                i10 = 0;
            } else if (anchorType == 1) {
                i10 = 1;
            } else {
                if (anchorType != 2) {
                    throw new IllegalArgumentException(F9.c.a(playerTimedTextItem.getAnchorType(), "Unrecognized PlayerTimedTextItem.AnchorType: "));
                }
                i10 = 2;
            }
            c0012a.f857g = i10;
            float linePosition = playerTimedTextItem.getLinePosition();
            int lineType = playerTimedTextItem.getLineType();
            if (lineType == Integer.MIN_VALUE) {
                i11 = Integer.MIN_VALUE;
            } else if (lineType == 0) {
                i11 = 0;
            } else {
                if (lineType != 1) {
                    throw new IllegalArgumentException(F9.c.a(playerTimedTextItem.getLineType(), "Unrecognized PlayerTimedTextItem.LineType: "));
                }
                i11 = 1;
            }
            c0012a.f855e = linePosition;
            c0012a.f856f = i11;
            int lineAnchorType = playerTimedTextItem.getLineAnchorType();
            if (lineAnchorType != Integer.MIN_VALUE) {
                if (lineAnchorType == 0) {
                    i12 = 0;
                } else if (lineAnchorType != 1) {
                    if (lineAnchorType != 2) {
                        throw new IllegalArgumentException(F9.c.a(playerTimedTextItem.getLineAnchorType(), "Unrecognized PlayerTimedTextItem.AnchorType: "));
                    }
                    i12 = 2;
                }
            }
            c0012a.f859i = i12;
            aVarA = c0012a.a();
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onVideoSizeChanged(MediaPlayerController playerController, int i10, int i11, float f10) {
        kotlin.jvm.internal.l.g(playerController, "playerController");
        C1699g.c(this.f46110g, null, null, new s(f10, this, i10, i11, null), 3);
    }

    @Override // p509z3.F
    public final void pause() {
        this.f46104a.f46992h.pause();
        C1699g.c(this.f46110g, null, null, new t(null), 3);
    }

    @Override // p509z3.F
    public final void play() {
        this.f46104a.f46992h.play();
        C1699g.c(this.f46110g, null, null, new u(null), 3);
    }

    @Override // p509z3.F
    public final void q(int i10) {
        MediaPlayerController mediaPlayerController = this.f46104a.f46992h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            R(p425ui.j.i(castMediaPlayerController.getVolume() + 1, new p425ui.f(0, 20, 1)), i10);
        }
    }

    @Override // p509z3.F
    public final void r(C7059w mediaItem) {
        kotlin.jvm.internal.l.g(mediaItem, "mediaItem");
    }

    @Override // p509z3.F
    public final void s(int i10, int i11, List<C7059w> mediaItems) {
        kotlin.jvm.internal.l.g(mediaItems, "mediaItems");
    }

    @Override // p509z3.F
    public final void seekTo(int i10, long j10) {
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition() {
    }

    @Override // p509z3.F
    public final void setPlayWhenReady(boolean z10) {
        C3946m0 c3946m0 = this.f46104a;
        if (z10) {
            c3946m0.f46992h.play();
        } else {
            c3946m0.f46992h.pause();
        }
        C1699g.c(this.f46110g, null, null, new A(z10, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000c  */
    @Override // p509z3.F
    public final void setRepeatMode(int i10) {
        int i11;
        MediaPlayerController mediaPlayerController = this.f46104a.f46992h;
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
        C1699g.c(this.f46110g, null, null, new B(i10, null), 3);
    }

    @Override // p509z3.F
    public final void setShuffleModeEnabled(boolean z10) {
        C3946m0 c3946m0 = this.f46104a;
        if (z10) {
            c3946m0.f46992h.setShuffleMode(1);
        } else {
            c3946m0.f46992h.setShuffleMode(0);
        }
        C1699g.c(this.f46110g, null, null, new C(z10, null), 3);
    }

    @Override // p509z3.F
    public final void setVideoSurface(Surface surface) {
        this.f46104a.f46992h.setVideoOutputSurface(surface);
    }

    @Override // p509z3.F
    public final void stop() {
        this.f46104a.f46992h.stop();
        C1699g.c(this.f46110g, null, null, new F(null), 3);
    }

    @Override // p509z3.F
    public final void w() {
        C3946m0 c3946m0 = this.f46104a;
        if (c3946m0.f46992h.getCurrentPosition() >= 4000 || !c3946m0.f46992h.canSkipToPreviousItem()) {
            c3946m0.f46992h.seekToPosition(0L);
        } else {
            c3946m0.f46992h.skipToPreviousItem();
        }
        C1699g.c(this.f46110g, null, null, new x(null), 3);
    }

    @Override // p509z3.F
    public final void y() {
        m0();
    }

    @Override // p509z3.F
    public final void z(int i10) {
        MediaPlayerController mediaPlayerController = this.f46104a.f46992h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            R(p425ui.j.i(castMediaPlayerController.getVolume() - 1, new p425ui.f(0, 20, 1)), i10);
        }
    }

    @Override // p509z3.F
    public final void seekTo(long j10) {
        this.f46104a.f46992h.seekToPosition(j10);
        C1699g.c(this.f46110g, null, null, new w(null), 3);
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition(int i10) {
        p509z3.y yVar;
        Bundle bundle;
        C3946m0 c3946m0 = this.f46104a;
        if (i10 == 0) {
            c3946m0.f46992h.seekToPosition(0L);
        } else {
            C7059w c7059w = (C7059w) p042bi.v.e0(i10, this.f46107d.f46317e);
            long j10 = (c7059w == null || (yVar = c7059w.f86992d) == null || (bundle = yVar.f87167J) == null) ? -1L : bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID, -1L);
            if (j10 == -1) {
                return;
            } else {
                c3946m0.f46992h.skipToQueueItemWithId(j10);
            }
        }
        c3946m0.f46992h.play();
    }

    @Override // p509z3.F
    public final void F() {
    }

    @Override // p509z3.F
    @InterfaceC2824d
    public final void G() {
    }

    @Override // p509z3.F
    public final void g0() {
    }

    @Override // p509z3.F
    public final void h0() {
    }

    @Override // p509z3.F
    @InterfaceC2824d
    public final void p() {
    }

    @Override // p509z3.F
    public final void prepare() {
    }

    @Override // p509z3.F
    public final void x() {
    }

    @Override // p509z3.F
    @InterfaceC2824d
    public final void D(boolean z10) {
    }

    @Override // p509z3.F
    public final void b(p509z3.E e10) {
    }

    @Override // p509z3.F
    @InterfaceC2824d
    public final void e0(int i10) {
    }

    @Override // p509z3.F
    public final void j(float f10) {
    }

    @Override // p509z3.F
    public final void setVolume(float f10) {
    }

    @Override // p509z3.F
    public final void t(int i10) {
    }

    @Override // p509z3.F
    public final void a0(int i10, int i11) {
    }

    @Override // p509z3.F
    public final void u(C7043f c7043f, boolean z10) {
    }

    @Override // p509z3.F
    public final void v(int i10, int i11) {
    }

    @Override // p509z3.F
    public final void b0(int i10, int i11, int i12) {
    }
}
