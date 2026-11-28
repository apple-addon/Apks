package p256M3;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: M3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3611m {

    /* JADX INFO: renamed from: a */
    public final a f12369a;

    /* JADX INFO: renamed from: b */
    public final HashMap<String, Uri> f12370b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f12371c;

    /* JADX INFO: renamed from: d */
    public String f12372d;

    /* JADX INFO: renamed from: M3.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final C25739r f12373a;

        /* JADX INFO: renamed from: b */
        public final String f12374b;

        /* JADX INFO: renamed from: c */
        public final String f12375c;

        /* JADX INFO: renamed from: d */
        public final C25739r f12376d;

        public a(C25739r c25739r, String str, String str2) {
            C25739r.a aVarM32155a = c25739r.m32155a();
            aVarM32155a.f88880a = null;
            aVarM32155a.f88890k = null;
            C25739r c25739r2 = new C25739r(aVarM32155a);
            this.f12373a = c25739r2;
            C25739r.a aVarM32155a2 = c25739r2.m32155a();
            aVarM32155a2.f88887h = -1;
            this.f12376d = new C25739r(aVarM32155a2);
            this.f12374b = str;
            this.f12375c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f12376d, aVar.f12376d) && Objects.equals(this.f12374b, aVar.f12374b) && Objects.equals(this.f12375c, aVar.f12375c);
        }

        public final int hashCode() {
            return Objects.hash(this.f12376d, this.f12374b, this.f12375c);
        }
    }

    public C3611m(a aVar, String str, Uri uri, int i10) {
        this.f12369a = aVar;
        HashMap<String, Uri> map = new HashMap<>();
        this.f12370b = map;
        map.put(str, uri);
        this.f12372d = str;
        ArrayList arrayList = new ArrayList();
        this.f12371c = arrayList;
        if (i10 != -1) {
            arrayList.add(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6765E<C3611m> m5621a(List<C3604f.a> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C3604f.a aVar = list.get(i10);
            if (aVar.f12260a != null) {
                try {
                    m5623d(aVar.f12260a, null, i10, arrayList, new a(aVar.f12261b, aVar.f12263d, aVar.f12262c), map, map2);
                } catch (C25701B unused) {
                }
            }
        }
        return AbstractC6765E.m9125y(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC6765E<C3611m> m5622b(List<C3604f.c> list) throws C25701B {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C3604f.c cVar = list.get(i10);
            m5623d(cVar.f12268a, cVar.f12275h, i10, arrayList, new a(cVar.f12269b, cVar.f12276i, null), map, map2);
        }
        return AbstractC6765E.m9125y(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public static void m5623d(Uri uri, String str, int i10, ArrayList arrayList, a aVar, HashMap map, HashMap map2) throws C25701B {
        int i11;
        String str2;
        Integer num = (Integer) map.get(aVar);
        int i12 = 1;
        if (num == null) {
            map2.put(aVar, 0);
            if (str == null) {
                map2.put(aVar, 1);
                str = ".";
            }
            C3611m c3611m = new C3611m(aVar, str, uri, i10);
            map.put(aVar, Integer.valueOf(arrayList.size()));
            arrayList.add(c3611m);
            return;
        }
        if (str == null) {
            Integer num2 = (Integer) map2.get(aVar);
            num2.getClass();
            int iIntValue = num2.intValue() + 1;
            if (iIntValue <= 1) {
                C1255m.m2197k(iIntValue, "invalid count: %s", iIntValue >= 0);
                str2 = iIntValue == 0 ? "" : ".";
            } else {
                long j10 = ((long) 1) * ((long) iIntValue);
                int i13 = (int) j10;
                if (i13 != j10) {
                    StringBuilder sb2 = new StringBuilder(51);
                    sb2.append("Required array size too large: ");
                    sb2.append(j10);
                    throw new ArrayIndexOutOfBoundsException(sb2.toString());
                }
                char[] cArr = new char[i13];
                ".".getChars(0, 1, cArr, 0);
                while (true) {
                    i11 = i13 - i12;
                    if (i12 >= i11) {
                        break;
                    }
                    System.arraycopy(cArr, 0, cArr, i12, i12);
                    i12 <<= 1;
                }
                System.arraycopy(cArr, 0, cArr, i12, i11);
                str2 = new String(cArr);
            }
            map2.put(aVar, Integer.valueOf(iIntValue));
            str = str2;
        }
        C3611m c3611m2 = (C3611m) arrayList.get(num.intValue());
        Uri uri2 = c3611m2.f12370b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw C25701B.m32072b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup");
        }
        c3611m2.f12370b.put(str, uri);
        if (i10 != -1) {
            c3611m2.f12371c.add(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: c */
    public final Uri m5624c() {
        Uri uri = this.f12370b.get(this.f12372d);
        uri.getClass();
        return uri;
    }
}
