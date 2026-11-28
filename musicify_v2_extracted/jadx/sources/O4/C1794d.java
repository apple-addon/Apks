package O4;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: O4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1794d extends AbstractC1796f<List<? extends Boolean>> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        boolean[] booleanArray = bundle.getBooleanArray(key);
        if (booleanArray != null) {
            return p042bi.n.n0(booleanArray);
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "List<Boolean>";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        List list = (List) obj;
        C1795e c1795e = N.l;
        if (list == null) {
            return Bd.c.l(c1795e.g(str));
        }
        return p042bi.v.u0(Bd.c.l(c1795e.g(str)), list);
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Object g(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return Bd.c.l(N.l.g(value));
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        List list = (List) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (list != null) {
            bundle.putBooleanArray(key, p042bi.v.I0(list));
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.AbstractC1796f
    public final /* bridge */ /* synthetic */ List<? extends Boolean> g() {
        return p042bi.x.f36258a;
    }
}
