package p389Sb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0315g;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p368Rb.C5046A;
import p418U.InterfaceC6502E;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Sb.R3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5944R3 {
    /* JADX INFO: renamed from: a */
    public static void m8358a(InterfaceC6502E stackedListShelf, InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2, String str, final List entities, final String str2, C5046A c5046a, int i10, float f10, InterfaceC21222a interfaceC21222a, InterfaceC21238q interfaceC21238q, InterfaceC21237p interfaceC21237p, int i11) {
        int i12 = i11 & 1;
        InterfaceC4280i itemModifier = InterfaceC4280i.a.f14547a;
        InterfaceC4280i headerModifier = i12 != 0 ? itemModifier : interfaceC4280i;
        if ((i11 & 2) == 0) {
            itemModifier = interfaceC4280i2;
        }
        C5046A c5046a2 = (i11 & 64) != 0 ? new C5046A((String) null, 3) : c5046a;
        final int i13 = (i11 & 128) != 0 ? 1 : i10;
        float f11 = (i11 & 256) != 0 ? 0 : f10;
        InterfaceC21222a interfaceC21222a2 = (i11 & 512) != 0 ? null : interfaceC21222a;
        C19981l.m26525g(stackedListShelf, "$this$stackedListShelf");
        C19981l.m26525g(headerModifier, "headerModifier");
        C19981l.m26525g(itemModifier, "itemModifier");
        C19981l.m26525g(entities, "entities");
        if (str != null) {
            InterfaceC6502E.m8744f(stackedListShelf, null, new C1852h(704113101, new C5910M3(headerModifier, str, interfaceC21222a2), true), 3);
        }
        if (i13 == 1) {
            InterfaceC6502E.m8743d(stackedListShelf, entities.size(), new C0315g(str2, 1, entities), new C1852h(255457549, new C5924O3(c5046a2, itemModifier, entities, str2, interfaceC21238q, interfaceC21237p), true), 4);
        } else {
            InterfaceC6502E.m8743d(stackedListShelf, ((entities.size() + i13) - 1) / i13, new InterfaceC21233l() { // from class: Sb.L3
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    int iIntValue = ((Integer) obj).intValue();
                    String id2 = ((MediaEntity) entities.get(i13 * iIntValue)).getId();
                    if (id2 == null) {
                        id2 = "";
                    }
                    return str2 + "#row-" + iIntValue + "#" + id2;
                }
            }, new C1852h(561903958, new C5938Q3(c5046a2, itemModifier, f11, i13, entities, str2, interfaceC21238q, interfaceC21237p), true), 4);
        }
    }
}
