package sj;

import bi.C10080s;
import bi.C10083v;
import bi.C10087z;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p089E1.C0984s;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1144h;
import p148Gi.InterfaceC1705b;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p476Wi.C7502p;
import p515Yi.C8003h;
import p515Yi.C8006k;
import p515Yi.C8008m;
import p515Yi.C8012q;
import p515Yi.C8014s;
import p515Yi.C8017v;
import p552aj.AbstractC8550a;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p782nj.C20889d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p838qj.C22856l;
import p838qj.C22858n;

/* JADX INFO: renamed from: sj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23229t extends AbstractC23226q {

    /* JADX INFO: renamed from: g */
    public final InterfaceC1113I f77512g;

    /* JADX INFO: renamed from: h */
    public final String f77513h;

    /* JADX INFO: renamed from: i */
    public final C18164c f77514i;

    public C23229t(InterfaceC1113I packageDescriptor, C8006k proto, InterfaceC8552c nameResolver, AbstractC8550a metadataVersion, C7502p c7502p, C22856l components, String debugName, InterfaceC21222a interfaceC21222a) {
        C19981l.m26525g(packageDescriptor, "packageDescriptor");
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(metadataVersion, "metadataVersion");
        C19981l.m26525g(components, "components");
        C19981l.m26525g(debugName, "debugName");
        C8014s c8014s = proto.f27575g;
        C19981l.m26524f(c8014s, "getTypeTable(...)");
        C8556g c8556g = new C8556g(c8014s);
        C8557h c8557h = C8557h.f29597b;
        C8017v c8017v = proto.f27576h;
        C19981l.m26524f(c8017v, "getVersionRequirementTable(...)");
        C22858n c22858nM29162a = components.m29162a(packageDescriptor, nameResolver, c8556g, C8557h.a.m11053a(c8017v), metadataVersion, c7502p);
        List<C8003h> list = proto.f27572d;
        C19981l.m26524f(list, "getFunctionList(...)");
        List<C8008m> list2 = proto.f27573e;
        C19981l.m26524f(list2, "getPropertyList(...)");
        List<C8012q> list3 = proto.f27574f;
        C19981l.m26524f(list3, "getTypeAliasList(...)");
        super(c22858nM29162a, list, list2, list3, interfaceC21222a);
        this.f77512g = packageDescriptor;
        this.f77513h = debugName;
        this.f77514i = packageDescriptor.mo1823c();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection mo3318d(C20889d kindFilter, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        Collection collectionM29522i = m29522i(kindFilter, interfaceC21233l, EnumC3767c.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<InterfaceC1705b> iterable = this.f77491b.f76176a.f76165k;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1705b> it = iterable.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(it.next().mo1214b(this.f77514i), arrayList);
        }
        return C10083v.m14465u0(arrayList, collectionM29522i);
    }

    @Override // sj.AbstractC23226q, p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        C0984s.m1704f(this.f77491b.f76176a.f76163i, location, this.f77512g, name);
        return super.mo8065g(name, location);
    }

    @Override // sj.AbstractC23226q
    /* JADX INFO: renamed from: l */
    public final C18163b mo29516l(C18167f name) {
        C19981l.m26525g(name, "name");
        return new C18163b(this.f77514i, name);
    }

    @Override // sj.AbstractC23226q
    /* JADX INFO: renamed from: n */
    public final Set<C18167f> mo29517n() {
        return C10087z.f36821a;
    }

    @Override // sj.AbstractC23226q
    /* JADX INFO: renamed from: o */
    public final Set<C18167f> mo29518o() {
        return C10087z.f36821a;
    }

    @Override // sj.AbstractC23226q
    /* JADX INFO: renamed from: p */
    public final Set<C18167f> mo29519p() {
        return C10087z.f36821a;
    }

    @Override // sj.AbstractC23226q
    /* JADX INFO: renamed from: q */
    public final boolean mo29524q(C18167f name) {
        C19981l.m26525g(name, "name");
        if (super.mo29524q(name)) {
            return true;
        }
        Iterable<InterfaceC1705b> iterable = this.f77491b.f76176a.f76165k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator<InterfaceC1705b> it = iterable.iterator();
        while (it.hasNext()) {
            if (it.next().mo1213a(this.f77514i, name)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f77513h;
    }

    @Override // sj.AbstractC23226q
    /* JADX INFO: renamed from: h */
    public final void mo29513h(ArrayList arrayList, InterfaceC21233l interfaceC21233l) {
    }
}
