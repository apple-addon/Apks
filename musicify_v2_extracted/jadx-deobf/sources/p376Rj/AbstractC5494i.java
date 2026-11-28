package p376Rj;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p093E5.C1001c;
import p292Nj.C4040A;
import p292Nj.C4135x;
import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4694t;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p436Uj.C6868C;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Rj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5494i<S, T> extends AbstractC5492g<T> {

    /* JADX INFO: renamed from: d */
    public final InterfaceC4864g<S> f18721d;

    public AbstractC5494i(int i10, EnumC4675a enumC4675a, InterfaceC4864g interfaceC4864g, InterfaceC18310e interfaceC18310e) {
        super(interfaceC18310e, i10, enumC4675a);
        this.f18721d = interfaceC4864g;
    }

    @Override // p376Rj.AbstractC5492g, p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super Unit> continuation) {
        if (this.f18716b == -3) {
            InterfaceC18310e context = continuation.getContext();
            Boolean bool = Boolean.FALSE;
            C4135x c4135x = new C4135x(0);
            InterfaceC18310e interfaceC18310e = this.f18715a;
            InterfaceC18310e interfaceC18310ePlus = !((Boolean) interfaceC18310e.fold(bool, c4135x)).booleanValue() ? context.plus(interfaceC18310e) : C4040A.m6118a(context, interfaceC18310e, false);
            if (C19981l.m26521c(interfaceC18310ePlus, context)) {
                Object objMo8117k = mo8117k(interfaceC4866h, continuation);
                return objMo8117k == EnumC18475a.COROUTINE_SUSPENDED ? objMo8117k : Unit.f64582a;
            }
            InterfaceC18309d.a aVar = InterfaceC18309d.a.f58861a;
            if (C19981l.m26521c(interfaceC18310ePlus.get(aVar), context.get(aVar))) {
                InterfaceC18310e context2 = continuation.getContext();
                if (!(interfaceC4866h instanceof C5510y) && !(interfaceC4866h instanceof C5505t)) {
                    interfaceC4866h = new C5485B(interfaceC4866h, context2);
                }
                Object objM1722d = C1001c.m1722d(interfaceC18310ePlus, interfaceC4866h, C6868C.m9238b(interfaceC18310ePlus), new C5493h(this, null), continuation);
                return objM1722d == EnumC18475a.COROUTINE_SUSPENDED ? objM1722d : Unit.f64582a;
            }
        }
        Object objCollect = super.collect(interfaceC4866h, continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: f */
    public final Object mo7099f(InterfaceC4694t<? super T> interfaceC4694t, Continuation<? super Unit> continuation) {
        Object objMo8117k = mo8117k(new C5510y(interfaceC4694t), continuation);
        return objMo8117k == EnumC18475a.COROUTINE_SUSPENDED ? objMo8117k : Unit.f64582a;
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo8117k(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super Unit> continuation);

    @Override // p376Rj.AbstractC5492g
    public final String toString() {
        return this.f18721d + " -> " + super.toString();
    }
}
