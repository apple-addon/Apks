package com.apple.android.music.commerce.fragments;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$continueWithPurchase$1", f = "StorePageFragment.kt", l = {1618}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StorePageFragment f40096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StorePageFragment f40098c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(StorePageFragment storePageFragment, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f40098c = storePageFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new O(this.f40098c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((O) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        StorePageFragment storePageFragment;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40097b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            StorePageFragment storePageFragment2 = this.f40098c;
            String buyParams = storePageFragment2.A1().getBuyParams();
            if (buyParams != null) {
                Qb.a aVar2 = Qb.a.f15781a;
                this.f40096a = storePageFragment2;
                this.f40097b = 1;
                aVar2.getClass();
                Object objL = Qb.a.l(buyParams, this);
                if (objL == aVar) {
                    return aVar;
                }
                obj = objL;
                storePageFragment = storePageFragment2;
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        storePageFragment = this.f40096a;
        p020ai.r.b(obj);
        StorePageFragment.l1(storePageFragment, (Qb.g) obj);
        return Unit.f62964a;
    }
}
