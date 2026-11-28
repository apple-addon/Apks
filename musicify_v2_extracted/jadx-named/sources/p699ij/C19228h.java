package p699ij;

import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p019Aj.C0143B;
import p035Bd.C0354c;
import p040Bi.EnumC0425p;
import p168Hi.C1990N;

/* JADX INFO: renamed from: ij.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19228h {

    /* JADX INFO: renamed from: a */
    public static final C19228h f61474a = new C19228h();

    /* JADX INFO: renamed from: a */
    public final C19222b m25601a(List list, C1990N c1990n, EnumC0425p enumC0425p) {
        List listM14426M0 = C10083v.m14426M0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM14426M0.iterator();
        while (it.hasNext()) {
            AbstractC19227g abstractC19227gM25602b = m25602b(null, it.next());
            if (abstractC19227gM25602b != null) {
                arrayList.add(abstractC19227gM25602b);
            }
        }
        return c1990n != null ? new C19245y(arrayList, c1990n.f6462d.m786r(enumC0425p)) : new C19222b(arrayList, new C0143B(enumC0425p, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ij.h] */
    /* JADX INFO: renamed from: b */
    public final AbstractC19227g m25602b(C1990N c1990n, Object obj) {
        if (obj instanceof Byte) {
            return new C19224d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new C19243w(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C19233m(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C19241u(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            Character ch2 = (Character) obj;
            ch2.getClass();
            return new C19225e(ch2);
        }
        if (obj instanceof Float) {
            return new C19232l(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C19229i(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            bool.getClass();
            return new C19223c(bool);
        }
        if (obj instanceof String) {
            String value = (String) obj;
            C19981l.m26525g(value, "value");
            return new C19244x(value);
        }
        if (obj instanceof byte[]) {
            return m25601a(C10075n.m14375i0((byte[]) obj), c1990n, EnumC0425p.BYTE);
        }
        boolean z10 = obj instanceof short[];
        ?? M568l = C10085x.f36819a;
        int i10 = 0;
        if (z10) {
            short[] sArr = (short[]) obj;
            C19981l.m26525g(sArr, "<this>");
            int length = sArr.length;
            if (length != 0) {
                if (length != 1) {
                    M568l = new ArrayList(sArr.length);
                    int length2 = sArr.length;
                    while (i10 < length2) {
                        M568l.add(Short.valueOf(sArr[i10]));
                        i10++;
                    }
                } else {
                    M568l = C0354c.m568l(Short.valueOf(sArr[0]));
                }
            }
            return m25601a(M568l, c1990n, EnumC0425p.SHORT);
        }
        if (obj instanceof int[]) {
            return m25601a(C10075n.m14377k0((int[]) obj), c1990n, EnumC0425p.INT);
        }
        if (obj instanceof long[]) {
            return m25601a(C10075n.m14378l0((long[]) obj), c1990n, EnumC0425p.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            C19981l.m26525g(cArr, "<this>");
            int length3 = cArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    M568l = new ArrayList(cArr.length);
                    int length4 = cArr.length;
                    while (i10 < length4) {
                        M568l.add(Character.valueOf(cArr[i10]));
                        i10++;
                    }
                } else {
                    M568l = C0354c.m568l(Character.valueOf(cArr[0]));
                }
            }
            return m25601a(M568l, c1990n, EnumC0425p.CHAR);
        }
        if (obj instanceof float[]) {
            return m25601a(C10075n.m14376j0((float[]) obj), c1990n, EnumC0425p.FLOAT);
        }
        if (!(obj instanceof double[])) {
            if (obj instanceof boolean[]) {
                return m25601a(C10075n.m14380n0((boolean[]) obj), c1990n, EnumC0425p.BOOLEAN);
            }
            if (obj == null) {
                return new C19242v(null);
            }
            return null;
        }
        double[] dArr = (double[]) obj;
        C19981l.m26525g(dArr, "<this>");
        int length5 = dArr.length;
        if (length5 != 0) {
            if (length5 != 1) {
                M568l = new ArrayList(dArr.length);
                int length6 = dArr.length;
                while (i10 < length6) {
                    M568l.add(Double.valueOf(dArr[i10]));
                    i10++;
                }
            } else {
                M568l = C0354c.m568l(Double.valueOf(dArr[0]));
            }
        }
        return m25601a(M568l, c1990n, EnumC0425p.DOUBLE);
    }
}
