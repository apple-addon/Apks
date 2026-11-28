package p782nj;

import bi.C10075n;
import bi.C10080s;
import bi.C10085x;
import bi.C10087z;
import dj.C18167f;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p063Cj.C0651a;
import p085Dj.C0907d;
import p106Ei.InterfaceC1105A;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: nj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20887b implements InterfaceC20897l {

    /* JADX INFO: renamed from: b */
    public final String f67755b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20897l[] f67756c;

    /* JADX INFO: renamed from: nj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC20897l m27458a(String debugName, Iterable iterable) {
            C19981l.m26525g(debugName, "debugName");
            C0907d c0907d = new C0907d();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                InterfaceC20897l interfaceC20897l = (InterfaceC20897l) it.next();
                if (interfaceC20897l != InterfaceC20897l.b.f67795b) {
                    if (interfaceC20897l instanceof C20887b) {
                        C10080s.m14401E(c0907d, ((C20887b) interfaceC20897l).f67756c);
                    } else {
                        c0907d.add(interfaceC20897l);
                    }
                }
            }
            int i10 = c0907d.f2981a;
            if (i10 != 0) {
                return i10 != 1 ? new C20887b(debugName, (InterfaceC20897l[]) c0907d.toArray(new InterfaceC20897l[0])) : (InterfaceC20897l) c0907d.get(0);
            }
            return InterfaceC20897l.b.f67795b;
        }
    }

    public C20887b(String str, InterfaceC20897l[] interfaceC20897lArr) {
        this.f67755b = str;
        this.f67756c = interfaceC20897lArr;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo3364a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC20897l interfaceC20897l : this.f67756c) {
            C10080s.m14400D(interfaceC20897l.mo3364a(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        InterfaceC20897l[] interfaceC20897lArr = this.f67756c;
        int length = interfaceC20897lArr.length;
        if (length == 0) {
            return C10085x.f36819a;
        }
        if (length == 1) {
            return interfaceC20897lArr[0].mo3365b(name, location);
        }
        Collection collectionM1247a = null;
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArr) {
            collectionM1247a = C0651a.m1247a(collectionM1247a, interfaceC20897l.mo3365b(name, location));
        }
        return collectionM1247a == null ? C10087z.f36821a : collectionM1247a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo3366c() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC20897l interfaceC20897l : this.f67756c) {
            C10080s.m14400D(interfaceC20897l.mo3366c(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        InterfaceC20897l[] interfaceC20897lArr = this.f67756c;
        int length = interfaceC20897lArr.length;
        if (length == 0) {
            return C10085x.f36819a;
        }
        if (length == 1) {
            return interfaceC20897lArr[0].mo3318d(kindFilter, interfaceC21233l);
        }
        Collection<InterfaceC1150k> collectionM1247a = null;
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArr) {
            collectionM1247a = C0651a.m1247a(collectionM1247a, interfaceC20897l.mo3318d(kindFilter, interfaceC21233l));
        }
        return collectionM1247a == null ? C10087z.f36821a : collectionM1247a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        return C20899n.m27461a(C10075n.m14351K(this.f67756c));
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        InterfaceC20897l[] interfaceC20897lArr = this.f67756c;
        int length = interfaceC20897lArr.length;
        if (length == 0) {
            return C10085x.f36819a;
        }
        if (length == 1) {
            return interfaceC20897lArr[0].mo3367f(name, location);
        }
        Collection<InterfaceC1131a0> collectionM1247a = null;
        for (InterfaceC20897l interfaceC20897l : interfaceC20897lArr) {
            collectionM1247a = C0651a.m1247a(collectionM1247a, interfaceC20897l.mo3367f(name, location));
        }
        return collectionM1247a == null ? C10087z.f36821a : collectionM1247a;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        InterfaceC1144h interfaceC1144h = null;
        for (InterfaceC20897l interfaceC20897l : this.f67756c) {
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

    public final String toString() {
        return this.f67755b;
    }
}
