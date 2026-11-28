package Sb;

import Ba.C0964g;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class R3 {
    public static void a(U.E stackedListShelf, O0.i iVar, O0.i iVar2, String str, final List entities, final String str2, Rb.A a10, int i10, float f10, p308oi.a aVar, p308oi.q qVar, p308oi.p pVar, int i11) {
        int i12 = i11 & 1;
        O0.i itemModifier = O0.i.a.f14365a;
        O0.i headerModifier = i12 != 0 ? itemModifier : iVar;
        if ((i11 & 2) == 0) {
            itemModifier = iVar2;
        }
        Rb.A a11 = (i11 & 64) != 0 ? new Rb.A((String) null, 3) : a10;
        final int i13 = (i11 & 128) != 0 ? 1 : i10;
        float f11 = (i11 & 256) != 0 ? 0 : f10;
        p308oi.a aVar2 = (i11 & 512) != 0 ? null : aVar;
        kotlin.jvm.internal.l.g(stackedListShelf, "$this$stackedListShelf");
        kotlin.jvm.internal.l.g(headerModifier, "headerModifier");
        kotlin.jvm.internal.l.g(itemModifier, "itemModifier");
        kotlin.jvm.internal.l.g(entities, "entities");
        if (str != null) {
            U.E.f(stackedListShelf, null, new H0.h(704113101, new M3(headerModifier, str, aVar2), true), 3);
        }
        if (i13 == 1) {
            U.E.d(stackedListShelf, entities.size(), new C0964g(str2, 1, entities), new H0.h(255457549, new O3(a11, itemModifier, entities, str2, qVar, pVar), true), 4);
        } else {
            U.E.d(stackedListShelf, ((entities.size() + i13) - 1) / i13, new p308oi.l() { // from class: Sb.L3
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    int iIntValue = ((Integer) obj).intValue();
                    String id2 = ((MediaEntity) entities.get(i13 * iIntValue)).getId();
                    if (id2 == null) {
                        id2 = "";
                    }
                    return str2 + "#row-" + iIntValue + "#" + id2;
                }
            }, new H0.h(561903958, new Q3(a11, itemModifier, f11, i13, entities, str2, qVar, pVar), true), 4);
        }
    }
}
