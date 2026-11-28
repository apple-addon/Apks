package p170I;

import ai.C8531h;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p035Bd.C0354c;
import p253M0.C3587t;
import p292Nj.C4136x0;
import p292Nj.InterfaceC4119p;
import p292Nj.InterfaceC4124r0;
import p294O0.InterfaceC4280i;
import p345Q9.C4757a;
import p376Rj.C5508w;
import p436Uj.C6894u;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p984z0.C25628v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: I.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2067N implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6699a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6700b;

    public /* synthetic */ C2067N(int i10, int i11, Object obj) {
        this.f6699a = i11;
        this.f6700b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        List listM14465u0;
        switch (this.f6699a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C2069O) this.f6700b).m3417a((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 1:
                Set set = (Set) obj;
                while (true) {
                    C3587t c3587t = (C3587t) this.f6700b;
                    AtomicReference<Object> atomicReference = c3587t.f12065b;
                    Object obj3 = atomicReference.get();
                    if (obj3 == null) {
                        listM14465u0 = set;
                    } else if (obj3 instanceof Set) {
                        listM14465u0 = C10076o.m14390t(obj3, set);
                    } else {
                        if (!(obj3 instanceof List)) {
                            C25628v.m31961b("Unexpected notification");
                            throw new C8531h();
                        }
                        listM14465u0 = C10083v.m14465u0(C0354c.m568l(set), (Collection) obj3);
                    }
                    do {
                        if (atomicReference.compareAndSet(obj3, listM14465u0)) {
                            if (c3587t.m5562b()) {
                                c3587t.f12064a.invoke(new C2073Q(c3587t, 1));
                            }
                            return Unit.f64582a;
                        }
                    } while (atomicReference.get() == obj3);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                C4757a.m7041a((InterfaceC4280i) this.f6700b, (InterfaceC25604n) obj, C13017o.m16738m(7));
                return Unit.f64582a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                InterfaceC18310e.a aVar = (InterfaceC18310e.a) obj2;
                InterfaceC18310e.b<?> key = aVar.getKey();
                InterfaceC18310e.a aVar2 = ((C5508w) this.f6700b).f18778b.get(key);
                if (key == InterfaceC4124r0.a.f13827a) {
                    InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) aVar2;
                    InterfaceC4124r0 interfaceC4124r1 = (InterfaceC4124r0) aVar;
                    while (true) {
                        InterfaceC4124r0 parent = null;
                        if (interfaceC4124r1 == null) {
                            interfaceC4124r1 = null;
                        } else if (interfaceC4124r1 != interfaceC4124r0 && (interfaceC4124r1 instanceof C6894u)) {
                            InterfaceC4119p interfaceC4119p = (InterfaceC4119p) C4136x0.f13841b.get((C6894u) interfaceC4124r1);
                            if (interfaceC4119p != null) {
                                parent = interfaceC4119p.getParent();
                            }
                            interfaceC4124r1 = parent;
                        }
                    }
                    if (interfaceC4124r1 != interfaceC4124r0) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC4124r1 + ", expected child of " + interfaceC4124r0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (interfaceC4124r0 != null) {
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

    public /* synthetic */ C2067N(Object obj, int i10) {
        this.f6699a = i10;
        this.f6700b = obj;
    }
}
