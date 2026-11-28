package com.apple.android.music.player;

import ai.C8541r;
import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p196J4.AbstractServiceC2541A1;
import p292Nj.InterfaceC4052G;
import p507Y9.C7955f;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$switchToLocalController$1", m24904f = "MediaSessionManager.kt", m24905l = {529}, m24906m = "invokeSuspend")
public final class C13884t0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48356a;

    /* JADX INFO: renamed from: b */
    public MediaPlayerController f48357b;

    /* JADX INFO: renamed from: c */
    public int f48358c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f48359d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C13834m0 f48360e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ PlaybackQueueItemProvider f48361f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f48362g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f48363h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13884t0(boolean z10, C13834m0 c13834m0, PlaybackQueueItemProvider playbackQueueItemProvider, int i10, int i11, Continuation continuation) {
        super(2, continuation);
        this.f48359d = z10;
        this.f48360e = c13834m0;
        this.f48361f = playbackQueueItemProvider;
        this.f48362g = i10;
        this.f48363h = i11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13884t0(this.f48359d, this.f48360e, this.f48361f, this.f48362g, this.f48363h, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13884t0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        MediaPlayerController mediaPlayerController;
        int i10;
        int i11;
        MediaPlayerController mediaPlayerController2;
        PlaybackQueueItemProvider playbackQueueItemProvider;
        C7955f c7955f;
        Bundle bundle;
        AbstractServiceC2541A1.b bVar;
        AbstractServiceC2541A1.b bVar2;
        Bundle bundle2;
        int i12;
        int i13;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i14 = this.f48358c;
        C13834m0 c13834m0 = this.f48360e;
        if (i14 == 0) {
            C8541r.m11034b(obj);
            mediaPlayerController = c13834m0.f48267h;
            i10 = ((mediaPlayerController instanceof C7955f) || (mediaPlayerController instanceof CastMediaPlayerController)) ? 1 : 0;
            if (i10 != 0) {
                MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(c13834m0.f48260a);
                mediaPlayerControllerCreateLocalController.addListener(c13834m0.f48270k);
                this.f48357b = mediaPlayerControllerCreateLocalController;
                this.f48356a = i10;
                this.f48358c = 1;
                if (c13834m0.m17472h(mediaPlayerControllerCreateLocalController, this.f48359d, this) == enumC18475a) {
                    return enumC18475a;
                }
                i11 = i10;
                mediaPlayerController2 = mediaPlayerControllerCreateLocalController;
            }
            C19981l.m26522d(mediaPlayerController);
            playbackQueueItemProvider = this.f48361f;
            if (playbackQueueItemProvider != null) {
                i12 = this.f48363h;
                i13 = this.f48362g;
                if (i13 != -1) {
                    mediaPlayerController.prepare(playbackQueueItemProvider, i12, true, i13);
                } else {
                    mediaPlayerController.prepare(playbackQueueItemProvider, i12, true);
                }
            } else {
                mediaPlayerController.restoreState(true, false);
            }
            if (i10 != 0) {
                c7955f = c13834m0.f48268i;
                if (c7955f != null) {
                    c7955f.release();
                }
                c13834m0.f48268i = null;
                bundle = new Bundle();
                bVar = c13834m0.f48261b;
                if (bVar != null && (bundle2 = bVar.f9044a.f8167D) != null) {
                    bundle.putAll(bundle2);
                }
                bundle.putBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED, false);
                bundle.remove(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK);
                bundle.remove(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE);
                bVar2 = c13834m0.f48261b;
                if (bVar2 != null) {
                    bVar2.m4592e(bundle);
                }
            }
            return Unit.f64582a;
        }
        if (i14 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i11 = this.f48356a;
        mediaPlayerController2 = this.f48357b;
        C8541r.m11034b(obj);
        mediaPlayerController = mediaPlayerController2;
        i10 = i11;
        C19981l.m26522d(mediaPlayerController);
        playbackQueueItemProvider = this.f48361f;
        if (playbackQueueItemProvider != null) {
            i12 = this.f48363h;
            i13 = this.f48362g;
            if (i13 != -1) {
                mediaPlayerController.prepare(playbackQueueItemProvider, i12, true, i13);
            } else {
                mediaPlayerController.prepare(playbackQueueItemProvider, i12, true);
            }
        } else {
            mediaPlayerController.restoreState(true, false);
        }
        if (i10 != 0) {
            c7955f = c13834m0.f48268i;
            if (c7955f != null) {
                c7955f.release();
            }
            c13834m0.f48268i = null;
            bundle = new Bundle();
            bVar = c13834m0.f48261b;
            if (bVar != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED, false);
            bundle.remove(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK);
            bundle.remove(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE);
            bVar2 = c13834m0.f48261b;
            if (bVar2 != null) {
                bVar2.m4592e(bundle);
            }
        }
        return Unit.f64582a;
    }
}
