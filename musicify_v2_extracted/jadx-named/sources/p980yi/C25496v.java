package p980yi;

import java.util.ArrayList;
import java.util.Collection;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p659gj.C18789h;
import p782nj.InterfaceC20900o;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: yi.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25496v implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25499y.a f87696a;

    public C25496v(C25499y.a aVar) {
        this.f87696a = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Collection collectionM27462a = InterfaceC20900o.a.m27462a(this.f87696a.m31638b().mo1869S(), null, 3);
        ArrayList<InterfaceC1150k> arrayList = new ArrayList();
        for (Object obj : collectionM27462a) {
            if (!C18789h.m24937m((InterfaceC1150k) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC1150k interfaceC1150k : arrayList) {
            InterfaceC1138e interfaceC1138e = interfaceC1150k instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150k : null;
            Class<?> clsM31632k = interfaceC1138e != null ? C25489p0.m31632k(interfaceC1138e) : null;
            C25499y c25499y = clsM31632k != null ? new C25499y(clsM31632k) : null;
            if (c25499y != null) {
                arrayList2.add(c25499y);
            }
        }
        return arrayList2;
    }
}
