package p520Z2;

import ai.C8541r;
import androidx.glance.appwidget.AbstractC9045a;
import bi.C10077p;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetManager$addAllReceiversAndProvidersToPreferences$2", m24904f = "GlanceAppWidgetManager.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8131k0 extends AbstractC18781i implements InterfaceC21237p<AbstractC4310e, Continuation<? super AbstractC4310e>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f28184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f28185b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8131k0(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f28185b = arrayList;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C8131k0 c8131k0 = new C8131k0(this.f28185b, continuation);
        c8131k0.f28184a = obj;
        return c8131k0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC4310e abstractC4310e, Continuation<? super AbstractC4310e> continuation) {
        return ((C8131k0) create(abstractC4310e, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306aM6539d = ((AbstractC4310e) this.f28184a).m6539d();
        AbstractC4310e.a<Set<String>> aVar = C8128j0.f28173g;
        ArrayList<AbstractC9045a> arrayList = this.f28185b;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AbstractC9045a) it.next()).getClass().getName());
        }
        c4306aM6539d.m6537h(aVar, C10083v.m14433R0(arrayList2));
        for (AbstractC9045a abstractC9045a : arrayList) {
            C8128j0.a aVar2 = C8128j0.f28170d;
            aVar2.getClass();
            String canonicalName = abstractC9045a.getClass().getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("no receiver name");
            }
            AbstractC4310e.a<?> aVarM10654a = C8128j0.a.m10654a(aVar2, canonicalName);
            String canonicalName2 = abstractC9045a.getF52966c().getClass().getCanonicalName();
            if (canonicalName2 == null) {
                throw new IllegalArgumentException("no provider name");
            }
            c4306aM6539d.m6538i(aVarM10654a, canonicalName2);
        }
        return c4306aM6539d.m6540e();
    }
}
