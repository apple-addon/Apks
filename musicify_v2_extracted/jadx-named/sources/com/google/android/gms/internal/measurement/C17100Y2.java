package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Y2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17100Y2 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC17229q m21385a(C17146e2 c17146e2) {
        if (c17146e2 == null) {
            return InterfaceC17229q.f55292v;
        }
        int i10 = C16982H2.f54889a[c17146e2.m21413u().ordinal()];
        if (i10 == 1) {
            return c17146e2.m21411B() ? new C17243s(c17146e2.m21415w()) : InterfaceC17229q.f55291E;
        }
        if (i10 == 2) {
            return c17146e2.m21410A() ? new C17180j(Double.valueOf(c17146e2.m21412t())) : new C17180j(null);
        }
        if (i10 == 3) {
            return c17146e2.m21418z() ? new C17166h(Boolean.valueOf(c17146e2.m21417y())) : new C17166h(null);
        }
        if (i10 != 4) {
            if (i10 != 5) {
                throw new IllegalStateException("Invalid entity: ".concat(String.valueOf(c17146e2)));
            }
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List<C17146e2> listM21416x = c17146e2.m21416x();
        ArrayList arrayList = new ArrayList();
        Iterator<C17146e2> it = listM21416x.iterator();
        while (it.hasNext()) {
            arrayList.add(m21385a(it.next()));
        }
        return new C17250t(c17146e2.m21414v(), arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC17229q m21386b(Object obj) {
        if (obj == null) {
            return InterfaceC17229q.f55293w;
        }
        if (obj instanceof String) {
            return new C17243s((String) obj);
        }
        if (obj instanceof Double) {
            return new C17180j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C17180j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C17180j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C17166h((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C17159g c17159g = new C17159g();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c17159g.m21464y(m21386b(it.next()));
            }
            return c17159g;
        }
        C17222p c17222p = new C17222p();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC17229q interfaceC17229qM21386b = m21386b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c17222p.mo21462s((String) string, interfaceC17229qM21386b);
            }
        }
        return c17222p;
    }
}
