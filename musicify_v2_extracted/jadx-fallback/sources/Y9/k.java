package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$didJoinSession$1", f = "WranglerPlayerController.kt", l = {379}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y9.f f26891b;

    public k(Y9.f r1, kotlin.coroutines.Continuation<? super Y9.k> r2) {
            r0 = this;
            r0.f26891b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Y9.k r1 = new Y9.k
            Y9.f r0 = r0.f26891b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Y9.k r0 = (Y9.k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f26890a
            r2 = 1
            Y9.f r3 = r4.f26891b
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p020ai.r.b(r5)
            goto L25
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            p020ai.r.b(r5)
            r4.f26890a = r2
            r5 = 100
            java.lang.Object r5 = r3.d(r5, r4)
            if (r5 != r0) goto L25
            return r0
        L25:
            Y9.f$a r5 = (Y9.f.a) r5
            boolean r4 = r5.f26836e
            r3.l = r4
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r4 = r5.f26832a
            java.util.List r4 = r4.getContentItemList()
            java.lang.String r0 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Object r4 = p042bi.v.d0(r4)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r4
            r0 = 0
            if (r4 == 0) goto L4e
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r4 = r4.getMetadata()
            if (r4 == 0) goto L4e
            int r4 = p034ba.a.a(r4)
            int r4 = p034ba.a.c(r4)
            goto L4f
        L4e:
            r4 = r0
        L4f:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
            r1.<init>()
            Y9.a r2 = new Y9.a
            r2.<init>(r5)
            r5 = 0
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r5 = r1.dataSource(r2, r5)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r4 = r5.setContainerType(r4)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r4 = r4.setInsertionNotificationMode(r0)
            r5 = 2147483646(0x7ffffffe, float:NaN)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r4 = r4.setStaticId(r5)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = r4.build()
            kotlin.jvm.internal.l.d(r4)
            r3.prepare(r4)
            java.util.AbstractSet r4 = r3.f26822c
            java.util.Iterator r4 = r4.iterator()
        L7d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L8d
            java.lang.Object r5 = r4.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r5 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r5
            r5.onRemoteSessionFullyLoaded(r3)
            goto L7d
        L8d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
