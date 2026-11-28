package p375Ri;

import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6859t;
import p803oi.InterfaceC21222a;
import p980yi.C25499y;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ri.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5481x implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18683a;

    /* JADX INFO: renamed from: b */
    public final Object f18684b;

    public /* synthetic */ C5481x(Object obj, int i10) {
        this.f18683a = i10;
        this.f18684b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18683a) {
            case 0:
                ((C5483z) this.f18684b).f18688g.getClass();
                C10085x c10085x = C10085x.f36819a;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(c10085x, 10));
                Iterator<E> it = c10085x.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC6859t) it.next()).mo5229c());
                }
                return arrayList;
            default:
                C25499y.a aVar = (C25499y.a) this.f18684b;
                aVar.getClass();
                InterfaceC23823l<Object>[] interfaceC23823lArr = C25499y.a.f87704n;
                InterfaceC23823l<Object> interfaceC23823l = interfaceC23823lArr[10];
                Object objInvoke = aVar.f87711i.invoke();
                C19981l.m26524f(objInvoke, "getValue(...)");
                InterfaceC23823l<Object> interfaceC23823l2 = interfaceC23823lArr[12];
                Object objInvoke2 = aVar.f87713k.invoke();
                C19981l.m26524f(objInvoke2, "getValue(...)");
                return C10083v.m14465u0((Collection) objInvoke2, (Collection) objInvoke);
        }
    }
}
