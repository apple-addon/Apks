package hk;

import H.C1151a;
import fk.C4956a0;
import gk.AbstractC5005c;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class I extends AbstractC5020b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gk.y f59274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p088dk.e f59275h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f59277k;

    public /* synthetic */ I(AbstractC5005c abstractC5005c, gk.y yVar, String str, int i10) {
        this(abstractC5005c, yVar, (i10 & 4) != 0 ? null : str, (p088dk.e) null);
    }

    @Override // hk.AbstractC5020b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public gk.y z() {
        return this.f59274g;
    }

    @Override // hk.AbstractC5020b, ek.a, ek.b
    public void c(p088dk.e descriptor) {
        Set setU;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        AbstractC5005c abstractC5005c = this.f59334d;
        if (B.c(descriptor, abstractC5005c) || (descriptor.getKind() instanceof p088dk.c)) {
            return;
        }
        B.d(descriptor, abstractC5005c);
        if (this.f59336f.f58929i) {
            Set<String> setA = C4956a0.a(descriptor);
            Map map = (Map) abstractC5005c.f58902c.a(descriptor, B.f59264a);
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = p042bi.z.f36260a;
            }
            setU = p042bi.L.u(setA, setKeySet);
        } else {
            setU = C4956a0.a(descriptor);
        }
        for (String str : z().f58943a.keySet()) {
            if (!setU.contains(str) && !kotlin.jvm.internal.l.c(str, this.f59335e)) {
                StringBuilder sbH = C1151a.h("Encountered an unknown key '", str, "' at element: ");
                sbH.append(w());
                sbH.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                sbH.append((Object) O1.q.o(-1, z().toString()));
                throw O1.q.d(-1, sbH.toString());
            }
        }
    }

    @Override // hk.AbstractC5020b, ek.c
    public final ek.a e(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        p088dk.e eVar = this.f59275h;
        if (descriptor != eVar) {
            return super.e(descriptor);
        }
        gk.l lVarY = y();
        String strH = eVar.h();
        if (lVarY instanceof gk.y) {
            return new I(this.f59334d, (gk.y) lVarY, this.f59335e, eVar);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        sb2.append(h3.b(gk.y.class).i());
        sb2.append(", but had ");
        sb2.append(h3.b(lVarY.getClass()).i());
        sb2.append(" as the serialized body of ");
        sb2.append(strH);
        sb2.append(" at element: ");
        sb2.append(w());
        throw O1.q.e(sb2.toString(), lVarY.toString(), -1);
    }

    @Override // Ei.q0
    public String r(p088dk.e descriptor, int i10) {
        Object next;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        AbstractC5005c abstractC5005c = this.f59334d;
        B.d(descriptor, abstractC5005c);
        String strE = descriptor.e(i10);
        if (this.f59336f.f58929i && !z().f58943a.keySet().contains(strE)) {
            kotlin.jvm.internal.l.g(abstractC5005c, "<this>");
            C5036s.a<Map<String, Integer>> aVar = B.f59264a;
            G5.k kVar = new G5.k(descriptor, 5, abstractC5005c);
            C5036s c5036s = abstractC5005c.f58902c;
            c5036s.getClass();
            Object objA = c5036s.a(descriptor, aVar);
            if (objA == null) {
                objA = kVar.invoke();
                ConcurrentHashMap concurrentHashMap = c5036s.f59371a;
                Object concurrentHashMap2 = concurrentHashMap.get(descriptor);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(descriptor, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(aVar, objA);
            }
            Map map = (Map) objA;
            Iterator<T> it = z().f58943a.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Integer num = (Integer) map.get((String) next);
                if (num != null && num.intValue() == i10) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return str;
            }
        }
        return strE;
    }

    @Override // hk.AbstractC5020b, ek.c
    public final boolean t0() {
        return !this.f59277k && super.t0();
    }

    @Override // ek.a
    public int v0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        while (this.f59276j < descriptor.d()) {
            int i10 = this.f59276j;
            this.f59276j = i10 + 1;
            String nestedName = r(descriptor, i10);
            kotlin.jvm.internal.l.g(nestedName, "nestedName");
            int i11 = this.f59276j - 1;
            boolean z10 = false;
            this.f59277k = false;
            boolean zContainsKey = z().containsKey(nestedName);
            AbstractC5005c abstractC5005c = this.f59334d;
            if (!zContainsKey) {
                boolean z11 = (abstractC5005c.f58900a.f58925e || descriptor.i(i11) || !descriptor.g(i11).b()) ? false : true;
                this.f59277k = z11;
                if (!z11) {
                    continue;
                }
            }
            if (this.f59336f.f58927g) {
                boolean zI = descriptor.i(i11);
                p088dk.e eVarG = descriptor.g(i11);
                if (!zI || eVarG.b() || !(x(nestedName) instanceof gk.w)) {
                    if (kotlin.jvm.internal.l.c(eVarG.getKind(), dk.i.b.f56975a) && (!eVarG.b() || !(x(nestedName) instanceof gk.w))) {
                        gk.l lVarX = x(nestedName);
                        String strD = null;
                        gk.B b10 = lVarX instanceof gk.B ? (gk.B) lVarX : null;
                        if (b10 != null) {
                            fk.F f10 = gk.m.f58931a;
                            if (!(b10 instanceof gk.w)) {
                                strD = b10.d();
                            }
                        }
                        if (strD != null) {
                            int iA = B.a(eVarG, abstractC5005c, strD);
                            if (!abstractC5005c.f58900a.f58925e && eVarG.b()) {
                                z10 = true;
                            }
                            if (iA != -3 || (!zI && !z10)) {
                            }
                        }
                    }
                }
            }
            return i11;
        }
        return -1;
    }

    @Override // hk.AbstractC5020b
    public gk.l x(String tag) {
        kotlin.jvm.internal.l.g(tag, "tag");
        return (gk.l) p042bi.H.q(tag, z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(AbstractC5005c json, gk.y value, String str, p088dk.e eVar) {
        super(json, value, str);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(value, "value");
        this.f59274g = value;
        this.f59275h = eVar;
    }
}
