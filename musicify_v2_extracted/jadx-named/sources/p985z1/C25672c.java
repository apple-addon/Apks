package p985z1;

import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p108F.C1174A;
import p108F.C1215j;
import p110F1.C1235a;
import p150H.C1787a;
import p170I.C2084W;
import p234L0.C3428u;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25672c implements CharSequence {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f88263e = 0;

    /* JADX INFO: renamed from: a */
    public final List<d<? extends a>> f88264a;

    /* JADX INFO: renamed from: b */
    public final String f88265b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f88266c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f88267d;

    /* JADX INFO: renamed from: z1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: z1.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Appendable {

        /* JADX INFO: renamed from: a */
        public final StringBuilder f88268a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f88269b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f88270c;

        public /* synthetic */ b() {
            this(16);
        }

        /* JADX INFO: renamed from: a */
        public final void m32016a(C25654L c25654l, int i10, int i11) {
            this.f88270c.add(new a(c25654l, i10, i11, 8));
        }

        @Override // java.lang.Appendable
        public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
            m32017b(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final void m32017b(CharSequence charSequence) {
            if (charSequence instanceof C25672c) {
                m32019d((C25672c) charSequence);
            } else {
                this.f88268a.append(charSequence);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m32018c(String str) {
            this.f88268a.append(str);
        }

        /* JADX INFO: renamed from: d */
        public final void m32019d(C25672c c25672c) {
            StringBuilder sb2 = this.f88268a;
            int length = sb2.length();
            sb2.append(c25672c.f88265b);
            List<d<? extends a>> list = c25672c.f88264a;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    d<? extends a> dVar = list.get(i10);
                    this.f88270c.add(new a(dVar.f88275a, dVar.f88276b + length, dVar.f88277c + length, dVar.f88278d));
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m32020e() {
            ArrayList arrayList = this.f88269b;
            if (arrayList.isEmpty()) {
                C1235a.m2148c("Nothing to pop.");
            }
            ((a) arrayList.remove(arrayList.size() - 1)).f88273c = this.f88268a.length();
        }

        /* JADX INFO: renamed from: f */
        public final void m32021f(int i10) {
            ArrayList arrayList = this.f88269b;
            if (i10 >= arrayList.size()) {
                C1235a.m2148c(i10 + " should be less than " + arrayList.size());
            }
            while (arrayList.size() - 1 >= i10) {
                m32020e();
            }
        }

        /* JADX INFO: renamed from: g */
        public final int m32022g(AbstractC25684o abstractC25684o) {
            a aVar = new a(abstractC25684o, this.f88268a.length(), 0, 12);
            ArrayList arrayList = this.f88269b;
            arrayList.add(aVar);
            this.f88270c.add(aVar);
            return arrayList.size() - 1;
        }

        /* JADX INFO: renamed from: h */
        public final int m32023h(C25654L c25654l) {
            a aVar = new a(c25654l, this.f88268a.length(), 0, 12);
            ArrayList arrayList = this.f88269b;
            arrayList.add(aVar);
            this.f88270c.add(aVar);
            return arrayList.size() - 1;
        }

        /* JADX INFO: renamed from: i */
        public final C25672c m32024i() {
            StringBuilder sb2 = this.f88268a;
            String string = sb2.toString();
            ArrayList arrayList = this.f88270c;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList2.add(((a) arrayList.get(i10)).m32025a(sb2.length()));
            }
            return new C25672c(string, arrayList2);
        }

        public b(int i10) {
            this.f88268a = new StringBuilder(i10);
            this.f88269b = new ArrayList();
            this.f88270c = new ArrayList();
            new ArrayList();
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i10, int i11) {
            boolean z10 = charSequence instanceof C25672c;
            StringBuilder sb2 = this.f88268a;
            if (!z10) {
                sb2.append(charSequence, i10, i11);
                return this;
            }
            C25672c c25672c = (C25672c) charSequence;
            int length = sb2.length();
            sb2.append((CharSequence) c25672c.f88265b, i10, i11);
            List listM32027a = C25674e.m32027a(c25672c, i10, i11, null);
            if (listM32027a != null) {
                int size = listM32027a.size();
                for (int i12 = 0; i12 < size; i12++) {
                    d dVar = (d) listM32027a.get(i12);
                    this.f88270c.add(new a(dVar.f88275a, dVar.f88276b + length, dVar.f88277c + length, dVar.f88278d));
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: z1.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> {

            /* JADX INFO: renamed from: a */
            public final T f88271a;

            /* JADX INFO: renamed from: b */
            public final int f88272b;

            /* JADX INFO: renamed from: c */
            public int f88273c;

            /* JADX INFO: renamed from: d */
            public final String f88274d;

            public a(T t9, int i10, int i11, String str) {
                this.f88271a = t9;
                this.f88272b = i10;
                this.f88273c = i11;
                this.f88274d = str;
            }

            /* JADX INFO: renamed from: a */
            public final d<T> m32025a(int i10) {
                int i11 = this.f88273c;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    C1235a.m2148c("Item.end should be set first");
                }
                return new d<>(this.f88271a, this.f88272b, i10, this.f88274d);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return C19981l.m26521c(this.f88271a, aVar.f88271a) && this.f88272b == aVar.f88272b && this.f88273c == aVar.f88273c && C19981l.m26521c(this.f88274d, aVar.f88274d);
            }

            public final int hashCode() {
                T t9 = this.f88271a;
                return this.f88274d.hashCode() + C2084W.m3470a(this.f88273c, C2084W.m3470a(this.f88272b, (t9 == null ? 0 : t9.hashCode()) * 31, 31), 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("MutableRange(item=");
                sb2.append(this.f88271a);
                sb2.append(", start=");
                sb2.append(this.f88272b);
                sb2.append(", end=");
                sb2.append(this.f88273c);
                sb2.append(", tag=");
                return C1787a.m3020f(sb2, this.f88274d, ')');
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

        public b(C25672c c25672c) {
            this();
            m32019d(c25672c);
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c10) {
            this.f88268a.append(c10);
            return this;
        }
    }

    /* JADX INFO: renamed from: z1.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    /* JADX INFO: renamed from: z1.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return C13017o.m16732g(Integer.valueOf(((d) t9).f88276b), Integer.valueOf(((d) t10).f88276b));
        }
    }

    static {
        C3428u c3428u = C25650H.f88162a;
    }

    public C25672c() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C25672c(List<? extends d<? extends a>> list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f88264a = list;
        this.f88265b = str;
        if (list != 0) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = (d) list.get(i10);
                T t9 = dVar.f88275a;
                if (t9 instanceof C25654L) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(dVar);
                } else if (t9 instanceof C25694y) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(dVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f88266c = arrayList;
        this.f88267d = arrayList2;
        List listM14418E0 = arrayList2 != null ? C10083v.m14418E0(arrayList2, new e()) : null;
        List list2 = listM14418E0;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int i11 = ((d) C10083v.m14446b0(listM14418E0)).f88277c;
        C1174A c1174a = C1215j.f3648a;
        C1174A c1174a2 = new C1174A(1);
        c1174a2.m1991e(i11);
        int size2 = listM14418E0.size();
        for (int i12 = 1; i12 < size2; i12++) {
            d dVar2 = (d) listM14418E0.get(i12);
            while (c1174a2.f3647b != 0) {
                int iM2116c = c1174a2.m2116c();
                if (dVar2.f88276b < iM2116c) {
                    int i13 = dVar2.f88277c;
                    if (i13 > iM2116c) {
                        C1235a.m2146a("Paragraph overlap not allowed, end " + i13 + " should be less than or equal to " + iM2116c);
                        break;
                    }
                    break;
                }
                c1174a2.m1994h(c1174a2.f3647b - 1);
            }
            c1174a2.m1991e(dVar2.f88277c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C25672c m32012a(InterfaceC21233l<? super d<? extends a>, ? extends List<? extends d<? extends a>>> interfaceC21233l) {
        b bVar = new b(this);
        ArrayList arrayList = bVar.f88270c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            List<? extends d<? extends a>> listInvoke = interfaceC21233l.invoke(((b.a) arrayList.get(i10)).m32025a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            for (int i11 = 0; i11 < size2; i11++) {
                d<? extends a> dVar = listInvoke.get(i11);
                arrayList3.add(new b.a(dVar.f88275a, dVar.f88276b, dVar.f88277c, dVar.f88278d));
            }
            C10080s.m14400D(arrayList3, arrayList2);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        return bVar.m32024i();
    }

    /* JADX INFO: renamed from: b */
    public final List m32013b(int i10) {
        List<d<? extends a>> list = this.f88264a;
        if (list == null) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            d<? extends a> dVar = list.get(i11);
            d<? extends a> dVar2 = dVar;
            if ((dVar2.f88275a instanceof AbstractC25684o) && C25674e.m32028b(0, i10, dVar2.f88276b, dVar2.f88277c)) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final C25672c m32014c(InterfaceC21233l<? super d<? extends a>, ? extends d<? extends a>> interfaceC21233l) {
        b bVar = new b(this);
        ArrayList arrayList = bVar.f88270c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            d<? extends a> dVarInvoke = interfaceC21233l.invoke(((b.a) arrayList.get(i10)).m32025a(Integer.MIN_VALUE));
            arrayList.set(i10, new b.a(dVarInvoke.f88275a, dVarInvoke.f88276b, dVarInvoke.f88277c, dVarInvoke.f88278d));
        }
        return bVar.m32024i();
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f88265b.charAt(i10);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C25672c subSequence(int i10, int i11) {
        ArrayList arrayList;
        if (!(i10 <= i11)) {
            C1235a.m2146a("start (" + i10 + ") should be less or equal to end (" + i11 + ')');
        }
        String str = this.f88265b;
        if (i10 == 0 && i11 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i10, i11);
        C19981l.m26524f(strSubstring, "substring(...)");
        C25672c c25672c = C25674e.f88279a;
        if (i10 > i11) {
            C1235a.m2146a("start (" + i10 + ") should be less than or equal to end (" + i11 + ')');
        }
        List<d<? extends a>> list = this.f88264a;
        if (list == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                d<? extends a> dVar = list.get(i12);
                int i13 = dVar.f88276b;
                int i14 = dVar.f88277c;
                if (C25674e.m32028b(i10, i11, i13, i14)) {
                    arrayList.add(new d(dVar.f88275a, Math.max(i10, dVar.f88276b) - i10, Math.min(i11, i14) - i10, dVar.f88278d));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
        }
        return new C25672c(arrayList, strSubstring);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25672c)) {
            return false;
        }
        C25672c c25672c = (C25672c) obj;
        return C19981l.m26521c(this.f88265b, c25672c.f88265b) && C19981l.m26521c(this.f88264a, c25672c.f88264a);
    }

    public final int hashCode() {
        int iHashCode = this.f88265b.hashCode() * 31;
        List<d<? extends a>> list = this.f88264a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f88265b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f88265b;
    }

    /* JADX INFO: renamed from: z1.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> {

        /* JADX INFO: renamed from: a */
        public final T f88275a;

        /* JADX INFO: renamed from: b */
        public final int f88276b;

        /* JADX INFO: renamed from: c */
        public final int f88277c;

        /* JADX INFO: renamed from: d */
        public final String f88278d;

        public d(T t9, int i10, int i11, String str) {
            this.f88275a = t9;
            this.f88276b = i10;
            this.f88277c = i11;
            this.f88278d = str;
            if (i10 <= i11) {
                return;
            }
            C1235a.m2146a("Reversed range is not supported");
        }

        /* JADX INFO: renamed from: a */
        public static d m32026a(d dVar, a aVar, int i10, int i11, int i12) {
            if ((i12 & 1) != 0) {
                aVar = dVar.f88275a;
            }
            if ((i12 & 2) != 0) {
                i10 = dVar.f88276b;
            }
            if ((i12 & 4) != 0) {
                i11 = dVar.f88277c;
            }
            String str = dVar.f88278d;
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
            return C19981l.m26521c(this.f88275a, dVar.f88275a) && this.f88276b == dVar.f88276b && this.f88277c == dVar.f88277c && C19981l.m26521c(this.f88278d, dVar.f88278d);
        }

        public final int hashCode() {
            T t9 = this.f88275a;
            return this.f88278d.hashCode() + C2084W.m3470a(this.f88277c, C2084W.m3470a(this.f88276b, (t9 == null ? 0 : t9.hashCode()) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Range(item=");
            sb2.append(this.f88275a);
            sb2.append(", start=");
            sb2.append(this.f88276b);
            sb2.append(", end=");
            sb2.append(this.f88277c);
            sb2.append(", tag=");
            return C1787a.m3020f(sb2, this.f88278d, ')');
        }

        public d(int i10, int i11, Object obj) {
            this(obj, i10, i11, "");
        }
    }

    public /* synthetic */ C25672c(String str) {
        this(str, C10085x.f36819a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C25672c(String str, List<? extends d<? extends a>> list) {
        List<? extends d<? extends a>> list2 = list;
        this(list2.isEmpty() ? null : list2, str);
    }
}
