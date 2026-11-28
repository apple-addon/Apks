package p446w0;

import O1.a;
import S.C2057e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import p042bi.o;
import p042bi.v;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p308oi.l;

/* JADX INFO: renamed from: w0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6414h implements InterfaceC5434a0 {
    public static final void a(ArrayList arrayList, D d10, InterfaceC5440d0 interfaceC5440d0, ArrayList arrayList2, ArrayList arrayList3, D d11, ArrayList arrayList4, D d12, D d13) {
        float f10 = C6442l.f79337d;
        if (!arrayList.isEmpty()) {
            d10.f62967a = interfaceC5440d0.x0(f10) + d10.f62967a;
        }
        arrayList.add(0, v.M0(arrayList2));
        arrayList3.add(Integer.valueOf(d11.f62967a));
        arrayList4.add(Integer.valueOf(d10.f62967a));
        d10.f62967a += d11.f62967a;
        d12.f62967a = Math.max(d12.f62967a, d13.f62967a);
        arrayList2.clear();
        d13.f62967a = 0;
        d11.f62967a = 0;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(final InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        List<? extends Z> list2 = list;
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        D d10 = new D();
        D d11 = new D();
        ArrayList arrayList4 = new ArrayList();
        D d12 = new D();
        D d13 = new D();
        int size = list2.size();
        int i10 = 0;
        while (i10 < size) {
            y0 y0VarZ = list2.get(i10).z(j10);
            boolean zIsEmpty = arrayList4.isEmpty();
            float f10 = C6442l.f79336c;
            if (!zIsEmpty) {
                ArrayList arrayList5 = arrayList;
                if (interfaceC5440d0.x0(f10) + d12.f62967a + y0VarZ.f65019a <= a.h(j10)) {
                    arrayList = arrayList5;
                } else {
                    float f11 = C6442l.f79334a;
                    arrayList = arrayList5;
                    a(arrayList, d11, interfaceC5440d0, arrayList4, arrayList2, d13, arrayList3, d10, d12);
                }
            }
            if (!arrayList4.isEmpty()) {
                d12.f62967a = interfaceC5440d0.x0(f10) + d12.f62967a;
            }
            arrayList4.add(y0VarZ);
            d12.f62967a += y0VarZ.f65019a;
            d13.f62967a = Math.max(d13.f62967a, y0VarZ.f65020b);
            i10++;
            list2 = list;
        }
        if (!arrayList4.isEmpty()) {
            float f12 = C6442l.f79334a;
            a(arrayList, d11, interfaceC5440d0, arrayList4, arrayList2, d13, arrayList3, d10, d12);
        }
        final int iMax = Math.max(d10.f62967a, a.j(j10));
        int iMax2 = Math.max(d11.f62967a, a.i(j10));
        float f13 = C6442l.f79334a;
        return interfaceC5440d0.G0(iMax, iMax2, y.f36259a, new l() { // from class: w0.g
            {
                float f14 = C6442l.f79334a;
            }

            @Override // p308oi.l
            public final Object invoke(Object obj) {
                InterfaceC5440d0 interfaceC5440d1;
                y0.a aVar = (y0.a) obj;
                ArrayList arrayList6 = arrayList;
                int size2 = arrayList6.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    List list3 = (List) arrayList6.get(i11);
                    int size3 = list3.size();
                    int[] iArr = new int[size3];
                    int i12 = 0;
                    while (true) {
                        interfaceC5440d1 = interfaceC5440d0;
                        if (i12 >= size3) {
                            break;
                        }
                        iArr[i12] = ((y0) list3.get(i12)).f65019a + (i12 < o.s(list3) ? interfaceC5440d1.x0(C6442l.f79336c) : 0);
                        i12++;
                    }
                    int[] iArr2 = new int[size3];
                    C2057e.f18732b.c(interfaceC5440d1, iMax, iArr, interfaceC5440d1.getLayoutDirection(), iArr2);
                    int size4 = list3.size();
                    for (int i13 = 0; i13 < size4; i13++) {
                        aVar.h((y0) list3.get(i13), iArr2[i13], ((Number) arrayList3.get(i11)).intValue(), 0.0f);
                    }
                }
                return Unit.f62964a;
            }
        });
    }
}
