package Z2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager$addAllReceiversAndProvidersToPreferences$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2763k0 extends p150gi.i implements p308oi.p<O2.e, Continuation<? super O2.e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f27792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f27793b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2763k0(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f27793b = arrayList;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2763k0 c2763k0 = new C2763k0(this.f27793b, continuation);
        c2763k0.f27792a = obj;
        return c2763k0;
    }

    @Override // p308oi.p
    public final Object invoke(O2.e eVar, Continuation<? super O2.e> continuation) {
        return ((C2763k0) create(eVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        O2.a aVarD = ((O2.e) this.f27792a).d();
        O2.e.a<Set<String>> aVar2 = C2761j0.f27781g;
        ArrayList<androidx.glance.appwidget.a> arrayList = this.f27793b;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((androidx.glance.appwidget.a) it.next()).getClass().getName());
        }
        aVarD.h(aVar2, p042bi.v.R0(arrayList2));
        for (androidx.glance.appwidget.a aVar3 : arrayList) {
            C2761j0.a aVar4 = C2761j0.f27778d;
            aVar4.getClass();
            String canonicalName = aVar3.getClass().getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("no receiver name");
            }
            O2.e.a<?> aVarA = C2761j0.a.a(aVar4, canonicalName);
            String canonicalName2 = aVar3.getF51578c().getClass().getCanonicalName();
            if (canonicalName2 == null) {
                throw new IllegalArgumentException("no provider name");
            }
            aVarD.i(aVarA, canonicalName2);
        }
        return aVarD.e();
    }
}
