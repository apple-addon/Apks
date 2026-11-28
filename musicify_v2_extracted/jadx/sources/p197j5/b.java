package p197j5;

import Nj.G;
import androidx.room.w;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", l = {109}, m = "invokeSuspend")
public final class b extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f60172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f60173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f60174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f60175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(w wVar, Continuation continuation, l lVar, boolean z10, boolean z11) {
        super(2, continuation);
        this.f60172b = wVar;
        this.f60173c = z10;
        this.f60174d = z11;
        this.f60175e = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.f60172b, continuation, this.f60175e, this.f60173c, this.f60174d);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60171a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        boolean z10 = this.f60174d;
        boolean z11 = this.f60173c;
        w wVar = this.f60172b;
        d dVar = new d(wVar, null, this.f60175e, z10, z11);
        this.f60171a = 1;
        Object objUseConnection$room_runtime_release = wVar.useConnection$room_runtime_release(z11, dVar, this);
        return objUseConnection$room_runtime_release == aVar ? aVar : objUseConnection$room_runtime_release;
    }
}
