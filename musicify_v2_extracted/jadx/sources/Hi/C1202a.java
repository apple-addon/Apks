package Hi;

import Ei.InterfaceC1079l;
import H.C1166h0;
import Ri.C2042v;
import java.util.Collection;
import p426uj.AbstractC6314f;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Hi.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1202a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6468b;

    public /* synthetic */ C1202a(Object obj, int i10) {
        this.f6467a = i10;
        this.f6468b = obj;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Collection<AbstractC6333z> collectionB;
        switch (this.f6467a) {
            case 0:
                AbstractC1205d abstractC1205d = (AbstractC1205d) ((C1166h0) this.f6468b).f5804b;
                ((vj.g) obj).f(abstractC1205d);
                return abstractC1205d.f6484b.invoke();
            case 1:
                Ui.x typeParameter = (Ui.x) obj;
                kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
                Qi.j jVar = (Qi.j) this.f6468b;
                Integer num = (Integer) jVar.f15914d.get(typeParameter);
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                Qi.i iVar = jVar.f15911a;
                kotlin.jvm.internal.l.g(iVar, "<this>");
                Qi.i iVar2 = new Qi.i(iVar.f15907a, jVar, iVar.f15909c);
                InterfaceC1079l interfaceC1079l = jVar.f15912b;
                return new Ri.V(D1.c.g(iVar2, interfaceC1079l.getAnnotations()), typeParameter, jVar.f15913c + iIntValue, interfaceC1079l);
            case 2:
                p087dj.f it = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return ((C2042v) this.f6468b).N(it);
            default:
                p426uj.Y it2 = (p426uj.Y) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                ((AbstractC6314f) this.f6468b).getClass();
                AbstractC6314f abstractC6314f = it2 instanceof AbstractC6314f ? (AbstractC6314f) it2 : null;
                if (abstractC6314f != null) {
                    collectionB = p042bi.v.u0(abstractC6314f.i(false), abstractC6314f.f77047b.invoke().f77048a);
                } else {
                    collectionB = it2.b();
                    kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
                }
                return collectionB;
        }
    }
}
