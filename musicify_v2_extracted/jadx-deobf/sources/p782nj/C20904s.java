package p782nj;

import ai.C8535l;
import ai.C8543t;
import dj.C18167f;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p084Di.C0890m;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1137d0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p190Ij.C2430b;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23578g0;
import p903uj.C23586k0;

/* JADX INFO: renamed from: nj.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20904s implements InterfaceC20897l {

    /* JADX INFO: renamed from: b */
    public final InterfaceC20897l f67805b;

    /* JADX INFO: renamed from: c */
    public final C23586k0 f67806c;

    /* JADX INFO: renamed from: d */
    public HashMap f67807d;

    /* JADX INFO: renamed from: e */
    public final C8543t f67808e;

    public C20904s(InterfaceC20897l workerScope, C23586k0 givenSubstitutor) {
        C19981l.m26525g(workerScope, "workerScope");
        C19981l.m26525g(givenSubstitutor, "givenSubstitutor");
        this.f67805b = workerScope;
        C8535l.m11031b(new C0890m(givenSubstitutor, 1));
        AbstractC23578g0 abstractC23578g0M29939g = givenSubstitutor.m29939g();
        C19981l.m26524f(abstractC23578g0M29939g, "getSubstitution(...)");
        this.f67806c = C23586k0.m29936e(C2430b.m3836j(abstractC23578g0M29939g));
        this.f67808e = C8535l.m11031b(new C20903r(this, 0));
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo3364a() {
        return this.f67805b.mo3364a();
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return m27464i(this.f67805b.mo3365b(name, location));
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo3366c() {
        return this.f67805b.mo3366c();
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return (Collection) this.f67808e.getValue();
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        return this.f67805b.mo3319e();
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public final Collection<? extends InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return m27464i(this.f67805b.mo3367f(name, location));
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        InterfaceC1144h interfaceC1144hMo8065g = this.f67805b.mo8065g(name, location);
        if (interfaceC1144hMo8065g != null) {
            return (InterfaceC1144h) m27463h(interfaceC1144hMo8065g);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final <D extends InterfaceC1150k> D m27463h(D d10) {
        C23586k0 c23586k0 = this.f67806c;
        if (c23586k0.f78818a.mo25163e()) {
            return d10;
        }
        if (this.f67807d == null) {
            this.f67807d = new HashMap();
        }
        HashMap map = this.f67807d;
        C19981l.m26522d(map);
        Object objMo1847b = map.get(d10);
        if (objMo1847b == null) {
            if (!(d10 instanceof InterfaceC1137d0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d10).toString());
            }
            objMo1847b = ((InterfaceC1137d0) d10).mo1847b(c23586k0);
            if (objMo1847b == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d10 + " substitution fails");
            }
            map.put(d10, objMo1847b);
        }
        return (D) objMo1847b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final <D extends InterfaceC1150k> Collection<D> m27464i(Collection<? extends D> collection) {
        if (this.f67806c.f78818a.mo25163e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(m27463h((InterfaceC1150k) it.next()));
        }
        return linkedHashSet;
    }
}
