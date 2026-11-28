package M3;

import Uf.E;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, Uri> f12219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f12220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12221d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f12222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final r f12225d;

        public a(r rVar, String str, String str2) {
            r.a aVarA = rVar.a();
            aVarA.f86947a = null;
            aVarA.f86957k = null;
            r rVar2 = new r(aVarA);
            this.f12222a = rVar2;
            r.a aVarA2 = rVar2.a();
            aVarA2.f86954h = -1;
            this.f12225d = new r(aVarA2);
            this.f12223b = str;
            this.f12224c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f12225d, aVar.f12225d) && Objects.equals(this.f12223b, aVar.f12223b) && Objects.equals(this.f12224c, aVar.f12224c);
        }

        public final int hashCode() {
            return Objects.hash(this.f12225d, this.f12223b, this.f12224c);
        }
    }

    public m(a aVar, String str, Uri uri, int i10) {
        this.f12218a = aVar;
        HashMap<String, Uri> map = new HashMap<>();
        this.f12219b = map;
        map.put(str, uri);
        this.f12221d = str;
        ArrayList arrayList = new ArrayList();
        this.f12220c = arrayList;
        if (i10 != -1) {
            arrayList.add(Integer.valueOf(i10));
        }
    }

    public static E<m> a(List<f.a> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            f.a aVar = list.get(i10);
            if (aVar.f12111a != null) {
                try {
                    d(aVar.f12111a, null, i10, arrayList, new a(aVar.f12112b, aVar.f12114d, aVar.f12113c), map, map2);
                } catch (B unused) {
                }
            }
        }
        return E.y(arrayList);
    }

    public static E<m> b(List<f.c> list) throws B {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            f.c cVar = list.get(i10);
            d(cVar.f12119a, cVar.f12126h, i10, arrayList, new a(cVar.f12120b, cVar.f12127i, null), map, map2);
        }
        return E.y(arrayList);
    }

    public static void d(Uri uri, String str, int i10, ArrayList arrayList, a aVar, HashMap map, HashMap map2) throws B {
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
            m mVar = new m(aVar, str, uri, i10);
            map.put(aVar, Integer.valueOf(arrayList.size()));
            arrayList.add(mVar);
            return;
        }
        if (str == null) {
            Integer num2 = (Integer) map2.get(aVar);
            num2.getClass();
            int iIntValue = num2.intValue() + 1;
            if (iIntValue <= 1) {
                F3.m.k(iIntValue, "invalid count: %s", iIntValue >= 0);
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
        m mVar2 = (m) arrayList.get(num.intValue());
        Uri uri2 = mVar2.f12219b.get(str);
        if (uri2 != null && !uri.equals(uri2)) {
            throw B.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup");
        }
        mVar2.f12219b.put(str, uri);
        if (i10 != -1) {
            mVar2.f12220c.add(Integer.valueOf(i10));
        }
    }

    public final Uri c() {
        Uri uri = this.f12219b.get(this.f12221d);
        uri.getClass();
        return uri;
    }
}
