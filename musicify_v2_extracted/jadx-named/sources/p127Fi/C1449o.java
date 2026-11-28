package p127Fi;

import dj.C18164c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p903uj.C23584j0;

/* JADX INFO: renamed from: Fi.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1449o implements InterfaceC1441g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1441g f4481a;

    /* JADX INFO: renamed from: b */
    public final C23584j0 f4482b;

    public C1449o() {
        throw null;
    }

    public C1449o(InterfaceC1441g interfaceC1441g, C23584j0 c23584j0) {
        this.f4481a = interfaceC1441g;
        this.f4482b = c23584j0;
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: c0 */
    public final boolean mo2478c0(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        if (((Boolean) this.f4482b.invoke(fqName)).booleanValue()) {
            return this.f4481a.mo2478c0(fqName);
        }
        return false;
    }

    @Override // p127Fi.InterfaceC1441g
    public final boolean isEmpty() {
        InterfaceC1441g interfaceC1441g = this.f4481a;
        if ((interfaceC1441g instanceof Collection) && ((Collection) interfaceC1441g).isEmpty()) {
            return false;
        }
        Iterator<InterfaceC1436b> it = interfaceC1441g.iterator();
        while (it.hasNext()) {
            C18164c c18164cMo2473c = it.next().mo2473c();
            if (c18164cMo2473c != null && ((Boolean) this.f4482b.invoke(c18164cMo2473c)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1436b> iterator() {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1436b interfaceC1436b : this.f4481a) {
            C18164c c18164cMo2473c = interfaceC1436b.mo2473c();
            if (c18164cMo2473c != null && ((Boolean) this.f4482b.invoke(c18164cMo2473c)).booleanValue()) {
                arrayList.add(interfaceC1436b);
            }
        }
        return arrayList.iterator();
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: x */
    public final InterfaceC1436b mo2479x(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        if (((Boolean) this.f4482b.invoke(fqName)).booleanValue()) {
            return this.f4481a.mo2479x(fqName);
        }
        return null;
    }
}
