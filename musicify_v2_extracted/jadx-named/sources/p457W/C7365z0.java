package p457W;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p108F.C1180G;
import p108F.C1188O;
import p127Fi.C1443i;
import p195J3.C2495e;
import p356R.C4907d;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;

/* JADX INFO: renamed from: W.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7365z0 implements InterfaceC7302N {

    /* JADX INFO: renamed from: a */
    public final C1180G f24971a;

    /* JADX INFO: renamed from: b */
    public final Object[] f24972b;

    /* JADX INFO: renamed from: c */
    public final int f24973c;

    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    public C7365z0(C23535f c23535f, AbstractC7348r<?> abstractC7348r) {
        Object c7322e;
        C7363y0 c7363y0Mo8784i = abstractC7348r.mo8784i();
        int i10 = c23535f.f78732a;
        if (i10 < 0) {
            C4907d.m7141c("negative nearestRange.first");
        }
        int iMin = Math.min(c23535f.f78733b, c7363y0Mo8784i.f24968b - 1);
        if (iMin < i10) {
            C1180G<Object> c1180g = C1188O.f3535a;
            C19981l.m26523e(c1180g, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
            this.f24971a = c1180g;
            this.f24972b = new Object[0];
            this.f24973c = 0;
            return;
        }
        int i11 = (iMin - i10) + 1;
        this.f24972b = new Object[i11];
        this.f24973c = i10;
        C1180G c1180g2 = new C1180G(i11);
        if (i10 < 0 || i10 >= c7363y0Mo8784i.f24968b) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index ", ", size ");
            sbM3981c.append(c7363y0Mo8784i.f24968b);
            C4907d.m7143e(sbM3981c.toString());
        }
        if (iMin < 0 || iMin >= c7363y0Mo8784i.f24968b) {
            StringBuilder sbM3981c2 = C2495e.m3981c(iMin, "Index ", ", size ");
            sbM3981c2.append(c7363y0Mo8784i.f24968b);
            C4907d.m7143e(sbM3981c2.toString());
        }
        if (iMin < i10) {
            C4907d.m7139a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i10 + ')');
        }
        C0212c<C7326g<T>> c0212c = c7363y0Mo8784i.f24967a;
        int iM2482b = C1443i.m2482b(i10, c0212c);
        int i12 = ((C7326g) c0212c.f732a[iM2482b]).f24823a;
        while (i12 <= iMin) {
            C7326g c7326g = (C7326g) c0212c.f732a[iM2482b];
            InterfaceC21233l<Integer, Object> key = c7326g.f24825c.getKey();
            int i13 = c7326g.f24823a;
            int iMax = Math.max(i10, i13);
            int iMin2 = Math.min(iMin, (c7326g.f24824b + i13) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        c7322e = key.invoke(Integer.valueOf(iMax - i13));
                        c7322e = c7322e == null ? new C7322e(iMax) : c7322e;
                    }
                    c1180g2.m2023h(iMax, c7322e);
                    this.f24972b[iMax - this.f24973c] = c7322e;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            Unit unit = Unit.f64582a;
            i12 += c7326g.f24824b;
            iM2482b++;
        }
        this.f24971a = c1180g2;
    }

    /* JADX INFO: renamed from: a */
    public final Object m9807a(int i10) {
        int i11 = i10 - this.f24973c;
        if (i11 < 0) {
            return null;
        }
        Object[] objArr = this.f24972b;
        if (i11 < objArr.length) {
            return objArr[i11];
        }
        return null;
    }

    @Override // p457W.InterfaceC7302N
    /* JADX INFO: renamed from: b */
    public final int mo9768b(Object obj) {
        C1180G c1180g = this.f24971a;
        int iM2057a = c1180g.m2057a(obj);
        if (iM2057a >= 0) {
            return c1180g.f3532c[iM2057a];
        }
        return -1;
    }
}
