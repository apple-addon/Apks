package F;

import java.util.Arrays;
import p242la.C5335f0;

/* JADX INFO: renamed from: F.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1112u<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f3674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f3675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f3676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f3677d;

    public C1112u() {
        this((Object) null);
    }

    public final void a() {
        int i10 = this.f3677d;
        Object[] objArr = this.f3676c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f3677d = 0;
        this.f3674a = false;
    }

    public final E b(long j10) {
        E e10;
        int iB = G.a.b(this.f3675b, this.f3677d, j10);
        if (iB < 0 || (e10 = (E) this.f3676c[iB]) == C1113v.f3678a) {
            return null;
        }
        return e10;
    }

    public final int c(long j10) {
        if (this.f3674a) {
            int i10 = this.f3677d;
            long[] jArr = this.f3675b;
            Object[] objArr = this.f3676c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C1113v.f3678a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f3674a = false;
            this.f3677d = i11;
        }
        return G.a.b(this.f3675b, this.f3677d, j10);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.l.e(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1112u c1112u = (C1112u) objClone;
        c1112u.f3675b = (long[]) this.f3675b.clone();
        c1112u.f3676c = (Object[]) this.f3676c.clone();
        return c1112u;
    }

    public final boolean f() {
        return k() == 0;
    }

    public final long h(int i10) {
        if (!(i10 >= 0 && i10 < this.f3677d)) {
            E.a.l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f3674a) {
            int i11 = this.f3677d;
            long[] jArr = this.f3675b;
            Object[] objArr = this.f3676c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != C1113v.f3678a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f3674a = false;
            this.f3677d = i12;
        }
        return this.f3675b[i10];
    }

    public final void i(long j10, E e10) {
        int iB = G.a.b(this.f3675b, this.f3677d, j10);
        if (iB >= 0) {
            this.f3676c[iB] = e10;
            return;
        }
        int i10 = ~iB;
        int i11 = this.f3677d;
        Object obj = C1113v.f3678a;
        if (i10 < i11) {
            Object[] objArr = this.f3676c;
            if (objArr[i10] == obj) {
                this.f3675b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f3674a) {
            long[] jArr = this.f3675b;
            if (i11 >= jArr.length) {
                Object[] objArr2 = this.f3676c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr2[i13];
                    if (obj2 != obj) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr2[i12] = obj2;
                            objArr2[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f3674a = false;
                this.f3677d = i12;
                i10 = ~G.a.b(this.f3675b, i12, j10);
            }
        }
        int i14 = this.f3677d;
        if (i14 >= this.f3675b.length) {
            int i15 = (i14 + 1) * 8;
            for (int i16 = 4; i16 < 32; i16++) {
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
            }
            int i18 = i15 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f3675b, i18);
            kotlin.jvm.internal.l.f(jArrCopyOf, "copyOf(...)");
            this.f3675b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3676c, i18);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            this.f3676c = objArrCopyOf;
        }
        int i19 = this.f3677d;
        if (i19 - i10 != 0) {
            long[] jArr2 = this.f3675b;
            int i20 = i10 + 1;
            C5335f0.j(jArr2, jArr2, i20, i10, i19);
            Object[] objArr3 = this.f3676c;
            C5335f0.g(i20, i10, this.f3677d, objArr3, objArr3);
        }
        this.f3675b[i10] = j10;
        this.f3676c[i10] = e10;
        this.f3677d++;
    }

    public final void j(long j10) {
        int iB = G.a.b(this.f3675b, this.f3677d, j10);
        if (iB >= 0) {
            Object[] objArr = this.f3676c;
            Object obj = objArr[iB];
            Object obj2 = C1113v.f3678a;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f3674a = true;
            }
        }
    }

    public final int k() {
        if (this.f3674a) {
            int i10 = this.f3677d;
            long[] jArr = this.f3675b;
            Object[] objArr = this.f3676c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C1113v.f3678a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f3674a = false;
            this.f3677d = i11;
        }
        return this.f3677d;
    }

    public final E l(int i10) {
        if (!(i10 >= 0 && i10 < this.f3677d)) {
            E.a.l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f3674a) {
            int i11 = this.f3677d;
            long[] jArr = this.f3675b;
            Object[] objArr = this.f3676c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != C1113v.f3678a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f3674a = false;
            this.f3677d = i12;
        }
        return (E) this.f3676c[i10];
    }

    public final String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3677d * 28);
        sb2.append('{');
        int i10 = this.f3677d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(h(i11));
            sb2.append('=');
            E eL = l(i11);
            if (eL != sb2) {
                sb2.append(eL);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public C1112u(int i10) {
        if (i10 == 0) {
            this.f3675b = G.a.f4526b;
            this.f3676c = G.a.f4527c;
            return;
        }
        int i11 = i10 * 8;
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
        }
        int i14 = i11 / 8;
        this.f3675b = new long[i14];
        this.f3676c = new Object[i14];
    }

    public /* synthetic */ C1112u(Object obj) {
        this(10);
    }
}
