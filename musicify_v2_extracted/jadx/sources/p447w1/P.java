package p447w1;

import F.B;
import F.C1104l;
import U0.d;
import Y5.t;
import com.apple.android.music.library3.librarypin.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.n;
import p042bi.s;
import p291o1.E;
import p308oi.p;
import p312p1.C5691x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator<y>[] f80120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f80121b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p<y, y, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f80122a = new a(2);

        @Override // p308oi.p
        public final Integer invoke(y yVar, y yVar2) {
            C6562q c6562q = yVar.f80189d;
            K<Float> k10 = D.f80084t;
            return Integer.valueOf(Float.compare(((Number) c6562q.q(k10, N.f80118a)).floatValue(), ((Number) yVar2.f80189d.q(k10, O.f80119a)).floatValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f80123a;

        public b(Comparator comparator) {
            E.c cVar = E.f66463u0;
            this.f80123a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            int iCompare = this.f80123a.compare(t9, t10);
            if (iCompare != 0) {
                return iCompare;
            }
            return E.f66466x0.compare(((y) t9).f80188c, ((y) t10).f80188c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f80124a;

        public c(b bVar) {
            this.f80124a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            int iCompare = this.f80124a.compare(t9, t10);
            return iCompare != 0 ? iCompare : o.g(Integer.valueOf(((y) t9).f80192g), Integer.valueOf(((y) t10).f80192g));
        }
    }

    static {
        Comparator<y>[] comparatorArr = new Comparator[2];
        int i10 = 0;
        while (i10 < 2) {
            Comparator comparator = i10 == 0 ? C6558m.f80146a : C6555j.f80140a;
            E.c cVar = E.f66463u0;
            comparatorArr[i10] = new c(new b(comparator));
            i10++;
        }
        f80120a = comparatorArr;
        f80121b = a.f80122a;
    }

    public static final void a(y yVar, ArrayList arrayList, t tVar, C5691x c5691x, B b10) {
        boolean zBooleanValue = ((Boolean) yVar.f80189d.q(D.f80077m, Q.f80125a)).booleanValue();
        if ((zBooleanValue || ((Boolean) c5691x.invoke(yVar)).booleanValue()) && ((Boolean) tVar.invoke(yVar)).booleanValue()) {
            arrayList.add(yVar);
        }
        if (zBooleanValue) {
            b10.i(yVar.f80192g, b(yVar, tVar, c5691x, y.j(7, yVar)));
            return;
        }
        List listJ = y.j(7, yVar);
        int size = listJ.size();
        for (int i10 = 0; i10 < size; i10++) {
            a((y) listJ.get(i10), arrayList, tVar, c5691x, b10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList b(y yVar, t tVar, C5691x c5691x, List list) {
        boolean z10;
        boolean z11 = true;
        B b10 = C1104l.f3644a;
        B b11 = new B();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a((y) list.get(i10), arrayList, tVar, c5691x, b11);
        }
        char c10 = yVar.f80188c.f66483c0 == O1.n.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int iS = p042bi.o.s(arrayList);
        if (iS >= 0) {
            int i11 = 0;
            while (true) {
                y yVar2 = (y) arrayList.get(i11);
                if (i11 == 0) {
                    z10 = z11;
                    arrayList2.add(new Pair(yVar2.h(), p042bi.o.v(yVar2)));
                    break;
                }
                d dVarH = yVar2.h();
                d dVarH2 = yVar2.h();
                float f10 = dVarH.f21746b;
                float f11 = dVarH2.f21748d;
                boolean z12 = f10 >= f11 ? z11 : false;
                int iS2 = p042bi.o.s(arrayList2);
                if (iS2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        d dVar = (d) ((Pair) arrayList2.get(i12)).getFirst();
                        z10 = z11;
                        float f12 = dVar.f21746b;
                        float f13 = dVar.f21748d;
                        boolean z13 = f12 >= f13 ? z10 : false;
                        if (!z12 && !z13 && Math.max(f10, f12) < Math.min(f11, f13)) {
                            arrayList2.set(i12, new Pair(new d(Math.max(dVar.f21745a, 0.0f), Math.max(dVar.f21746b, f10), Math.min(dVar.f21747c, Float.POSITIVE_INFINITY), Math.min(f13, f11)), ((Pair) arrayList2.get(i12)).getSecond()));
                            ((List) ((Pair) arrayList2.get(i12)).getSecond()).add(yVar2);
                            break;
                        }
                        if (i12 != iS2) {
                            i12++;
                            z11 = z10;
                        }
                    }
                } else {
                    z10 = z11;
                }
                arrayList2.add(new Pair(yVar2.h(), p042bi.o.v(yVar2)));
                break;
                if (i11 == iS) {
                    break;
                }
                i11++;
                z11 = z10;
            }
        }
        s.P(arrayList2, S.f80126a);
        ArrayList arrayList3 = new ArrayList();
        Comparator<y> comparator = f80120a[c10 ^ 1];
        int size2 = arrayList2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Pair pair = (Pair) arrayList2.get(i13);
            s.P((List) pair.getSecond(), comparator);
            arrayList3.addAll((Collection) pair.getSecond());
        }
        final a aVar = f80121b;
        s.P(arrayList3, new Comparator() { // from class: w1.M
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Number) aVar.invoke(obj, obj2)).intValue();
            }
        });
        int size3 = 0;
        while (size3 <= p042bi.o.s(arrayList3)) {
            List list2 = (List) b11.b(((y) arrayList3.get(size3)).f80192g);
            if (list2 != null) {
                if (((Boolean) c5691x.invoke(arrayList3.get(size3))).booleanValue()) {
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
