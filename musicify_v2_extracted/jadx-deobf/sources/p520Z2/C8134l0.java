package p520Z2;

import ai.C8541r;
import bi.C10060L;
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

/* JADX INFO: renamed from: Z2.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetManager$cleanReceivers$2", m24904f = "GlanceAppWidgetManager.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8134l0 extends AbstractC18781i implements InterfaceC21237p<AbstractC4310e, Continuation<? super AbstractC4310e>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f28202a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Set<String> f28203b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8134l0(Set<String> set, Continuation<? super C8134l0> continuation) {
        super(2, continuation);
        this.f28203b = set;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C8134l0 c8134l0 = new C8134l0(this.f28203b, continuation);
        c8134l0.f28202a = obj;
        return c8134l0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC4310e abstractC4310e, Continuation<? super AbstractC4310e> continuation) {
        return ((C8134l0) create(abstractC4310e, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        AbstractC4310e abstractC4310e = (AbstractC4310e) this.f28202a;
        Set set = (Set) abstractC4310e.mo6534c(C8128j0.f28173g);
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : set) {
                if (!this.f28203b.contains((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                C4306a c4306aM6539d = abstractC4310e.m6539d();
                c4306aM6539d.m6537h(C8128j0.f28173g, C10060L.m14336s(set, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c4306aM6539d.m6536g(C8128j0.a.m10654a(C8128j0.f28170d, (String) it.next()));
                }
                return c4306aM6539d.m6540e();
            }
        }
        return abstractC4310e;
    }
}
