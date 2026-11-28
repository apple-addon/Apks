package p558b0;

import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import p010Aa.C0102h;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4296j;
import p419U0.C6544d;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: b0.V1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9645V1 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21222a<Boolean> f34948a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<List<C6544d>> f34949b;

    /* JADX WARN: Multi-variable type inference failed */
    public C9645V1(InterfaceC21222a<Boolean> interfaceC21222a, InterfaceC21222a<? extends List<C6544d>> interfaceC21222a2) {
        this.f34948a = interfaceC21222a;
        this.f34949b = interfaceC21222a2;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        ArrayList arrayList;
        Pair pair;
        ArrayList arrayList2 = new ArrayList(list.size());
        List<? extends InterfaceC20506Z> list2 = list;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC20506Z interfaceC20506Z = list.get(i10);
            if (!(interfaceC20506Z.mo27064d() instanceof C9654Y1)) {
                arrayList2.add(interfaceC20506Z);
            }
        }
        List<C6544d> listInvoke = this.f34949b.invoke();
        if (listInvoke != null) {
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            int i11 = 0;
            while (i11 < size2) {
                C6544d c6544d = listInvoke.get(i11);
                if (c6544d != null) {
                    InterfaceC20506Z interfaceC20506Z2 = (InterfaceC20506Z) arrayList2.get(i11);
                    float f10 = c6544d.f22023c;
                    float f11 = c6544d.f22021a;
                    int iFloor = (int) Math.floor(f10 - f11);
                    float f12 = c6544d.f22024d;
                    float f13 = c6544d.f22022b;
                    pair = new Pair(interfaceC20506Z2.mo27057z(C4288b.m6460b(iFloor, (int) Math.floor(f12 - f13), 5)), new C4296j((((long) Math.round(f11)) << 32) | (((long) Math.round(f13)) & 4294967295L)));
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
        List<? extends InterfaceC20506Z> list3 = list2;
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list3.size();
        for (int i12 = 0; i12 < size3; i12++) {
            InterfaceC20506Z interfaceC20506Z3 = list.get(i12);
            if (interfaceC20506Z3.mo27064d() instanceof C9654Y1) {
                arrayList4.add(interfaceC20506Z3);
            }
        }
        return interfaceC20514d0.mo9770G0(C4287a.m6453h(j10), C4287a.m6452g(j10), C10086y.f36820a, new C0102h(arrayList, 4, C9634S.m13993d(arrayList4, this.f34948a)));
    }
}
