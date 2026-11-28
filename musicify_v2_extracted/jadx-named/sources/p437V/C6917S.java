package p437V;

import bi.C10076o;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import p149Gj.C1710a;
import p356R.C4907d;
import p457W.C7326g;

/* JADX INFO: renamed from: V.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6917S {

    /* JADX INFO: renamed from: a */
    public final C6941m f23347a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<a> f23348b;

    /* JADX INFO: renamed from: c */
    public int f23349c;

    /* JADX INFO: renamed from: d */
    public int f23350d;

    /* JADX INFO: renamed from: e */
    public int f23351e;

    /* JADX INFO: renamed from: f */
    public int f23352f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f23353g;

    /* JADX INFO: renamed from: h */
    public Object f23354h;

    /* JADX INFO: renamed from: i */
    public int f23355i;

    /* JADX INFO: renamed from: V.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f23356a;

        /* JADX INFO: renamed from: b */
        public final int f23357b;

        public a(int i10, int i11) {
            this.f23356a = i10;
            this.f23357b = i11;
        }
    }

    /* JADX INFO: renamed from: V.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC6952x {

        /* JADX INFO: renamed from: a */
        public static final b f23358a = new b();

        /* JADX INFO: renamed from: b */
        public static int f23359b;

        @Override // p437V.InterfaceC6952x
        /* JADX INFO: renamed from: a */
        public final int mo9313a() {
            return f23359b;
        }
    }

    /* JADX INFO: renamed from: V.S$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f23360a;

        /* JADX INFO: renamed from: b */
        public final Object f23361b;

        public c(int i10, List<C6929c> list) {
            this.f23360a = i10;
            this.f23361b = list;
        }
    }

    public C6917S(C6941m c6941m) {
        this.f23347a = c6941m;
        ArrayList<a> arrayList = new ArrayList<>();
        arrayList.add(new a(0, 0));
        this.f23348b = arrayList;
        this.f23352f = -1;
        this.f23353g = new ArrayList();
        this.f23354h = C10085x.f36819a;
    }

    /* JADX INFO: renamed from: a */
    public final int m9308a() {
        return ((int) Math.sqrt((((double) m9311d()) * 1.0d) / ((double) this.f23355i))) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: b */
    public final c m9309b(int i10) {
        int i11;
        boolean z10;
        int i12;
        int i13;
        ?? r12;
        if (!this.f23347a.f23445c) {
            int i14 = this.f23355i;
            int i15 = i10 * i14;
            int iM9311d = m9311d() - i15;
            if (i14 > iM9311d) {
                i14 = iM9311d;
            }
            if (i14 < 0) {
                i14 = 0;
            }
            if (i14 == this.f23354h.size()) {
                r12 = this.f23354h;
            } else {
                ArrayList arrayList = new ArrayList(i14);
                for (int i16 = 0; i16 < i14; i16++) {
                    arrayList.add(new C6929c(C1710a.m2888b(1)));
                }
                this.f23354h = arrayList;
                r12 = arrayList;
            }
            return new c(i15, r12);
        }
        int iM9308a = i10 / m9308a();
        ArrayList<a> arrayList2 = this.f23348b;
        int iMin = Math.min(iM9308a, arrayList2.size() - 1);
        int iM9308a2 = m9308a() * iMin;
        int iIntValue = arrayList2.get(iMin).f23356a;
        int iM9312e = arrayList2.get(iMin).f23357b;
        int i17 = this.f23349c;
        ArrayList arrayList3 = this.f23353g;
        if (iM9308a2 <= i17 && i17 <= i10) {
            iIntValue = this.f23350d;
            iM9312e = this.f23351e;
            iM9308a2 = i17;
        } else if (iMin == this.f23352f && (i11 = i10 - iM9308a2) < arrayList3.size()) {
            iIntValue = ((Number) arrayList3.get(i11)).intValue();
            iM9308a2 = i10;
            iM9312e = 0;
        }
        if (iM9308a2 % m9308a() == 0) {
            int i18 = i10 - iM9308a2;
            z10 = 2 <= i18 && i18 < m9308a();
        }
        if (z10) {
            this.f23352f = iMin;
            arrayList3.clear();
        }
        if (iM9308a2 > i10) {
            C4907d.m7141c("currentLine (" + iM9308a2 + ") > lineIndex (" + i10 + ')');
        }
        while (iM9308a2 < i10 && iIntValue < m9311d()) {
            if (z10) {
                arrayList3.add(Integer.valueOf(iIntValue));
            }
            int i19 = 0;
            while (i19 < this.f23355i && iIntValue < m9311d()) {
                if (iM9312e == 0) {
                    i13 = iM9312e;
                    iM9312e = m9312e(iIntValue);
                } else {
                    i13 = 0;
                }
                i19 += iM9312e;
                if (i19 > this.f23355i) {
                    break;
                }
                iIntValue++;
                iM9312e = i13;
            }
            iM9308a2++;
            if (iM9308a2 % m9308a() == 0 && iIntValue < m9311d()) {
                if (arrayList2.size() != iM9308a2 / m9308a()) {
                    C4907d.m7141c("invalid starting point");
                }
                arrayList2.add(new a(iIntValue, iM9312e));
            }
        }
        this.f23349c = i10;
        this.f23350d = iIntValue;
        this.f23351e = iM9312e;
        ArrayList arrayList4 = new ArrayList();
        int i20 = 0;
        int i21 = iIntValue;
        while (i20 < this.f23355i && i21 < m9311d()) {
            if (iM9312e == 0) {
                int i22 = iM9312e;
                iM9312e = m9312e(i21);
                i12 = i22;
            } else {
                i12 = 0;
            }
            i20 += iM9312e;
            if (i20 > this.f23355i) {
                break;
            }
            i21++;
            arrayList4.add(new C6929c(C1710a.m2888b(iM9312e)));
            iM9312e = i12;
        }
        return new c(iIntValue, arrayList4);
    }

    /* JADX INFO: renamed from: c */
    public final int m9310c(int i10) {
        int i11;
        if (m9311d() <= 0) {
            return 0;
        }
        if (i10 >= m9311d()) {
            C4907d.m7139a("ItemIndex > total count");
        }
        if (!this.f23347a.f23445c) {
            return i10 / this.f23355i;
        }
        ArrayList<a> arrayList = this.f23348b;
        int size = arrayList.size();
        C10076o.m14394x(arrayList.size(), size);
        int i12 = size - 1;
        int i13 = 0;
        while (true) {
            if (i13 > i12) {
                i11 = -(i13 + 1);
                break;
            }
            i11 = (i13 + i12) >>> 1;
            int i14 = arrayList.get(i11).f23356a - i10;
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
        int iM9308a = m9308a() * i11;
        int i15 = arrayList.get(i11).f23356a;
        if (i15 > i10) {
            C4907d.m7139a("currentItemIndex > itemIndex");
        }
        int i16 = 0;
        while (i15 < i10) {
            int i17 = i15 + 1;
            int iM9312e = m9312e(i15);
            i16 += iM9312e;
            int i18 = this.f23355i;
            if (i16 >= i18) {
                if (i16 == i18) {
                    iM9308a++;
                    i16 = 0;
                } else {
                    iM9308a++;
                    i16 = iM9312e;
                }
            }
            if (iM9308a % m9308a() == 0 && iM9308a / m9308a() >= arrayList.size()) {
                arrayList.add(new a(i17 - (i16 > 0 ? 1 : 0), 0));
            }
            i15 = i17;
        }
        return m9312e(i10) + i16 > this.f23355i ? iM9308a + 1 : iM9308a;
    }

    /* JADX INFO: renamed from: d */
    public final int m9311d() {
        return this.f23347a.f23444b.f24968b;
    }

    /* JADX INFO: renamed from: e */
    public final int m9312e(int i10) {
        b bVar = b.f23358a;
        b.f23359b = this.f23355i;
        C7326g<C6937i> c7326gM9806b = this.f23347a.f23444b.m9806b(i10);
        return (int) ((C6937i) c7326gM9806b.f24825c).f23436b.invoke(bVar, Integer.valueOf(i10 - c7326gM9806b.f24823a)).f23412a;
    }
}
