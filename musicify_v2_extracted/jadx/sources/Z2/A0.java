package Z2;

import androidx.glance.appwidget.protobuf.AbstractC2900x;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.LayoutConfiguration$save$2", f = "WidgetLayout.kt", l = {}, m = "invokeSuspend", v = 1)
public final class A0 extends p150gi.i implements p308oi.p<p049c3.f, Continuation<? super p049c3.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f27622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2792z0 f27623b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(C2792z0 c2792z0, Continuation<? super A0> continuation) {
        super(2, continuation);
        this.f27623b = c2792z0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        A0 a10 = new A0(this.f27623b, continuation);
        a10.f27622a = obj;
        return a10;
    }

    @Override // p308oi.p
    public final Object invoke(p049c3.f fVar, Continuation<? super p049c3.f> continuation) {
        return ((A0) create(fVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        p049c3.f fVar = (p049c3.f) this.f27622a;
        AbstractC2900x.a aVar2 = (AbstractC2900x.a) fVar.i(AbstractC2900x.f.NEW_BUILDER);
        if (!aVar2.f31384a.equals(fVar)) {
            aVar2.f();
            AbstractC2900x.a.g(aVar2.f31385b, fVar);
        }
        c3.f.a aVar3 = (c3.f.a) aVar2;
        int iW = ((p049c3.f) aVar3.f31385b).w();
        aVar3.f();
        p049c3.f.t((p049c3.f) aVar3.f31385b, iW);
        aVar3.f();
        p049c3.f.s((p049c3.f) aVar3.f31385b);
        C2792z0 c2792z0 = this.f27623b;
        for (Map.Entry entry : c2792z0.f27937b.entrySet()) {
            p049c3.h hVar = (p049c3.h) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (c2792z0.f27940e.contains(new Integer(iIntValue))) {
                c3.g.a aVarV = p049c3.g.v();
                aVarV.f();
                p049c3.g.r((p049c3.g) aVarV.f31385b, hVar);
                aVarV.f();
                p049c3.g.s((p049c3.g) aVarV.f31385b, iIntValue);
                aVar3.f();
                p049c3.f.r((p049c3.f) aVar3.f31385b, aVarV.c());
            }
        }
        return aVar3.c();
    }
}
