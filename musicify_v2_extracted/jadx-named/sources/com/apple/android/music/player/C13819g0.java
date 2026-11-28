package com.apple.android.music.player;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.playback.BrowserMediaProvider;
import com.apple.android.music.playback.PlaybackMediaIdHandler;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p196J4.C2767q2;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;

/* JADX INFO: renamed from: com.apple.android.music.player.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$onSetMediaItems$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {336}, m24906m = "invokeSuspend")
public final class C13819g0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C2767q2.f>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48194a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13654e0 f48195b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25744w f48196c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f48197d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f48198e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f48199f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13819g0(C13654e0 c13654e0, C25744w c25744w, int i10, int i11, long j10, Continuation<? super C13819g0> continuation) {
        super(2, continuation);
        this.f48195b = c13654e0;
        this.f48196c = c25744w;
        this.f48197d = i10;
        this.f48198e = i11;
        this.f48199f = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13819g0(this.f48195b, this.f48196c, this.f48197d, this.f48198e, this.f48199f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C2767q2.f> continuation) {
        return ((C13819g0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        PlaybackQueueItemProvider playbackQueueItemProviderBuild;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48194a;
        C25744w c25744w = this.f48196c;
        C13654e0 c13654e0 = this.f48195b;
        String mediaId = c25744w.f88925a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            BrowserMediaProvider[] browserMediaProviderArr = c13654e0.f47645a.f48271l;
            ArrayList arrayList = new ArrayList();
            for (BrowserMediaProvider browserMediaProvider : browserMediaProviderArr) {
                if (browserMediaProvider instanceof PlaybackMediaIdHandler) {
                    arrayList.add(browserMediaProvider);
                }
            }
            PlaybackMediaIdHandler playbackMediaIdHandler = (PlaybackMediaIdHandler) C10083v.m14448d0(arrayList);
            if (playbackMediaIdHandler != null) {
                C19981l.m26524f(mediaId, "mediaId");
                this.f48194a = 1;
                obj = playbackMediaIdHandler.createProviderForMediaId(mediaId, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                playbackQueueItemProviderBuild = new StorePlaybackQueueItemProvider.Builder(mediaId).build();
            }
            MediaPlayerController mediaPlayerController = c13654e0.f47645a.f48267h;
            int i11 = this.f48197d;
            int i12 = this.f48198e;
            mediaPlayerController.prepare(playbackQueueItemProviderBuild, i11, true, i12);
            return new C2767q2.f(C0354c.m568l(c25744w), i12, this.f48199f);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        playbackQueueItemProviderBuild = (PlaybackQueueItemProvider) obj;
        if (playbackQueueItemProviderBuild == null) {
            playbackQueueItemProviderBuild = new StorePlaybackQueueItemProvider.Builder(mediaId).build();
        }
        MediaPlayerController mediaPlayerController2 = c13654e0.f47645a.f48267h;
        int i13 = this.f48197d;
        int i14 = this.f48198e;
        mediaPlayerController2.prepare(playbackQueueItemProviderBuild, i13, true, i14);
        return new C2767q2.f(C0354c.m568l(c25744w), i14, this.f48199f);
    }
}
