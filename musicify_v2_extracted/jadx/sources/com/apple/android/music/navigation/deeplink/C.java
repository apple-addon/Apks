package com.apple.android.music.navigation.deeplink;

import Nj.C1722s;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.SdkAuthHandler$awaitPendingResult$2", f = "SdkAuthHandler.kt", l = {102}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super D>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1722s f45570b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C1722s c1722s, Continuation continuation) {
        super(2, continuation);
        this.f45570b = c1722s;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f45570b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super D> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f45569a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        this.f45569a = 1;
        Object objO = this.f45570b.O(this);
        return objO == aVar ? aVar : objO;
    }
}
