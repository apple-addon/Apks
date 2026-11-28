package p116f5;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.coroutines.ConnectionPoolImpl$acquireWithTimeout$2", f = "ConnectionPoolImpl.kt", l = {BR.hideEndMargin}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f57903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F<e> f57905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f57906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(F<e> f10, h hVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f57905c = f10;
        this.f57906d = hVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f57905c, this.f57906d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        T t9;
        F<e> f10;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f57904b;
        if (i10 == 0) {
            r.b(obj);
            F<e> f11 = this.f57905c;
            this.f57903a = f11;
            this.f57904b = 1;
            Object objA = this.f57906d.a(this);
            if (objA == aVar) {
                return aVar;
            }
            t9 = objA;
            f10 = f11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = this.f57903a;
            r.b(obj);
            t9 = obj;
        }
        f10.f62969a = t9;
        return Unit.f62964a;
    }
}
