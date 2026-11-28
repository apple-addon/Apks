package p312Oi;

import bi.C10055G;
import bi.C10077p;
import bi.C10086y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import p035Bd.C0354c;
import p106Ei.InterfaceC1148j;
import p435Ui.InterfaceC6841b;
import p435Ui.InterfaceC6844e;
import p435Ui.InterfaceC6852m;
import p699ij.C19222b;
import p803oi.InterfaceC21222a;
import p980yi.C25440H;
import p980yi.C25499y;

/* JADX INFO: renamed from: Oi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4531l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15373a;

    /* JADX INFO: renamed from: b */
    public final Object f15374b;

    public /* synthetic */ C4531l(Object obj, int i10) {
        this.f15373a = i10;
        this.f15374b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C19222b c19222bM6849a;
        Object obj = this.f15374b;
        switch (this.f15373a) {
            case 0:
                InterfaceC6841b interfaceC6841b = ((C4532m) obj).f15357d;
                if (interfaceC6841b instanceof InterfaceC6844e) {
                    Object obj2 = C4525f.f15364a;
                    c19222bM6849a = C4525f.m6849a(((InterfaceC6844e) interfaceC6841b).mo5241b());
                } else if (interfaceC6841b instanceof InterfaceC6852m) {
                    Object obj3 = C4525f.f15364a;
                    c19222bM6849a = C4525f.m6849a(C0354c.m568l(interfaceC6841b));
                } else {
                    c19222bM6849a = null;
                }
                Map mapM14318o = c19222bM6849a != null ? C10055G.m14318o(new Pair(C4523d.f15360b, c19222bM6849a)) : null;
                return mapM14318o == null ? C10086y.f36820a : mapM14318o;
            default:
                C25499y c25499y = (C25499y) obj;
                Collection<InterfaceC1148j> collectionMo31577n = c25499y.mo31577n();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(collectionMo31577n, 10));
                Iterator<T> it = collectionMo31577n.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C25440H(c25499y, (InterfaceC1148j) it.next()));
                }
                return arrayList;
        }
    }
}
