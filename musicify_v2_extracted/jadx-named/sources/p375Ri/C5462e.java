package p375Ri;

import bi.C10075n;
import bi.C10080s;
import bi.C10085x;
import bi.C10087z;
import dj.C18167f;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p063Cj.C0651a;
import p067D1.C0767v;
import p089E1.C0984s;
import p106Ei.InterfaceC1105A;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p435Ui.InterfaceC6859t;
import p782nj.C20889d;
import p782nj.C20899n;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ri.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5462e implements InterfaceC20897l {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f18615f = {C19965G.f64588a.mo26499g(new C19993x(C5462e.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b */
    public final C4819i f18616b;

    /* JADX INFO: renamed from: c */
    public final C5483z f18617c;

    /* JADX INFO: renamed from: d */
    public final C5439C f18618d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23366i f18619e;

    public C5462e(C4819i c4819i, InterfaceC6859t interfaceC6859t, C5483z packageFragment) {
        C19981l.m26525g(packageFragment, "packageFragment");
        this.f18616b = c4819i;
        this.f18617c = packageFragment;
        this.f18618d = new C5439C(c4819i, interfaceC6859t, packageFragment);
        C23360c c23360c = c4819i.f16106a.f16071a;
        C5461d c5461d = new C5461d(this, 0);
        c23360c.getClass();
        this.f18619e = new C23360c.h(c23360c, c5461d);
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo3364a() {
        InterfaceC20897l[] interfaceC20897lArrM8089h = m8089h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArrM8089h) {
            C10080s.m14400D(interfaceC20897l.mo3364a(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f18618d.mo3364a());
        return linkedHashSet;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        m8090i(name, location);
        InterfaceC20897l[] interfaceC20897lArrM8089h = m8089h();
        this.f18618d.mo3365b(name, location);
        Collection collectionM1247a = C10085x.f36819a;
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArrM8089h) {
            collectionM1247a = C0651a.m1247a(collectionM1247a, interfaceC20897l.mo3365b(name, location));
        }
        return collectionM1247a == null ? C10087z.f36821a : collectionM1247a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo3366c() {
        InterfaceC20897l[] interfaceC20897lArrM8089h = m8089h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArrM8089h) {
            C10080s.m14400D(interfaceC20897l.mo3366c(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f18618d.mo3366c());
        return linkedHashSet;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        InterfaceC20897l[] interfaceC20897lArrM8089h = m8089h();
        Collection<InterfaceC1150k> collectionMo3318d = this.f18618d.mo3318d(kindFilter, interfaceC21233l);
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArrM8089h) {
            collectionMo3318d = C0651a.m1247a(collectionMo3318d, interfaceC20897l.mo3318d(kindFilter, interfaceC21233l));
        }
        return collectionMo3318d == null ? C10087z.f36821a : collectionMo3318d;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        HashSet hashSetM27461a = C20899n.m27461a(C10075n.m14351K(m8089h()));
        if (hashSetM27461a == null) {
            return null;
        }
        hashSetM27461a.addAll(this.f18618d.mo3319e());
        return hashSetM27461a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        m8090i(name, location);
        InterfaceC20897l[] interfaceC20897lArrM8089h = m8089h();
        Collection<InterfaceC1131a0> collectionMo3367f = this.f18618d.mo3367f(name, location);
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArrM8089h) {
            collectionMo3367f = C0651a.m1247a(collectionMo3367f, interfaceC20897l.mo3367f(name, location));
        }
        return collectionMo3367f == null ? C10087z.f36821a : collectionMo3367f;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        m8090i(name, location);
        C5439C c5439c = this.f18618d;
        c5439c.getClass();
        InterfaceC1144h interfaceC1144h = null;
        InterfaceC1138e interfaceC1138eM8072v = c5439c.m8072v(name, null);
        if (interfaceC1138eM8072v != null) {
            return interfaceC1138eM8072v;
        }
        for (InterfaceC20897l interfaceC20897l : m8089h()) {
            InterfaceC1144h interfaceC1144hMo8065g = interfaceC20897l.mo8065g(name, location);
            if (interfaceC1144hMo8065g != null) {
                if (!(interfaceC1144hMo8065g instanceof InterfaceC1146i) || !((InterfaceC1105A) interfaceC1144hMo8065g).mo1226h0()) {
                    return interfaceC1144hMo8065g;
                }
                if (interfaceC1144h == null) {
                    interfaceC1144h = interfaceC1144hMo8065g;
                }
            }
        }
        return interfaceC1144h;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC20897l[] m8089h() {
        return (InterfaceC20897l[]) C0767v.m1395f(this.f18619e, f18615f[0]);
    }

    /* JADX INFO: renamed from: i */
    public final void m8090i(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        C4813c c4813c = this.f18616b.f16106a;
        C0984s.m1704f(c4813c.f16084n, location, this.f18617c, name);
    }

    public final String toString() {
        return "scope for " + this.f18617c;
    }
}
