package p249lj;

import Ei.InterfaceC1072e;
import Hi.T;
import Qi.i;
import Ri.C2035n;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p042bi.s;
import p042bi.w;
import p064ci.b;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {
    @Override // p249lj.d
    public final ArrayList a(C2035n thisDescriptor, i c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(c10, "c");
        ArrayList arrayList = new ArrayList();
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            s.D(((d) wVar.next()).a(thisDescriptor, c10), arrayList);
        }
        return arrayList;
    }

    @Override // p249lj.d
    public final T b(InterfaceC1072e interfaceC1072e, T propertyDescriptor, i c10) {
        l.g(propertyDescriptor, "propertyDescriptor");
        l.g(c10, "c");
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            propertyDescriptor = ((d) wVar.next()).b(interfaceC1072e, propertyDescriptor, c10);
        }
        return propertyDescriptor;
    }

    @Override // p249lj.d
    public final ArrayList c(InterfaceC1072e thisDescriptor, i c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(c10, "c");
        ArrayList arrayList = new ArrayList();
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            s.D(((d) wVar.next()).c(thisDescriptor, c10), arrayList);
        }
        return arrayList;
    }

    @Override // p249lj.d
    public final void d(InterfaceC1072e thisDescriptor, f name, b bVar, i c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(name, "name");
        l.g(c10, "c");
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            ((d) wVar.next()).d(thisDescriptor, name, bVar, c10);
        }
    }

    @Override // p249lj.d
    public final void e(InterfaceC1072e thisDescriptor, f name, ArrayList arrayList, i c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(name, "name");
        l.g(c10, "c");
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            ((d) wVar.next()).e(thisDescriptor, name, arrayList, c10);
        }
    }

    @Override // p249lj.d
    public final void f(C2035n thisDescriptor, f name, ArrayList arrayList, i c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(name, "name");
        l.g(c10, "c");
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            ((d) wVar.next()).f(thisDescriptor, name, arrayList, c10);
        }
    }

    @Override // p249lj.d
    public final void g(InterfaceC1072e thisDescriptor, ArrayList arrayList, i c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(c10, "c");
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            ((d) wVar.next()).g(thisDescriptor, arrayList, c10);
        }
    }

    @Override // p249lj.d
    public final ArrayList h(InterfaceC1072e thisDescriptor, i c10) {
        l.g(thisDescriptor, "thisDescriptor");
        l.g(c10, "c");
        ArrayList arrayList = new ArrayList();
        w wVar = w.f36257a;
        while (wVar.hasNext()) {
            s.D(((d) wVar.next()).h(thisDescriptor, c10), arrayList);
        }
        return arrayList;
    }
}
