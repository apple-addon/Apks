package p503yi;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p042bi.o;
import p087dj.c;
import p151gj.j;
import p308oi.a;
import p426uj.AbstractC6333z;
import p445vi.k;
import p445vi.w;

/* JADX INFO: renamed from: yi.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6940m implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC6943p f85767a;

    public C6940m(AbstractC6943p abstractC6943p) {
        this.f85767a = abstractC6943p;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        int iS;
        AbstractC6943p abstractC6943p = this.f85767a;
        List<k> parameters = abstractC6943p.getParameters();
        int size = (abstractC6943p.isSuspend() ? 1 : 0) + parameters.size();
        if (((Boolean) abstractC6943p.f85780f.getValue()).booleanValue()) {
            iS = 0;
            for (k kVar : parameters) {
                iS += kVar.getKind() == k.a.VALUE ? abstractC6943p.s(kVar) : 0;
            }
        } else {
            List<k> list = parameters;
            if ((list instanceof Collection) && list.isEmpty()) {
                iS = 0;
            } else {
                Iterator<T> it = list.iterator();
                iS = 0;
                while (it.hasNext()) {
                    if (((k) it.next()).getKind() == k.a.VALUE && (iS = iS + 1) < 0) {
                        o.y();
                        throw null;
                    }
                }
            }
        }
        int i10 = (iS + 31) / 32;
        Object[] objArr = new Object[size + i10 + 1];
        for (k kVar2 : parameters) {
            if (kVar2.l()) {
                e0 type = kVar2.getType();
                c cVar = p0.f85781a;
                AbstractC6333z abstractC6333z = type.f85726a;
                if (abstractC6333z == null || !j.c(abstractC6333z)) {
                    int index = kVar2.getIndex();
                    e0 type2 = kVar2.getType();
                    Type typeB = type2.b();
                    if (typeB == null && (typeB = type2.b()) == null) {
                        typeB = w.b(type2, false);
                    }
                    objArr[index] = p0.e(typeB);
                }
            }
            if (kVar2.d()) {
                objArr[kVar2.getIndex()] = AbstractC6943p.m(kVar2.getType());
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[size + i11] = 0;
        }
        return objArr;
    }
}
