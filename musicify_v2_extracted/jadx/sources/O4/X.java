package O4;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X extends AbstractC1796f<List<? extends String>> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        String[] stringArray = bundle.getStringArray(key);
        if (stringArray != null) {
            return p042bi.n.m0(stringArray);
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "List<String>";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        List list = (List) obj;
        if (list == null) {
            return Bd.c.l(str);
        }
        return p042bi.v.u0(Bd.c.l(str), list);
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Object g(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return Bd.c.l(value);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        List list = (List) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (list == null) {
            p218k5.f.a(key, bundle);
            return;
        }
        String[] value = (String[]) list.toArray(new String[0]);
        kotlin.jvm.internal.l.g(value, "value");
        bundle.putStringArray(key, value);
    }

    @Override // O4.AbstractC1796f
    public final /* bridge */ /* synthetic */ List<? extends String> g() {
        return p042bi.x.f36258a;
    }
}
