package Gj;

import J3.C1358q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class A extends w {
    public static boolean F(CharSequence charSequence, CharSequence other, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(other, "other");
        if (other instanceof String) {
            if (O(charSequence, (String) other, 0, z10, 2) >= 0) {
                return true;
            }
        } else if (M(charSequence, other, 0, charSequence.length(), z10, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean G(CharSequence charSequence, char c10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return N(charSequence, c10, 0, 2) >= 0;
    }

    public static boolean H(CharSequence charSequence, String str) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return charSequence instanceof String ? w.x((String) charSequence, str, false) : U(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean I(String str, char c10) {
        kotlin.jvm.internal.l.g(str, "<this>");
        return str.length() > 0 && C1149a.l(str.charAt(K(str)), c10, false);
    }

    public static p425ui.f J(String str) {
        kotlin.jvm.internal.l.g(str, "<this>");
        return new p425ui.f(0, str.length() - 1, 1);
    }

    public static int K(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static int L(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? M(charSequence, string, i10, charSequence.length(), z10, false) : ((String) charSequence).indexOf(string, i10);
    }

    public static final int M(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        p425ui.d dVar;
        if (z11) {
            int iK = K(charSequence);
            if (i10 > iK) {
                i10 = iK;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            dVar = new p425ui.d(i10, i11, -1);
        } else {
            if (i10 < 0) {
                i10 = 0;
            }
            int length = charSequence.length();
            if (i11 > length) {
                i11 = length;
            }
            dVar = new p425ui.f(i10, i11, 1);
        }
        boolean z12 = charSequence instanceof String;
        int i12 = dVar.f76978c;
        int i13 = dVar.f76977b;
        int i14 = dVar.f76976a;
        if (!z12 || !(charSequence2 instanceof String)) {
            boolean z13 = z10;
            if ((i12 > 0 && i14 <= i13) || (i12 < 0 && i13 <= i14)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z14 = z13;
                    z13 = z14;
                    if (U(charSequence4, 0, charSequence3, i14, charSequence2.length(), z14)) {
                        return i14;
                    }
                    if (i14 != i13) {
                        i14 += i12;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i12 > 0 && i14 <= i13) || (i12 < 0 && i13 <= i14)) {
            int i15 = i14;
            while (true) {
                String str = (String) charSequence2;
                boolean z15 = z10;
                if (w.z(0, i15, str.length(), str, (String) charSequence, z15)) {
                    return i15;
                }
                if (i15 != i13) {
                    i15 += i12;
                    z10 = z15;
                }
            }
        }
        return -1;
    }

    public static int N(CharSequence charSequence, char c10, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        return !(charSequence instanceof String) ? P(charSequence, new char[]{c10}, i10, false) : ((String) charSequence).indexOf(c10, i10);
    }

    public static /* synthetic */ int O(CharSequence charSequence, String str, int i10, boolean z10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return L(charSequence, str, i10, z10);
    }

    public static final int P(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(p042bi.n.e0(cArr), i10);
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iK = K(charSequence);
        if (i10 > iK) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i10);
            for (char c10 : cArr) {
                if (C1149a.l(c10, cCharAt, z10)) {
                    return i10;
                }
            }
            if (i10 == iK) {
                return -1;
            }
            i10++;
        }
    }

    public static boolean Q(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!C1149a.q(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static int R(CharSequence charSequence, char c10, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = K(charSequence);
        }
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c10, i10);
        }
        char[] cArr = {c10};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(p042bi.n.e0(cArr), i10);
        }
        int iK = K(charSequence);
        if (i10 > iK) {
            i10 = iK;
        }
        while (-1 < i10) {
            if (C1149a.l(cArr[0], charSequence.charAt(i10), false)) {
                return i10;
            }
            i10--;
        }
        return -1;
    }

    public static int S(CharSequence charSequence, String string, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = K(charSequence);
        }
        int i12 = i10;
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(string, "string");
        return !(charSequence instanceof String) ? M(charSequence, string, i12, 0, false, true) : ((String) charSequence).lastIndexOf(string, i12);
    }

    public static String T(String str, int i10, char c10) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.l.g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Desired length ", " is less than zero."));
        }
        if (i10 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i10);
            int length = i10 - str.length();
            int i11 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append(c10);
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            sb2.append((CharSequence) str);
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean U(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C1149a.l(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String V(String str, String prefix) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(prefix, "prefix");
        if (!w.E(str, prefix, false)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String W(String str, String str2) {
        kotlin.jvm.internal.l.g(str, "<this>");
        if (!H(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static StringBuilder X(CharSequence charSequence, int i10, int i11, CharSequence replacement) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        kotlin.jvm.internal.l.g(replacement, "replacement");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(B3.b.a("End index (", i11, ") is less than start index (", i10, ")."));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence, 0, i10);
        sb2.append(replacement);
        sb2.append(charSequence, i11, charSequence.length());
        return sb2;
    }

    public static final void Y(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List Z(String str, CharSequence charSequence, int i10) {
        Y(i10);
        int iL = L(charSequence, str, 0, false);
        if (iL == -1 || i10 == 1) {
            return Bd.c.l(charSequence.toString());
        }
        boolean z10 = i10 > 0;
        int i11 = 10;
        if (z10 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iL).toString());
            length = str.length() + iL;
            if (z10 && arrayList.size() == i10 - 1) {
                break;
            }
            iL = L(charSequence, str, length, false);
        } while (iL != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List a0(CharSequence charSequence, String[] strArr, int i10) {
        int i11 = (i10 & 4) != 0 ? 0 : 2;
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return Z(str, charSequence, i11);
            }
        }
        Y(i11);
        final List listD = C5335f0.d(strArr);
        c cVar = new c(charSequence, i11, new p308oi.p() { // from class: Gj.y
            /* JADX WARN: Code duplicated, block: B:6:0x0030  */
            @Override // p308oi.p
            public final Object invoke(Object obj, Object obj2) {
                Object next;
                Pair pair;
                String str2;
                Object next2;
                String str3;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.l.g(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                List list = listD;
                if (list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    p425ui.f fVar = new p425ui.f(iIntValue, DelimitedRangesSequence.length(), 1);
                    boolean z10 = DelimitedRangesSequence instanceof String;
                    int i12 = fVar.f76978c;
                    int i13 = fVar.f76977b;
                    if (!z10) {
                        if ((i12 > 0 && iIntValue <= i13) || (i12 < 0 && i13 <= iIntValue)) {
                            int i14 = iIntValue;
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    str2 = (String) next;
                                } while (!A.U(str2, 0, DelimitedRangesSequence, i14, str2.length(), false));
                                String str4 = (String) next;
                                if (str4 == null) {
                                    if (i14 == i13) {
                                        pair = null;
                                        break;
                                    }
                                    i14 += i12;
                                } else {
                                    pair = new Pair(Integer.valueOf(i14), str4);
                                    break;
                                }
                            }
                        } else {
                            pair = null;
                            break;
                        }
                    } else if ((i12 > 0 && iIntValue <= i13) || (i12 < 0 && i13 <= iIntValue)) {
                        int i15 = iIntValue;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                str3 = (String) next2;
                            } while (!w.z(0, i15, str3.length(), str3, (String) DelimitedRangesSequence, false));
                            String str5 = (String) next2;
                            if (str5 == null) {
                                if (i15 == i13) {
                                    pair = null;
                                    break;
                                }
                                i15 += i12;
                            } else {
                                pair = new Pair(Integer.valueOf(i15), str5);
                                break;
                            }
                        }
                    } else {
                        pair = null;
                        break;
                    }
                } else {
                    String str6 = (String) p042bi.v.y0(list);
                    int iO = A.O(DelimitedRangesSequence, str6, iIntValue, false, 4);
                    if (iO < 0) {
                        pair = null;
                        break;
                    }
                    pair = new Pair(Integer.valueOf(iO), str6);
                }
                if (pair != null) {
                    return new Pair(pair.getFirst(), Integer.valueOf(((String) pair.getSecond()).length()));
                }
                return null;
            }
        });
        ArrayList arrayList = new ArrayList(p042bi.p.A(new Fj.r(cVar), 10));
        for (p425ui.f range : cVar) {
            kotlin.jvm.internal.l.g(range, "range");
            arrayList.add(charSequence.subSequence(range.f76976a, range.f76977b + 1).toString());
        }
        return arrayList;
    }

    public static List b0(String str, char[] cArr) {
        kotlin.jvm.internal.l.g(str, "<this>");
        if (cArr.length == 1) {
            return Z(String.valueOf(cArr[0]), str, 0);
        }
        Y(0);
        c cVar = new c(str, 0, new x(cArr));
        ArrayList arrayList = new ArrayList(p042bi.p.A(new Fj.r(cVar), 10));
        for (p425ui.f range : cVar) {
            kotlin.jvm.internal.l.g(range, "range");
            arrayList.add(str.subSequence(range.f76976a, range.f76977b + 1).toString());
        }
        return arrayList;
    }

    public static boolean c0(String str, char c10) {
        kotlin.jvm.internal.l.g(str, "<this>");
        return str.length() > 0 && C1149a.l(str.charAt(0), c10, false);
    }

    public static String d0(char c10, String str, String str2) {
        int iN = N(str, c10, 0, 6);
        if (iN == -1) {
            return str2;
        }
        String strSubstring = str.substring(iN + 1, str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String e0(String str, String delimiter) {
        kotlin.jvm.internal.l.g(delimiter, "delimiter");
        int iO = O(str, delimiter, 0, false, 6);
        if (iO == -1) {
            return str;
        }
        String strSubstring = str.substring(delimiter.length() + iO, str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String f0(char c10, String str, String missingDelimiterValue) {
        kotlin.jvm.internal.l.g(str, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iR = R(str, c10, 0, 6);
        if (iR == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iR + 1, str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String g0(String str, String str2) {
        int iS = S(str, str2, 0, 6);
        if (iS == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iS, str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String h0(String missingDelimiterValue, char c10) {
        kotlin.jvm.internal.l.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iN = N(missingDelimiterValue, c10, 0, 6);
        if (iN == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iN);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String i0(String missingDelimiterValue, String str) {
        kotlin.jvm.internal.l.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iO = O(missingDelimiterValue, str, 0, false, 6);
        if (iO == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iO);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String j0(String missingDelimiterValue, char c10) {
        kotlin.jvm.internal.l.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.l.g(missingDelimiterValue, "missingDelimiterValue");
        int iR = R(missingDelimiterValue, c10, 0, 6);
        if (iR == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iR);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence k0(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zQ = C1149a.q(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zQ) {
                    break;
                }
                length--;
            } else if (zQ) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static String l0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i10 = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    i11 = -1;
                    break;
                }
                if (cCharAt == cArr[i11]) {
                    break;
                }
                i11++;
            }
            if (i11 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i10 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i10;
        }
        return charSequenceSubSequence.toString();
    }
}
