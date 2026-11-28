package com.apple.android.music.commerce.activities;

import Nj.G;
import O4.C1813x;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$forceSubscriptionStatus$1", f = "StoreBaseActivityKt.kt", l = {BR.isUsedInSwipingLists}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1813x f40013b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C1813x c1813x, Continuation continuation) {
        super(2, continuation);
        this.f40013b = c1813x;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(this.f40013b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40012a;
        if (i10 == 0) {
            r.b(obj);
            Qb.a aVar2 = Qb.a.f15781a;
            this.f40012a = 1;
            aVar2.getClass();
            obj = Qb.a.d(aVar2, true, this, 2);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
        if (subscriptionStatus != null) {
            this.f40013b.invoke(subscriptionStatus);
        }
        return Unit.f62964a;
    }
}
