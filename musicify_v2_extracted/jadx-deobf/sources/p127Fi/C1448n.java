package p127Fi;

import bi.C10075n;
import bi.C10083v;
import dj.C18164c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1457f;
import p128Fj.C1470s;
import p128Fj.C1471t;

/* JADX INFO: renamed from: Fi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1448n implements InterfaceC1441g {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC1441g> f4480a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1448n(List<? extends InterfaceC1441g> list) {
        this.f4480a = list;
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: c0 */
    public final boolean mo2478c0(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        Iterator it = C10083v.m14430Q(this.f4480a).f36817b.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1441g) it.next()).mo2478c0(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p127Fi.InterfaceC1441g
    public final boolean isEmpty() {
        List<InterfaceC1441g> list = this.f4480a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((InterfaceC1441g) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1436b> iterator() {
        return new C1457f.a(new C1457f(C10083v.m14430Q(this.f4480a), C1447m.f4479a, C1470s.f4524a));
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: x */
    public final InterfaceC1436b mo2479x(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        return (InterfaceC1436b) C1471t.m2513E(C1471t.m2517I(C10083v.m14430Q(this.f4480a), new C1446l(fqName, 0)));
    }

    public C1448n(InterfaceC1441g... interfaceC1441gArr) {
        this.f4480a = C10075n.m14379m0(interfaceC1441gArr);
    }
}
