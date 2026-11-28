package O4;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: O4.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1805o extends AbstractC1796f<List<? extends Long>> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return p042bi.n.l0(longArray);
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "List<Long>";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        List list = (List) obj;
        C1806p c1806p = N.f14676f;
        if (list == null) {
            return Bd.c.l(c1806p.g(str));
        }
        return p042bi.v.u0(Bd.c.l(c1806p.g(str)), list);
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Object g(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return Bd.c.l(N.f14676f.g(value));
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        List list = (List) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (list != null) {
            bundle.putLongArray(key, p042bi.v.N0(list));
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.AbstractC1796f
    public final /* bridge */ /* synthetic */ List<? extends Long> g() {
        return p042bi.x.f36258a;
    }
}
