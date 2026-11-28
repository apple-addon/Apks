package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playNext$1", f = "PlayerHelper.kt", l = {700}, m = "invokeSuspend")
public final class R0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f46206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F9.a f46208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.a1 f46209f;

    public R0(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, int r3, F9.a r4, com.apple.android.music.player.a1 r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f46205b = r1
            r0.f46206c = r2
            r0.f46207d = r3
            r0.f46208e = r4
            r0.f46209f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.player.R0 r0 = new com.apple.android.music.player.R0
            android.content.Context r2 = r7.f46206c
            int r3 = r7.f46207d
            com.apple.android.music.model.CollectionItemView r1 = r7.f46205b
            F9.a r4 = r7.f46208e
            com.apple.android.music.player.a1 r5 = r7.f46209f
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.R0 r0 = (com.apple.android.music.player.R0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f46204a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L26
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            com.apple.android.music.model.CollectionItemView r10 = r9.f46205b
            android.content.Context r1 = r9.f46206c
            r9.f46204a = r2
            r3 = 0
            java.lang.Object r10 = com.apple.android.music.utils.C4153i.b(r10, r1, r3, r2, r9)
            if (r10 != r0) goto L26
            return r0
        L26:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L71
            com.apple.android.music.player.L0 r10 = com.apple.android.music.player.L0.f45981a
            android.content.Context r0 = r9.f46206c
            com.apple.android.music.model.CollectionItemView r1 = r9.f46205b
            int r6 = r9.f46207d
            F9.a r7 = r9.f46208e
            r10.getClass()
            r2 = 0
            r3 = -1
            r4 = 0
            r5 = 0
            r8 = 0
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r10 = com.apple.android.music.player.L0.l(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r10 == 0) goto L71
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L71
            android.os.Bundle r1 = new android.os.Bundle
            r2 = 2
            r1.<init>(r2)
            java.lang.String r2 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            r1.putParcelable(r2, r10)
            java.lang.String r10 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r2 = 3
            r1.putInt(r10, r2)
            J4.r4 r10 = new J4.r4
            java.lang.String r2 = "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"
            r10.<init>(r2, r1)
            r0.q0(r10, r1)
            com.apple.android.music.player.a1 r9 = r9.f46209f
            if (r9 == 0) goto L6e
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r9.invoke(r10)
        L6e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L71:
            com.apple.android.music.player.a1 r9 = r9.f46209f
            if (r9 == 0) goto L7a
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.invoke(r10)
        L7a:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
