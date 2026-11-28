package C4;

import C3.d0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p450w4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f1906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, g> f1907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1909e;

    public h(c cVar, HashMap map, HashMap map2, HashMap map3) {
        this.f1905a = cVar;
        this.f1908d = map2;
        this.f1909e = map3;
        this.f1907c = Collections.unmodifiableMap(map);
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        cVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        this.f1906b = jArr;
    }

    @Override // p450w4.h
    public final List<B3.a> getCues(long j10) {
        c cVar = this.f1905a;
        ArrayList<Pair> arrayList = new ArrayList();
        cVar.g(j10, cVar.f1855h, arrayList);
        TreeMap treeMap = new TreeMap();
        cVar.i(j10, false, cVar.f1855h, treeMap);
        HashMap map = this.f1908d;
        cVar.h(j10, this.f1907c, map, cVar.f1855h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) this.f1909e.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) map.get(pair.first);
                eVar.getClass();
                B3.a.C0012a c0012a = new B3.a.C0012a();
                c0012a.f852b = bitmapDecodeByteArray;
                c0012a.f851a = null;
                c0012a.f858h = eVar.f1875b;
                c0012a.f859i = 0;
                c0012a.f855e = eVar.f1876c;
                c0012a.f856f = 0;
                c0012a.f857g = eVar.f1878e;
                c0012a.l = eVar.f1879f;
                c0012a.f862m = eVar.f1880g;
                c0012a.f865p = eVar.f1883j;
                arrayList2.add(c0012a.a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) map.get(entry.getKey());
            eVar2.getClass();
            B3.a.C0012a c0012a2 = (B3.a.C0012a) entry.getValue();
            CharSequence charSequence = c0012a2.f851a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), (CharSequence) "");
            }
            for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                        i12++;
                    }
                    int i13 = i12 - i11;
                    if (i13 > 0) {
                        spannableStringBuilder.delete(i10, i13 + i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
                if (spannableStringBuilder.charAt(i14) == '\n') {
                    int i15 = i14 + 1;
                    if (spannableStringBuilder.charAt(i15) == ' ') {
                        spannableStringBuilder.delete(i15, i14 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
                if (spannableStringBuilder.charAt(i16) == ' ') {
                    int i17 = i16 + 1;
                    if (spannableStringBuilder.charAt(i17) == '\n') {
                        spannableStringBuilder.delete(i16, i17);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c0012a2.f855e = eVar2.f1876c;
            c0012a2.f856f = eVar2.f1877d;
            c0012a2.f857g = eVar2.f1878e;
            c0012a2.f858h = eVar2.f1875b;
            c0012a2.l = eVar2.f1879f;
            c0012a2.f861k = eVar2.f1882i;
            c0012a2.f860j = eVar2.f1881h;
            c0012a2.f865p = eVar2.f1883j;
            arrayList2.add(c0012a2.a());
        }
        return arrayList2;
    }

    @Override // p450w4.h
    public final long getEventTime(int i10) {
        return this.f1906b[i10];
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
        return this.f1906b.length;
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long j10) {
        long[] jArr = this.f1906b;
        int iB = d0.b(jArr, j10, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }
}
