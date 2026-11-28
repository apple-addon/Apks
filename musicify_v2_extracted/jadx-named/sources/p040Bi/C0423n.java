package p040Bi;

import bi.C10055G;
import bi.C10077p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import p106Ei.InterfaceC1127X;
import p375Ri.C5479v;
import p435Ui.InterfaceC6853n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Bi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0423n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1455a;

    /* JADX INFO: renamed from: b */
    public final Object f1456b;

    public /* synthetic */ C0423n(Object obj, int i10) {
        this.f1455a = i10;
        this.f1456b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f1455a) {
            case 0:
                return EnumC0425p.m791a((EnumC0425p) this.f1456b);
            case 1:
                Collection<InterfaceC6853n> collectionMo5252q = ((C5479v) this.f1456b).f18674o.mo5252q();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionMo5252q) {
                    if (((InterfaceC6853n) obj).mo5266C()) {
                        arrayList.add(obj);
                    }
                }
                int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList, 10));
                if (iM14317n < 16) {
                    iM14317n = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((InterfaceC6853n) obj2).getName(), obj2);
                }
                return linkedHashMap;
            default:
                return (InterfaceC1127X) this.f1456b;
        }
    }
}
