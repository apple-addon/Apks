package com.apple.android.music.commerce.fragments;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$handleProtocolActionEvent$1", f = "StorePageFragment.kt", l = {1469}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f40129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StorePageFragment f40130c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(String str, StorePageFragment storePageFragment, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f40129b = str;
        this.f40130c = storePageFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Q(this.f40129b, this.f40130c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40128a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Qb.a aVar2 = Qb.a.f15781a;
            this.f40128a = 1;
            String str = this.f40129b;
            aVar2.getClass();
            obj = Qb.a.l(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        StorePageFragment.l1(this.f40130c, (Qb.g) obj);
        return Unit.f62964a;
    }
}
