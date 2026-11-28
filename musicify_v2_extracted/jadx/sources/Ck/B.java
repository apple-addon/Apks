package Ck;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2200a;

    public /* synthetic */ B(int i10) {
        this.f2200a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2200a) {
            case 0:
                U0.d draggingItem = (U0.d) obj;
                U0.d item = (U0.d) obj2;
                kotlin.jvm.internal.l.g(draggingItem, "draggingItem");
                kotlin.jvm.internal.l.g(item, "item");
                return Boolean.valueOf(draggingItem.a(item.d()));
            case 1:
                ((p135g3.o) obj).f58574d = (X2.s) obj2;
                return Unit.f62964a;
            default:
                L0.w wVar = (L0.w) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(p507z1.H.a((C7015c.d) list.get(i10), p507z1.H.f86249c, wVar));
                }
                return arrayList;
        }
    }
}
