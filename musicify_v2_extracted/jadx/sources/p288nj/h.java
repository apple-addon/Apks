package p288nj;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1078k;
import Ei.f0;
import Mi.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.x;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f66127b;

    public h(l workerScope) {
        l.g(workerScope, "workerScope");
        this.f66127b = workerScope;
    }

    @Override // p288nj.m, p288nj.l
    public final Set<f> a() {
        return this.f66127b.a();
    }

    @Override // p288nj.m, p288nj.l
    public final Set<f> c() {
        return this.f66127b.c();
    }

    @Override // p288nj.m, p288nj.o
    public final Collection d(d kindFilter, p308oi.l lVar) {
        Collection collection;
        l.g(kindFilter, "kindFilter");
        int i10 = d.l & kindFilter.f66117b;
        d dVar = i10 == 0 ? null : new d(i10, kindFilter.f66116a);
        if (dVar == null) {
            collection = x.f36258a;
        } else {
            Collection<InterfaceC1078k> collectionD = this.f66127b.d(dVar, lVar);
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionD) {
                if (obj instanceof InterfaceC1076i) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // p288nj.m, p288nj.l
    public final Set<f> e() {
        return this.f66127b.e();
    }

    @Override // p288nj.m, p288nj.o
    public final InterfaceC1075h g(f name, a location) {
        l.g(name, "name");
        l.g(location, "location");
        InterfaceC1075h interfaceC1075hG = this.f66127b.g(name, location);
        if (interfaceC1075hG != null) {
            InterfaceC1072e interfaceC1072e = interfaceC1075hG instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hG : null;
            if (interfaceC1072e != null) {
                return interfaceC1072e;
            }
            if (interfaceC1075hG instanceof f0) {
                return (f0) interfaceC1075hG;
            }
        }
        return null;
    }

    public final String toString() {
        return "Classes from " + this.f66127b;
    }
}
