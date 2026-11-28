package G5;

import Pj.t;
import android.app.Activity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", f = "WindowInfoTrackerImpl.kt", l = {62}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<t<? super n>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f5049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f5050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Activity activity, Continuation<? super l> continuation) {
        super(2, continuation);
        this.f5049c = mVar;
        this.f5050d = activity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        l lVar = new l(this.f5049c, this.f5050d, continuation);
        lVar.f5048b = obj;
        return lVar;
    }

    @Override // p308oi.p
    public final Object invoke(t<? super n> tVar, Continuation<? super Unit> continuation) {
        return ((l) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f5047a;
        if (i10 == 0) {
            r.b(obj);
            t tVar = (t) this.f5048b;
            j jVar = new j(tVar);
            m mVar = this.f5049c;
            ((H5.a) mVar.f5051a).a(this.f5050d, new p007a5.i(), jVar);
            k kVar = new k(mVar, 0, jVar);
            this.f5047a = 1;
            if (Pj.r.a(tVar, kVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
