package p149Gj;

import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p025B3.C0230b;
import p035Bd.C0354c;
import p118F9.C1357c;
import p128Fj.C1469r;
import p195J3.C2519q;
import p803oi.InterfaceC21237p;
import p902ui.C23533d;
import p902ui.C23535f;

/* JADX INFO: renamed from: Gj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1708A extends C1732w {
    /* JADX INFO: renamed from: F */
    public static boolean m2849F(CharSequence charSequence, CharSequence other, boolean z10) {
        C19981l.m26525g(charSequence, "<this>");
        C19981l.m26525g(other, "other");
        if (other instanceof String) {
            if (m2858O(charSequence, (String) other, 0, z10, 2) >= 0) {
                return true;
            }
        } else if (m2856M(charSequence, other, 0, charSequence.length(), z10, false) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m2850G(CharSequence charSequence, char c10) {
        C19981l.m26525g(charSequence, "<this>");
        return m2857N(charSequence, c10, 0, 2) >= 0;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m2851H(CharSequence charSequence, String str) {
        C19981l.m26525g(charSequence, "<this>");
        return charSequence instanceof String ? C1732w.m2979x((String) charSequence, str, false) : m2864U(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    /* JADX INFO: renamed from: I */
    public static boolean m2852I(String str, char c10) {
        C19981l.m26525g(str, "<this>");
        return str.length() > 0 && C1710a.m2898l(str.charAt(m2854K(str)), c10, false);
    }

    /* JADX INFO: renamed from: J */
    public static C23535f m2853J(String str) {
        C19981l.m26525g(str, "<this>");
        return new C23535f(0, str.length() - 1, 1);
    }

    /* JADX INFO: renamed from: K */
    public static int m2854K(CharSequence charSequence) {
        C19981l.m26525g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: L */
    public static int m2855L(CharSequence charSequence, String string, int i10, boolean z10) {
        C19981l.m26525g(charSequence, "<this>");
        C19981l.m26525g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? m2856M(charSequence, string, i10, charSequence.length(), z10, false) : ((String) charSequence).indexOf(string, i10);
    }

    /* JADX INFO: renamed from: M */
    public static final int m2856M(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        C23533d c23533d;
        if (z11) {
            int iM2854K = m2854K(charSequence);
            if (i10 > iM2854K) {
                i10 = iM2854K;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            c23533d = new C23533d(i10, i11, -1);
        } else {
            if (i10 < 0) {
                i10 = 0;
            }
            int length = charSequence.length();
            if (i11 > length) {
                i11 = length;
            }
            c23533d = new C23535f(i10, i11, 1);
        }
        boolean z12 = charSequence instanceof String;
        int i12 = c23533d.f78734c;
        int i13 = c23533d.f78733b;
        int i14 = c23533d.f78732a;
        if (!z12 || !(charSequence2 instanceof String)) {
            boolean z13 = z10;
            if ((i12 > 0 && i14 <= i13) || (i12 < 0 && i13 <= i14)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z14 = z13;
                    z13 = z14;
                    if (m2864U(charSequence4, 0, charSequence3, i14, charSequence2.length(), z14)) {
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
                if (C1732w.m2981z(0, i15, str.length(), str, (String) charSequence, z15)) {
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

    /* JADX INFO: renamed from: N */
    public static int m2857N(CharSequence charSequence, char c10, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        C19981l.m26525g(charSequence, "<this>");
        return !(charSequence instanceof String) ? m2859P(charSequence, new char[]{c10}, i10, false) : ((String) charSequence).indexOf(c10, i10);
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ int m2858O(CharSequence charSequence, String str, int i10, boolean z10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m2855L(charSequence, str, i10, z10);
    }

    /* JADX INFO: renamed from: P */
    public static final int m2859P(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        C19981l.m26525g(charSequence, "<this>");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C10075n.m14371e0(cArr), i10);
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iM2854K = m2854K(charSequence);
        if (i10 > iM2854K) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i10);
            for (char c10 : cArr) {
                if (C1710a.m2898l(c10, cCharAt, z10)) {
                    return i10;
                }
            }
            if (i10 == iM2854K) {
                return -1;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m2860Q(CharSequence charSequence) {
        C19981l.m26525g(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!C1710a.m2903q(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: R */
    public static int m2861R(CharSequence charSequence, char c10, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = m2854K(charSequence);
        }
        C19981l.m26525g(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c10, i10);
        }
        char[] cArr = {c10};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(C10075n.m14371e0(cArr), i10);
        }
        int iM2854K = m2854K(charSequence);
        if (i10 > iM2854K) {
            i10 = iM2854K;
        }
        while (-1 < i10) {
            if (C1710a.m2898l(cArr[0], charSequence.charAt(i10), false)) {
                return i10;
            }
            i10--;
        }
        return -1;
    }

    /* JADX INFO: renamed from: S */
    public static int m2862S(CharSequence charSequence, String string, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = m2854K(charSequence);
        }
        int i12 = i10;
        C19981l.m26525g(charSequence, "<this>");
        C19981l.m26525g(string, "string");
        return !(charSequence instanceof String) ? m2856M(charSequence, string, i12, 0, false, true) : ((String) charSequence).lastIndexOf(string, i12);
    }

    /* JADX INFO: renamed from: T */
    public static String m2863T(String str, int i10, char c10) {
        CharSequence charSequenceSubSequence;
        C19981l.m26525g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Desired length ", " is less than zero."));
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

    /* JADX INFO: renamed from: U */
    public static final boolean m2864U(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        C19981l.m26525g(charSequence, "<this>");
        C19981l.m26525g(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C1710a.m2898l(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: V */
    public static String m2865V(String str, String prefix) {
        C19981l.m26525g(str, "<this>");
        C19981l.m26525g(prefix, "prefix");
        if (!C1732w.m2973E(str, prefix, false)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: W */
    public static String m2866W(String str, String str2) {
        C19981l.m26525g(str, "<this>");
        if (!m2851H(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: X */
    public static StringBuilder m2867X(CharSequence charSequence, int i10, int i11, CharSequence replacement) {
        C19981l.m26525g(charSequence, "<this>");
        C19981l.m26525g(replacement, "replacement");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(C0230b.m479a("End index (", i11, ") is less than start index (", i10, ")."));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence, 0, i10);
        sb2.append(replacement);
        sb2.append(charSequence, i11, charSequence.length());
        return sb2;
    }

    /* JADX INFO: renamed from: Y */
    public static final void m2868Y(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Limit must be non-negative, but was ").toString());
        }
    }

    /* JADX INFO: renamed from: Z */
    public static final List m2869Z(String str, CharSequence charSequence, int i10) {
        m2868Y(i10);
        int iM2855L = m2855L(charSequence, str, 0, false);
        if (iM2855L == -1 || i10 == 1) {
            return C0354c.m568l(charSequence.toString());
        }
        boolean z10 = i10 > 0;
        int i11 = 10;
        if (z10 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM2855L).toString());
            length = str.length() + iM2855L;
            if (z10 && arrayList.size() == i10 - 1) {
                break;
            }
            iM2855L = m2855L(charSequence, str, length, false);
        } while (iM2855L != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: a0 */
    public static List m2870a0(CharSequence charSequence, String[] strArr, int i10) {
        int i11 = (i10 & 4) != 0 ? 0 : 2;
        C19981l.m26525g(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m2869Z(str, charSequence, i11);
            }
        }
        m2868Y(i11);
        final List listM26722d = C20236f0.m26722d(strArr);
        C1712c c1712c = new C1712c(charSequence, i11, new InterfaceC21237p() { // from class: Gj.y
            /* JADX WARN: Code duplicated, block: B:6:0x0030  */
            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj, Object obj2) {
                Object next;
                Pair pair;
                String str2;
                Object next2;
                String str3;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                C19981l.m26525g(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                List list = listM26722d;
                if (list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    C23535f c23535f = new C23535f(iIntValue, DelimitedRangesSequence.length(), 1);
                    boolean z10 = DelimitedRangesSequence instanceof String;
                    int i12 = c23535f.f78734c;
                    int i13 = c23535f.f78733b;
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
                                } while (!C1708A.m2864U(str2, 0, DelimitedRangesSequence, i14, str2.length(), false));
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
                            } while (!C1732w.m2981z(0, i15, str3.length(), str3, (String) DelimitedRangesSequence, false));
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
                    String str6 = (String) C10083v.m14469y0(list);
                    int iM2858O = C1708A.m2858O(DelimitedRangesSequence, str6, iIntValue, false, 4);
                    if (iM2858O < 0) {
                        pair = null;
                        break;
                    }
                    pair = new Pair(Integer.valueOf(iM2858O), str6);
                }
                if (pair != null) {
                    return new Pair(pair.getFirst(), Integer.valueOf(((String) pair.getSecond()).length()));
                }
                return null;
            }
        });
        ArrayList arrayList = new ArrayList(C10077p.m14397A(new C1469r(c1712c), 10));
        for (C23535f range : c1712c) {
            C19981l.m26525g(range, "range");
            arrayList.add(charSequence.subSequence(range.f78732a, range.f78733b + 1).toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b0 */
    public static List m2871b0(String str, char[] cArr) {
        C19981l.m26525g(str, "<this>");
        if (cArr.length == 1) {
            return m2869Z(String.valueOf(cArr[0]), str, 0);
        }
        m2868Y(0);
        C1712c c1712c = new C1712c(str, 0, new C1733x(cArr));
        ArrayList arrayList = new ArrayList(C10077p.m14397A(new C1469r(c1712c), 10));
        for (C23535f range : c1712c) {
            C19981l.m26525g(range, "range");
            arrayList.add(str.subSequence(range.f78732a, range.f78733b + 1).toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m2872c0(String str, char c10) {
        C19981l.m26525g(str, "<this>");
        return str.length() > 0 && C1710a.m2898l(str.charAt(0), c10, false);
    }

    /* JADX INFO: renamed from: d0 */
    public static String m2873d0(char c10, String str, String str2) {
        int iM2857N = m2857N(str, c10, 0, 6);
        if (iM2857N == -1) {
            return str2;
        }
        String strSubstring = str.substring(iM2857N + 1, str.length());
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: e0 */
    public static String m2874e0(String str, String delimiter) {
        C19981l.m26525g(delimiter, "delimiter");
        int iM2858O = m2858O(str, delimiter, 0, false, 6);
        if (iM2858O == -1) {
            return str;
        }
        String strSubstring = str.substring(delimiter.length() + iM2858O, str.length());
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: f0 */
    public static String m2875f0(char c10, String str, String missingDelimiterValue) {
        C19981l.m26525g(str, "<this>");
        C19981l.m26525g(missingDelimiterValue, "missingDelimiterValue");
        int iM2861R = m2861R(str, c10, 0, 6);
        if (iM2861R == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM2861R + 1, str.length());
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: g0 */
    public static String m2876g0(String str, String str2) {
        int iM2862S = m2862S(str, str2, 0, 6);
        if (iM2862S == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iM2862S, str.length());
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: h0 */
    public static String m2877h0(String missingDelimiterValue, char c10) {
        C19981l.m26525g(missingDelimiterValue, "<this>");
        C19981l.m26525g(missingDelimiterValue, "missingDelimiterValue");
        int iM2857N = m2857N(missingDelimiterValue, c10, 0, 6);
        if (iM2857N == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iM2857N);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: i0 */
    public static String m2878i0(String missingDelimiterValue, String str) {
        C19981l.m26525g(missingDelimiterValue, "<this>");
        C19981l.m26525g(missingDelimiterValue, "missingDelimiterValue");
        int iM2858O = m2858O(missingDelimiterValue, str, 0, false, 6);
        if (iM2858O == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iM2858O);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: j0 */
    public static String m2879j0(String missingDelimiterValue, char c10) {
        C19981l.m26525g(missingDelimiterValue, "<this>");
        C19981l.m26525g(missingDelimiterValue, "missingDelimiterValue");
        int iM2861R = m2861R(missingDelimiterValue, c10, 0, 6);
        if (iM2861R == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iM2861R);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: k0 */
    public static CharSequence m2880k0(CharSequence charSequence) {
        C19981l.m26525g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zM2903q = C1710a.m2903q(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zM2903q) {
                    break;
                }
                length--;
            } else if (zM2903q) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    /* JADX INFO: renamed from: l0 */
    public static String m2881l0(String str, char... cArr) {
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
