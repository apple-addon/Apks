package p507z1;

import F.A;
import F.C1102j;
import H.C1151a;
import I.W;
import L0.u;
import com.apple.android.music.library3.librarypin.o;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.s;
import p042bi.v;
import p042bi.x;

/* JADX INFO: renamed from: z1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7015c implements CharSequence {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f86345e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<d<? extends a>> f86346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f86347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f86348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f86349d;

    /* JADX INFO: renamed from: z1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: z1.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final StringBuilder f86350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f86351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f86352c;

        public /* synthetic */ b() {
            this(16);
        }

        public final void a(L l, int i10, int i11) {
            this.f86352c.add(new a(l, i10, i11, 8));
        }

        @Override // java.lang.Appendable
        public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
            b(charSequence);
            return this;
        }

        public final void b(CharSequence charSequence) {
            if (charSequence instanceof C7015c) {
                d((C7015c) charSequence);
            } else {
                this.f86350a.append(charSequence);
            }
        }

        public final void c(String str) {
            this.f86350a.append(str);
        }

        public final void d(C7015c c7015c) {
            StringBuilder sb2 = this.f86350a;
            int length = sb2.length();
            sb2.append(c7015c.f86347b);
            List<d<? extends a>> list = c7015c.f86346a;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    d<? extends a> dVar = list.get(i10);
                    this.f86352c.add(new a(dVar.f86357a, dVar.f86358b + length, dVar.f86359c + length, dVar.f86360d));
                }
            }
        }

        public final void e() {
            ArrayList arrayList = this.f86351b;
            if (arrayList.isEmpty()) {
                F1.a.c("Nothing to pop.");
            }
            ((a) arrayList.remove(arrayList.size() - 1)).f86355c = this.f86350a.length();
        }

        public final void f(int i10) {
            ArrayList arrayList = this.f86351b;
            if (i10 >= arrayList.size()) {
                F1.a.c(i10 + " should be less than " + arrayList.size());
            }
            while (arrayList.size() - 1 >= i10) {
                e();
            }
        }

        public final int g(AbstractC7027o abstractC7027o) {
            a aVar = new a(abstractC7027o, this.f86350a.length(), 0, 12);
            ArrayList arrayList = this.f86351b;
            arrayList.add(aVar);
            this.f86352c.add(aVar);
            return arrayList.size() - 1;
        }

        public final int h(L l) {
            a aVar = new a(l, this.f86350a.length(), 0, 12);
            ArrayList arrayList = this.f86351b;
            arrayList.add(aVar);
            this.f86352c.add(aVar);
            return arrayList.size() - 1;
        }

        public final C7015c i() {
            StringBuilder sb2 = this.f86350a;
            String string = sb2.toString();
            ArrayList arrayList = this.f86352c;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList2.add(((a) arrayList.get(i10)).a(sb2.length()));
            }
            return new C7015c(string, arrayList2);
        }

        public b(int i10) {
            this.f86350a = new StringBuilder(i10);
            this.f86351b = new ArrayList();
            this.f86352c = new ArrayList();
            new ArrayList();
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i10, int i11) {
            boolean z10 = charSequence instanceof C7015c;
            StringBuilder sb2 = this.f86350a;
            if (!z10) {
                sb2.append(charSequence, i10, i11);
                return this;
            }
            C7015c c7015c = (C7015c) charSequence;
            int length = sb2.length();
            sb2.append((CharSequence) c7015c.f86347b, i10, i11);
            List listA = C7017e.a(c7015c, i10, i11, null);
            if (listA != null) {
                int size = listA.size();
                for (int i12 = 0; i12 < size; i12++) {
                    d dVar = (d) listA.get(i12);
                    this.f86352c.add(new a(dVar.f86357a, dVar.f86358b + length, dVar.f86359c + length, dVar.f86360d));
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: z1.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final T f86353a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f86354b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f86355c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f86356d;

            public a(T t9, int i10, int i11, String str) {
                this.f86353a = t9;
                this.f86354b = i10;
                this.f86355c = i11;
                this.f86356d = str;
            }

            public final d<T> a(int i10) {
                int i11 = this.f86355c;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    F1.a.c("Item.end should be set first");
                }
                return new d<>(this.f86353a, this.f86354b, i10, this.f86356d);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return l.c(this.f86353a, aVar.f86353a) && this.f86354b == aVar.f86354b && this.f86355c == aVar.f86355c && l.c(this.f86356d, aVar.f86356d);
            }

            public final int hashCode() {
                T t9 = this.f86353a;
                return this.f86356d.hashCode() + W.a(this.f86355c, W.a(this.f86354b, (t9 == null ? 0 : t9.hashCode()) * 31, 31), 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("MutableRange(item=");
                sb2.append(this.f86353a);
                sb2.append(", start=");
                sb2.append(this.f86354b);
                sb2.append(", end=");
                sb2.append(this.f86355c);
                sb2.append(", tag=");
                return C1151a.f(sb2, this.f86356d, ')');
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ a(a aVar, int i10, int i11, int i12) {
                String str;
                i11 = (i12 & 4) != 0 ? Integer.MIN_VALUE : i11;
                if ((i12 & 8) != 0) {
                    str = "";
                } else {
                    str = "androidx.compose.foundation.text.inlineContent";
                }
                this(aVar, i10, i11, str);
            }
        }

        public b(C7015c c7015c) {
            this();
            d(c7015c);
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c10) {
            this.f86350a.append(c10);
            return this;
        }
    }

    /* JADX INFO: renamed from: z1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0913c {
    }

    /* JADX INFO: renamed from: z1.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return o.g(Integer.valueOf(((d) t9).f86358b), Integer.valueOf(((d) t10).f86358b));
        }
    }

    static {
        u uVar = H.f86247a;
    }

    public C7015c() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7015c(List<? extends d<? extends a>> list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f86346a = list;
        this.f86347b = str;
        if (list != 0) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = (d) list.get(i10);
                T t9 = dVar.f86357a;
                if (t9 instanceof L) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(dVar);
                } else if (t9 instanceof C7036y) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(dVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f86348c = arrayList;
        this.f86349d = arrayList2;
        List listE0 = arrayList2 != null ? v.E0(arrayList2, new e()) : null;
        List list2 = listE0;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int i11 = ((d) v.b0(listE0)).f86359c;
        A a10 = C1102j.f3638a;
        A a11 = new A(1);
        a11.e(i11);
        int size2 = listE0.size();
        for (int i12 = 1; i12 < size2; i12++) {
            d dVar2 = (d) listE0.get(i12);
            while (a11.f3637b != 0) {
                int iC = a11.c();
                if (dVar2.f86358b < iC) {
                    int i13 = dVar2.f86359c;
                    if (i13 > iC) {
                        F1.a.a("Paragraph overlap not allowed, end " + i13 + " should be less than or equal to " + iC);
                        break;
                    }
                    break;
                }
                a11.h(a11.f3637b - 1);
            }
            a11.e(dVar2.f86359c);
        }
    }

    public final C7015c a(p308oi.l<? super d<? extends a>, ? extends List<? extends d<? extends a>>> lVar) {
        b bVar = new b(this);
        ArrayList arrayList = bVar.f86352c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            List<? extends d<? extends a>> listInvoke = lVar.invoke(((b.a) arrayList.get(i10)).a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            for (int i11 = 0; i11 < size2; i11++) {
                d<? extends a> dVar = listInvoke.get(i11);
                arrayList3.add(new b.a(dVar.f86357a, dVar.f86358b, dVar.f86359c, dVar.f86360d));
            }
            s.D(arrayList3, arrayList2);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        return bVar.i();
    }

    public final List b(int i10) {
        List<d<? extends a>> list = this.f86346a;
        if (list == null) {
            return x.f36258a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            d<? extends a> dVar = list.get(i11);
            d<? extends a> dVar2 = dVar;
            if ((dVar2.f86357a instanceof AbstractC7027o) && C7017e.b(0, i10, dVar2.f86358b, dVar2.f86359c)) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public final C7015c c(p308oi.l<? super d<? extends a>, ? extends d<? extends a>> lVar) {
        b bVar = new b(this);
        ArrayList arrayList = bVar.f86352c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            d<? extends a> dVarInvoke = lVar.invoke(((b.a) arrayList.get(i10)).a(Integer.MIN_VALUE));
            arrayList.set(i10, new b.a(dVarInvoke.f86357a, dVarInvoke.f86358b, dVarInvoke.f86359c, dVarInvoke.f86360d));
        }
        return bVar.i();
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f86347b.charAt(i10);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C7015c subSequence(int i10, int i11) {
        ArrayList arrayList;
        if (!(i10 <= i11)) {
            F1.a.a("start (" + i10 + ") should be less or equal to end (" + i11 + ')');
        }
        String str = this.f86347b;
        if (i10 == 0 && i11 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i10, i11);
        l.f(strSubstring, "substring(...)");
        C7015c c7015c = C7017e.f86361a;
        if (i10 > i11) {
            F1.a.a("start (" + i10 + ") should be less than or equal to end (" + i11 + ')');
        }
        List<d<? extends a>> list = this.f86346a;
        if (list == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                d<? extends a> dVar = list.get(i12);
                int i13 = dVar.f86358b;
                int i14 = dVar.f86359c;
                if (C7017e.b(i10, i11, i13, i14)) {
                    arrayList.add(new d(dVar.f86357a, Math.max(i10, dVar.f86358b) - i10, Math.min(i11, i14) - i10, dVar.f86360d));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
        }
        return new C7015c(arrayList, strSubstring);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7015c)) {
            return false;
        }
        C7015c c7015c = (C7015c) obj;
        return l.c(this.f86347b, c7015c.f86347b) && l.c(this.f86346a, c7015c.f86346a);
    }

    public final int hashCode() {
        int iHashCode = this.f86347b.hashCode() * 31;
        List<d<? extends a>> list = this.f86346a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f86347b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f86347b;
    }

    /* JADX INFO: renamed from: z1.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f86357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f86359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f86360d;

        public d(T t9, int i10, int i11, String str) {
            this.f86357a = t9;
            this.f86358b = i10;
            this.f86359c = i11;
            this.f86360d = str;
            if (i10 <= i11) {
                return;
            }
            F1.a.a("Reversed range is not supported");
        }

        public static d a(d dVar, a aVar, int i10, int i11, int i12) {
            if ((i12 & 1) != 0) {
                aVar = dVar.f86357a;
            }
            if ((i12 & 2) != 0) {
                i10 = dVar.f86358b;
            }
            if ((i12 & 4) != 0) {
                i11 = dVar.f86359c;
            }
            String str = dVar.f86360d;
            dVar.getClass();
            return new d(aVar, i10, i11, str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return l.c(this.f86357a, dVar.f86357a) && this.f86358b == dVar.f86358b && this.f86359c == dVar.f86359c && l.c(this.f86360d, dVar.f86360d);
        }

        public final int hashCode() {
            T t9 = this.f86357a;
            return this.f86360d.hashCode() + W.a(this.f86359c, W.a(this.f86358b, (t9 == null ? 0 : t9.hashCode()) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Range(item=");
            sb2.append(this.f86357a);
            sb2.append(", start=");
            sb2.append(this.f86358b);
            sb2.append(", end=");
            sb2.append(this.f86359c);
            sb2.append(", tag=");
            return C1151a.f(sb2, this.f86360d, ')');
        }

        public d(int i10, int i11, Object obj) {
            this(obj, i10, i11, "");
        }
    }

    public /* synthetic */ C7015c(String str) {
        this(str, x.f36258a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7015c(String str, List<? extends d<? extends a>> list) {
        List<? extends d<? extends a>> list2 = list;
        this(list2.isEmpty() ? null : list2, str);
    }
}
