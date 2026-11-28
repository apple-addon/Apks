package Bi;

import Ei.X;
import Ri.C2042v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import p042bi.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1468b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f1467a = i10;
        this.f1468b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f1467a) {
            case 0:
                return p.a((p) this.f1468b);
            case 1:
                Collection<Ui.n> collectionQ = ((C2042v) this.f1468b).f18434o.q();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionQ) {
                    if (((Ui.n) obj).C()) {
                        arrayList.add(obj);
                    }
                }
                int iN = G.n(p042bi.p.A(arrayList, 10));
                if (iN < 16) {
                    iN = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((Ui.n) obj2).getName(), obj2);
                }
                return linkedHashMap;
            default:
                return (X) this.f1468b;
        }
    }
}
