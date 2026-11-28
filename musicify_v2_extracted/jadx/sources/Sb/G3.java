package Sb;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G3 {
    public static void a(U.E e10, O0.i rowModifier, int i10, List entities, String str, p308oi.q qVar, p308oi.p pVar, int i11) {
        O0.i.a aVar = O0.i.a.f14365a;
        String str2 = (i11 & 16) != 0 ? null : str;
        kotlin.jvm.internal.l.g(e10, "<this>");
        kotlin.jvm.internal.l.g(rowModifier, "rowModifier");
        kotlin.jvm.internal.l.g(entities, "entities");
        if (i10 < 2) {
            throw new IllegalArgumentException("numOfColumns must be at least 2. For a single-column list, use stackedListShelf.");
        }
        U.E.d(e10, (int) Math.ceil(((double) entities.size()) / ((double) i10)), null, new H0.h(-585902107, new F3(i10, entities, rowModifier, aVar, str2, qVar, pVar), true), 6);
    }
}
