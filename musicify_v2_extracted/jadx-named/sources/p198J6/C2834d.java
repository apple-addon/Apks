package p198J6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: J6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2834d {

    /* JADX INFO: renamed from: a */
    public C2832b f9290a = new C2832b(Collections.synchronizedList(new ArrayList()), Collections.synchronizedList(new ArrayList()), Collections.synchronizedList(new ArrayList()), Collections.synchronizedList(new ArrayList()), new C2848r());

    public C2834d(int i10) {
    }

    /* JADX INFO: renamed from: b */
    public static void m4686b(int i10, int i11, List list) {
        if (list.size() <= i10 || list.size() <= i11) {
            return;
        }
        if (i11 > i10) {
            Collections.rotate(list.subList(i10, i11 + 1), -1);
        } else {
            Collections.rotate(list.subList(i11, i10 + 1), 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4687a(String storeId) {
        C19981l.m26525g(storeId, "storeId");
        C2848r c2848r = this.f9290a.f9287e;
        c2848r.getClass();
        C2848r.a aVar = c2848r.f9346a.get(storeId);
        return (aVar != null ? aVar.f9348b : 0) > 0;
    }
}
