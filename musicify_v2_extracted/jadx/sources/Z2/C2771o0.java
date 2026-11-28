package Z2;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager$updateReceiver$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2771o0 extends p150gi.i implements p308oi.p<O2.e, Continuation<? super O2.e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f27838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27840c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2771o0(String str, String str2, Continuation<? super C2771o0> continuation) {
        super(2, continuation);
        this.f27839b = str;
        this.f27840c = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2771o0 c2771o0 = new C2771o0(this.f27839b, this.f27840c, continuation);
        c2771o0.f27838a = obj;
        return c2771o0;
    }

    @Override // p308oi.p
    public final Object invoke(O2.e eVar, Continuation<? super O2.e> continuation) {
        return ((C2771o0) create(eVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        O2.e eVar = (O2.e) this.f27838a;
        O2.a aVarD = eVar.d();
        O2.e.a<Set<String>> aVar2 = C2761j0.f27781g;
        Set set = (Set) eVar.c(aVar2);
        if (set == null) {
            set = p042bi.z.f36260a;
        }
        String str = this.f27839b;
        aVarD.i(aVar2, p042bi.L.v(set, str));
        aVarD.i(C2761j0.a.a(C2761j0.f27778d, str), this.f27840c);
        return aVarD.e();
    }
}
