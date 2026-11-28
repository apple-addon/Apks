package p921w1;

import bi.C10076o;
import bi.C10080s;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import p108F.C1175B;
import p108F.C1217l;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p503Y5.C7937t;
import p786o1.C20956E;
import p803oi.InterfaceC21237p;
import p808p1.C21497x;

/* JADX INFO: renamed from: w1.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24257P {

    /* JADX INFO: renamed from: a */
    public static final Comparator<C24284y>[] f81945a;

    /* JADX INFO: renamed from: b */
    public static final a f81946b;

    /* JADX INFO: renamed from: w1.P$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<C24284y, C24284y, Integer> {

        /* JADX INFO: renamed from: a */
        public static final a f81947a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final Integer invoke(C24284y c24284y, C24284y c24284y2) {
            C24276q c24276q = c24284y.f82016d;
            C24252K<Float> c24252k = C24245D.f81908t;
            return Integer.valueOf(Float.compare(((Number) c24276q.m30489q(c24252k, C24255N.f81943a)).floatValue(), ((Number) c24284y2.f82016d.m30489q(c24252k, C24256O.f81944a)).floatValue()));
        }
    }

    /* JADX INFO: renamed from: w1.P$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Comparator f81948a;

        public b(Comparator comparator) {
            C20956E.c cVar = C20956E.f68132u0;
            this.f81948a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            int iCompare = this.f81948a.compare(t9, t10);
            if (iCompare != 0) {
                return iCompare;
            }
            return C20956E.f68135x0.compare(((C24284y) t9).f82015c, ((C24284y) t10).f82015c);
        }
    }

    /* JADX INFO: renamed from: w1.P$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f81949a;

        public c(b bVar) {
            this.f81949a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            int iCompare = this.f81949a.compare(t9, t10);
            return iCompare != 0 ? iCompare : C13017o.m16732g(Integer.valueOf(((C24284y) t9).f82019g), Integer.valueOf(((C24284y) t10).f82019g));
        }
    }

    static {
        Comparator<C24284y>[] comparatorArr = new Comparator[2];
        int i10 = 0;
        while (i10 < 2) {
            Comparator comparator = i10 == 0 ? C24272m.f81971a : C24269j.f81965a;
            C20956E.c cVar = C20956E.f68132u0;
            comparatorArr[i10] = new c(new b(comparator));
            i10++;
        }
        f81945a = comparatorArr;
        f81946b = a.f81947a;
    }

    /* JADX INFO: renamed from: a */
    public static final void m30479a(C24284y c24284y, ArrayList arrayList, C7937t c7937t, C21497x c21497x, C1175B c1175b) {
        boolean zBooleanValue = ((Boolean) c24284y.f82016d.m30489q(C24245D.f81901m, C24258Q.f81950a)).booleanValue();
        if ((zBooleanValue || ((Boolean) c21497x.invoke(c24284y)).booleanValue()) && ((Boolean) c7937t.invoke(c24284y)).booleanValue()) {
            arrayList.add(c24284y);
        }
        if (zBooleanValue) {
            c1175b.m2002i(c24284y.f82019g, m30480b(c24284y, c7937t, c21497x, C24284y.m30494j(7, c24284y)));
            return;
        }
        List listM30494j = C24284y.m30494j(7, c24284y);
        int size = listM30494j.size();
        for (int i10 = 0; i10 < size; i10++) {
            m30479a((C24284y) listM30494j.get(i10), arrayList, c7937t, c21497x, c1175b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final ArrayList m30480b(C24284y c24284y, C7937t c7937t, C21497x c21497x, List list) {
        boolean z10;
        boolean z11 = true;
        C1175B c1175b = C1217l.f3654a;
        C1175B c1175b2 = new C1175B();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            m30479a((C24284y) list.get(i10), arrayList, c7937t, c21497x, c1175b2);
        }
        char c10 = c24284y.f82015c.f68152c0 == EnumC4300n.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int iM14389s = C10076o.m14389s(arrayList);
        if (iM14389s >= 0) {
            int i11 = 0;
            while (true) {
                C24284y c24284y2 = (C24284y) arrayList.get(i11);
                if (i11 == 0) {
                    z10 = z11;
                    arrayList2.add(new Pair(c24284y2.m30502h(), C10076o.m14392v(c24284y2)));
                    break;
                }
                C6544d c6544dM30502h = c24284y2.m30502h();
                C6544d c6544dM30502h2 = c24284y2.m30502h();
                float f10 = c6544dM30502h.f22022b;
                float f11 = c6544dM30502h2.f22024d;
                boolean z12 = f10 >= f11 ? z11 : false;
                int iM14389s2 = C10076o.m14389s(arrayList2);
                if (iM14389s2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        C6544d c6544d = (C6544d) ((Pair) arrayList2.get(i12)).getFirst();
                        z10 = z11;
                        float f12 = c6544d.f22022b;
                        float f13 = c6544d.f22024d;
                        boolean z13 = f12 >= f13 ? z10 : false;
                        if (!z12 && !z13 && Math.max(f10, f12) < Math.min(f11, f13)) {
                            arrayList2.set(i12, new Pair(new C6544d(Math.max(c6544d.f22021a, 0.0f), Math.max(c6544d.f22022b, f10), Math.min(c6544d.f22023c, Float.POSITIVE_INFINITY), Math.min(f13, f11)), ((Pair) arrayList2.get(i12)).getSecond()));
                            ((List) ((Pair) arrayList2.get(i12)).getSecond()).add(c24284y2);
                            break;
                        }
                        if (i12 != iM14389s2) {
                            i12++;
                            z11 = z10;
                        }
                    }
                } else {
                    z10 = z11;
                }
                arrayList2.add(new Pair(c24284y2.m30502h(), C10076o.m14392v(c24284y2)));
                break;
                if (i11 == iM14389s) {
                    break;
                }
                i11++;
                z11 = z10;
            }
        }
        C10080s.m14412P(arrayList2, C24259S.f81951a);
        ArrayList arrayList3 = new ArrayList();
        Comparator<C24284y> comparator = f81945a[c10 ^ 1];
        int size2 = arrayList2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Pair pair = (Pair) arrayList2.get(i13);
            C10080s.m14412P((List) pair.getSecond(), comparator);
            arrayList3.addAll((Collection) pair.getSecond());
        }
        final a aVar = f81946b;
        C10080s.m14412P(arrayList3, new Comparator() { // from class: w1.M
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Number) aVar.invoke(obj, obj2)).intValue();
            }
        });
        int size3 = 0;
        while (size3 <= C10076o.m14389s(arrayList3)) {
            List list2 = (List) c1175b2.m2118b(((C24284y) arrayList3.get(size3)).f82019g);
            if (list2 != null) {
                if (((Boolean) c21497x.invoke(arrayList3.get(size3))).booleanValue()) {
                    size3++;
                } else {
                    arrayList3.remove(size3);
                }
                arrayList3.addAll(size3, list2);
                size3 += list2.size();
            } else {
                size3++;
            }
        }
        return arrayList3;
    }
}
