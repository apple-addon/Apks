package N5;

import Nj.C1699g;
import android.os.Build;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", l = {BR.negativeOptionDrawable, BR.onClickListener}, m = "invokeSuspend")
public final class n0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super androidx.work.c.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f13092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.c f13093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.u f13094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(j0 j0Var, androidx.work.c cVar, androidx.work.impl.utils.u uVar, Continuation continuation) {
        super(2, continuation);
        this.f13092b = j0Var;
        this.f13093c = cVar;
        this.f13094d = uVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n0(this.f13092b, this.f13093c, this.f13094d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super androidx.work.c.a> continuation) {
        return ((n0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13091a;
        j0 j0Var = this.f13092b;
        androidx.work.c cVar = this.f13093c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            U5.z zVar = j0Var.f13051a;
            V5.c cVar2 = j0Var.f13055e;
            this.f13091a = 1;
            int i11 = androidx.work.impl.utils.s.f34123a;
            if (!zVar.f22184q || Build.VERSION.SDK_INT >= 31) {
                objF = Unit.f62964a;
            } else {
                V5.c.a aVar = cVar2.f23502d;
                kotlin.jvm.internal.l.f(aVar, "getMainThreadExecutor(...)");
                objF = C1699g.f(Ei.N.d(aVar), new androidx.work.impl.utils.r(cVar, zVar, this.f13094d, j0Var.f13052b, null), this);
                if (objF != obj2) {
                    objF = Unit.f62964a;
                }
            }
            if (objF != obj2) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        int i12 = p0.f13110a;
        M5.r.a().getClass();
        Zf.q<androidx.work.c.a> qVarStartWork = cVar.startWork();
        kotlin.jvm.internal.l.f(qVarStartWork, "startWork(...)");
        this.f13091a = 2;
        Object objA = p0.a(qVarStartWork, cVar, this);
        return objA == obj2 ? obj2 : objA;
    }
}
