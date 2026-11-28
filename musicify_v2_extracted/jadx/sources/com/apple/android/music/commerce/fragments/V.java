package com.apple.android.music.commerce.fragments;

import com.apple.android.music.model.subscription.SubscriptionStatusCache;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$reportAccountChanged$1", f = "StorePageFragment.kt", l = {1590}, m = "invokeSuspend")
public final class V extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40181a;

    public V() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new V(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((V) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40181a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            SubscriptionStatusCache subscriptionStatusCache = SubscriptionStatusCache.INSTANCE;
            this.f40181a = 1;
            if (subscriptionStatusCache.resetCache(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
