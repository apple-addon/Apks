package p782nj;

import bi.C10085x;
import dj.C18167f;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0905b;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: nj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20898m implements InterfaceC20897l {
    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public Set<C18167f> mo3364a() {
        Collection<InterfaceC1150k> collectionMo3318d = mo3318d(C20889d.f67773p, C0905b.f2979a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo3318d) {
            if (obj instanceof InterfaceC1131a0) {
                C18167f name = ((InterfaceC1131a0) obj).getName();
                C19981l.m26524f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return C10085x.f36819a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public Set<C18167f> mo3366c() {
        Collection<InterfaceC1150k> collectionMo3318d = mo3318d(C20889d.f67774q, C0905b.f2979a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo3318d) {
            if (obj instanceof InterfaceC1131a0) {
                C18167f name = ((InterfaceC1131a0) obj).getName();
                C19981l.m26524f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return C10085x.f36819a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public Set<C18167f> mo3319e() {
        return null;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public Collection<? extends InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return C10085x.f36819a;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return null;
    }
}
