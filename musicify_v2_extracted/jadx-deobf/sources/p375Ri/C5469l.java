package p375Ri;

import bi.C10060L;
import bi.C10076o;
import bi.C10077p;
import dj.C18167f;
import fj.C18499q;
import fj.C18504v;
import fj.C18505w;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p040Bi.C0426q;
import p040Bi.C0428s;
import p067D1.C0748c;
import p106Ei.InterfaceC1143g0;
import p149Gj.C1732w;
import p435Ui.InterfaceC6863x;
import p803oi.InterfaceC21222a;
import p858ri.AbstractC22997a;
import p903uj.AbstractC23607z;
import p980yi.AbstractC25488p;
import p980yi.C25467e0;
import sj.AbstractC23226q;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ri.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5469l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18639a;

    /* JADX INFO: renamed from: b */
    public final Object f18640b;

    public /* synthetic */ C5469l(Object obj, int i10) {
        this.f18639a = i10;
        this.f18640b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws IllegalAccessException {
        Object obj = this.f18640b;
        switch (this.f18639a) {
            case 0:
                C5471n c5471n = (C5471n) obj;
                ArrayList<InterfaceC6863x> typeParameters = c5471n.f18654h.getTypeParameters();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(typeParameters, 10));
                for (InterfaceC6863x interfaceC6863x : typeParameters) {
                    InterfaceC1143g0 interfaceC1143g0Mo7093a = c5471n.f18656k.f16107b.mo7093a(interfaceC6863x);
                    if (interfaceC1143g0Mo7093a == null) {
                        throw new AssertionError("Parameter " + interfaceC6863x + " surely belongs to class " + c5471n.f18654h + ", so it must be resolved");
                    }
                    arrayList.add(interfaceC1143g0Mo7093a);
                }
                return arrayList;
            case 1:
                C18499q c18499q = (C18499q) obj;
                c18499q.getClass();
                C18505w c18505w = c18499q.f59745d;
                c18505w.getClass();
                C18505w c18505w2 = new C18505w();
                C19971b c19971bM1378s = C0748c.m1378s(C18505w.class.getDeclaredFields());
                while (c19971bM1378s.hasNext()) {
                    Field field = (Field) c19971bM1378s.next();
                    if ((field.getModifiers() & 8) == 0) {
                        field.setAccessible(true);
                        Object obj2 = field.get(c18505w);
                        AbstractC22997a abstractC22997a = obj2 instanceof AbstractC22997a ? (AbstractC22997a) obj2 : null;
                        if (abstractC22997a != null) {
                            String name = field.getName();
                            C19981l.m26524f(name, "getName(...)");
                            C1732w.m2973E(name, "is", false);
                            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(C18505w.class);
                            String name2 = field.getName();
                            StringBuilder sb2 = new StringBuilder("get");
                            String name3 = field.getName();
                            C19981l.m26524f(name3, "getName(...)");
                            if (name3.length() > 0) {
                                char upperCase = Character.toUpperCase(name3.charAt(0));
                                String strSubstring = name3.substring(1);
                                C19981l.m26524f(strSubstring, "substring(...)");
                                name3 = upperCase + strSubstring;
                            }
                            sb2.append(name3);
                            new C19993x(interfaceC23815dMo26494b, name2, sb2.toString());
                            field.set(c18505w2, new C18504v(abstractC22997a.f76874a, c18505w2));
                        }
                    }
                }
                int i10 = C18499q.f59744f;
                c18505w2.mo24688l(C10060L.m14338u(c18505w2.mo24681h(), C10076o.m14390t(C0428s.a.f1527p, C0428s.a.f1528q)));
                Unit unit = Unit.f64582a;
                c18505w2.f59779a = true;
                return new C18499q(c18505w2);
            case 2:
                AbstractC23226q abstractC23226q = (AbstractC23226q) obj;
                Set<C18167f> setMo29517n = abstractC23226q.mo29517n();
                if (setMo29517n == null) {
                    return null;
                }
                return C10060L.m14338u(C10060L.m14338u(abstractC23226q.m29523m(), abstractC23226q.f77492c.mo29529e()), setMo29517n);
            default:
                AbstractC25488p abstractC25488p = (AbstractC25488p) obj;
                AbstractC23607z returnType = abstractC25488p.mo31588r().getReturnType();
                C19981l.m26522d(returnType);
                return new C25467e0(returnType, new C0426q(abstractC25488p, 3));
        }
    }
}
