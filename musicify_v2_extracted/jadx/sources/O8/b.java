package O8;

import Gj.v;
import N8.c;
import O.C1744d;
import gk.AbstractC5005c;
import gk.B;
import gk.C5006d;
import gk.e;
import gk.l;
import gk.m;
import gk.r;
import gk.s;
import gk.w;
import gk.y;
import gk.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p020ai.n;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f14797a = s.a(new C1744d(1));

    /* JADX WARN: Multi-variable type inference failed */
    public static Serializable a(l lVar) {
        Double dValueOf = null;
        if (lVar instanceof w) {
            return null;
        }
        if (lVar instanceof B) {
            B b10 = (B) lVar;
            if (b10.f()) {
                return b10.d();
            }
            if (m.f(b10) != null) {
                return Boolean.valueOf(m.e(b10));
            }
            if (m.i(b10) != null) {
                return Integer.valueOf(m.h(b10));
            }
            if (m.n(b10) != null) {
                return Long.valueOf(m.m(b10));
            }
            String strD = b10.d();
            kotlin.jvm.internal.l.g(strD, "<this>");
            try {
                if (v.n(strD)) {
                    dValueOf = Double.valueOf(Double.parseDouble(strD));
                }
            } catch (NumberFormatException unused) {
            }
            return dValueOf != null ? Double.valueOf(Double.parseDouble(b10.d())) : b10.toString();
        }
        if (lVar instanceof C5006d) {
            Iterable iterable = (Iterable) lVar;
            ArrayList arrayList = new ArrayList(p.A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(a((l) it.next()));
            }
            return arrayList;
        }
        if (!(lVar instanceof y)) {
            throw new n();
        }
        HashMap map = new HashMap();
        Iterator<T> it2 = ((y) lVar).f58943a.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            map.put((String) entry.getKey(), a((l) entry.getValue()));
        }
        return map;
    }

    public static l b(Object obj) {
        String string;
        if (obj == null) {
            return w.INSTANCE;
        }
        boolean z10 = obj instanceof c;
        r rVar = f14797a;
        if (z10) {
            return rVar.c(c.Companion.serializer(), obj);
        }
        if (obj instanceof c.d) {
            return rVar.c(c.d.Companion.serializer(), obj);
        }
        if (obj instanceof Map) {
            z zVar = new z();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && (string = key.toString()) != null) {
                    zVar.b(b(value), string);
                }
            }
            return zVar.a();
        }
        if (obj instanceof Collection) {
            e eVar = new e();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                eVar.a(b(it.next()));
            }
            return eVar.b();
        }
        if (obj instanceof Object[]) {
            e eVar2 = new e();
            for (Object obj2 : (Object[]) obj) {
                eVar2.a(b(obj2));
            }
            return eVar2.b();
        }
        if (obj instanceof Double) {
            Double d10 = (Double) obj;
            Number number = (Number) obj;
            return d10.doubleValue() == ((double) ((long) number.doubleValue())) ? m.b(Long.valueOf((long) number.doubleValue())) : m.b(number);
        }
        if (obj instanceof Number) {
            return m.b((Number) obj);
        }
        if (obj instanceof Boolean) {
            return m.a((Boolean) obj);
        }
        return obj instanceof String ? m.c((String) obj) : m.c(obj.toString());
    }

    public static final HashMap<String, Object> c(String jsonString) {
        kotlin.jvm.internal.l.g(jsonString, "jsonString");
        try {
            l lVarE = AbstractC5005c.f58899d.e(jsonString);
            if (!(lVarE instanceof y)) {
                return new HashMap<>();
            }
            HashMap<String, Object> map = new HashMap<>();
            Iterator<T> it = ((y) lVarE).f58943a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                map.put((String) entry.getKey(), a((l) entry.getValue()));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    public static final String d(HashMap obj) {
        kotlin.jvm.internal.l.g(obj, "obj");
        l lVarB = b(obj);
        r rVar = f14797a;
        rVar.getClass();
        return rVar.d(l.Companion.serializer(), lVarB);
    }
}
