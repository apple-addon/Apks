package p302O8;

import ai.C8537n;
import bi.C10077p;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p282N8.C3931c;
import p293O.C4203d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18823r;
import p660gk.C18824s;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;

/* JADX INFO: renamed from: O8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4408b {

    /* JADX INFO: renamed from: a */
    public static final C18823r f14986a = C18824s.m25077a(new C4203d(1));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Serializable m6742a(AbstractC18817l abstractC18817l) {
        Double dValueOf = null;
        if (abstractC18817l instanceof C18828w) {
            return null;
        }
        if (abstractC18817l instanceof AbstractC18803B) {
            AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817l;
            if (abstractC18803B.mo25049f()) {
                return abstractC18803B.mo25048d();
            }
            if (C18818m.m25064f(abstractC18803B) != null) {
                return Boolean.valueOf(C18818m.m25063e(abstractC18803B));
            }
            if (C18818m.m25067i(abstractC18803B) != null) {
                return Integer.valueOf(C18818m.m25066h(abstractC18803B));
            }
            if (C18818m.m25072n(abstractC18803B) != null) {
                return Long.valueOf(C18818m.m25071m(abstractC18803B));
            }
            String strMo25048d = abstractC18803B.mo25048d();
            C19981l.m26525g(strMo25048d, "<this>");
            try {
                if (C1731v.m2964n(strMo25048d)) {
                    dValueOf = Double.valueOf(Double.parseDouble(strMo25048d));
                }
            } catch (NumberFormatException unused) {
            }
            return dValueOf != null ? Double.valueOf(Double.parseDouble(abstractC18803B.mo25048d())) : abstractC18803B.toString();
        }
        if (abstractC18817l instanceof C18809d) {
            Iterable iterable = (Iterable) abstractC18817l;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(m6742a((AbstractC18817l) it.next()));
            }
            return arrayList;
        }
        if (!(abstractC18817l instanceof C18830y)) {
            throw new C8537n();
        }
        HashMap map = new HashMap();
        Iterator<T> it2 = ((C18830y) abstractC18817l).f60503a.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            map.put((String) entry.getKey(), m6742a((AbstractC18817l) entry.getValue()));
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC18817l m6743b(Object obj) {
        String string;
        if (obj == null) {
            return C18828w.INSTANCE;
        }
        boolean z10 = obj instanceof C3931c;
        C18823r c18823r = f14986a;
        if (z10) {
            return c18823r.m25052c(C3931c.Companion.serializer(), obj);
        }
        if (obj instanceof C3931c.d) {
            return c18823r.m25052c(C3931c.d.Companion.serializer(), obj);
        }
        if (obj instanceof Map) {
            C18831z c18831z = new C18831z();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && (string = key.toString()) != null) {
                    c18831z.m25080b(m6743b(value), string);
                }
            }
            return c18831z.m25079a();
        }
        if (obj instanceof Collection) {
            C18810e c18810e = new C18810e();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                c18810e.m25055a(m6743b(it.next()));
            }
            return c18810e.m25056b();
        }
        if (obj instanceof Object[]) {
            C18810e c18810e2 = new C18810e();
            for (Object obj2 : (Object[]) obj) {
                c18810e2.m25055a(m6743b(obj2));
            }
            return c18810e2.m25056b();
        }
        if (obj instanceof Double) {
            Double d10 = (Double) obj;
            Number number = (Number) obj;
            return d10.doubleValue() == ((double) ((long) number.doubleValue())) ? C18818m.m25060b(Long.valueOf((long) number.doubleValue())) : C18818m.m25060b(number);
        }
        if (obj instanceof Number) {
            return C18818m.m25060b((Number) obj);
        }
        if (obj instanceof Boolean) {
            return C18818m.m25059a((Boolean) obj);
        }
        return obj instanceof String ? C18818m.m25061c((String) obj) : C18818m.m25061c(obj.toString());
    }

    /* JADX INFO: renamed from: c */
    public static final HashMap<String, Object> m6744c(String jsonString) {
        C19981l.m26525g(jsonString, "jsonString");
        try {
            AbstractC18817l abstractC18817lM25054e = AbstractC18808c.f60459d.m25054e(jsonString);
            if (!(abstractC18817lM25054e instanceof C18830y)) {
                return new HashMap<>();
            }
            HashMap<String, Object> map = new HashMap<>();
            Iterator<T> it = ((C18830y) abstractC18817lM25054e).f60503a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                map.put((String) entry.getKey(), m6742a((AbstractC18817l) entry.getValue()));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m6745d(HashMap obj) {
        C19981l.m26525g(obj, "obj");
        AbstractC18817l abstractC18817lM6743b = m6743b(obj);
        C18823r c18823r = f14986a;
        c18823r.getClass();
        return c18823r.m25053d(AbstractC18817l.Companion.serializer(), abstractC18817lM6743b);
    }
}
