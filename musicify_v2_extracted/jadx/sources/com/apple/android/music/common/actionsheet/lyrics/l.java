package com.apple.android.music.common.actionsheet.lyrics;

import android.animation.AnimatorSet;
import com.apple.android.music.common.views.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$startLyricLineAnimations$1$2", f = "ShareLyricsActionSheetFragment.kt", l = {1150}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f41088b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AnimatorSet animatorSet, Continuation<? super l> continuation) {
        super(1, continuation);
        this.f41088b = animatorSet;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new l(this.f41088b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((l) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41087a;
        if (i10 == 0) {
            r.b(obj);
            this.f41087a = 1;
            if (G.b(this.f41088b, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
