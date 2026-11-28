package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1", f = "CastControllerDialogFragment.kt", l = {}, m = "invokeSuspend")
public final class CastControllerDialogFragment$updateMediaInfo$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ android.widget.ImageView $albumArtImageView;
    final /* synthetic */ p509z3.y $metadata;
    int label;

    public CastControllerDialogFragment$updateMediaInfo$1$1(p509z3.y r1, android.widget.ImageView r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1> r3) {
            r0 = this;
            r0.$metadata = r1
            r0.$albumArtImageView = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1 r2 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1
            z3.y r0 = r1.$metadata
            android.widget.ImageView r1 = r1.$albumArtImageView
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r2.label
            if (r0 != 0) goto L21
            p020ai.r.b(r3)
            z3.y r3 = r2.$metadata
            android.net.Uri r3 = r3.f87181n
            if (r3 == 0) goto L1e
            android.widget.ImageView r2 = r2.$albumArtImageView
            i7.e$c r0 = new i7.e$c
            java.lang.String r3 = r3.toString()
            r1 = 0
            r0.<init>(r3, r2, r1)
            p179i7.e.f(r0)
        L1e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L21:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
    }
}
