package p149Gj;

import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0308c0;
import p128Fj.C1471t;

/* JADX INFO: renamed from: Gj.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1728s extends C1727r {
    /* JADX INFO: renamed from: j */
    public static String m2960j(String str, String str2) {
        C19981l.m26525g(str, "<this>");
        return C1471t.m2514F(C1471t.m2516H(new C1735z(str), new C0308c0(str2, 1)), "\n", null, 62);
    }

    /* JADX INFO: renamed from: l */
    public static String m2962l(String str) {
        int length;
        Comparable comparable;
        C19981l.m26525g(str, "<this>");
        List listM2521M = C1471t.m2521M(new C1735z(str));
        List list = listM2521M;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!C1708A.m2860Q((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!C1710a.m2903q(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM2521M.size();
        int iM14389s = C10076o.m14389s(listM2521M);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            int i10 = length + 1;
            if (length < 0) {
                C10076o.m14396z();
                throw null;
            }
            String str3 = (String) obj2;
            String strM2882m0 = ((length == 0 || length == iM14389s) && C1708A.m2860Q(str3)) ? null : C1709B.m2882m0(iIntValue, str3);
            if (strM2882m0 != null) {
                arrayList3.add(strM2882m0);
            }
            length = i10;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        C10083v.m14452h0(arrayList3, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: m */
    public static String m2963m(String str) {
        C19981l.m26525g(str, "<this>");
        if (C1708A.m2860Q("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listM2521M = C1471t.m2521M(new C1735z(str));
        int length = str.length();
        listM2521M.size();
        int iM14389s = C10076o.m14389s(listM2521M);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listM2521M) {
            int i11 = i10 + 1;
            String strSubstring = null;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            String str2 = (String) obj;
            if ((i10 != 0 && i10 != iM14389s) || !C1708A.m2860Q(str2)) {
                int length2 = str2.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!C1710a.m2903q(str2.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1 && C1732w.m2972D(str2, "|", i12, false)) {
                    strSubstring = str2.substring("|".length() + i12);
                    C19981l.m26524f(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i10 = i11;
        }
        StringBuilder sb2 = new StringBuilder(length);
        C10083v.m14452h0(arrayList, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }
}
