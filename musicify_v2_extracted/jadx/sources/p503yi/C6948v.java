package p503yi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import java.util.ArrayList;
import java.util.Collection;
import p151gj.h;
import p288nj.o;
import p308oi.a;

/* JADX INFO: renamed from: yi.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6948v implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6951y.a f85793a;

    public C6948v(C6951y.a aVar) {
        this.f85793a = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Collection collectionA = o.a.a(this.f85793a.b().S(), null, 3);
        ArrayList<InterfaceC1078k> arrayList = new ArrayList();
        for (Object obj : collectionA) {
            if (!h.m((InterfaceC1078k) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC1078k interfaceC1078k : arrayList) {
            InterfaceC1072e interfaceC1072e = interfaceC1078k instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078k : null;
            Class<?> clsK = interfaceC1072e != null ? p0.k(interfaceC1072e) : null;
            C6951y c6951y = clsK != null ? new C6951y(clsK) : null;
            if (c6951y != null) {
                arrayList2.add(c6951y);
            }
        }
        return arrayList2;
    }
}
