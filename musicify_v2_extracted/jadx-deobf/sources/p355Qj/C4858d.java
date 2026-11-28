package p355Qj;

import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4694t;
import p376Rj.AbstractC5492g;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4858d<T> extends AbstractC5492g<T> {

    /* JADX INFO: renamed from: d */
    public final AbstractC18781i f16285d;

    /* JADX WARN: Multi-variable type inference failed */
    public C4858d(InterfaceC21237p<? super InterfaceC4694t<? super T>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        super(interfaceC18310e, i10, enumC4675a);
        this.f16285d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [gi.i, oi.p] */
    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: f */
    public Object mo7099f(InterfaceC4694t<? super T> interfaceC4694t, Continuation<? super Unit> continuation) {
        Object objInvoke = this.f16285d.invoke(interfaceC4694t, continuation);
        return objInvoke == EnumC18475a.COROUTINE_SUSPENDED ? objInvoke : Unit.f64582a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: g */
    public AbstractC5492g<T> mo7100g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return new C4858d(this.f16285d, interfaceC18310e, i10, enumC4675a);
    }

    @Override // p376Rj.AbstractC5492g
    public final String toString() {
        return "block[" + this.f16285d + "] -> " + super.toString();
    }
}
