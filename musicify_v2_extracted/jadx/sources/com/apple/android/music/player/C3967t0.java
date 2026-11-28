package com.apple.android.music.player;

import J4.A1;
import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToLocalController$1", f = "MediaSessionManager.kt", l = {529}, m = "invokeSuspend")
public final class C3967t0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaPlayerController f47079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f47081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f47082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PlaybackQueueItemProvider f47083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f47084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f47085h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3967t0(boolean z10, C3946m0 c3946m0, PlaybackQueueItemProvider playbackQueueItemProvider, int i10, int i11, Continuation continuation) {
        super(2, continuation);
        this.f47081d = z10;
        this.f47082e = c3946m0;
        this.f47083f = playbackQueueItemProvider;
        this.f47084g = i10;
        this.f47085h = i11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3967t0(this.f47081d, this.f47082e, this.f47083f, this.f47084g, this.f47085h, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3967t0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        MediaPlayerController mediaPlayerController;
        int i10;
        int i11;
        MediaPlayerController mediaPlayerController2;
        PlaybackQueueItemProvider playbackQueueItemProvider;
        Y9.f fVar;
        Bundle bundle;
        A1.b bVar;
        A1.b bVar2;
        Bundle bundle2;
        int i12;
        int i13;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i14 = this.f47080c;
        C3946m0 c3946m0 = this.f47082e;
        if (i14 == 0) {
            p020ai.r.b(obj);
            mediaPlayerController = c3946m0.f46992h;
            i10 = ((mediaPlayerController instanceof Y9.f) || (mediaPlayerController instanceof CastMediaPlayerController)) ? 1 : 0;
            if (i10 != 0) {
                MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(c3946m0.f46985a);
                mediaPlayerControllerCreateLocalController.addListener(c3946m0.f46995k);
                this.f47079b = mediaPlayerControllerCreateLocalController;
                this.f47078a = i10;
                this.f47080c = 1;
                if (c3946m0.h(mediaPlayerControllerCreateLocalController, this.f47081d, this) == aVar) {
                    return aVar;
                }
                i11 = i10;
                mediaPlayerController2 = mediaPlayerControllerCreateLocalController;
            }
            kotlin.jvm.internal.l.d(mediaPlayerController);
            playbackQueueItemProvider = this.f47083f;
            if (playbackQueueItemProvider != null) {
                i12 = this.f47085h;
                i13 = this.f47084g;
                if (i13 != -1) {
                    mediaPlayerController.prepare(playbackQueueItemProvider, i12, true, i13);
                } else {
                    mediaPlayerController.prepare(playbackQueueItemProvider, i12, true);
                }
            } else {
                mediaPlayerController.restoreState(true, false);
            }
            if (i10 != 0) {
                fVar = c3946m0.f46993i;
                if (fVar != null) {
                    fVar.release();
                }
                c3946m0.f46993i = null;
                bundle = new Bundle();
                bVar = c3946m0.f46986b;
                if (bVar != null && (bundle2 = bVar.f8937a.f8076D) != null) {
                    bundle.putAll(bundle2);
                }
                bundle.putBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED, false);
                bundle.remove(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK);
                bundle.remove(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE);
                bVar2 = c3946m0.f46986b;
                if (bVar2 != null) {
                    bVar2.e(bundle);
                }
            }
            return Unit.f62964a;
        }
        if (i14 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i11 = this.f47078a;
        mediaPlayerController2 = this.f47079b;
        p020ai.r.b(obj);
        mediaPlayerController = mediaPlayerController2;
        i10 = i11;
        kotlin.jvm.internal.l.d(mediaPlayerController);
        playbackQueueItemProvider = this.f47083f;
        if (playbackQueueItemProvider != null) {
            i12 = this.f47085h;
            i13 = this.f47084g;
            if (i13 != -1) {
                mediaPlayerController.prepare(playbackQueueItemProvider, i12, true, i13);
            } else {
                mediaPlayerController.prepare(playbackQueueItemProvider, i12, true);
            }
        } else {
            mediaPlayerController.restoreState(true, false);
        }
        if (i10 != 0) {
            fVar = c3946m0.f46993i;
            if (fVar != null) {
                fVar.release();
            }
            c3946m0.f46993i = null;
            bundle = new Bundle();
            bVar = c3946m0.f46986b;
            if (bVar != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED, false);
            bundle.remove(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK);
            bundle.remove(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE);
            bVar2 = c3946m0.f46986b;
            if (bVar2 != null) {
                bVar2.e(bundle);
            }
        }
        return Unit.f62964a;
    }
}
