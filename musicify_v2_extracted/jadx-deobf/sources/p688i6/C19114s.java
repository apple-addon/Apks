package p688i6;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p729k6.InterfaceC19682b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: i6.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.request.ViewTargetRequestManager$dispose$1", m24904f = "ViewTargetRequestManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19114s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC19115t f61240a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19114s(ViewOnAttachStateChangeListenerC19115t viewOnAttachStateChangeListenerC19115t, Continuation<? super C19114s> continuation) {
        super(2, continuation);
        this.f61240a = viewOnAttachStateChangeListenerC19115t;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19114s(this.f61240a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19114s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        ViewOnAttachStateChangeListenerC19115t viewOnAttachStateChangeListenerC19115t = this.f61240a;
        C19113r c19113r = viewOnAttachStateChangeListenerC19115t.f61244d;
        if (c19113r != null) {
            c19113r.f61239e.mo6132a(null);
            InterfaceC19682b<?> interfaceC19682b = c19113r.f61237c;
            boolean z10 = interfaceC19682b instanceof InterfaceC9130B;
            AbstractC9187u abstractC9187u = c19113r.f61238d;
            if (z10) {
                abstractC9187u.mo12772d((InterfaceC9130B) interfaceC19682b);
            }
            abstractC9187u.mo12772d(c19113r);
        }
        viewOnAttachStateChangeListenerC19115t.f61244d = null;
        return Unit.f64582a;
    }
}
