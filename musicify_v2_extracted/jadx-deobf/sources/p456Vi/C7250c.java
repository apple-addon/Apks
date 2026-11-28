package p456Vi;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p195J3.C2491c;
import p291Ni.C4037x;
import p395Si.C6216i;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.C23854r;
import p918vj.InterfaceC23838b;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25199j;
import p960xj.InterfaceC25201l;

/* JADX INFO: renamed from: Vi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7250c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24618a;

    /* JADX INFO: renamed from: b */
    public final Object f24619b;

    public /* synthetic */ C7250c(Object obj, int i10) {
        this.f24618a = i10;
        this.f24619b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC23563Y interfaceC23563YMo25035p0;
        AbstractC7252d.a aVar;
        switch (this.f24618a) {
            case 0:
                C23854r c23854r = C23854r.f79693a;
                AbstractC7252d.a it = (AbstractC7252d.a) obj;
                C19981l.m26525g(it, "it");
                AbstractC7252d abstractC7252d = (AbstractC7252d) this.f24619b;
                boolean z10 = ((C7247a0) abstractC7252d).f24614e;
                InterfaceC25195f receiver = it.f24621a;
                if (z10 && receiver != null) {
                    C19981l.m26525g(receiver, "$receiver");
                    if (!(receiver instanceof AbstractC23607z)) {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(receiver);
                        sb2.append(", ");
                        throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
                    }
                    if (receiver instanceof C6216i) {
                        return null;
                    }
                }
                if (receiver == null || (interfaceC23563YMo25035p0 = c23854r.mo25035p0(receiver)) == null) {
                    return null;
                }
                if (!(interfaceC23563YMo25035p0 instanceof InterfaceC23563Y)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(interfaceC23563YMo25035p0);
                    sb3.append(", ");
                    throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC23563YMo25035p0.getClass(), sb3).toString());
                }
                List<InterfaceC1143g0> parameters = interfaceC23563YMo25035p0.getParameters();
                C19981l.m26524f(parameters, "getParameters(...)");
                List<InterfaceC1143g0> list = parameters;
                C19981l.m26525g(receiver, "$receiver");
                if (!(receiver instanceof AbstractC23607z)) {
                    StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb4.append(receiver);
                    sb4.append(", ");
                    throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb4).toString());
                }
                List<InterfaceC23572d0> listMo25158y = ((AbstractC23607z) receiver).mo25158y();
                Iterator<T> it2 = list.iterator();
                Iterator<T> it3 = listMo25158y.iterator();
                ArrayList arrayList = new ArrayList(Math.min(C10077p.m14397A(list, 10), C10077p.m14397A(listMo25158y, 10)));
                while (it2.hasNext() && it3.hasNext()) {
                    InterfaceC25201l interfaceC25201l = (InterfaceC25201l) it2.next();
                    AbstractC23594o0 abstractC23594o0M30224o = InterfaceC23838b.a.m30224o(c23854r, (InterfaceC25199j) it3.next());
                    C4037x c4037x = it.f24622b;
                    if (abstractC23594o0M30224o == null) {
                        aVar = new AbstractC7252d.a(null, c4037x, interfaceC25201l);
                    } else {
                        abstractC7252d.getClass();
                        aVar = new AbstractC7252d.a(abstractC23594o0M30224o, ((C7247a0) abstractC7252d).m9710e().m6094b(c4037x, abstractC23594o0M30224o.getAnnotations()), interfaceC25201l);
                    }
                    arrayList.add(aVar);
                }
                return arrayList;
            default:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                C7882g.m10332a(record, (C7880e) this.f24619b);
                return Unit.f64582a;
        }
    }
}
