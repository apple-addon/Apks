package V;

import Gj.C1149a;
import W.C2641g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2522m f23052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<a> f23053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f23058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f23059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23060i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23062b;

        public a(int i10, int i11) {
            this.f23061a = i10;
            this.f23062b = i11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC2532x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23063a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static int f23064b;

        @Override // V.InterfaceC2532x
        public final int a() {
            return f23064b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f23066b;

        public c(int i10, List<C2512c> list) {
            this.f23065a = i10;
            this.f23066b = list;
        }
    }

    public S(C2522m c2522m) {
        this.f23052a = c2522m;
        ArrayList<a> arrayList = new ArrayList<>();
        arrayList.add(new a(0, 0));
        this.f23053b = arrayList;
        this.f23057f = -1;
        this.f23058g = new ArrayList();
        this.f23059h = p042bi.x.f36258a;
    }

    public final int a() {
        return ((int) Math.sqrt((((double) d()) * 1.0d) / ((double) this.f23060i))) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, java.util.List] */
    public final c b(int i10) {
        int i11;
        boolean z10;
        int i12;
        int i13;
        ?? r12;
        if (!this.f23052a.f23147c) {
            int i14 = this.f23060i;
            int i15 = i10 * i14;
            int iD = d() - i15;
            if (i14 > iD) {
                i14 = iD;
            }
            if (i14 < 0) {
                i14 = 0;
            }
            if (i14 == this.f23059h.size()) {
                r12 = this.f23059h;
            } else {
                ArrayList arrayList = new ArrayList(i14);
                for (int i16 = 0; i16 < i14; i16++) {
                    arrayList.add(new C2512c(C1149a.b(1)));
                }
                this.f23059h = arrayList;
                r12 = arrayList;
            }
            return new c(i15, r12);
        }
        int iA = i10 / a();
        ArrayList<a> arrayList2 = this.f23053b;
        int iMin = Math.min(iA, arrayList2.size() - 1);
        int iA2 = a() * iMin;
        int iIntValue = arrayList2.get(iMin).f23061a;
        int iE = arrayList2.get(iMin).f23062b;
        int i17 = this.f23054c;
        ArrayList arrayList3 = this.f23058g;
        if (iA2 <= i17 && i17 <= i10) {
            iIntValue = this.f23055d;
            iE = this.f23056e;
            iA2 = i17;
        } else if (iMin == this.f23057f && (i11 = i10 - iA2) < arrayList3.size()) {
            iIntValue = ((Number) arrayList3.get(i11)).intValue();
            iA2 = i10;
            iE = 0;
        }
        if (iA2 % a() == 0) {
            int i18 = i10 - iA2;
            z10 = 2 <= i18 && i18 < a();
        }
        if (z10) {
            this.f23057f = iMin;
            arrayList3.clear();
        }
        if (iA2 > i10) {
            R.d.c("currentLine (" + iA2 + ") > lineIndex (" + i10 + ')');
        }
        while (iA2 < i10 && iIntValue < d()) {
            if (z10) {
                arrayList3.add(Integer.valueOf(iIntValue));
            }
            int i19 = 0;
            while (i19 < this.f23060i && iIntValue < d()) {
                if (iE == 0) {
                    i13 = iE;
                    iE = e(iIntValue);
                } else {
                    i13 = 0;
                }
                i19 += iE;
                if (i19 > this.f23060i) {
                    break;
                }
                iIntValue++;
                iE = i13;
            }
            iA2++;
            if (iA2 % a() == 0 && iIntValue < d()) {
                if (arrayList2.size() != iA2 / a()) {
                    R.d.c("invalid starting point");
                }
                arrayList2.add(new a(iIntValue, iE));
            }
        }
        this.f23054c = i10;
        this.f23055d = iIntValue;
        this.f23056e = iE;
        ArrayList arrayList4 = new ArrayList();
        int i20 = 0;
        int i21 = iIntValue;
        while (i20 < this.f23060i && i21 < d()) {
            if (iE == 0) {
                int i22 = iE;
                iE = e(i21);
                i12 = i22;
            } else {
                i12 = 0;
            }
            i20 += iE;
            if (i20 > this.f23060i) {
                break;
            }
            i21++;
            arrayList4.add(new C2512c(C1149a.b(iE)));
            iE = i12;
        }
        return new c(iIntValue, arrayList4);
    }

    public final int c(int i10) {
        int i11;
        if (d() <= 0) {
            return 0;
        }
        if (i10 >= d()) {
            R.d.a("ItemIndex > total count");
        }
        if (!this.f23052a.f23147c) {
            return i10 / this.f23060i;
        }
        ArrayList<a> arrayList = this.f23053b;
        int size = arrayList.size();
        p042bi.o.x(arrayList.size(), size);
        int i12 = size - 1;
        int i13 = 0;
        while (true) {
            if (i13 > i12) {
                i11 = -(i13 + 1);
                break;
            }
            i11 = (i13 + i12) >>> 1;
            int i14 = arrayList.get(i11).f23061a - i10;
            if (i14 >= 0) {
                if (i14 <= 0) {
                    break;
                }
                i12 = i11 - 1;
            } else {
                i13 = i11 + 1;
            }
        }
        if (i11 < 0) {
            i11 = (-i11) - 2;
        }
        int iA = a() * i11;
        int i15 = arrayList.get(i11).f23061a;
        if (i15 > i10) {
            R.d.a("currentItemIndex > itemIndex");
        }
        int i16 = 0;
        while (i15 < i10) {
            int i17 = i15 + 1;
            int iE = e(i15);
            i16 += iE;
            int i18 = this.f23060i;
            if (i16 >= i18) {
                if (i16 == i18) {
                    iA++;
                    i16 = 0;
                } else {
                    iA++;
                    i16 = iE;
                }
            }
            if (iA % a() == 0 && iA / a() >= arrayList.size()) {
                arrayList.add(new a(i17 - (i16 > 0 ? 1 : 0), 0));
            }
            i15 = i17;
        }
        return e(i10) + i16 > this.f23060i ? iA + 1 : iA;
    }

    public final int d() {
        return this.f23052a.f23146b.f24646b;
    }

    public final int e(int i10) {
        b bVar = b.f23063a;
        b.f23064b = this.f23060i;
        C2641g<C2518i> c2641gB = this.f23052a.f23146b.b(i10);
        return (int) ((C2518i) c2641gB.f24505c).f23138b.invoke(bVar, Integer.valueOf(i10 - c2641gB.f24503a)).f23115a;
    }
}
