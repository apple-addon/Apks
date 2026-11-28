package hk;

import bi.C10056H;
import bi.C10060L;
import bi.C10087z;
import dk.AbstractC18175c;
import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import fk.C18517F;
import fk.C18538a0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p135G5.C1555k;
import p150H.C1787a;
import p295O1.C4303q;
import p627ek.InterfaceC18338a;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;

/* JADX INFO: renamed from: hk.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18976I extends AbstractC18995b {

    /* JADX INFO: renamed from: g */
    public final C18830y f60835g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC18177e f60836h;

    /* JADX INFO: renamed from: j */
    public int f60837j;

    /* JADX INFO: renamed from: k */
    public boolean f60838k;

    public /* synthetic */ C18976I(AbstractC18808c abstractC18808c, C18830y c18830y, String str, int i10) {
        this(abstractC18808c, c18830y, (i10 & 4) != 0 ? null : str, (InterfaceC18177e) null);
    }

    @Override // hk.AbstractC18995b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public C18830y mo25171z() {
        return this.f60835g;
    }

    @Override // hk.AbstractC18995b, p627ek.InterfaceC18338a, p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: c */
    public void mo3436c(InterfaceC18177e descriptor) {
        Set setM14338u;
        C19981l.m26525g(descriptor, "descriptor");
        AbstractC18808c abstractC18808c = this.f60896d;
        if (C18969B.m25167c(descriptor, abstractC18808c) || (descriptor.getKind() instanceof AbstractC18175c)) {
            return;
        }
        C18969B.m25168d(descriptor, abstractC18808c);
        if (this.f60898f.f60489i) {
            Set<String> setM24718a = C18538a0.m24718a(descriptor);
            Map map = (Map) abstractC18808c.f60462c.m25247a(descriptor, C18969B.f60825a);
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = C10087z.f36821a;
            }
            setM14338u = C10060L.m14338u(setM24718a, setKeySet);
        } else {
            setM14338u = C18538a0.m24718a(descriptor);
        }
        for (String str : mo25171z().f60503a.keySet()) {
            if (!setM14338u.contains(str) && !C19981l.m26521c(str, this.f60897e)) {
                StringBuilder sbM3022h = C1787a.m3022h("Encountered an unknown key '", str, "' at element: ");
                sbM3022h.append(m1962w());
                sbM3022h.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                sbM3022h.append((Object) C4303q.m6516o(-1, mo25171z().toString()));
                throw C4303q.m6505d(-1, sbM3022h.toString());
            }
        }
    }

    @Override // hk.AbstractC18995b, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: e */
    public final InterfaceC18338a mo24117e(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        InterfaceC18177e interfaceC18177e = this.f60836h;
        if (descriptor != interfaceC18177e) {
            return super.mo24117e(descriptor);
        }
        AbstractC18817l abstractC18817lM25227y = m25227y();
        String strMo24201h = interfaceC18177e.mo24201h();
        if (abstractC18817lM25227y instanceof C18830y) {
            return new C18976I(this.f60896d, (C18830y) abstractC18817lM25227y, this.f60897e, interfaceC18177e);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C19966H c19966h = C19965G.f64588a;
        sb2.append(c19966h.mo26494b(C18830y.class).mo26515i());
        sb2.append(", but had ");
        sb2.append(c19966h.mo26494b(abstractC18817lM25227y.getClass()).mo26515i());
        sb2.append(" as the serialized body of ");
        sb2.append(strMo24201h);
        sb2.append(" at element: ");
        sb2.append(m1962w());
        throw C4303q.m6506e(sb2.toString(), abstractC18817lM25227y.toString(), -1);
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: r */
    public String mo1956r(InterfaceC18177e descriptor, int i10) {
        Object next;
        C19981l.m26525g(descriptor, "descriptor");
        AbstractC18808c abstractC18808c = this.f60896d;
        C18969B.m25168d(descriptor, abstractC18808c);
        String strMo24198e = descriptor.mo24198e(i10);
        if (this.f60898f.f60489i && !mo25171z().f60503a.keySet().contains(strMo24198e)) {
            C19981l.m26525g(abstractC18808c, "<this>");
            C19013s.a<Map<String, Integer>> aVar = C18969B.f60825a;
            C1555k c1555k = new C1555k(descriptor, 5, abstractC18808c);
            C19013s c19013s = abstractC18808c.f60462c;
            c19013s.getClass();
            Object objM25247a = c19013s.m25247a(descriptor, aVar);
            if (objM25247a == null) {
                objM25247a = c1555k.invoke();
                ConcurrentHashMap concurrentHashMap = c19013s.f60933a;
                Object concurrentHashMap2 = concurrentHashMap.get(descriptor);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(descriptor, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(aVar, objM25247a);
            }
            Map map = (Map) objM25247a;
            Iterator<T> it = mo25171z().f60503a.keySet().iterator();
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
        return strMo24198e;
    }

    @Override // hk.AbstractC18995b, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: t0 */
    public final boolean mo24120t0() {
        return !this.f60838k && super.mo24120t0();
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: v0 */
    public int mo24451v0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        while (this.f60837j < descriptor.mo24197d()) {
            int i10 = this.f60837j;
            this.f60837j = i10 + 1;
            String nestedName = mo1956r(descriptor, i10);
            C19981l.m26525g(nestedName, "nestedName");
            int i11 = this.f60837j - 1;
            boolean z10 = false;
            this.f60838k = false;
            boolean zContainsKey = mo25171z().containsKey(nestedName);
            AbstractC18808c abstractC18808c = this.f60896d;
            if (!zContainsKey) {
                boolean z11 = (abstractC18808c.f60460a.f60485e || descriptor.mo24202i(i11) || !descriptor.mo24200g(i11).mo24195b()) ? false : true;
                this.f60838k = z11;
                if (!z11) {
                    continue;
                }
            }
            if (this.f60898f.f60487g) {
                boolean zMo24202i = descriptor.mo24202i(i11);
                InterfaceC18177e interfaceC18177eMo24200g = descriptor.mo24200g(i11);
                if (!zMo24202i || interfaceC18177eMo24200g.mo24195b() || !(mo25170x(nestedName) instanceof C18828w)) {
                    if (C19981l.m26521c(interfaceC18177eMo24200g.getKind(), AbstractC18181i.b.f58487a) && (!interfaceC18177eMo24200g.mo24195b() || !(mo25170x(nestedName) instanceof C18828w))) {
                        AbstractC18817l abstractC18817lMo25170x = mo25170x(nestedName);
                        String strMo25048d = null;
                        AbstractC18803B abstractC18803B = abstractC18817lMo25170x instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817lMo25170x : null;
                        if (abstractC18803B != null) {
                            C18517F c18517f = C18818m.f60491a;
                            if (!(abstractC18803B instanceof C18828w)) {
                                strMo25048d = abstractC18803B.mo25048d();
                            }
                        }
                        if (strMo25048d != null) {
                            int iM25165a = C18969B.m25165a(interfaceC18177eMo24200g, abstractC18808c, strMo25048d);
                            if (!abstractC18808c.f60460a.f60485e && interfaceC18177eMo24200g.mo24195b()) {
                                z10 = true;
                            }
                            if (iM25165a != -3 || (!zMo24202i && !z10)) {
                            }
                        }
                    }
                }
            }
            return i11;
        }
        return -1;
    }

    @Override // hk.AbstractC18995b
    /* JADX INFO: renamed from: x */
    public AbstractC18817l mo25170x(String tag) {
        C19981l.m26525g(tag, "tag");
        return (AbstractC18817l) C10056H.m14322q(tag, mo25171z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18976I(AbstractC18808c json, C18830y value, String str, InterfaceC18177e interfaceC18177e) {
        super(json, value, str);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(value, "value");
        this.f60835g = value;
        this.f60836h = interfaceC18177e;
    }
}
