package androidx.paging;

import bi.C10083v;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1728s;
import p174I3.C2212d;
import p402T4.InterfaceC6320g0;

/* JADX INFO: renamed from: androidx.paging.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9303X<T> {

    /* JADX INFO: renamed from: androidx.paging.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC9303X<T> {

        /* JADX INFO: renamed from: a */
        public final int f33138a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f33139b;

        /* JADX INFO: renamed from: c */
        public final int f33140c;

        /* JADX INFO: renamed from: d */
        public final int f33141d;

        public a(int i10, int i11, int i12, ArrayList arrayList) {
            this.f33138a = i10;
            this.f33139b = arrayList;
            this.f33140c = i11;
            this.f33141d = i12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f33138a == aVar.f33138a && C19981l.m26521c(this.f33139b, aVar.f33139b) && this.f33140c == aVar.f33140c && this.f33141d == aVar.f33141d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f33141d) + Integer.hashCode(this.f33140c) + this.f33139b.hashCode() + Integer.hashCode(this.f33138a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Append loaded ");
            ArrayList arrayList = this.f33139b;
            sb2.append(arrayList.size());
            sb2.append(" items (\n                    |   startIndex: ");
            sb2.append(this.f33138a);
            sb2.append("\n                    |   first item: ");
            sb2.append(C10083v.m14448d0(arrayList));
            sb2.append("\n                    |   last item: ");
            sb2.append(C10083v.m14457m0(arrayList));
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f33140c);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f33141d);
            sb2.append("\n                    |)\n                    |");
            return C1728s.m2963m(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: androidx.paging.X$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AbstractC9303X<T> {

        /* JADX INFO: renamed from: a */
        public final int f33142a;

        /* JADX INFO: renamed from: b */
        public final int f33143b;

        /* JADX INFO: renamed from: c */
        public final int f33144c;

        /* JADX INFO: renamed from: d */
        public final int f33145d;

        public b(int i10, int i11, int i12, int i13) {
            this.f33142a = i10;
            this.f33143b = i11;
            this.f33144c = i12;
            this.f33145d = i13;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f33142a == bVar.f33142a && this.f33143b == bVar.f33143b && this.f33144c == bVar.f33144c && this.f33145d == bVar.f33145d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f33145d) + Integer.hashCode(this.f33144c) + Integer.hashCode(this.f33143b) + Integer.hashCode(this.f33142a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.DropAppend dropped ");
            int i10 = this.f33143b;
            sb2.append(i10);
            sb2.append(" items (\n                    |   startIndex: ");
            C2212d.m3579f(sb2, this.f33142a, "\n                    |   dropCount: ", i10, "\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f33144c);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f33145d);
            sb2.append("\n                    |)\n                    |");
            return C1728s.m2963m(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: androidx.paging.X$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AbstractC9303X<T> {

        /* JADX INFO: renamed from: a */
        public final int f33146a;

        /* JADX INFO: renamed from: b */
        public final int f33147b;

        /* JADX INFO: renamed from: c */
        public final int f33148c;

        public c(int i10, int i11, int i12) {
            this.f33146a = i10;
            this.f33147b = i11;
            this.f33148c = i12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f33146a == cVar.f33146a && this.f33147b == cVar.f33147b && this.f33148c == cVar.f33148c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f33148c) + Integer.hashCode(this.f33147b) + Integer.hashCode(this.f33146a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.DropPrepend dropped ");
            int i10 = this.f33146a;
            C2212d.m3579f(sb2, i10, " items (\n                    |   dropCount: ", i10, "\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f33147b);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f33148c);
            sb2.append("\n                    |)\n                    |");
            return C1728s.m2963m(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: androidx.paging.X$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends AbstractC9303X<T> {

        /* JADX INFO: renamed from: a */
        public final ArrayList f33149a;

        /* JADX INFO: renamed from: b */
        public final int f33150b;

        /* JADX INFO: renamed from: c */
        public final int f33151c;

        public d(ArrayList arrayList, int i10, int i11) {
            this.f33149a = arrayList;
            this.f33150b = i10;
            this.f33151c = i11;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C19981l.m26521c(this.f33149a, dVar.f33149a) && this.f33150b == dVar.f33150b && this.f33151c == dVar.f33151c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f33151c) + Integer.hashCode(this.f33150b) + this.f33149a.hashCode();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Prepend loaded ");
            ArrayList arrayList = this.f33149a;
            sb2.append(arrayList.size());
            sb2.append(" items (\n                    |   first item: ");
            sb2.append(C10083v.m14448d0(arrayList));
            sb2.append("\n                    |   last item: ");
            sb2.append(C10083v.m14457m0(arrayList));
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f33150b);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f33151c);
            sb2.append("\n                    |)\n                    |");
            return C1728s.m2963m(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: androidx.paging.X$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends AbstractC9303X<T> {

        /* JADX INFO: renamed from: a */
        public final C9298S f33152a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC6320g0<T> f33153b;

        public e(C9298S c9298s, InterfaceC6320g0 previousList) {
            C19981l.m26525g(previousList, "previousList");
            this.f33152a = c9298s;
            this.f33153b = previousList;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            C9298S c9298s = this.f33152a;
            int i10 = c9298s.f33097c;
            e eVar = (e) obj;
            C9298S c9298s2 = eVar.f33152a;
            if (i10 != c9298s2.f33097c || c9298s.f33098d != c9298s2.f33098d) {
                return false;
            }
            int size = c9298s.getSize();
            C9298S c9298s3 = eVar.f33152a;
            if (size != c9298s3.getSize() || c9298s.f33096b != c9298s3.f33096b) {
                return false;
            }
            InterfaceC6320g0<T> interfaceC6320g0 = this.f33153b;
            int iMo8632f = interfaceC6320g0.mo8632f();
            InterfaceC6320g0<T> interfaceC6320g1 = eVar.f33153b;
            return iMo8632f == interfaceC6320g1.mo8632f() && interfaceC6320g0.mo8633n() == interfaceC6320g1.mo8633n() && interfaceC6320g0.getSize() == interfaceC6320g1.getSize() && interfaceC6320g0.mo8631d() == interfaceC6320g1.mo8631d();
        }

        public final int hashCode() {
            return this.f33153b.hashCode() + this.f33152a.hashCode();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Refresh loaded newList\n                    |   newList (\n                    |       placeholdersBefore: ");
            C9298S c9298s = this.f33152a;
            sb2.append(c9298s.f33097c);
            sb2.append("\n                    |       placeholdersAfter: ");
            sb2.append(c9298s.f33098d);
            sb2.append("\n                    |       size: ");
            sb2.append(c9298s.getSize());
            sb2.append("\n                    |       dataCount: ");
            sb2.append(c9298s.f33096b);
            sb2.append("\n                    |   )\n                    |   previousList (\n                    |       placeholdersBefore: ");
            InterfaceC6320g0<T> interfaceC6320g0 = this.f33153b;
            sb2.append(interfaceC6320g0.mo8632f());
            sb2.append("\n                    |       placeholdersAfter: ");
            sb2.append(interfaceC6320g0.mo8633n());
            sb2.append("\n                    |       size: ");
            sb2.append(interfaceC6320g0.getSize());
            sb2.append("\n                    |       dataCount: ");
            sb2.append(interfaceC6320g0.mo8631d());
            sb2.append("\n                    |   )\n                    |");
            return C1728s.m2963m(sb2.toString());
        }
    }
}
