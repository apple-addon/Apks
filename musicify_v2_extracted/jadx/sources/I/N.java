package I;

import Nj.C1733x0;
import Nj.InterfaceC1717p;
import Nj.InterfaceC1721r0;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p506z0.C7003v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6635b;

    public /* synthetic */ N(int i10, int i11, Object obj) {
        this.f6634a = i11;
        this.f6635b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        List listU0;
        switch (this.f6634a) {
            case 0:
                ((Integer) obj2).getClass();
                ((O) this.f6635b).a((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 1:
                Set set = (Set) obj;
                while (true) {
                    M0.t tVar = (M0.t) this.f6635b;
                    AtomicReference<Object> atomicReference = tVar.f11925b;
                    Object obj3 = atomicReference.get();
                    if (obj3 == null) {
                        listU0 = set;
                    } else if (obj3 instanceof Set) {
                        listU0 = p042bi.o.t(obj3, set);
                    } else {
                        if (!(obj3 instanceof List)) {
                            C7003v.b("Unexpected notification");
                            throw new p020ai.h();
                        }
                        listU0 = p042bi.v.u0(Bd.c.l(set), (Collection) obj3);
                    }
                    do {
                        if (atomicReference.compareAndSet(obj3, listU0)) {
                            if (tVar.b()) {
                                tVar.f11924a.invoke(new Q(tVar, 1));
                            }
                            return Unit.f62964a;
                        }
                    } while (atomicReference.get() == obj3);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                Q9.a.a((O0.i) this.f6635b, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(7));
                return Unit.f62964a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                ei.e.a aVar = (ei.e.a) obj2;
                ei.e.b<?> key = aVar.getKey();
                ei.e.a aVar2 = ((Rj.w) this.f6635b).f18537b.get(key);
                if (key == InterfaceC1721r0.a.f13653a) {
                    InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) aVar2;
                    InterfaceC1721r0 interfaceC1721r1 = (InterfaceC1721r0) aVar;
                    while (true) {
                        InterfaceC1721r0 parent = null;
                        if (interfaceC1721r1 == null) {
                            interfaceC1721r1 = null;
                        } else if (interfaceC1721r1 != interfaceC1721r0 && (interfaceC1721r1 instanceof Uj.u)) {
                            InterfaceC1717p interfaceC1717p = (InterfaceC1717p) C1733x0.f13667b.get((Uj.u) interfaceC1721r1);
                            if (interfaceC1717p != null) {
                                parent = interfaceC1717p.getParent();
                            }
                            interfaceC1721r1 = parent;
                        }
                    }
                    if (interfaceC1721r1 != interfaceC1721r0) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC1721r1 + ", expected child of " + interfaceC1721r0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (interfaceC1721r0 != null) {
                        iIntValue++;
                    }
                } else if (aVar != aVar2) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
        }
    }

    public /* synthetic */ N(Object obj, int i10) {
        this.f6634a = i10;
        this.f6635b = obj;
    }
}
