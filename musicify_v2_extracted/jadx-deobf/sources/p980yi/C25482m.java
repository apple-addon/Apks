package p980yi;

import bi.C10076o;
import dj.C18164c;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p659gj.C18791j;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import vi.C23834w;
import vi.InterfaceC23822k;

/* JADX INFO: renamed from: yi.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25482m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final AbstractC25488p f87670a;

    public C25482m(AbstractC25488p abstractC25488p) {
        this.f87670a = abstractC25488p;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int iM31620s;
        AbstractC25488p abstractC25488p = this.f87670a;
        List<InterfaceC23822k> parameters = abstractC25488p.getParameters();
        int size = (abstractC25488p.isSuspend() ? 1 : 0) + parameters.size();
        if (((Boolean) abstractC25488p.f87683f.getValue()).booleanValue()) {
            iM31620s = 0;
            for (InterfaceC23822k interfaceC23822k : parameters) {
                iM31620s += interfaceC23822k.getKind() == InterfaceC23822k.a.VALUE ? abstractC25488p.m31620s(interfaceC23822k) : 0;
            }
        } else {
            List<InterfaceC23822k> list = parameters;
            if ((list instanceof Collection) && list.isEmpty()) {
                iM31620s = 0;
            } else {
                Iterator<T> it = list.iterator();
                iM31620s = 0;
                while (it.hasNext()) {
                    if (((InterfaceC23822k) it.next()).getKind() == InterfaceC23822k.a.VALUE && (iM31620s = iM31620s + 1) < 0) {
                        C10076o.m14395y();
                        throw null;
                    }
                }
            }
        }
        int i10 = (iM31620s + 31) / 32;
        Object[] objArr = new Object[size + i10 + 1];
        for (InterfaceC23822k interfaceC23822k2 : parameters) {
            if (interfaceC23822k2.mo30177l()) {
                C25467e0 type = interfaceC23822k2.getType();
                C18164c c18164c = C25489p0.f87684a;
                AbstractC23607z abstractC23607z = type.f87629a;
                if (abstractC23607z == null || !C18791j.m24947c(abstractC23607z)) {
                    int index = interfaceC23822k2.getIndex();
                    C25467e0 type2 = interfaceC23822k2.getType();
                    Type typeMo26532b = type2.mo26532b();
                    if (typeMo26532b == null && (typeMo26532b = type2.mo26532b()) == null) {
                        typeMo26532b = C23834w.m30181b(type2, false);
                    }
                    objArr[index] = C25489p0.m31626e(typeMo26532b);
                }
            }
            if (interfaceC23822k2.mo30176d()) {
                objArr[interfaceC23822k2.getIndex()] = AbstractC25488p.m31619m(interfaceC23822k2.getType());
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[size + i11] = 0;
        }
        return objArr;
    }
}
