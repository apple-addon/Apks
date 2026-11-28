package p243lb;

import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Bag;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.api.StoreApi$getBagDeferred$1", f = "StoreApi.kt", l = {BR.likeEnabled}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super Bag>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f64316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a f64317c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, b.a aVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f64316b = bVar;
        this.f64317c = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f64316b, this.f64317c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Bag> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f64315a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f64315a = 1;
        Object objB = b.b(this.f64316b, this.f64317c, this, 2);
        return objB == aVar ? aVar : objB;
    }
}
