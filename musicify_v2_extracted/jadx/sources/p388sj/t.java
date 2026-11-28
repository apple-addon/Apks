package p388sj;

import E1.C1059s;
import Ei.I;
import Ei.InterfaceC1075h;
import Gi.b;
import Wi.p;
import Yi.k;
import Yi.m;
import Yi.q;
import Yi.s;
import Yi.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import p021aj.a;
import p021aj.g;
import p021aj.h;
import p042bi.z;
import p087dj.c;
import p087dj.f;
import p288nj.d;
import p348qj.C6249l;
import p348qj.C6251n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final I f75777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f75778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f75779i;

    public t(I packageDescriptor, k proto, p021aj.c nameResolver, a metadataVersion, p pVar, C6249l components, String debugName, p308oi.a aVar) {
        l.g(packageDescriptor, "packageDescriptor");
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(metadataVersion, "metadataVersion");
        l.g(components, "components");
        l.g(debugName, "debugName");
        s sVar = proto.f27200g;
        l.f(sVar, "getTypeTable(...)");
        g gVar = new g(sVar);
        h hVar = h.f29181b;
        v vVar = proto.f27201h;
        l.f(vVar, "getVersionRequirementTable(...)");
        C6251n c6251nA = components.a(packageDescriptor, nameResolver, gVar, h.a.a(vVar), metadataVersion, pVar);
        List<Yi.h> list = proto.f27197d;
        l.f(list, "getFunctionList(...)");
        List<m> list2 = proto.f27198e;
        l.f(list2, "getPropertyList(...)");
        List<q> list3 = proto.f27199f;
        l.f(list3, "getTypeAliasList(...)");
        super(c6251nA, list, list2, list3, aVar);
        this.f75777g = packageDescriptor;
        this.f75778h = debugName;
        this.f75779i = packageDescriptor.c();
    }

    @Override // p288nj.m, p288nj.o
    public final Collection d(d kindFilter, p308oi.l lVar) {
        l.g(kindFilter, "kindFilter");
        Collection collectionI = i(kindFilter, lVar, Mi.c.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<b> iterable = this.f75756b.f74461a.f74451k;
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = iterable.iterator();
        while (it.hasNext()) {
            p042bi.s.D(it.next().b(this.f75779i), arrayList);
        }
        return p042bi.v.u0(arrayList, collectionI);
    }

    @Override // p388sj.q, p288nj.m, p288nj.o
    public final InterfaceC1075h g(f name, Mi.a location) {
        l.g(name, "name");
        l.g(location, "location");
        C1059s.f(this.f75756b.f74461a.f74449i, location, this.f75777g, name);
        return super.g(name, location);
    }

    @Override // p388sj.q
    public final p087dj.b l(f name) {
        l.g(name, "name");
        return new p087dj.b(this.f75779i, name);
    }

    @Override // p388sj.q
    public final Set<f> n() {
        return z.f36260a;
    }

    @Override // p388sj.q
    public final Set<f> o() {
        return z.f36260a;
    }

    @Override // p388sj.q
    public final Set<f> p() {
        return z.f36260a;
    }

    @Override // p388sj.q
    public final boolean q(f name) {
        l.g(name, "name");
        if (super.q(name)) {
            return true;
        }
        Iterable<b> iterable = this.f75756b.f74461a.f74451k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator<b> it = iterable.iterator();
        while (it.hasNext()) {
            if (it.next().a(this.f75779i, name)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f75778h;
    }

    @Override // p388sj.q
    public final void h(ArrayList arrayList, p308oi.l lVar) {
    }
}
