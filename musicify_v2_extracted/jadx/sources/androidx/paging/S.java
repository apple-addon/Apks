package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S<T> implements T4.g0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final S<Object> f32598e = new S<>(C.b.f32458g);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32602d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32603a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32603a = iArr;
        }
    }

    public S(List<n0<T>> pages, int i10, int i11) {
        kotlin.jvm.internal.l.g(pages, "pages");
        this.f32599a = p042bi.v.O0(pages);
        Iterator<T> it = pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((n0) it.next()).f32827b.size();
        }
        this.f32600b = size;
        this.f32601c = i10;
        this.f32602d = i11;
    }

    public final o0.a a(int i10) {
        ArrayList arrayList;
        int iIntValue = i10 - this.f32601c;
        int i11 = 0;
        while (true) {
            arrayList = this.f32599a;
            if (iIntValue < ((n0) arrayList.get(i11)).f32827b.size() || i11 >= p042bi.o.s(arrayList)) {
                break;
            }
            iIntValue -= ((n0) arrayList.get(i11)).f32827b.size();
            i11++;
        }
        n0 n0Var = (n0) arrayList.get(i11);
        int i12 = i10 - this.f32601c;
        int size = ((getSize() - i10) - this.f32602d) - 1;
        int iB = b();
        int iC = c();
        List<Integer> list = n0Var.f32829d;
        if (list != null && p042bi.o.r(list).g(iIntValue)) {
            iIntValue = list.get(iIntValue).intValue();
        }
        return new o0.a(n0Var.f32828c, iIntValue, i12, size, iB, iC);
    }

    public final int b() {
        Integer numValueOf;
        int[] iArr = ((n0) p042bi.v.b0(this.f32599a)).f32826a;
        kotlin.jvm.internal.l.g(iArr, "<this>");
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
        kotlin.jvm.internal.l.d(numValueOf);
        return numValueOf.intValue();
    }

    public final int c() {
        Integer numValueOf;
        int[] iArr = ((n0) p042bi.v.l0(this.f32599a)).f32826a;
        kotlin.jvm.internal.l.g(iArr, "<this>");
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
        kotlin.jvm.internal.l.d(numValueOf);
        return numValueOf.intValue();
    }

    @Override // T4.g0
    public final int d() {
        return this.f32600b;
    }

    public final X<T> e(C<T> pageEvent) {
        kotlin.jvm.internal.l.g(pageEvent, "pageEvent");
        boolean z10 = pageEvent instanceof C.b;
        ArrayList arrayList = this.f32599a;
        if (!z10) {
            if (!(pageEvent instanceof C.a)) {
                throw new IllegalStateException("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
            }
            C.a aVar = (C.a) pageEvent;
            p425ui.f fVar = new p425ui.f(aVar.f32454b, aVar.f32455c, 1);
            Iterator it = arrayList.iterator();
            int size = 0;
            while (it.hasNext()) {
                n0 n0Var = (n0) it.next();
                for (int i10 : n0Var.f32826a) {
                    if (fVar.g(i10)) {
                        size += n0Var.f32827b.size();
                        it.remove();
                        break;
                    }
                }
            }
            int i11 = this.f32600b - size;
            this.f32600b = i11;
            T4.D d10 = T4.D.PREPEND;
            T4.D d11 = aVar.f32453a;
            int i12 = aVar.f32456d;
            if (d11 == d10) {
                int i13 = this.f32601c;
                this.f32601c = i12;
                return new X.c(size, i12, i13);
            }
            int i14 = this.f32602d;
            this.f32602d = i12;
            return new X.b(this.f32601c + i11, size, i12, i14);
        }
        C.b bVar = (C.b) pageEvent;
        List<n0<T>> list = bVar.f32460b;
        List<n0<T>> list2 = list;
        Iterator<T> it2 = list2.iterator();
        int size2 = 0;
        while (it2.hasNext()) {
            size2 += ((n0) it2.next()).f32827b.size();
        }
        int i15 = a.f32603a[bVar.f32459a.ordinal()];
        if (i15 == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i15 == 2) {
            int i16 = this.f32601c;
            arrayList.addAll(0, list);
            this.f32600b += size2;
            this.f32601c = bVar.f32461c;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                p042bi.s.D(((n0) it3.next()).f32827b, arrayList2);
            }
            return new X.d(arrayList2, this.f32601c, i16);
        }
        if (i15 != 3) {
            throw new p020ai.n();
        }
        int i17 = this.f32602d;
        int i18 = this.f32600b;
        arrayList.addAll(arrayList.size(), list);
        this.f32600b += size2;
        this.f32602d = bVar.f32462d;
        int i19 = this.f32601c + i18;
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            p042bi.s.D(((n0) it4.next()).f32827b, arrayList3);
        }
        return new X.a(i19, this.f32602d, i17, arrayList3);
    }

    @Override // T4.g0
    public final int f() {
        return this.f32601c;
    }

    @Override // T4.g0
    public final T getItem(int i10) {
        ArrayList arrayList = this.f32599a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = ((n0) arrayList.get(i11)).f32827b.size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return ((n0) arrayList.get(i11)).f32827b.get(i10);
    }

    @Override // T4.g0
    public final int getSize() {
        return this.f32601c + this.f32600b + this.f32602d;
    }

    @Override // T4.g0
    public final int n() {
        return this.f32602d;
    }

    public final String toString() {
        int i10 = this.f32600b;
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(getItem(i11));
        }
        String strJ0 = p042bi.v.j0(arrayList, null, null, null, null, 63);
        StringBuilder sb2 = new StringBuilder("[(");
        sb2.append(this.f32601c);
        sb2.append(" placeholders), ");
        sb2.append(strJ0);
        sb2.append(", (");
        return G8.m.b(this.f32602d, " placeholders)]", sb2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public S(C.b<T> insertEvent) {
        this(insertEvent.f32460b, insertEvent.f32461c, insertEvent.f32462d);
        kotlin.jvm.internal.l.g(insertEvent, "insertEvent");
    }
}
