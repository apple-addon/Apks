package p168Hi;

import bi.C10085x;
import bi.C10087z;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1120P;
import p106Ei.InterfaceC1150k;
import p782nj.AbstractC20898m;
import p782nj.C20889d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Hi.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2000Y extends AbstractC20898m {

    /* JADX INFO: renamed from: b */
    public final InterfaceC1108D f6526b;

    /* JADX INFO: renamed from: c */
    public final C18164c f6527c;

    public C2000Y(InterfaceC1108D moduleDescriptor, C18164c fqName) {
        C19981l.m26525g(moduleDescriptor, "moduleDescriptor");
        C19981l.m26525g(fqName, "fqName");
        this.f6526b = moduleDescriptor;
        this.f6527c = fqName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r6.f67777a.contains(p782nj.AbstractC20888c.b.f67759a) != false) goto L9;
     */
    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        boolean zM27460a = kindFilter.m27460a(C20889d.f67765h);
        C10085x c10085x = C10085x.f36819a;
        if (zM27460a) {
            C18164c c18164c = this.f6527c;
            if (c18164c.f58406a.m24175c()) {
            }
            InterfaceC1108D interfaceC1108D = this.f6526b;
            Collection<C18164c> collectionMo1818s = interfaceC1108D.mo1818s(c18164c, interfaceC21233l);
            ArrayList arrayList = new ArrayList(collectionMo1818s.size());
            Iterator<C18164c> it = collectionMo1818s.iterator();
            while (it.hasNext()) {
                C18167f c18167fM24177f = it.next().f58406a.m24177f();
                if (interfaceC21233l.invoke(c18167fM24177f).booleanValue()) {
                    InterfaceC1120P interfaceC1120P = null;
                    if (!c18167fM24177f.f58415b) {
                        InterfaceC1120P interfaceC1120PMo1817o0 = interfaceC1108D.mo1817o0(c18164c.m24168a(c18167fM24177f));
                        if (!interfaceC1120PMo1817o0.isEmpty()) {
                            interfaceC1120P = interfaceC1120PMo1817o0;
                        }
                    }
                    C0236h.m484e(arrayList, interfaceC1120P);
                }
            }
            return arrayList;
        }
        return c10085x;
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        return C10087z.f36821a;
    }

    public final String toString() {
        return "subpackages of " + this.f6527c + " from " + this.f6526b;
    }
}
