package W;

import J3.C1334e;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.G f24649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f24650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24651c;

    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    public z0(p425ui.f fVar, r<?> rVar) {
        Object c2637e;
        y0 y0VarI = rVar.i();
        int i10 = fVar.f76976a;
        if (i10 < 0) {
            R.d.c("negative nearestRange.first");
        }
        int iMin = Math.min(fVar.f76977b, y0VarI.f24646b - 1);
        if (iMin < i10) {
            F.G<Object> g10 = F.O.f3525a;
            kotlin.jvm.internal.l.e(g10, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
            this.f24649a = g10;
            this.f24650b = new Object[0];
            this.f24651c = 0;
            return;
        }
        int i11 = (iMin - i10) + 1;
        this.f24650b = new Object[i11];
        this.f24651c = i10;
        F.G g11 = new F.G(i11);
        if (i10 < 0 || i10 >= y0VarI.f24646b) {
            StringBuilder sbC = C1334e.c(i10, "Index ", ", size ");
            sbC.append(y0VarI.f24646b);
            R.d.e(sbC.toString());
        }
        if (iMin < 0 || iMin >= y0VarI.f24646b) {
            StringBuilder sbC2 = C1334e.c(iMin, "Index ", ", size ");
            sbC2.append(y0VarI.f24646b);
            R.d.e(sbC2.toString());
        }
        if (iMin < i10) {
            R.d.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i10 + ')');
        }
        B0.c<C2641g<T>> cVar = y0VarI.f24645a;
        int iB = Fi.i.b(i10, cVar);
        int i12 = ((C2641g) cVar.f755a[iB]).f24503a;
        while (i12 <= iMin) {
            C2641g c2641g = (C2641g) cVar.f755a[iB];
            p308oi.l<Integer, Object> key = c2641g.f24505c.getKey();
            int i13 = c2641g.f24503a;
            int iMax = Math.max(i10, i13);
            int iMin2 = Math.min(iMin, (c2641g.f24504b + i13) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        c2637e = key.invoke(Integer.valueOf(iMax - i13));
                        c2637e = c2637e == null ? new C2637e(iMax) : c2637e;
                    }
                    g11.h(iMax, c2637e);
                    this.f24650b[iMax - this.f24651c] = c2637e;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            Unit unit = Unit.f62964a;
            i12 += c2641g.f24504b;
            iB++;
        }
        this.f24649a = g11;
    }

    public final Object a(int i10) {
        int i11 = i10 - this.f24651c;
        if (i11 < 0) {
            return null;
        }
        Object[] objArr = this.f24650b;
        if (i11 < objArr.length) {
            return objArr[i11];
        }
        return null;
    }

    @Override // W.N
    public final int b(Object obj) {
        F.G g10 = this.f24649a;
        int iA = g10.a(obj);
        if (iA >= 0) {
            return g10.f3522c[iA];
        }
        return -1;
    }
}
