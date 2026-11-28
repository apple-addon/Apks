package p782nj;

import bi.C10085x;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1150k;
import p271Mi.InterfaceC3765a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: nj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20893h extends AbstractC20898m {

    /* JADX INFO: renamed from: b */
    public final InterfaceC20897l f67788b;

    public C20893h(InterfaceC20897l workerScope) {
        C19981l.m26525g(workerScope, "workerScope");
        this.f67788b = workerScope;
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo3364a() {
        return this.f67788b.mo3364a();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo3366c() {
        return this.f67788b.mo3366c();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection mo3318d(C20889d kindFilter, InterfaceC21233l interfaceC21233l) {
        Collection collection;
        C19981l.m26525g(kindFilter, "kindFilter");
        int i10 = C20889d.f67769l & kindFilter.f67778b;
        C20889d c20889d = i10 == 0 ? null : new C20889d(i10, kindFilter.f67777a);
        if (c20889d == null) {
            collection = C10085x.f36819a;
        } else {
            Collection<InterfaceC1150k> collectionMo3318d = this.f67788b.mo3318d(c20889d, interfaceC21233l);
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionMo3318d) {
                if (obj instanceof InterfaceC1146i) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        return this.f67788b.mo3319e();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        InterfaceC1144h interfaceC1144hMo8065g = this.f67788b.mo8065g(name, location);
        if (interfaceC1144hMo8065g != null) {
            InterfaceC1138e interfaceC1138e = interfaceC1144hMo8065g instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo8065g : null;
            if (interfaceC1138e != null) {
                return interfaceC1138e;
            }
            if (interfaceC1144hMo8065g instanceof InterfaceC1141f0) {
                return (InterfaceC1141f0) interfaceC1144hMo8065g;
            }
        }
        return null;
    }

    public final String toString() {
        return "Classes from " + this.f67788b;
    }
}
