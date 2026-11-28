package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y2 {
    public static InterfaceC4671q a(C4590e2 c4590e2) {
        if (c4590e2 == null) {
            return InterfaceC4671q.f53848v;
        }
        int i10 = H2.f53448a[c4590e2.u().ordinal()];
        if (i10 == 1) {
            return c4590e2.B() ? new C4684s(c4590e2.w()) : InterfaceC4671q.f53847E;
        }
        if (i10 == 2) {
            return c4590e2.A() ? new C4622j(Double.valueOf(c4590e2.t())) : new C4622j(null);
        }
        if (i10 == 3) {
            return c4590e2.z() ? new C4608h(Boolean.valueOf(c4590e2.y())) : new C4608h(null);
        }
        if (i10 != 4) {
            if (i10 != 5) {
                throw new IllegalStateException("Invalid entity: ".concat(String.valueOf(c4590e2)));
            }
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List<C4590e2> listX = c4590e2.x();
        ArrayList arrayList = new ArrayList();
        Iterator<C4590e2> it = listX.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return new C4691t(c4590e2.v(), arrayList);
    }

    public static InterfaceC4671q b(Object obj) {
        if (obj == null) {
            return InterfaceC4671q.w;
        }
        if (obj instanceof String) {
            return new C4684s((String) obj);
        }
        if (obj instanceof Double) {
            return new C4622j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C4622j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C4622j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C4608h((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C4601g c4601g = new C4601g();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c4601g.y(b(it.next()));
            }
            return c4601g;
        }
        C4664p c4664p = new C4664p();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC4671q interfaceC4671qB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c4664p.s((String) string, interfaceC4671qB);
            }
        }
        return c4664p;
    }
}
