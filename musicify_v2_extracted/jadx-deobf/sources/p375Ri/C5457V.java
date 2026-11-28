package p375Ri;

import bi.C10077p;
import bi.C10085x;
import com.apple.android.music.library3.C12960X0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.InterfaceC1152l;
import p168Hi.AbstractC2010e;
import p291Ni.EnumC4015b;
import p354Qi.C4813c;
import p354Qi.C4816f;
import p354Qi.C4819i;
import p435Ui.InterfaceC6849j;
import p435Ui.InterfaceC6863x;
import p456Vi.C7242W;
import p456Vi.C7244Y;
import p456Vi.C7247a0;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23590m0;
import p903uj.EnumC23588l0;
import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: Ri.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5457V extends AbstractC2010e {

    /* JADX INFO: renamed from: l */
    public final C4819i f18603l;

    /* JADX INFO: renamed from: x */
    public final InterfaceC6863x f18604x;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5457V(C4819i c4819i, InterfaceC6863x javaTypeParameter, int i10, InterfaceC1152l interfaceC1152l) {
        C19981l.m26525g(javaTypeParameter, "javaTypeParameter");
        C4813c c4813c = c4819i.f16106a;
        super(c4813c.f16071a, interfaceC1152l, new C4816f(c4819i, javaTypeParameter, false), javaTypeParameter.getName(), EnumC23596p0.INVARIANT, false, i10, c4813c.f16083m);
        this.f18603l = c4819i;
        this.f18604x = javaTypeParameter;
    }

    @Override // p168Hi.AbstractC2022n
    /* JADX INFO: renamed from: M0 */
    public final List<AbstractC23607z> mo3341M0(List<? extends AbstractC23607z> list) {
        C5457V c5457v;
        C7244Y c7244y;
        AbstractC23607z abstractC23607z;
        AbstractC23607z abstractC23607zM9704b;
        C4819i c4819i = this.f18603l;
        C7244Y c7244y2 = c4819i.f16106a.f16088r;
        c7244y2.getClass();
        List<? extends AbstractC23607z> list2 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        for (AbstractC23607z abstractC23607z2 : list2) {
            C7242W c7242w = C7242W.f24599a;
            C19981l.m26525g(abstractC23607z2, "<this>");
            if (C23590m0.m29945c(abstractC23607z2, c7242w, null)) {
                c5457v = this;
                c7244y = c7244y2;
                abstractC23607z = abstractC23607z2;
            } else {
                c5457v = this;
                c7244y = c7244y2;
                abstractC23607z = abstractC23607z2;
                abstractC23607zM9704b = c7244y.m9704b(new C7247a0(c5457v, false, c4819i, EnumC4015b.TYPE_PARAMETER_BOUNDS, false), abstractC23607z, C10085x.f36819a, null, false);
                if (abstractC23607zM9704b == null) {
                }
                arrayList.add(abstractC23607zM9704b);
                this = c5457v;
                c7244y2 = c7244y;
            }
            abstractC23607zM9704b = abstractC23607z;
            arrayList.add(abstractC23607zM9704b);
            this = c5457v;
            c7244y2 = c7244y;
        }
        return arrayList;
    }

    @Override // p168Hi.AbstractC2022n
    /* JADX INFO: renamed from: N0 */
    public final void mo3327N0(AbstractC23607z type) {
        C19981l.m26525g(type, "type");
    }

    @Override // p168Hi.AbstractC2022n
    /* JADX INFO: renamed from: O0 */
    public final List<AbstractC23607z> mo3328O0() {
        Collection<InterfaceC6849j> upperBounds = this.f18604x.getUpperBounds();
        boolean zIsEmpty = upperBounds.isEmpty();
        C4819i c4819i = this.f18603l;
        if (zIsEmpty) {
            return C0354c.m568l(C23542C.m29868a(c4819i.f16106a.f16085o.f6462d.m773e(), c4819i.f16106a.f16085o.f6462d.m784p()));
        }
        Collection<InterfaceC6849j> collection = upperBounds;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(c4819i.f16109d.m8486d((InterfaceC6849j) it.next(), C12960X0.m16706h(EnumC23588l0.COMMON, false, this, 3)));
        }
        return arrayList;
    }
}
