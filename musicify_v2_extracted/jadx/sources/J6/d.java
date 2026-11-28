package J6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f9179a = new b(Collections.synchronizedList(new ArrayList()), Collections.synchronizedList(new ArrayList()), Collections.synchronizedList(new ArrayList()), Collections.synchronizedList(new ArrayList()), new r());

    public d(int i10) {
    }

    public static void b(int i10, int i11, List list) {
        if (list.size() <= i10 || list.size() <= i11) {
            return;
        }
        if (i11 > i10) {
            Collections.rotate(list.subList(i10, i11 + 1), -1);
        } else {
            Collections.rotate(list.subList(i11, i10 + 1), 1);
        }
    }

    public final boolean a(String storeId) {
        kotlin.jvm.internal.l.g(storeId, "storeId");
        r rVar = this.f9179a.f9176e;
        rVar.getClass();
        r.a aVar = rVar.f9234a.get(storeId);
        return (aVar != null ? aVar.f9236b : 0) > 0;
    }
}
