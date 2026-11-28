package F;

import J3.C1334e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class P<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f3526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3527b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<E, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ P<E> f3528a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(P<E> p8) {
            super(1);
            this.f3528a = p8;
        }

        @Override // p308oi.l
        public final CharSequence invoke(Object obj) {
            return obj == this.f3528a ? "(this)" : String.valueOf(obj);
        }
    }

    public final E a() {
        if (!d()) {
            return (E) this.f3526a[0];
        }
        E.a.n("ObjectList is empty.");
        throw null;
    }

    public final E b(int i10) {
        if (i10 >= 0 && i10 < this.f3527b) {
            return (E) this.f3526a[i10];
        }
        f(i10);
        throw null;
    }

    public final int c(E e10) {
        int i10 = 0;
        if (e10 == null) {
            Object[] objArr = this.f3526a;
            int i11 = this.f3527b;
            while (i10 < i11) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        Object[] objArr2 = this.f3526a;
        int i12 = this.f3527b;
        while (i10 < i12) {
            if (e10.equals(objArr2[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public final boolean d() {
        return this.f3527b == 0;
    }

    public final boolean e() {
        return this.f3527b != 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof P) {
            P p8 = (P) obj;
            int i10 = p8.f3527b;
            int i11 = this.f3527b;
            if (i10 == i11) {
                Object[] objArr = this.f3526a;
                Object[] objArr2 = p8.f3526a;
                p425ui.f fVarN = p425ui.j.n(0, i11);
                int i12 = fVarN.f76976a;
                int i13 = fVarN.f76977b;
                if (i12 > i13) {
                    return true;
                }
                while (kotlin.jvm.internal.l.c(objArr[i12], objArr2[i12])) {
                    if (i12 == i13) {
                        return true;
                    }
                    i12++;
                }
                return false;
            }
        }
        return false;
    }

    public final void f(int i10) {
        StringBuilder sbC = C1334e.c(i10, "Index ", " must be in 0..");
        sbC.append(this.f3527b - 1);
        E.a.m(sbC.toString());
        throw null;
    }

    public final int hashCode() {
        Object[] objArr = this.f3526a;
        int i10 = this.f3527b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        a aVar = new a(this);
        StringBuilder sb2 = new StringBuilder("[");
        Object[] objArr = this.f3526a;
        int i10 = this.f3527b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                return string;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append((CharSequence) aVar.invoke(obj));
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        kotlin.jvm.internal.l.f(string2, "toString(...)");
        return string2;
    }
}
