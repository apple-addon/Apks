package p389Sb;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p418U.InterfaceC6502E;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Sb.G3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5868G3 {
    /* JADX INFO: renamed from: a */
    public static void m8331a(InterfaceC6502E interfaceC6502E, InterfaceC4280i rowModifier, int i10, List entities, String str, InterfaceC21238q interfaceC21238q, InterfaceC21237p interfaceC21237p, int i11) {
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        String str2 = (i11 & 16) != 0 ? null : str;
        C19981l.m26525g(interfaceC6502E, "<this>");
        C19981l.m26525g(rowModifier, "rowModifier");
        C19981l.m26525g(entities, "entities");
        if (i10 < 2) {
            throw new IllegalArgumentException("numOfColumns must be at least 2. For a single-column list, use stackedListShelf.");
        }
        InterfaceC6502E.m8743d(interfaceC6502E, (int) Math.ceil(((double) entities.size()) / ((double) i10)), null, new C1852h(-585902107, new C5861F3(i10, entities, rowModifier, aVar, str2, interfaceC21238q, interfaceC21237p), true), 6);
    }
}
