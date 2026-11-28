package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$startLyricLineAnimations$1$2", f = "ShareLyricsActionSheetFragment.kt", l = {1150}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.animation.AnimatorSet f41088b;

    public l(android.animation.AnimatorSet r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.lyrics.l> r2) {
            r0 = this;
            r0.f41088b = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            com.apple.android.music.common.actionsheet.lyrics.l r0 = new com.apple.android.music.common.actionsheet.lyrics.l
            android.animation.AnimatorSet r1 = r1.f41088b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            com.apple.android.music.common.actionsheet.lyrics.l r0 = (com.apple.android.music.common.actionsheet.lyrics.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f41087a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L24
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f41087a = r2
            android.animation.AnimatorSet r4 = r3.f41088b
            r1 = 0
            java.lang.Object r3 = com.apple.android.music.common.views.G.b(r4, r1, r3)
            if (r3 != r0) goto L24
            return r0
        L24:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
