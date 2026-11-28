package K2;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", l = {BR.stationSubTitle}, m = "invokeSuspend")
public final class C1589q extends p150gi.i implements p308oi.l<Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f10088b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1589q(A a10, Continuation continuation) {
        super(1, continuation);
        this.f10088b = a10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1589q(this.f10088b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<Object> continuation) {
        return ((C1589q) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f10087a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        this.f10087a = 1;
        Object objInvoke = this.f10088b.invoke(this);
        return objInvoke == aVar ? aVar : objInvoke;
    }
}
