package p920w0;

import bi.C10076o;
import bi.C10083v;
import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import p295O1.C4287a;
import p377S.C5584e;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24101h implements InterfaceC20508a0 {
    /* JADX INFO: renamed from: a */
    public static final void m30370a(ArrayList arrayList, C19962D c19962d, InterfaceC20514d0 interfaceC20514d0, ArrayList arrayList2, ArrayList arrayList3, C19962D c19962d2, ArrayList arrayList4, C19962D c19962d3, C19962D c19962d4) {
        float f10 = C24133l.f81140d;
        if (!arrayList.isEmpty()) {
            c19962d.f64585a = interfaceC20514d0.mo6324x0(f10) + c19962d.f64585a;
        }
        arrayList.add(0, C10083v.m14426M0(arrayList2));
        arrayList3.add(Integer.valueOf(c19962d2.f64585a));
        arrayList4.add(Integer.valueOf(c19962d.f64585a));
        c19962d.f64585a += c19962d2.f64585a;
        c19962d3.f64585a = Math.max(c19962d3.f64585a, c19962d4.f64585a);
        arrayList2.clear();
        c19962d4.f64585a = 0;
        c19962d2.f64585a = 0;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(final InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        List<? extends InterfaceC20506Z> list2 = list;
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        C19962D c19962d = new C19962D();
        C19962D c19962d2 = new C19962D();
        ArrayList arrayList4 = new ArrayList();
        C19962D c19962d3 = new C19962D();
        C19962D c19962d4 = new C19962D();
        int size = list2.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC20556y0 abstractC20556y0Mo27057z = list2.get(i10).mo27057z(j10);
            boolean zIsEmpty = arrayList4.isEmpty();
            float f10 = C24133l.f81139c;
            if (!zIsEmpty) {
                ArrayList arrayList5 = arrayList;
                if (interfaceC20514d0.mo6324x0(f10) + c19962d3.f64585a + abstractC20556y0Mo27057z.f66670a <= C4287a.m6453h(j10)) {
                    arrayList = arrayList5;
                } else {
                    float f11 = C24133l.f81137a;
                    arrayList = arrayList5;
                    m30370a(arrayList, c19962d2, interfaceC20514d0, arrayList4, arrayList2, c19962d4, arrayList3, c19962d, c19962d3);
                }
            }
            if (!arrayList4.isEmpty()) {
                c19962d3.f64585a = interfaceC20514d0.mo6324x0(f10) + c19962d3.f64585a;
            }
            arrayList4.add(abstractC20556y0Mo27057z);
            c19962d3.f64585a += abstractC20556y0Mo27057z.f66670a;
            c19962d4.f64585a = Math.max(c19962d4.f64585a, abstractC20556y0Mo27057z.f66671b);
            i10++;
            list2 = list;
        }
        if (!arrayList4.isEmpty()) {
            float f12 = C24133l.f81137a;
            m30370a(arrayList, c19962d2, interfaceC20514d0, arrayList4, arrayList2, c19962d4, arrayList3, c19962d, c19962d3);
        }
        final int iMax = Math.max(c19962d.f64585a, C4287a.m6455j(j10));
        int iMax2 = Math.max(c19962d2.f64585a, C4287a.m6454i(j10));
        float f13 = C24133l.f81137a;
        return interfaceC20514d0.mo9770G0(iMax, iMax2, C10086y.f36820a, new InterfaceC21233l() { // from class: w0.g
            {
                float f14 = C24133l.f81137a;
            }

            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                InterfaceC20514d0 interfaceC20514d1;
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                ArrayList arrayList6 = arrayList;
                int size2 = arrayList6.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    List list3 = (List) arrayList6.get(i11);
                    int size3 = list3.size();
                    int[] iArr = new int[size3];
                    int i12 = 0;
                    while (true) {
                        interfaceC20514d1 = interfaceC20514d0;
                        if (i12 >= size3) {
                            break;
                        }
                        iArr[i12] = ((AbstractC20556y0) list3.get(i12)).f66670a + (i12 < C10076o.m14389s(list3) ? interfaceC20514d1.mo6324x0(C24133l.f81139c) : 0);
                        i12++;
                    }
                    int[] iArr2 = new int[size3];
                    C5584e.f18973b.mo8187c(interfaceC20514d1, iMax, iArr, interfaceC20514d1.getLayoutDirection(), iArr2);
                    int size4 = list3.size();
                    for (int i13 = 0; i13 < size4; i13++) {
                        aVar.m27094h((AbstractC20556y0) list3.get(i13), iArr2[i13], ((Number) arrayList3.get(i11)).intValue(), 0.0f);
                    }
                }
                return Unit.f64582a;
            }
        });
    }
}
