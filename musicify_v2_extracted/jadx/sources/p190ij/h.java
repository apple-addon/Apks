package p190ij;

import Aj.B;
import Bd.c;
import Bi.p;
import Hi.N;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f59906a = new h();

    public final C5079b a(List list, N n10, p pVar) {
        List listM0 = v.M0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM0.iterator();
        while (it.hasNext()) {
            g gVarB = b(null, it.next());
            if (gVarB != null) {
                arrayList.add(gVarB);
            }
        }
        return n10 != null ? new y(arrayList, n10.f6405d.r(pVar)) : new C5079b(arrayList, new B(pVar, 1));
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
    public final g b(N n10, Object obj) {
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new w(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new m(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new u(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            Character ch2 = (Character) obj;
            ch2.getClass();
            return new e(ch2);
        }
        if (obj instanceof Float) {
            return new l(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new i(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            bool.getClass();
            return new C5080c(bool);
        }
        if (obj instanceof String) {
            String value = (String) obj;
            l.g(value, "value");
            return new x(value);
        }
        if (obj instanceof byte[]) {
            return a(n.i0((byte[]) obj), n10, p.BYTE);
        }
        boolean z10 = obj instanceof short[];
        ?? L5 = x.f36258a;
        int i10 = 0;
        if (z10) {
            short[] sArr = (short[]) obj;
            l.g(sArr, "<this>");
            int length = sArr.length;
            if (length != 0) {
                if (length != 1) {
                    L5 = new ArrayList(sArr.length);
                    int length2 = sArr.length;
                    while (i10 < length2) {
                        L5.add(Short.valueOf(sArr[i10]));
                        i10++;
                    }
                } else {
                    L5 = c.l(Short.valueOf(sArr[0]));
                }
            }
            return a(L5, n10, p.SHORT);
        }
        if (obj instanceof int[]) {
            return a(n.k0((int[]) obj), n10, p.INT);
        }
        if (obj instanceof long[]) {
            return a(n.l0((long[]) obj), n10, p.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            l.g(cArr, "<this>");
            int length3 = cArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    L5 = new ArrayList(cArr.length);
                    int length4 = cArr.length;
                    while (i10 < length4) {
                        L5.add(Character.valueOf(cArr[i10]));
                        i10++;
                    }
                } else {
                    L5 = c.l(Character.valueOf(cArr[0]));
                }
            }
            return a(L5, n10, p.CHAR);
        }
        if (obj instanceof float[]) {
            return a(n.j0((float[]) obj), n10, p.FLOAT);
        }
        if (!(obj instanceof double[])) {
            if (obj instanceof boolean[]) {
                return a(n.n0((boolean[]) obj), n10, p.BOOLEAN);
            }
            if (obj == null) {
                return new v(null);
            }
            return null;
        }
        double[] dArr = (double[]) obj;
        l.g(dArr, "<this>");
        int length5 = dArr.length;
        if (length5 != 0) {
            if (length5 != 1) {
                L5 = new ArrayList(dArr.length);
                int length6 = dArr.length;
                while (i10 < length6) {
                    L5.add(Double.valueOf(dArr[i10]));
                    i10++;
                }
            } else {
                L5 = c.l(Double.valueOf(dArr[0]));
            }
        }
        return a(L5, n10, p.DOUBLE);
    }
}
