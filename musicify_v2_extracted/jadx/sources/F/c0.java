package F;

import java.util.Arrays;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f3595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f3596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f3597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f3598d;

    public c0() {
        this(0);
    }

    public final void a(int i10, E e10) {
        int i11 = this.f3598d;
        if (i11 != 0 && i10 <= this.f3596b[i11 - 1]) {
            g(i10, e10);
            return;
        }
        if (this.f3595a && i11 >= this.f3596b.length) {
            d0.a(this);
        }
        int i12 = this.f3598d;
        if (i12 >= this.f3596b.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f3596b, i16);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f3596b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3597c, i16);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            this.f3597c = objArrCopyOf;
        }
        this.f3596b[i12] = i10;
        this.f3597c[i12] = e10;
        this.f3598d = i12 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c0<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.l.e(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        c0<E> c0Var = (c0) objClone;
        c0Var.f3596b = (int[]) this.f3596b.clone();
        c0Var.f3597c = (Object[]) this.f3597c.clone();
        return c0Var;
    }

    public final boolean c(int i10) {
        if (this.f3595a) {
            d0.a(this);
        }
        return G.a.a(this.f3598d, i10, this.f3596b) >= 0;
    }

    public final E e(int i10) {
        E e10;
        int iA = G.a.a(this.f3598d, i10, this.f3596b);
        if (iA < 0 || (e10 = (E) this.f3597c[iA]) == d0.f3610a) {
            return null;
        }
        return e10;
    }

    public final int f(int i10) {
        if (this.f3595a) {
            d0.a(this);
        }
        return this.f3596b[i10];
    }

    public final void g(int i10, E e10) {
        int iA = G.a.a(this.f3598d, i10, this.f3596b);
        if (iA >= 0) {
            this.f3597c[iA] = e10;
            return;
        }
        int i11 = ~iA;
        int i12 = this.f3598d;
        if (i11 < i12) {
            Object[] objArr = this.f3597c;
            if (objArr[i11] == d0.f3610a) {
                this.f3596b[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (this.f3595a && i12 >= this.f3596b.length) {
            d0.a(this);
            i11 = ~G.a.a(this.f3598d, i10, this.f3596b);
        }
        int i13 = this.f3598d;
        if (i13 >= this.f3596b.length) {
            int i14 = (i13 + 1) * 4;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f3596b, i17);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f3596b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3597c, i17);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            this.f3597c = objArrCopyOf;
        }
        int i18 = this.f3598d;
        if (i18 - i11 != 0) {
            int[] iArr = this.f3596b;
            int i19 = i11 + 1;
            C5335f0.f(i19, i11, i18, iArr, iArr);
            Object[] objArr2 = this.f3597c;
            C5335f0.g(i19, i11, this.f3598d, objArr2, objArr2);
        }
        this.f3596b[i11] = i10;
        this.f3597c[i11] = e10;
        this.f3598d++;
    }

    public final int h() {
        if (this.f3595a) {
            d0.a(this);
        }
        return this.f3598d;
    }

    public final E i(int i10) {
        if (this.f3595a) {
            d0.a(this);
        }
        Object[] objArr = this.f3597c;
        if (i10 < objArr.length) {
            return (E) objArr[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3598d * 28);
        sb2.append('{');
        int i10 = this.f3598d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(f(i11));
            sb2.append('=');
            E eI = i(i11);
            if (eI != this) {
                sb2.append(eI);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public c0(int i10) {
        int i11;
        int i12 = 4;
        while (true) {
            i11 = 40;
            if (i12 >= 32) {
                break;
            }
            int i13 = (1 << i12) - 12;
            if (40 <= i13) {
                i11 = i13;
                break;
            }
            i12++;
        }
        int i14 = i11 / 4;
        this.f3596b = new int[i14];
        this.f3597c = new Object[i14];
    }
}
