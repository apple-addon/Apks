package com.apple.android.music.commerce.fragments;

import android.util.Log;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$handleProtocolActionEvent$2", f = "StorePageFragment.kt", l = {1484}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f40132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StorePageFragment f40133c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(StorePageFragment storePageFragment, Continuation<? super S> continuation) {
        super(2, continuation);
        this.f40133c = storePageFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        S s10 = new S(this.f40133c, continuation);
        s10.f40132b = obj;
        return s10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((S) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        StorePageFragment storePageFragment;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40131a;
        StorePageFragment storePageFragment2 = this.f40133c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f40132b;
            if (storePageFragment2.G1()) {
                Objects.toString(g10);
                storePageFragment2.L1();
                String buyParams = storePageFragment2.A1().getBuyParams();
                if (buyParams != null) {
                    Qb.a aVar2 = Qb.a.f15781a;
                    this.f40132b = storePageFragment2;
                    this.f40131a = 1;
                    aVar2.getClass();
                    obj = Qb.a.l(buyParams, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    storePageFragment = storePageFragment2;
                }
                storePageFragment2.showLoader(false);
            } else {
                Nj.K.c(Log.w("StorePageFragment", "Purchase was not in process, Nothing to do"));
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        storePageFragment = (StorePageFragment) this.f40132b;
        p020ai.r.b(obj);
        StorePageFragment.l1(storePageFragment, (Qb.g) obj);
        storePageFragment2.showLoader(false);
        return Unit.f62964a;
    }
}
