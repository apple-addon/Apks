package p048C4;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p025B3.C0229a;
import p025B3.C0233e;
import p025B3.C0235g;
import p025B3.C0236h;
import p025B3.C0237i;
import p047C3.C0519d0;
import p047C3.C0550x;

/* JADX INFO: renamed from: C4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0555c {

    /* JADX INFO: renamed from: a */
    public final String f1842a;

    /* JADX INFO: renamed from: b */
    public final String f1843b;

    /* JADX INFO: renamed from: c */
    public final boolean f1844c;

    /* JADX INFO: renamed from: d */
    public final long f1845d;

    /* JADX INFO: renamed from: e */
    public final long f1846e;

    /* JADX INFO: renamed from: f */
    public final C0559g f1847f;

    /* JADX INFO: renamed from: g */
    public final String[] f1848g;

    /* JADX INFO: renamed from: h */
    public final String f1849h;

    /* JADX INFO: renamed from: i */
    public final String f1850i;

    /* JADX INFO: renamed from: j */
    public final C0555c f1851j;

    /* JADX INFO: renamed from: k */
    public final HashMap<String, Integer> f1852k;

    /* JADX INFO: renamed from: l */
    public final HashMap<String, Integer> f1853l;

    /* JADX INFO: renamed from: m */
    public ArrayList f1854m;

    public C0555c(String str, String str2, long j10, long j11, C0559g c0559g, String[] strArr, String str3, String str4, C0555c c0555c) {
        this.f1842a = str;
        this.f1843b = str2;
        this.f1850i = str4;
        this.f1847f = c0559g;
        this.f1848g = strArr;
        this.f1844c = str2 != null;
        this.f1845d = j10;
        this.f1846e = j11;
        str3.getClass();
        this.f1849h = str3;
        this.f1851j = c0555c;
        this.f1852k = new HashMap<>();
        this.f1853l = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public static C0555c m1068a(String str) {
        return new C0555c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C16311C.TIME_UNSET, C16311C.TIME_UNSET, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: e */
    public static SpannableStringBuilder m1069e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C0229a.a aVar = new C0229a.a();
            aVar.m478b(new SpannableStringBuilder());
            treeMap.put(str, aVar);
        }
        CharSequence charSequence = ((C0229a.a) treeMap.get(str)).f831a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    /* JADX INFO: renamed from: b */
    public final C0555c m1070b(int i10) {
        ArrayList arrayList = this.f1854m;
        if (arrayList != null) {
            return (C0555c) arrayList.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: c */
    public final int m1071c() {
        ArrayList arrayList = this.f1854m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: d */
    public final void m1072d(TreeSet<Long> treeSet, boolean z10) {
        String str = this.f1842a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(str);
        if (z10 || zEquals || (zEquals2 && this.f1850i != null)) {
            long j10 = this.f1845d;
            if (j10 != C16311C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f1846e;
            if (j11 != C16311C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f1854m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f1854m.size(); i10++) {
            ((C0555c) this.f1854m.get(i10)).m1072d(treeSet, z10 || zEquals);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1073f(long j10) {
        long j11 = this.f1845d;
        long j12 = this.f1846e;
        if (j11 == C16311C.TIME_UNSET && j12 == C16311C.TIME_UNSET) {
            return true;
        }
        if (j11 <= j10 && j12 == C16311C.TIME_UNSET) {
            return true;
        }
        if (j11 != C16311C.TIME_UNSET || j10 >= j12) {
            return j11 <= j10 && j10 < j12;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m1074g(long j10, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f1849h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (m1073f(j10) && TtmlNode.TAG_DIV.equals(this.f1842a) && (str2 = this.f1850i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i10 = 0; i10 < m1071c(); i10++) {
            m1070b(i10).m1074g(j10, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0214  */
    /* JADX WARN: Code duplicated, block: B:146:0x0222  */
    /* JADX WARN: Code duplicated, block: B:148:0x0225  */
    /* JADX WARN: Code duplicated, block: B:150:0x0228  */
    /* JADX WARN: Code duplicated, block: B:151:0x022e  */
    /* JADX WARN: Code duplicated, block: B:153:0x023f  */
    /* JADX WARN: Code duplicated, block: B:166:0x026f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0287  */
    /* JADX WARN: Code duplicated, block: B:170:0x0296  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:175:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba  */
    /* JADX INFO: renamed from: h */
    public final void m1075h(long j10, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator<Map.Entry<String, Integer>> it;
        int i10;
        C0555c c0555c;
        int i11;
        int i12;
        C0559g c0559gM1096k;
        int i13;
        float f10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        float sizeChange;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        int i14;
        RelativeSizeSpan relativeSizeSpan;
        int i15;
        int i16;
        int i17;
        int i18;
        byte b10 = -1;
        int i19 = 1;
        if (m1073f(j10)) {
            String str2 = this.f1849h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator<Map.Entry<String, Integer>> it2 = this.f1853l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, Integer> next = it2.next();
                String key = next.getKey();
                HashMap<String, Integer> map3 = this.f1852k;
                int iIntValue = map3.containsKey(key) ? map3.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    C0229a.a aVar = (C0229a.a) treeMap.get(key);
                    aVar.getClass();
                    C0557e c0557e = (C0557e) map2.get(str3);
                    c0557e.getClass();
                    C0559g c0559gM1096k2 = C0558f.m1096k(this.f1847f, this.f1848g, map);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.f831a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        aVar.m478b(spannableStringBuilder);
                    }
                    if (c0559gM1096k2 != null) {
                        int i20 = c0559gM1096k2.f1887h;
                        if (((i20 == b10 && c0559gM1096k2.f1888i == b10) ? b10 : (i20 == i19 ? i19 : 0) | (c0559gM1096k2.f1888i == i19 ? 2 : 0)) != b10) {
                            int i21 = c0559gM1096k2.f1887h;
                            if (i21 != b10) {
                                if (i21 == i19) {
                                    i16 = i19;
                                } else {
                                    i16 = 0;
                                }
                                if (c0559gM1096k2.f1888i == i19) {
                                    i17 = 2;
                                } else {
                                    i17 = 0;
                                }
                                i18 = i16 | i17;
                            } else if (c0559gM1096k2.f1888i == b10) {
                                i18 = b10;
                                i19 = 1;
                            } else {
                                i19 = 1;
                                if (i21 == i19) {
                                    i16 = i19;
                                } else {
                                    i16 = 0;
                                }
                                if (c0559gM1096k2.f1888i == i19) {
                                    i17 = 2;
                                } else {
                                    i17 = 0;
                                }
                                i18 = i16 | i17;
                            }
                            StyleSpan styleSpan = new StyleSpan(i18);
                            i10 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i10 = 33;
                        }
                        if (c0559gM1096k2.f1885f == i19) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i10);
                        }
                        if (c0559gM1096k2.f1886g == i19) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i10);
                        }
                        if (c0559gM1096k2.f1882c) {
                            if (!c0559gM1096k2.f1882c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            C0236h.m485f(spannableStringBuilder, new ForegroundColorSpan(c0559gM1096k2.f1881b), iIntValue, iIntValue2);
                        }
                        if (c0559gM1096k2.f1884e) {
                            if (!c0559gM1096k2.f1884e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            C0236h.m485f(spannableStringBuilder, new BackgroundColorSpan(c0559gM1096k2.f1883d), iIntValue, iIntValue2);
                        }
                        if (c0559gM1096k2.f1880a != null) {
                            C0236h.m485f(spannableStringBuilder, new TypefaceSpan(c0559gM1096k2.f1880a), iIntValue, iIntValue2);
                        }
                        C0554b c0554b = c0559gM1096k2.f1897r;
                        if (c0554b != null) {
                            int i22 = c0554b.f1839a;
                            if (i22 == b10) {
                                int i23 = c0557e.f1878j;
                                i22 = (i23 == 2 || i23 == 1) ? 3 : 1;
                                i15 = 1;
                            } else {
                                i15 = c0554b.f1840b;
                            }
                            int i24 = c0554b.f1841c;
                            if (i24 == -2) {
                                i24 = 1;
                            }
                            C0236h.m485f(spannableStringBuilder, new C0237i(i22, i15, i24), iIntValue, iIntValue2);
                        }
                        int i25 = c0559gM1096k2.f1892m;
                        if (i25 == 2) {
                            C0555c c0555c2 = this.f1851j;
                            while (true) {
                                if (c0555c2 == null) {
                                    c0555c2 = null;
                                    break;
                                }
                                C0559g c0559gM1096k3 = C0558f.m1096k(c0555c2.f1847f, c0555c2.f1848g, map);
                                if (c0559gM1096k3 != null && c0559gM1096k3.f1892m == 1) {
                                    break;
                                } else {
                                    c0555c2 = c0555c2.f1851j;
                                }
                            }
                            if (c0555c2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(c0555c2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        c0555c = null;
                                        break;
                                    }
                                    C0555c c0555c3 = (C0555c) arrayDeque.pop();
                                    C0559g c0559gM1096k4 = C0558f.m1096k(c0555c3.f1847f, c0555c3.f1848g, map);
                                    if (c0559gM1096k4 != null && c0559gM1096k4.f1892m == 3) {
                                        c0555c = c0555c3;
                                        break;
                                    }
                                    for (int iM1071c = c0555c3.m1071c() - 1; iM1071c >= 0; iM1071c--) {
                                        arrayDeque.push(c0555c3.m1070b(iM1071c));
                                    }
                                }
                                if (c0555c != null) {
                                    if (c0555c.m1071c() != 1 || c0555c.m1070b(0).f1843b == null) {
                                        C0550x.m1061f("Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str4 = c0555c.m1070b(0).f1843b;
                                        int i26 = C0519d0.f1713a;
                                        C0559g c0559gM1096k5 = C0558f.m1096k(c0555c.f1847f, c0555c.f1848g, map);
                                        if (c0559gM1096k5 != null) {
                                            i11 = c0559gM1096k5.f1893n;
                                            i12 = b10;
                                        } else {
                                            i11 = b10;
                                            i12 = i11;
                                        }
                                        if (i11 == i12 && (c0559gM1096k = C0558f.m1096k(c0555c2.f1847f, c0555c2.f1848g, map)) != null) {
                                            i11 = c0559gM1096k.f1893n;
                                        }
                                        spannableStringBuilder.setSpan(new C0235g(str4, i11), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                            if (c0559gM1096k2.f1896q == 1) {
                                C0236h.m485f(spannableStringBuilder, new C0233e(), iIntValue, iIntValue2);
                            }
                            i13 = c0559gM1096k2.f1889j;
                            if (i13 != 1) {
                                it = it2;
                                C0236h.m485f(spannableStringBuilder, new AbsoluteSizeSpan((int) c0559gM1096k2.f1890k, true), iIntValue, iIntValue2);
                            } else if (i13 != 2) {
                                it = it2;
                                C0236h.m485f(spannableStringBuilder, new RelativeSizeSpan(c0559gM1096k2.f1890k), iIntValue, iIntValue2);
                            } else if (i13 != 3) {
                                it = it2;
                            } else {
                                sizeChange = c0559gM1096k2.f1890k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                i14 = 0;
                                while (i14 < length) {
                                    relativeSizeSpan = relativeSizeSpanArr[i14];
                                    Iterator<Map.Entry<String, Integer>> it3 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) != iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) == iIntValue2) {
                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                        }
                                    }
                                    i14++;
                                    it2 = it3;
                                }
                                it = it2;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            if ("p".equals(this.f1842a)) {
                                f10 = c0559gM1096k2.f1898s;
                                if (f10 != Float.MAX_VALUE) {
                                    aVar.f847q = (f10 * (-90.0f)) / 100.0f;
                                }
                                alignment = c0559gM1096k2.f1894o;
                                if (alignment != null) {
                                    aVar.f833c = alignment;
                                }
                                alignment2 = c0559gM1096k2.f1895p;
                                if (alignment2 != null) {
                                    aVar.f834d = alignment2;
                                }
                            }
                        } else if (i25 == 3 || i25 == 4) {
                            spannableStringBuilder.setSpan(new C0553a(), iIntValue, iIntValue2, 33);
                        }
                        if (c0559gM1096k2.f1896q == 1) {
                            C0236h.m485f(spannableStringBuilder, new C0233e(), iIntValue, iIntValue2);
                        }
                        i13 = c0559gM1096k2.f1889j;
                        if (i13 != 1) {
                            it = it2;
                            C0236h.m485f(spannableStringBuilder, new AbsoluteSizeSpan((int) c0559gM1096k2.f1890k, true), iIntValue, iIntValue2);
                        } else if (i13 != 2) {
                            it = it2;
                            C0236h.m485f(spannableStringBuilder, new RelativeSizeSpan(c0559gM1096k2.f1890k), iIntValue, iIntValue2);
                        } else if (i13 != 3) {
                            it = it2;
                        } else {
                            sizeChange = c0559gM1096k2.f1890k / 100.0f;
                            relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                            length = relativeSizeSpanArr.length;
                            i14 = 0;
                            while (i14 < length) {
                                relativeSizeSpan = relativeSizeSpanArr[i14];
                                Iterator<Map.Entry<String, Integer>> it4 = it2;
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                    sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                }
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) != iIntValue) {
                                }
                                i14++;
                                it2 = it4;
                            }
                            it = it2;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                        }
                        if ("p".equals(this.f1842a)) {
                            f10 = c0559gM1096k2.f1898s;
                            if (f10 != Float.MAX_VALUE) {
                                aVar.f847q = (f10 * (-90.0f)) / 100.0f;
                            }
                            alignment = c0559gM1096k2.f1894o;
                            if (alignment != null) {
                                aVar.f833c = alignment;
                            }
                            alignment2 = c0559gM1096k2.f1895p;
                            if (alignment2 != null) {
                                aVar.f834d = alignment2;
                            }
                        }
                    }
                    it2 = it;
                    b10 = -1;
                    i19 = 1;
                }
                it = it2;
                it2 = it;
                b10 = -1;
                i19 = 1;
            }
            for (int i27 = 0; i27 < m1071c(); i27++) {
                m1070b(i27).m1075h(j10, map, map2, str3, treeMap);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1076i(long j10, boolean z10, String str, TreeMap treeMap) {
        HashMap<String, Integer> map = this.f1852k;
        map.clear();
        HashMap<String, Integer> map2 = this.f1853l;
        map2.clear();
        String str2 = this.f1842a;
        if (TtmlNode.TAG_METADATA.equals(str2)) {
            return;
        }
        String str3 = this.f1849h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f1844c && z10) {
            SpannableStringBuilder spannableStringBuilderM1069e = m1069e(str4, treeMap);
            String str5 = this.f1843b;
            str5.getClass();
            spannableStringBuilderM1069e.append((CharSequence) str5);
            return;
        }
        if (TtmlNode.TAG_BR.equals(str2) && z10) {
            m1069e(str4, treeMap).append('\n');
            return;
        }
        if (m1073f(j10)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((C0229a.a) entry.getValue()).f831a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i10 = 0; i10 < m1071c(); i10++) {
                m1070b(i10).m1076i(j10, z10 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderM1069e2 = m1069e(str4, treeMap);
                int length = spannableStringBuilderM1069e2.length() - 1;
                while (length >= 0 && spannableStringBuilderM1069e2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderM1069e2.charAt(length) != '\n') {
                    spannableStringBuilderM1069e2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((C0229a.a) entry2.getValue()).f831a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
