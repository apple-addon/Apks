package p520Z2;

import ai.C8541r;
import androidx.glance.appwidget.protobuf.AbstractC9121x;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p574c3.C10126f;
import p574c3.C10127g;
import p574c3.C10128h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.LayoutConfiguration$save$2", m24904f = "WidgetLayout.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8050A0 extends AbstractC18781i implements InterfaceC21237p<C10126f, Continuation<? super C10126f>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f28014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8170z0 f28015b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8050A0(C8170z0 c8170z0, Continuation<? super C8050A0> continuation) {
        super(2, continuation);
        this.f28015b = c8170z0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C8050A0 c8050a0 = new C8050A0(this.f28015b, continuation);
        c8050a0.f28014a = obj;
        return c8050a0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C10126f c10126f, Continuation<? super C10126f> continuation) {
        return ((C8050A0) create(c10126f, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C10126f c10126f = (C10126f) this.f28014a;
        AbstractC9121x.a aVar = (AbstractC9121x.a) c10126f.mo12753i(AbstractC9121x.f.NEW_BUILDER);
        if (!aVar.f31849a.equals(c10126f)) {
            aVar.m12760f();
            AbstractC9121x.a.m12757g(aVar.f31850b, c10126f);
        }
        C10126f.a aVar2 = (C10126f.a) aVar;
        int iM14650w = ((C10126f) aVar2.f31850b).m14650w();
        aVar2.m12760f();
        C10126f.m14646t((C10126f) aVar2.f31850b, iM14650w);
        aVar2.m12760f();
        C10126f.m14645s((C10126f) aVar2.f31850b);
        C8170z0 c8170z0 = this.f28015b;
        for (Map.Entry entry : c8170z0.f28332b.entrySet()) {
            C10128h c10128h = (C10128h) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (c8170z0.f28335e.contains(new Integer(iIntValue))) {
                C10127g.a aVarM14654v = C10127g.m14654v();
                aVarM14654v.m12760f();
                C10127g.m14652r((C10127g) aVarM14654v.f31850b, c10128h);
                aVarM14654v.m12760f();
                C10127g.m14653s((C10127g) aVarM14654v.f31850b, iIntValue);
                aVar2.m12760f();
                C10126f.m14644r((C10126f) aVar2.f31850b, aVarM14654v.m12758c());
            }
        }
        return aVar2.m12758c();
    }
}
