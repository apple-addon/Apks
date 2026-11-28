package p168Hi;

import bi.C10083v;
import dj.C18167f;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1152l;
import p150H.C1808h0;
import p354Qi.C4819i;
import p354Qi.C4820j;
import p375Ri.C5457V;
import p375Ri.C5479v;
import p435Ui.InterfaceC6863x;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23575f;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23563Y;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: Hi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2002a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6528a;

    /* JADX INFO: renamed from: b */
    public final Object f6529b;

    public /* synthetic */ C2002a(Object obj, int i10) {
        this.f6528a = i10;
        this.f6529b = obj;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Collection<AbstractC23607z> collectionMo3337b;
        switch (this.f6528a) {
            case 0:
                AbstractC2008d abstractC2008d = (AbstractC2008d) ((C1808h0) this.f6529b).f5850b;
                ((AbstractC23843g) obj).mo30240f(abstractC2008d);
                return abstractC2008d.f6546b.invoke();
            case 1:
                InterfaceC6863x typeParameter = (InterfaceC6863x) obj;
                C19981l.m26525g(typeParameter, "typeParameter");
                C4820j c4820j = (C4820j) this.f6529b;
                Integer num = (Integer) c4820j.f16113d.get(typeParameter);
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                C4819i c4819i = c4820j.f16110a;
                C19981l.m26525g(c4819i, "<this>");
                C4819i c4819i2 = new C4819i(c4819i.f16106a, c4820j, c4819i.f16108c);
                InterfaceC1152l interfaceC1152l = c4820j.f16111b;
                return new C5457V(C0748c.m1366g(c4819i2, interfaceC1152l.getAnnotations()), typeParameter, c4820j.f16112c + iIntValue, interfaceC1152l);
            case 2:
                C18167f it = (C18167f) obj;
                C19981l.m26525g(it, "it");
                return ((C5479v) this.f6529b).m8106N(it);
            default:
                InterfaceC23563Y it2 = (InterfaceC23563Y) obj;
                C19981l.m26525g(it2, "it");
                ((AbstractC23575f) this.f6529b).getClass();
                AbstractC23575f abstractC23575f = it2 instanceof AbstractC23575f ? (AbstractC23575f) it2 : null;
                if (abstractC23575f != null) {
                    collectionMo3337b = C10083v.m14465u0(abstractC23575f.mo29907i(false), abstractC23575f.f78803b.invoke().f78804a);
                } else {
                    collectionMo3337b = it2.mo3337b();
                    C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
                }
                return collectionMo3337b;
        }
    }
}
