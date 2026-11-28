package Ri;

import Ei.InterfaceC1079l;
import Hi.AbstractC1206e;
import Ni.EnumC1676b;
import Vi.W;
import Vi.Y;
import Vi.a0;
import com.apple.android.music.library3.X0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.l0;
import p426uj.m0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends AbstractC1206e {
    public final Qi.i l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Ui.x f18365x;

    /* JADX WARN: Illegal instructions before constructor call */
    public V(Qi.i iVar, Ui.x javaTypeParameter, int i10, InterfaceC1079l interfaceC1079l) {
        kotlin.jvm.internal.l.g(javaTypeParameter, "javaTypeParameter");
        Qi.c cVar = iVar.f15907a;
        super(cVar.f15874a, interfaceC1079l, new Qi.f(iVar, javaTypeParameter, false), javaTypeParameter.getName(), p0.INVARIANT, false, i10, cVar.f15885m);
        this.l = iVar;
        this.f18365x = javaTypeParameter;
    }

    @Override // Hi.AbstractC1215n
    public final List<AbstractC6333z> M0(List<? extends AbstractC6333z> list) {
        V v9;
        Y y10;
        AbstractC6333z abstractC6333z;
        AbstractC6333z abstractC6333zB;
        Qi.i iVar = this.l;
        Y y11 = iVar.f15907a.f15890r;
        y11.getClass();
        List<? extends AbstractC6333z> list2 = list;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
        for (AbstractC6333z abstractC6333z2 : list2) {
            W w = W.f24280a;
            kotlin.jvm.internal.l.g(abstractC6333z2, "<this>");
            if (m0.c(abstractC6333z2, w, null)) {
                v9 = this;
                y10 = y11;
                abstractC6333z = abstractC6333z2;
            } else {
                v9 = this;
                y10 = y11;
                abstractC6333z = abstractC6333z2;
                abstractC6333zB = y10.b(new a0(v9, false, iVar, EnumC1676b.TYPE_PARAMETER_BOUNDS, false), abstractC6333z, p042bi.x.f36258a, null, false);
                if (abstractC6333zB == null) {
                }
                arrayList.add(abstractC6333zB);
                this = v9;
                y11 = y10;
            }
            abstractC6333zB = abstractC6333z;
            arrayList.add(abstractC6333zB);
            this = v9;
            y11 = y10;
        }
        return arrayList;
    }

    @Override // Hi.AbstractC1215n
    public final void N0(AbstractC6333z type) {
        kotlin.jvm.internal.l.g(type, "type");
    }

    @Override // Hi.AbstractC1215n
    public final List<AbstractC6333z> O0() {
        Collection<Ui.j> upperBounds = this.f18365x.getUpperBounds();
        boolean zIsEmpty = upperBounds.isEmpty();
        Qi.i iVar = this.l;
        if (zIsEmpty) {
            return Bd.c.l(p426uj.C.a(iVar.f15907a.f15887o.f6405d.e(), iVar.f15907a.f15887o.f6405d.p()));
        }
        Collection<Ui.j> collection = upperBounds;
        ArrayList arrayList = new ArrayList(p042bi.p.A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(iVar.f15910d.d((Ui.j) it.next(), X0.h(l0.COMMON, false, this, 3)));
        }
        return arrayList;
    }
}
