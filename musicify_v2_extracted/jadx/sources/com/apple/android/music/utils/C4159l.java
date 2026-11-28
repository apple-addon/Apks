package com.apple.android.music.utils;

import com.apple.android.music.storeapi.model.Bag;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppUtil$setInternalCookie$1", f = "AppUtil.kt", l = {554}, m = "invokeSuspend")
public final class C4159l extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Bag>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51331a;

    public C4159l() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4159l(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Bag> continuation) {
        return ((C4159l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51331a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        C4153i c4153i = C4153i.f51285a;
        p243lb.b bVarE = D1.v.e();
        lb.b.a aVar2 = lb.b.a.IgnoresCache;
        this.f51331a = 1;
        Object objB = p243lb.b.b(bVarE, aVar2, this, 2);
        return objB == aVar ? aVar : objB;
    }
}
