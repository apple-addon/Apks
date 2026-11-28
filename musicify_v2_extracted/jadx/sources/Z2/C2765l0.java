package Z2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager$cleanReceivers$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2765l0 extends p150gi.i implements p308oi.p<O2.e, Continuation<? super O2.e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f27809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set<String> f27810b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2765l0(Set<String> set, Continuation<? super C2765l0> continuation) {
        super(2, continuation);
        this.f27810b = set;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2765l0 c2765l0 = new C2765l0(this.f27810b, continuation);
        c2765l0.f27809a = obj;
        return c2765l0;
    }

    @Override // p308oi.p
    public final Object invoke(O2.e eVar, Continuation<? super O2.e> continuation) {
        return ((C2765l0) create(eVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        O2.e eVar = (O2.e) this.f27809a;
        Set set = (Set) eVar.c(C2761j0.f27781g);
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : set) {
                if (!this.f27810b.contains((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                O2.a aVarD = eVar.d();
                aVarD.h(C2761j0.f27781g, p042bi.L.s(set, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    aVarD.g(C2761j0.a.a(C2761j0.f27778d, (String) it.next()));
                }
                return aVarD.e();
            }
        }
        return eVar;
    }
}
