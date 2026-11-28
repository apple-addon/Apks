package O4;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: O4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1802l extends AbstractC1796f<List<? extends Integer>> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        int[] intArray = bundle.getIntArray(key);
        if (intArray != null) {
            return p042bi.n.k0(intArray);
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "List<Int>";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        List list = (List) obj;
        C1803m c1803m = N.f14672b;
        if (list == null) {
            return Bd.c.l(c1803m.g(str));
        }
        return p042bi.v.u0(Bd.c.l(c1803m.g(str)), list);
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Object g(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return Bd.c.l(N.f14672b.g(value));
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        List list = (List) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (list != null) {
            bundle.putIntArray(key, p042bi.v.L0(list));
        }
    }

    @Override // O4.AbstractC1796f
    public final /* bridge */ /* synthetic */ List<? extends Integer> g() {
        return p042bi.x.f36258a;
    }
}
