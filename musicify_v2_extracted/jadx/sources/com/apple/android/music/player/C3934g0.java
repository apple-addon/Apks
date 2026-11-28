package com.apple.android.music.player;

import J4.C1452q2;
import com.apple.android.music.playback.BrowserMediaProvider;
import com.apple.android.music.playback.PlaybackMediaIdHandler;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.player.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onSetMediaItems$1", f = "MediaSessionCallbacks.kt", l = {336}, m = "invokeSuspend")
public final class C3934g0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super C1452q2.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3891e0 f46921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C7059w f46922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f46924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f46925f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3934g0(C3891e0 c3891e0, C7059w c7059w, int i10, int i11, long j10, Continuation<? super C3934g0> continuation) {
        super(2, continuation);
        this.f46921b = c3891e0;
        this.f46922c = c7059w;
        this.f46923d = i10;
        this.f46924e = i11;
        this.f46925f = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3934g0(this.f46921b, this.f46922c, this.f46923d, this.f46924e, this.f46925f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super C1452q2.f> continuation) {
        return ((C3934g0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        PlaybackQueueItemProvider playbackQueueItemProviderBuild;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46920a;
        C7059w c7059w = this.f46922c;
        C3891e0 c3891e0 = this.f46921b;
        String mediaId = c7059w.f86989a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            BrowserMediaProvider[] browserMediaProviderArr = c3891e0.f46374a.l;
            ArrayList arrayList = new ArrayList();
            for (BrowserMediaProvider browserMediaProvider : browserMediaProviderArr) {
                if (browserMediaProvider instanceof PlaybackMediaIdHandler) {
                    arrayList.add(browserMediaProvider);
                }
            }
            PlaybackMediaIdHandler playbackMediaIdHandler = (PlaybackMediaIdHandler) p042bi.v.d0(arrayList);
            if (playbackMediaIdHandler != null) {
                kotlin.jvm.internal.l.f(mediaId, "mediaId");
                this.f46920a = 1;
                obj = playbackMediaIdHandler.createProviderForMediaId(mediaId, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                playbackQueueItemProviderBuild = new StorePlaybackQueueItemProvider.Builder(mediaId).build();
            }
            MediaPlayerController mediaPlayerController = c3891e0.f46374a.f46992h;
            int i11 = this.f46923d;
            int i12 = this.f46924e;
            mediaPlayerController.prepare(playbackQueueItemProviderBuild, i11, true, i12);
            return new C1452q2.f(Bd.c.l(c7059w), i12, this.f46925f);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        playbackQueueItemProviderBuild = (PlaybackQueueItemProvider) obj;
        if (playbackQueueItemProviderBuild == null) {
            playbackQueueItemProviderBuild = new StorePlaybackQueueItemProvider.Builder(mediaId).build();
        }
        MediaPlayerController mediaPlayerController2 = c3891e0.f46374a.f46992h;
        int i13 = this.f46923d;
        int i14 = this.f46924e;
        mediaPlayerController2.prepare(playbackQueueItemProviderBuild, i13, true, i14);
        return new C1452q2.f(Bd.c.l(c7059w), i14, this.f46925f);
    }
}
