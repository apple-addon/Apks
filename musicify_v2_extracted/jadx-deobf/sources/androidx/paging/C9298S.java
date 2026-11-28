package androidx.paging;

import ai.C8537n;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p402T4.EnumC6285D;
import p402T4.InterfaceC6320g0;
import p902ui.C23535f;

/* JADX INFO: renamed from: androidx.paging.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9298S<T> implements InterfaceC6320g0<T> {

    /* JADX INFO: renamed from: e */
    public static final C9298S<Object> f33094e = new C9298S<>(AbstractC9281C.b.f32951g);

    /* JADX INFO: renamed from: a */
    public final ArrayList f33095a;

    /* JADX INFO: renamed from: b */
    public int f33096b;

    /* JADX INFO: renamed from: c */
    public int f33097c;

    /* JADX INFO: renamed from: d */
    public int f33098d;

    /* JADX INFO: renamed from: androidx.paging.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33099a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33099a = iArr;
        }
    }

    public C9298S(List<C9333n0<T>> pages, int i10, int i11) {
        C19981l.m26525g(pages, "pages");
        this.f33095a = C10083v.m14428O0(pages);
        Iterator<T> it = pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((C9333n0) it.next()).f33327b.size();
        }
        this.f33096b = size;
        this.f33097c = i10;
        this.f33098d = i11;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC9335o0.a m13154a(int i10) {
        ArrayList arrayList;
        int iIntValue = i10 - this.f33097c;
        int i11 = 0;
        while (true) {
            arrayList = this.f33095a;
            if (iIntValue < ((C9333n0) arrayList.get(i11)).f33327b.size() || i11 >= C10076o.m14389s(arrayList)) {
                break;
            }
            iIntValue -= ((C9333n0) arrayList.get(i11)).f33327b.size();
            i11++;
        }
        C9333n0 c9333n0 = (C9333n0) arrayList.get(i11);
        int i12 = i10 - this.f33097c;
        int size = ((getSize() - i10) - this.f33098d) - 1;
        int iM13155b = m13155b();
        int iM13156c = m13156c();
        List<Integer> list = c9333n0.f33329d;
        if (list != null && C10076o.m14388r(list).m29857g(iIntValue)) {
            iIntValue = list.get(iIntValue).intValue();
        }
        return new AbstractC9335o0.a(c9333n0.f33328c, iIntValue, i12, size, iM13155b, iM13156c);
    }

    /* JADX INFO: renamed from: b */
    public final int m13155b() {
        Integer numValueOf;
        int[] iArr = ((C9333n0) C10083v.m14446b0(this.f33095a)).f33326a;
        C19981l.m26525g(iArr, "<this>");
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i10 = iArr[0];
            int i11 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i12 = iArr[i11];
                    if (i10 > i12) {
                        i10 = i12;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            numValueOf = Integer.valueOf(i10);
        }
        C19981l.m26522d(numValueOf);
        return numValueOf.intValue();
    }

    /* JADX INFO: renamed from: c */
    public final int m13156c() {
        Integer numValueOf;
        int[] iArr = ((C9333n0) C10083v.m14456l0(this.f33095a)).f33326a;
        C19981l.m26525g(iArr, "<this>");
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i10 = iArr[0];
            int i11 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i12 = iArr[i11];
                    if (i10 < i12) {
                        i10 = i12;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            numValueOf = Integer.valueOf(i10);
        }
        C19981l.m26522d(numValueOf);
        return numValueOf.intValue();
    }

    @Override // p402T4.InterfaceC6320g0
    /* JADX INFO: renamed from: d */
    public final int mo8631d() {
        return this.f33096b;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC9303X<T> m13157e(AbstractC9281C<T> pageEvent) {
        C19981l.m26525g(pageEvent, "pageEvent");
        boolean z10 = pageEvent instanceof AbstractC9281C.b;
        ArrayList arrayList = this.f33095a;
        if (!z10) {
            if (!(pageEvent instanceof AbstractC9281C.a)) {
                throw new IllegalStateException("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
            }
            AbstractC9281C.a aVar = (AbstractC9281C.a) pageEvent;
            C23535f c23535f = new C23535f(aVar.f32947b, aVar.f32948c, 1);
            Iterator it = arrayList.iterator();
            int size = 0;
            while (it.hasNext()) {
                C9333n0 c9333n0 = (C9333n0) it.next();
                for (int i10 : c9333n0.f33326a) {
                    if (c23535f.m29857g(i10)) {
                        size += c9333n0.f33327b.size();
                        it.remove();
                        break;
                    }
                }
            }
            int i11 = this.f33096b - size;
            this.f33096b = i11;
            EnumC6285D enumC6285D = EnumC6285D.PREPEND;
            EnumC6285D enumC6285D2 = aVar.f32946a;
            int i12 = aVar.f32949d;
            if (enumC6285D2 == enumC6285D) {
                int i13 = this.f33097c;
                this.f33097c = i12;
                return new AbstractC9303X.c(size, i12, i13);
            }
            int i14 = this.f33098d;
            this.f33098d = i12;
            return new AbstractC9303X.b(this.f33097c + i11, size, i12, i14);
        }
        AbstractC9281C.b bVar = (AbstractC9281C.b) pageEvent;
        List<C9333n0<T>> list = bVar.f32953b;
        List<C9333n0<T>> list2 = list;
        Iterator<T> it2 = list2.iterator();
        int size2 = 0;
        while (it2.hasNext()) {
            size2 += ((C9333n0) it2.next()).f33327b.size();
        }
        int i15 = a.f33099a[bVar.f32952a.ordinal()];
        if (i15 == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i15 == 2) {
            int i16 = this.f33097c;
            arrayList.addAll(0, list);
            this.f33096b += size2;
            this.f33097c = bVar.f32954c;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                C10080s.m14400D(((C9333n0) it3.next()).f33327b, arrayList2);
            }
            return new AbstractC9303X.d(arrayList2, this.f33097c, i16);
        }
        if (i15 != 3) {
            throw new C8537n();
        }
        int i17 = this.f33098d;
        int i18 = this.f33096b;
        arrayList.addAll(arrayList.size(), list);
        this.f33096b += size2;
        this.f33098d = bVar.f32955d;
        int i19 = this.f33097c + i18;
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            C10080s.m14400D(((C9333n0) it4.next()).f33327b, arrayList3);
        }
        return new AbstractC9303X.a(i19, this.f33098d, i17, arrayList3);
    }

    @Override // p402T4.InterfaceC6320g0
    /* JADX INFO: renamed from: f */
    public final int mo8632f() {
        return this.f33097c;
    }

    @Override // p402T4.InterfaceC6320g0
    public final T getItem(int i10) {
        ArrayList arrayList = this.f33095a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = ((C9333n0) arrayList.get(i11)).f33327b.size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return ((C9333n0) arrayList.get(i11)).f33327b.get(i10);
    }

    @Override // p402T4.InterfaceC6320g0
    public final int getSize() {
        return this.f33097c + this.f33096b + this.f33098d;
    }

    @Override // p402T4.InterfaceC6320g0
    /* JADX INFO: renamed from: n */
    public final int mo8633n() {
        return this.f33098d;
    }

    public final String toString() {
        int i10 = this.f33096b;
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(getItem(i11));
        }
        String strM14454j0 = C10083v.m14454j0(arrayList, null, null, null, null, 63);
        StringBuilder sb2 = new StringBuilder("[(");
        sb2.append(this.f33097c);
        sb2.append(" placeholders), ");
        sb2.append(strM14454j0);
        sb2.append(", (");
        return C1592m.m2677b(this.f33098d, " placeholders)]", sb2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9298S(AbstractC9281C.b<T> insertEvent) {
        this(insertEvent.f32953b, insertEvent.f32954c, insertEvent.f32955d);
        C19981l.m26525g(insertEvent, "insertEvent");
    }
}
