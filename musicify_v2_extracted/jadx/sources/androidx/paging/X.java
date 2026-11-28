package androidx.paging;

import I3.C1283d;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class X<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f32643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32645d;

        public a(int i10, int i11, int i12, ArrayList arrayList) {
            this.f32642a = i10;
            this.f32643b = arrayList;
            this.f32644c = i11;
            this.f32645d = i12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f32642a == aVar.f32642a && kotlin.jvm.internal.l.c(this.f32643b, aVar.f32643b) && this.f32644c == aVar.f32644c && this.f32645d == aVar.f32645d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f32645d) + Integer.hashCode(this.f32644c) + this.f32643b.hashCode() + Integer.hashCode(this.f32642a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Append loaded ");
            ArrayList arrayList = this.f32643b;
            sb2.append(arrayList.size());
            sb2.append(" items (\n                    |   startIndex: ");
            sb2.append(this.f32642a);
            sb2.append("\n                    |   first item: ");
            sb2.append(p042bi.v.d0(arrayList));
            sb2.append("\n                    |   last item: ");
            sb2.append(p042bi.v.m0(arrayList));
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f32644c);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f32645d);
            sb2.append("\n                    |)\n                    |");
            return Gj.s.m(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32649d;

        public b(int i10, int i11, int i12, int i13) {
            this.f32646a = i10;
            this.f32647b = i11;
            this.f32648c = i12;
            this.f32649d = i13;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f32646a == bVar.f32646a && this.f32647b == bVar.f32647b && this.f32648c == bVar.f32648c && this.f32649d == bVar.f32649d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f32649d) + Integer.hashCode(this.f32648c) + Integer.hashCode(this.f32647b) + Integer.hashCode(this.f32646a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.DropAppend dropped ");
            int i10 = this.f32647b;
            sb2.append(i10);
            sb2.append(" items (\n                    |   startIndex: ");
            C1283d.f(sb2, this.f32646a, "\n                    |   dropCount: ", i10, "\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f32648c);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f32649d);
            sb2.append("\n                    |)\n                    |");
            return Gj.s.m(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32652c;

        public c(int i10, int i11, int i12) {
            this.f32650a = i10;
            this.f32651b = i11;
            this.f32652c = i12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f32650a == cVar.f32650a && this.f32651b == cVar.f32651b && this.f32652c == cVar.f32652c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f32652c) + Integer.hashCode(this.f32651b) + Integer.hashCode(this.f32650a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.DropPrepend dropped ");
            int i10 = this.f32650a;
            C1283d.f(sb2, i10, " items (\n                    |   dropCount: ", i10, "\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f32651b);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f32652c);
            sb2.append("\n                    |)\n                    |");
            return Gj.s.m(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f32653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32655c;

        public d(ArrayList arrayList, int i10, int i11) {
            this.f32653a = arrayList;
            this.f32654b = i10;
            this.f32655c = i11;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.jvm.internal.l.c(this.f32653a, dVar.f32653a) && this.f32654b == dVar.f32654b && this.f32655c == dVar.f32655c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f32655c) + Integer.hashCode(this.f32654b) + this.f32653a.hashCode();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Prepend loaded ");
            ArrayList arrayList = this.f32653a;
            sb2.append(arrayList.size());
            sb2.append(" items (\n                    |   first item: ");
            sb2.append(p042bi.v.d0(arrayList));
            sb2.append("\n                    |   last item: ");
            sb2.append(p042bi.v.m0(arrayList));
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f32654b);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            sb2.append(this.f32655c);
            sb2.append("\n                    |)\n                    |");
            return Gj.s.m(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S f32656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T4.g0<T> f32657b;

        public e(S s10, T4.g0 previousList) {
            kotlin.jvm.internal.l.g(previousList, "previousList");
            this.f32656a = s10;
            this.f32657b = previousList;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            S s10 = this.f32656a;
            int i10 = s10.f32601c;
            e eVar = (e) obj;
            S s11 = eVar.f32656a;
            if (i10 != s11.f32601c || s10.f32602d != s11.f32602d) {
                return false;
            }
            int size = s10.getSize();
            S s12 = eVar.f32656a;
            if (size != s12.getSize() || s10.f32600b != s12.f32600b) {
                return false;
            }
            T4.g0<T> g0Var = this.f32657b;
            int iF = g0Var.f();
            T4.g0<T> g0Var2 = eVar.f32657b;
            return iF == g0Var2.f() && g0Var.n() == g0Var2.n() && g0Var.getSize() == g0Var2.getSize() && g0Var.d() == g0Var2.d();
        }

        public final int hashCode() {
            return this.f32657b.hashCode() + this.f32656a.hashCode();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Refresh loaded newList\n                    |   newList (\n                    |       placeholdersBefore: ");
            S s10 = this.f32656a;
            sb2.append(s10.f32601c);
            sb2.append("\n                    |       placeholdersAfter: ");
            sb2.append(s10.f32602d);
            sb2.append("\n                    |       size: ");
            sb2.append(s10.getSize());
            sb2.append("\n                    |       dataCount: ");
            sb2.append(s10.f32600b);
            sb2.append("\n                    |   )\n                    |   previousList (\n                    |       placeholdersBefore: ");
            T4.g0<T> g0Var = this.f32657b;
            sb2.append(g0Var.f());
            sb2.append("\n                    |       placeholdersAfter: ");
            sb2.append(g0Var.n());
            sb2.append("\n                    |       size: ");
            sb2.append(g0Var.getSize());
            sb2.append("\n                    |       dataCount: ");
            sb2.append(g0Var.d());
            sb2.append("\n                    |   )\n                    |");
            return Gj.s.m(sb2.toString());
        }
    }
}
