package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsAdded$1", f = "WranglerPlayerController.kt", l = {163}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.remoteclient.generated.ContentItemProtobuf f26905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y9.f f26906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f26907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f26908e;

    public n(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1, Y9.f r2, java.util.ArrayList r3, int r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f26905b = r1
            r0.f26906c = r2
            r0.f26907d = r3
            r0.f26908e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            Y9.n r0 = new Y9.n
            java.util.ArrayList r3 = r6.f26907d
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = r6.f26905b
            Y9.f r2 = r6.f26906c
            int r4 = r6.f26908e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Y9.n r0 = (Y9.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f26904a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L45
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            sa.b r4 = p381sa.b.Specified
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r8 = r7.f26905b
            java.lang.String r8 = r8.getIdentifier()
            r4.n(r8)
            Y9.f r8 = r7.f26906c
            pa.e r1 = r8.f26825f
            if (r1 == 0) goto L45
            r3 = r2
            com.apple.android.music.remoteclient.generated.Container$ContainerType r2 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r8 = r8.f26824e
            int r5 = r7.f26908e
            java.lang.String r8 = r8.getFeatureNameAtIndex(r5)
            if (r8 != 0) goto L38
            java.lang.String r8 = ""
        L38:
            r5 = r8
            r7.f26904a = r3
            java.util.ArrayList r3 = r7.f26907d
            r6 = r7
            java.lang.Object r7 = r1.g(r2, r3, r4, r5, r6)
            if (r7 != r0) goto L45
            return r0
        L45:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
