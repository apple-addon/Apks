package com.apple.android.music.mediaapi.repository;

import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion$clearBlocking$1", f = "MediaApiRepositoryHolder.kt", l = {92}, m = "invokeSuspend")
public final class MediaApiRepositoryHolder$Companion$clearBlocking$1 extends i implements p<G, Continuation<? super Unit>, Object> {
    int label;

    public MediaApiRepositoryHolder$Companion$clearBlocking$1(Continuation<? super MediaApiRepositoryHolder$Companion$clearBlocking$1> continuation) {
        super(2, continuation);
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaApiRepositoryHolder$Companion$clearBlocking$1(continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((MediaApiRepositoryHolder$Companion$clearBlocking$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            MediaApiRepositoryHolder.Companion companion = MediaApiRepositoryHolder.INSTANCE;
            this.label = 1;
            if (companion.clear(this) == aVar) {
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
