package p024b0;

import Aa.h;
import O1.b;
import O1.j;
import U0.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V1 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<Boolean> f34419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a<List<d>> f34420b;

    /* JADX WARN: Multi-variable type inference failed */
    public V1(a<Boolean> aVar, a<? extends List<d>> aVar2) {
        this.f34419a = aVar;
        this.f34420b = aVar2;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        ArrayList arrayList;
        Pair pair;
        ArrayList arrayList2 = new ArrayList(list.size());
        List<? extends Z> list2 = list;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            Z z10 = list.get(i10);
            if (!(z10.d() instanceof Y1)) {
                arrayList2.add(z10);
            }
        }
        List<d> listInvoke = this.f34420b.invoke();
        if (listInvoke != null) {
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            int i11 = 0;
            while (i11 < size2) {
                d dVar = listInvoke.get(i11);
                if (dVar != null) {
                    Z z11 = (Z) arrayList2.get(i11);
                    float f10 = dVar.f21747c;
                    float f11 = dVar.f21745a;
                    int iFloor = (int) Math.floor(f10 - f11);
                    float f12 = dVar.f21748d;
                    float f13 = dVar.f21746b;
                    pair = new Pair(z11.z(b.b(iFloor, (int) Math.floor(f12 - f13), 5)), new j((((long) Math.round(f11)) << 32) | (((long) Math.round(f13)) & 4294967295L)));
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList3.add(pair);
                }
                i11++;
                listInvoke = listInvoke;
                arrayList2 = arrayList2;
                list2 = list2;
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        List<? extends Z> list3 = list2;
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list3.size();
        for (int i12 = 0; i12 < size3; i12++) {
            Z z12 = list.get(i12);
            if (z12.d() instanceof Y1) {
                arrayList4.add(z12);
            }
        }
        return interfaceC5440d0.G0(O1.a.h(j10), O1.a.g(j10), y.f36259a, new h(arrayList, 4, S.d(arrayList4, this.f34419a)));
    }
}
