package p048C4;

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
import p025B3.C0229a;
import p047C3.C0519d0;
import p924w4.InterfaceC24302h;

/* JADX INFO: renamed from: C4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0560h implements InterfaceC24302h {

    /* JADX INFO: renamed from: a */
    public final C0555c f1901a;

    /* JADX INFO: renamed from: b */
    public final long[] f1902b;

    /* JADX INFO: renamed from: c */
    public final Map<String, C0559g> f1903c;

    /* JADX INFO: renamed from: d */
    public final HashMap f1904d;

    /* JADX INFO: renamed from: e */
    public final HashMap f1905e;

    public C0560h(C0555c c0555c, HashMap map, HashMap map2, HashMap map3) {
        this.f1901a = c0555c;
        this.f1904d = map2;
        this.f1905e = map3;
        this.f1903c = Collections.unmodifiableMap(map);
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        c0555c.m1072d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        this.f1902b = jArr;
    }

    @Override // p924w4.InterfaceC24302h
    public final List<C0229a> getCues(long j10) {
        C0555c c0555c = this.f1901a;
        ArrayList<Pair> arrayList = new ArrayList();
        c0555c.m1074g(j10, c0555c.f1849h, arrayList);
        TreeMap treeMap = new TreeMap();
        c0555c.m1076i(j10, false, c0555c.f1849h, treeMap);
        HashMap map = this.f1904d;
        c0555c.m1075h(j10, this.f1903c, map, c0555c.f1849h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) this.f1905e.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C0557e c0557e = (C0557e) map.get(pair.first);
                c0557e.getClass();
                C0229a.a aVar = new C0229a.a();
                aVar.f832b = bitmapDecodeByteArray;
                aVar.f831a = null;
                aVar.f838h = c0557e.f1870b;
                aVar.f839i = 0;
                aVar.f835e = c0557e.f1871c;
                aVar.f836f = 0;
                aVar.f837g = c0557e.f1873e;
                aVar.f842l = c0557e.f1874f;
                aVar.f843m = c0557e.f1875g;
                aVar.f846p = c0557e.f1878j;
                arrayList2.add(aVar.m477a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C0557e c0557e2 = (C0557e) map.get(entry.getKey());
            c0557e2.getClass();
            C0229a.a aVar2 = (C0229a.a) entry.getValue();
            CharSequence charSequence = aVar2.f831a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (C0553a c0553a : (C0553a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C0553a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c0553a), spannableStringBuilder.getSpanEnd(c0553a), (CharSequence) "");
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
            aVar2.f835e = c0557e2.f1871c;
            aVar2.f836f = c0557e2.f1872d;
            aVar2.f837g = c0557e2.f1873e;
            aVar2.f838h = c0557e2.f1870b;
            aVar2.f842l = c0557e2.f1874f;
            aVar2.f841k = c0557e2.f1877i;
            aVar2.f840j = c0557e2.f1876h;
            aVar2.f846p = c0557e2.f1878j;
            arrayList2.add(aVar2.m477a());
        }
        return arrayList2;
    }

    @Override // p924w4.InterfaceC24302h
    public final long getEventTime(int i10) {
        return this.f1902b[i10];
    }

    @Override // p924w4.InterfaceC24302h
    public final int getEventTimeCount() {
        return this.f1902b.length;
    }

    @Override // p924w4.InterfaceC24302h
    public final int getNextEventTimeIndex(long j10) {
        long[] jArr = this.f1902b;
        int iM984b = C0519d0.m984b(jArr, j10, false);
        if (iM984b < jArr.length) {
            return iM984b;
        }
        return -1;
    }
}
