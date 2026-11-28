package p168Hi;

import bi.C10077p;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p659gj.C18789h;
import p738kj.C19955d;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;
import p980yi.C25467e0;
import p980yi.C25493s;
import p980yi.C25494t;
import p980yi.C25499y;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: Hi.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2003a0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6530a;

    /* JADX INFO: renamed from: b */
    public final Object f6531b;

    /* JADX INFO: renamed from: c */
    public final Object f6532c;

    public /* synthetic */ C2003a0(Object obj, int i10, Object obj2) {
        this.f6530a = i10;
        this.f6531b = obj;
        this.f6532c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f6532c;
        Object obj2 = this.f6531b;
        switch (this.f6530a) {
            case 0:
                C2005b0 c2005b0 = (C2005b0) obj2;
                InterfaceC23369l interfaceC23369l = c2005b0.f6537g0;
                InterfaceC1136d interfaceC1136d = (InterfaceC1136d) obj;
                InterfaceC1441g annotations = interfaceC1136d.getAnnotations();
                InterfaceC1132b.a kind = interfaceC1136d.getKind();
                C19981l.m26524f(kind, "getKind(...)");
                InterfaceC1141f0 interfaceC1141f0 = c2005b0.f6538h0;
                InterfaceC1133b0 interfaceC1133b0Mo1225h = interfaceC1141f0.mo1225h();
                C19981l.m26524f(interfaceC1133b0Mo1225h, "getSource(...)");
                C2005b0 c2005b1 = new C2005b0(interfaceC23369l, c2005b0.f6538h0, interfaceC1136d, c2005b0, annotations, kind, interfaceC1133b0Mo1225h);
                C2005b0.f6535k0.getClass();
                C23586k0 c23586k0M29935d = interfaceC1141f0.mo1875r() == null ? null : C23586k0.m29935d(interfaceC1141f0.mo1874H());
                if (c23586k0M29935d == null) {
                    return null;
                }
                InterfaceC1127X interfaceC1127XMo1852L = interfaceC1136d.mo1852L();
                AbstractC2012f abstractC2012fMo1847b = interfaceC1127XMo1852L != null ? interfaceC1127XMo1852L.mo1847b(c23586k0M29935d) : null;
                List<InterfaceC1127X> listMo1858w0 = interfaceC1136d.mo1858w0();
                C19981l.m26524f(listMo1858w0, "getContextReceiverParameters(...)");
                List<InterfaceC1127X> list = listMo1858w0;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC1127X) it.next()).mo1847b(c23586k0M29935d));
                }
                List<InterfaceC1143g0> listMo1230n = interfaceC1141f0.mo1230n();
                List<InterfaceC1157n0> listMo1855g = c2005b0.mo1855g();
                AbstractC23607z abstractC23607z = c2005b0.f6408g;
                C19981l.m26522d(abstractC23607z);
                c2005b1.mo3278Q0(null, abstractC2012fMo1847b, arrayList, listMo1230n, listMo1855g, abstractC23607z, EnumC1106B.FINAL, interfaceC1141f0.getVisibility());
                return c2005b1;
            default:
                C25499y.a aVar = (C25499y.a) obj2;
                Collection<AbstractC23607z> collectionMo3337b = aVar.m31638b().mo1227i().mo3337b();
                C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
                ArrayList arrayList2 = new ArrayList(collectionMo3337b.size());
                for (AbstractC23607z abstractC23607z2 : collectionMo3337b) {
                    C19981l.m26522d(abstractC23607z2);
                    arrayList2.add(new C25467e0(abstractC23607z2, new C25493s(abstractC23607z2, aVar, (C25499y) obj)));
                }
                InterfaceC1138e interfaceC1138eM31638b = aVar.m31638b();
                C18167f c18167f = AbstractC0422m.f1448e;
                if (!AbstractC0422m.m766b(interfaceC1138eM31638b, C0428s.a.f1508a) && !AbstractC0422m.m766b(interfaceC1138eM31638b, C0428s.a.f1510b)) {
                    if (arrayList2.isEmpty()) {
                        arrayList2.add(new C25467e0(C19955d.m26451e(aVar.m31638b()).m773e(), C25494t.f87693a));
                    } else {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            EnumC1140f kind2 = C18789h.m24927c(((C25467e0) it2.next()).f87629a).getKind();
                            C19981l.m26524f(kind2, "getKind(...)");
                            if (kind2 == EnumC1140f.INTERFACE || kind2 == EnumC1140f.ANNOTATION_CLASS) {
                            }
                        }
                        arrayList2.add(new C25467e0(C19955d.m26451e(aVar.m31638b()).m773e(), C25494t.f87693a));
                    }
                }
                return C0236h.m487h(arrayList2);
        }
    }
}
