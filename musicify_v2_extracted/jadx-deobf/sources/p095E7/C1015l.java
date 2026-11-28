package p095E7;

import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p152H1.C1865a;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p376Rj.C5496k;
import p376Rj.C5501p;
import p376Rj.C5502q;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: E7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1015l implements InterfaceC4864g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3237a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3238b;

    public C1015l(C5496k c5496k) {
        this.f3238b = c5496k;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [gi.i, oi.q] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h interfaceC4866h, Continuation continuation) {
        switch (this.f3237a) {
            case 0:
                Object objCollect = ((C5496k) this.f3238b).collect(new C1014k(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            default:
                C5502q c5502q = new C5502q((AbstractC18781i) this.f3238b, interfaceC4866h, null);
                C5501p c5501p = new C5501p(continuation, continuation.getContext());
                Object objM3096l = C1865a.m3096l(c5501p, true, c5501p, c5502q);
                return objM3096l == EnumC18475a.COROUTINE_SUSPENDED ? objM3096l : Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1015l(InterfaceC21238q interfaceC21238q) {
        this.f3238b = (AbstractC18781i) interfaceC21238q;
    }
}
