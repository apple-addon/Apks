package Gj;

import Ba.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class s extends r {
    public static String j(String str, String str2) {
        kotlin.jvm.internal.l.g(str, "<this>");
        return Fj.t.F(Fj.t.H(new z(str), new c0(str2, 1)), "\n", null, 62);
    }

    public static String l(String str) {
        int length;
        Comparable comparable;
        kotlin.jvm.internal.l.g(str, "<this>");
        List listM = Fj.t.M(new z(str));
        List list = listM;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!A.Q((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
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
                if (!C1149a.q(str2.charAt(length))) {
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
        listM.size();
        int iS = p042bi.o.s(listM);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            int i10 = length + 1;
            if (length < 0) {
                p042bi.o.z();
                throw null;
            }
            String str3 = (String) obj2;
            String strM0 = ((length == 0 || length == iS) && A.Q(str3)) ? null : B.m0(iIntValue, str3);
            if (strM0 != null) {
                arrayList3.add(strM0);
            }
            length = i10;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        p042bi.v.h0(arrayList3, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }

    public static String m(String str) {
        kotlin.jvm.internal.l.g(str, "<this>");
        if (A.Q("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listM = Fj.t.M(new z(str));
        int length = str.length();
        listM.size();
        int iS = p042bi.o.s(listM);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listM) {
            int i11 = i10 + 1;
            String strSubstring = null;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            String str2 = (String) obj;
            if ((i10 != 0 && i10 != iS) || !A.Q(str2)) {
                int length2 = str2.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!C1149a.q(str2.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1 && w.D(str2, "|", i12, false)) {
                    strSubstring = str2.substring("|".length() + i12);
                    kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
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
        p042bi.v.h0(arrayList, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }
}
