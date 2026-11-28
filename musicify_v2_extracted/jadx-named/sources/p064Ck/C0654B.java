package p064Ck;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.InterfaceC3430w;
import p419U0.C6544d;
import p480X2.InterfaceC7616s;
import p651g3.C18655o;
import p803oi.InterfaceC21237p;
import p985z1.C25650H;
import p985z1.C25672c;

/* JADX INFO: renamed from: Ck.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0654B implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2198a;

    public /* synthetic */ C0654B(int i10) {
        this.f2198a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2198a) {
            case 0:
                C6544d draggingItem = (C6544d) obj;
                C6544d item = (C6544d) obj2;
                C19981l.m26525g(draggingItem, "draggingItem");
                C19981l.m26525g(item, "item");
                return Boolean.valueOf(draggingItem.m8820a(item.m8822d()));
            case 1:
                ((C18655o) obj).f60129d = (InterfaceC7616s) obj2;
                return Unit.f64582a;
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(C25650H.m31963a((C25672c.d) list.get(i10), C25650H.f88164c, interfaceC3430w));
                }
                return arrayList;
        }
    }
}
