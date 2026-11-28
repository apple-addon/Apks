package C4;

import B3.i;
import C3.C1005x;
import C3.d0;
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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f1853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f1854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f1857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap<String, Integer> f1858k;
    public final HashMap<String, Integer> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f1859m;

    public c(String str, String str2, long j10, long j11, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f1848a = str;
        this.f1849b = str2;
        this.f1856i = str4;
        this.f1853f = gVar;
        this.f1854g = strArr;
        this.f1850c = str2 != null;
        this.f1851d = j10;
        this.f1852e = j11;
        str3.getClass();
        this.f1855h = str3;
        this.f1857j = cVar;
        this.f1858k = new HashMap<>();
        this.l = new HashMap<>();
    }

    public static c a(String str) {
        return new c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            B3.a.C0012a c0012a = new B3.a.C0012a();
            c0012a.b(new SpannableStringBuilder());
            treeMap.put(str, c0012a);
        }
        CharSequence charSequence = ((B3.a.C0012a) treeMap.get(str)).f851a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final c b(int i10) {
        ArrayList arrayList = this.f1859m;
        if (arrayList != null) {
            return (c) arrayList.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f1859m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet<Long> treeSet, boolean z10) {
        String str = this.f1848a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(str);
        if (z10 || zEquals || (zEquals2 && this.f1856i != null)) {
            long j10 = this.f1851d;
            if (j10 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f1852e;
            if (j11 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f1859m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f1859m.size(); i10++) {
            ((c) this.f1859m.get(i10)).d(treeSet, z10 || zEquals);
        }
    }

    public final boolean f(long j10) {
        long j11 = this.f1851d;
        long j12 = this.f1852e;
        if (j11 == C.TIME_UNSET && j12 == C.TIME_UNSET) {
            return true;
        }
        if (j11 <= j10 && j12 == C.TIME_UNSET) {
            return true;
        }
        if (j11 != C.TIME_UNSET || j10 >= j12) {
            return j11 <= j10 && j10 < j12;
        }
        return true;
    }

    public final void g(long j10, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f1855h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j10) && TtmlNode.TAG_DIV.equals(this.f1848a) && (str2 = this.f1856i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i10 = 0; i10 < c(); i10++) {
            b(i10).g(j10, str, arrayList);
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
    public final void h(long j10, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator<Map.Entry<String, Integer>> it;
        int i10;
        c cVar;
        int i11;
        int i12;
        g gVarK;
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
        if (f(j10)) {
            String str2 = this.f1855h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator<Map.Entry<String, Integer>> it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, Integer> next = it2.next();
                String key = next.getKey();
                HashMap<String, Integer> map3 = this.f1858k;
                int iIntValue = map3.containsKey(key) ? map3.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    B3.a.C0012a c0012a = (B3.a.C0012a) treeMap.get(key);
                    c0012a.getClass();
                    e eVar = (e) map2.get(str3);
                    eVar.getClass();
                    g gVarK2 = f.k(this.f1853f, this.f1854g, map);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0012a.f851a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        c0012a.b(spannableStringBuilder);
                    }
                    if (gVarK2 != null) {
                        int i20 = gVarK2.f1892h;
                        if (((i20 == b10 && gVarK2.f1893i == b10) ? b10 : (i20 == i19 ? i19 : 0) | (gVarK2.f1893i == i19 ? 2 : 0)) != b10) {
                            int i21 = gVarK2.f1892h;
                            if (i21 != b10) {
                                if (i21 == i19) {
                                    i16 = i19;
                                } else {
                                    i16 = 0;
                                }
                                if (gVarK2.f1893i == i19) {
                                    i17 = 2;
                                } else {
                                    i17 = 0;
                                }
                                i18 = i16 | i17;
                            } else if (gVarK2.f1893i == b10) {
                                i18 = b10;
                                i19 = 1;
                            } else {
                                i19 = 1;
                                if (i21 == i19) {
                                    i16 = i19;
                                } else {
                                    i16 = 0;
                                }
                                if (gVarK2.f1893i == i19) {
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
                        if (gVarK2.f1890f == i19) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i10);
                        }
                        if (gVarK2.f1891g == i19) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i10);
                        }
                        if (gVarK2.f1887c) {
                            if (!gVarK2.f1887c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            B3.h.f(spannableStringBuilder, new ForegroundColorSpan(gVarK2.f1886b), iIntValue, iIntValue2);
                        }
                        if (gVarK2.f1889e) {
                            if (!gVarK2.f1889e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            B3.h.f(spannableStringBuilder, new BackgroundColorSpan(gVarK2.f1888d), iIntValue, iIntValue2);
                        }
                        if (gVarK2.f1885a != null) {
                            B3.h.f(spannableStringBuilder, new TypefaceSpan(gVarK2.f1885a), iIntValue, iIntValue2);
                        }
                        b bVar = gVarK2.f1901r;
                        if (bVar != null) {
                            int i22 = bVar.f1845a;
                            if (i22 == b10) {
                                int i23 = eVar.f1883j;
                                i22 = (i23 == 2 || i23 == 1) ? 3 : 1;
                                i15 = 1;
                            } else {
                                i15 = bVar.f1846b;
                            }
                            int i24 = bVar.f1847c;
                            if (i24 == -2) {
                                i24 = 1;
                            }
                            B3.h.f(spannableStringBuilder, new i(i22, i15, i24), iIntValue, iIntValue2);
                        }
                        int i25 = gVarK2.f1896m;
                        if (i25 == 2) {
                            c cVar2 = this.f1857j;
                            while (true) {
                                if (cVar2 == null) {
                                    cVar2 = null;
                                    break;
                                }
                                g gVarK3 = f.k(cVar2.f1853f, cVar2.f1854g, map);
                                if (gVarK3 != null && gVarK3.f1896m == 1) {
                                    break;
                                } else {
                                    cVar2 = cVar2.f1857j;
                                }
                            }
                            if (cVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(cVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        cVar = null;
                                        break;
                                    }
                                    c cVar3 = (c) arrayDeque.pop();
                                    g gVarK4 = f.k(cVar3.f1853f, cVar3.f1854g, map);
                                    if (gVarK4 != null && gVarK4.f1896m == 3) {
                                        cVar = cVar3;
                                        break;
                                    }
                                    for (int iC = cVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(cVar3.b(iC));
                                    }
                                }
                                if (cVar != null) {
                                    if (cVar.c() != 1 || cVar.b(0).f1849b == null) {
                                        C1005x.f("Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str4 = cVar.b(0).f1849b;
                                        int i26 = d0.f1720a;
                                        g gVarK5 = f.k(cVar.f1853f, cVar.f1854g, map);
                                        if (gVarK5 != null) {
                                            i11 = gVarK5.f1897n;
                                            i12 = b10;
                                        } else {
                                            i11 = b10;
                                            i12 = i11;
                                        }
                                        if (i11 == i12 && (gVarK = f.k(cVar2.f1853f, cVar2.f1854g, map)) != null) {
                                            i11 = gVarK.f1897n;
                                        }
                                        spannableStringBuilder.setSpan(new B3.g(str4, i11), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                            if (gVarK2.f1900q == 1) {
                                B3.h.f(spannableStringBuilder, new B3.e(), iIntValue, iIntValue2);
                            }
                            i13 = gVarK2.f1894j;
                            if (i13 != 1) {
                                it = it2;
                                B3.h.f(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarK2.f1895k, true), iIntValue, iIntValue2);
                            } else if (i13 != 2) {
                                it = it2;
                                B3.h.f(spannableStringBuilder, new RelativeSizeSpan(gVarK2.f1895k), iIntValue, iIntValue2);
                            } else if (i13 != 3) {
                                it = it2;
                            } else {
                                sizeChange = gVarK2.f1895k / 100.0f;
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
                            if ("p".equals(this.f1848a)) {
                                f10 = gVarK2.f1902s;
                                if (f10 != Float.MAX_VALUE) {
                                    c0012a.f866q = (f10 * (-90.0f)) / 100.0f;
                                }
                                alignment = gVarK2.f1898o;
                                if (alignment != null) {
                                    c0012a.f853c = alignment;
                                }
                                alignment2 = gVarK2.f1899p;
                                if (alignment2 != null) {
                                    c0012a.f854d = alignment2;
                                }
                            }
                        } else if (i25 == 3 || i25 == 4) {
                            spannableStringBuilder.setSpan(new a(), iIntValue, iIntValue2, 33);
                        }
                        if (gVarK2.f1900q == 1) {
                            B3.h.f(spannableStringBuilder, new B3.e(), iIntValue, iIntValue2);
                        }
                        i13 = gVarK2.f1894j;
                        if (i13 != 1) {
                            it = it2;
                            B3.h.f(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarK2.f1895k, true), iIntValue, iIntValue2);
                        } else if (i13 != 2) {
                            it = it2;
                            B3.h.f(spannableStringBuilder, new RelativeSizeSpan(gVarK2.f1895k), iIntValue, iIntValue2);
                        } else if (i13 != 3) {
                            it = it2;
                        } else {
                            sizeChange = gVarK2.f1895k / 100.0f;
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
                        if ("p".equals(this.f1848a)) {
                            f10 = gVarK2.f1902s;
                            if (f10 != Float.MAX_VALUE) {
                                c0012a.f866q = (f10 * (-90.0f)) / 100.0f;
                            }
                            alignment = gVarK2.f1898o;
                            if (alignment != null) {
                                c0012a.f853c = alignment;
                            }
                            alignment2 = gVarK2.f1899p;
                            if (alignment2 != null) {
                                c0012a.f854d = alignment2;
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
            for (int i27 = 0; i27 < c(); i27++) {
                b(i27).h(j10, map, map2, str3, treeMap);
            }
        }
    }

    public final void i(long j10, boolean z10, String str, TreeMap treeMap) {
        HashMap<String, Integer> map = this.f1858k;
        map.clear();
        HashMap<String, Integer> map2 = this.l;
        map2.clear();
        String str2 = this.f1848a;
        if (TtmlNode.TAG_METADATA.equals(str2)) {
            return;
        }
        String str3 = this.f1855h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f1850c && z10) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.f1849b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if (TtmlNode.TAG_BR.equals(str2) && z10) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j10)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((B3.a.C0012a) entry.getValue()).f851a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i10 = 0; i10 < c(); i10++) {
                b(i10).i(j10, z10 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((B3.a.C0012a) entry2.getValue()).f851a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
