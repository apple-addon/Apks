package p980yi;

import bi.C10083v;
import fj.C18499q;
import ge.C18745o;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19972c;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.AbstractC19984o;
import kotlin.jvm.internal.AbstractC19986q;
import kotlin.jvm.internal.AbstractC19990u;
import kotlin.jvm.internal.AbstractC19992w;
import kotlin.jvm.internal.AbstractC19994y;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19979j;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19978i;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p515Yi.C8003h;
import p515Yi.C8014s;
import p552aj.C8556g;
import p583cj.C10367a;
import p583cj.C10371e;
import p583cj.C10372f;
import p583cj.C10374h;
import p626ej.AbstractC18314b;
import p626ej.C18316d;
import p626ej.C18318f;
import p626ej.C18322j;
import p626ej.InterfaceC18328p;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;
import p959xi.C25189c;
import vi.InterfaceC23815d;
import vi.InterfaceC23817f;
import vi.InterfaceC23818g;
import vi.InterfaceC23820i;
import vi.InterfaceC23821j;
import vi.InterfaceC23824m;
import vi.InterfaceC23825n;
import vi.InterfaceC23826o;

/* JADX INFO: renamed from: yi.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C25479k0 extends C19966H {
    /* JADX INFO: renamed from: k */
    public static AbstractC25437E m31610k(AbstractC19972c abstractC19972c) {
        InterfaceC23817f owner = abstractC19972c.getOwner();
        return owner instanceof AbstractC25437E ? (AbstractC25437E) owner : C25472h.f87642b;
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: a */
    public final InterfaceC23818g mo26493a(C19979j c19979j) {
        AbstractC25437E container = m31610k(c19979j);
        String name = c19979j.getName();
        String signature = c19979j.getSignature();
        Object boundReceiver = c19979j.getBoundReceiver();
        C19981l.m26525g(container, "container");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(signature, "signature");
        return new C25440H(container, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: b */
    public final InterfaceC23815d mo26494b(Class cls) {
        return C25470g.m31606a(cls);
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: c */
    public final InterfaceC23817f mo26495c(Class jClass) {
        Object objPutIfAbsent;
        C18745o c18745o = C25470g.f87640a;
        C19981l.m26525g(jClass, "jClass");
        C18745o c18745o2 = C25470g.f87641b;
        c18745o2.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c18745o2.f60351b;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = ((InterfaceC21233l) c18745o2.f60350a).invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        return (InterfaceC23817f) objInvoke;
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: d */
    public final InterfaceC23820i mo26496d(AbstractC19984o abstractC19984o) {
        return new C25442J(m31610k(abstractC19984o), abstractC19984o.getName(), abstractC19984o.getSignature(), abstractC19984o.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: e */
    public final InterfaceC23821j mo26497e(AbstractC19986q abstractC19986q) {
        return new C25444L(m31610k(abstractC19986q), abstractC19986q.getName(), abstractC19986q.getSignature(), abstractC19986q.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: f */
    public final InterfaceC23824m mo26498f(AbstractC19990u abstractC19990u) {
        return new C25455X(m31610k(abstractC19990u), abstractC19990u.getName(), abstractC19990u.getSignature(), abstractC19990u.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: g */
    public final InterfaceC23825n mo26499g(AbstractC19992w abstractC19992w) {
        return new C25456Y(m31610k(abstractC19992w), abstractC19992w.getName(), abstractC19992w.getSignature(), abstractC19992w.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: h */
    public final InterfaceC23826o mo26500h(AbstractC19994y abstractC19994y) {
        return new C25457Z(m31610k(abstractC19994y), abstractC19994y.getName(), abstractC19994y.getSignature());
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: i */
    public final String mo26501i(InterfaceC19978i interfaceC19978i) throws C18322j {
        C25440H c25440hM31623b;
        Metadata metadata = (Metadata) interfaceC19978i.getClass().getAnnotation(Metadata.class);
        C25440H c25440h = null;
        if (metadata != null) {
            String[] strArrM26486d1 = metadata.m26486d1();
            if (strArrM26486d1.length == 0) {
                strArrM26486d1 = null;
            }
            if (strArrM26486d1 != null) {
                String[] strings = metadata.m26487d2();
                C18318f c18318f = C10374h.f37944a;
                C19981l.m26525g(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(C10367a.m14856a(strArrM26486d1));
                C18318f c18318f2 = C10374h.f37944a;
                C10372f c10372fM14867g = C10374h.m14867g(byteArrayInputStream, strings);
                C8003h.a aVar = C8003h.f27533X;
                C18318f c18318f3 = C10374h.f37944a;
                aVar.getClass();
                C18316d c18316d = new C18316d(byteArrayInputStream);
                InterfaceC18328p interfaceC18328p = (InterfaceC18328p) aVar.mo10460a(c18316d, c18318f3);
                try {
                    c18316d.m24356a(0);
                    AbstractC18314b.m24336b(interfaceC18328p);
                    Pair pair = new Pair(c10372fM14867g, (C8003h) interfaceC18328p);
                    C10372f c10372f = (C10372f) pair.component1();
                    C8003h c8003h = (C8003h) pair.component2();
                    C10371e c10371e = new C10371e(metadata.m26489mv(), (metadata.m26491xi() & 8) != 0);
                    Class<?> cls = interfaceC19978i.getClass();
                    C8014s c8014s = c8003h.f27536M;
                    C19981l.m26524f(c8014s, "getTypeTable(...)");
                    c25440h = new C25440H(C25472h.f87642b, (InterfaceC1131a0) C25489p0.m31627f(cls, c8003h, c10372f, new C8556g(c8014s), c10371e, C25189c.f85998a));
                } catch (C18322j e10) {
                    e10.f58917a = interfaceC18328p;
                    throw e10;
                }
            }
        }
        if (c25440h == null || (c25440hM31623b = C25489p0.m31623b(c25440h)) == null) {
            return super.mo26501i(interfaceC19978i);
        }
        C18499q c18499q = C25483m0.f87671a;
        InterfaceC1168v interfaceC1168vM31592x = c25440hM31623b.mo31588r();
        StringBuilder sb2 = new StringBuilder();
        C25483m0.m31612a(interfaceC1168vM31592x, sb2);
        List<InterfaceC1157n0> listMo1855g = interfaceC1168vM31592x.mo1855g();
        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
        C10083v.m14452h0(listMo1855g, sb2, ", ", "(", ")", C25481l0.f87669a, 48);
        sb2.append(" -> ");
        AbstractC23607z returnType = interfaceC1168vM31592x.getReturnType();
        C19981l.m26522d(returnType);
        sb2.append(C25483m0.m31615d(returnType));
        return sb2.toString();
    }

    @Override // kotlin.jvm.internal.C19966H
    /* JADX INFO: renamed from: j */
    public final String mo26502j(AbstractC19983n abstractC19983n) {
        return mo26501i(abstractC19983n);
    }
}
