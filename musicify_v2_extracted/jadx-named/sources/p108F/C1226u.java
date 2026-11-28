package p108F;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p129G.C1476a;

/* JADX INFO: renamed from: F.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1226u<E> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f3684a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long[] f3685b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f3686c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f3687d;

    public C1226u() {
        this((Object) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m2124a() {
        int i10 = this.f3687d;
        Object[] objArr = this.f3686c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f3687d = 0;
        this.f3684a = false;
    }

    /* JADX INFO: renamed from: b */
    public final E m2125b(long j10) {
        E e10;
        int iM2527b = C1476a.m2527b(this.f3685b, this.f3687d, j10);
        if (iM2527b < 0 || (e10 = (E) this.f3686c[iM2527b]) == C1227v.f3688a) {
            return null;
        }
        return e10;
    }

    /* JADX INFO: renamed from: c */
    public final int m2126c(long j10) {
        if (this.f3684a) {
            int i10 = this.f3687d;
            long[] jArr = this.f3685b;
            Object[] objArr = this.f3686c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C1227v.f3688a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f3684a = false;
            this.f3687d = i11;
        }
        return C1476a.m2527b(this.f3685b, this.f3687d, j10);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C19981l.m26523e(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1226u c1226u = (C1226u) objClone;
        c1226u.f3685b = (long[]) this.f3685b.clone();
        c1226u.f3686c = (Object[]) this.f3686c.clone();
        return c1226u;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2127f() {
        return m2131k() == 0;
    }

    /* JADX INFO: renamed from: h */
    public final long m2128h(int i10) {
        if (!(i10 >= 0 && i10 < this.f3687d)) {
            C0911a.m1579l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f3684a) {
            int i11 = this.f3687d;
            long[] jArr = this.f3685b;
            Object[] objArr = this.f3686c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != C1227v.f3688a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f3684a = false;
            this.f3687d = i12;
        }
        return this.f3685b[i10];
    }

    /* JADX INFO: renamed from: i */
    public final void m2129i(long j10, E e10) {
        int iM2527b = C1476a.m2527b(this.f3685b, this.f3687d, j10);
        if (iM2527b >= 0) {
            this.f3686c[iM2527b] = e10;
            return;
        }
        int i10 = ~iM2527b;
        int i11 = this.f3687d;
        Object obj = C1227v.f3688a;
        if (i10 < i11) {
            Object[] objArr = this.f3686c;
            if (objArr[i10] == obj) {
                this.f3685b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f3684a) {
            long[] jArr = this.f3685b;
            if (i11 >= jArr.length) {
                Object[] objArr2 = this.f3686c;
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
                this.f3684a = false;
                this.f3687d = i12;
                i10 = ~C1476a.m2527b(this.f3685b, i12, j10);
            }
        }
        int i14 = this.f3687d;
        if (i14 >= this.f3685b.length) {
            int i15 = (i14 + 1) * 8;
            for (int i16 = 4; i16 < 32; i16++) {
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
            }
            int i18 = i15 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f3685b, i18);
            C19981l.m26524f(jArrCopyOf, "copyOf(...)");
            this.f3685b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3686c, i18);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            this.f3686c = objArrCopyOf;
        }
        int i19 = this.f3687d;
        if (i19 - i10 != 0) {
            long[] jArr2 = this.f3685b;
            int i20 = i10 + 1;
            C20236f0.m26728j(jArr2, jArr2, i20, i10, i19);
            Object[] objArr3 = this.f3686c;
            C20236f0.m26725g(i20, i10, this.f3687d, objArr3, objArr3);
        }
        this.f3685b[i10] = j10;
        this.f3686c[i10] = e10;
        this.f3687d++;
    }

    /* JADX INFO: renamed from: j */
    public final void m2130j(long j10) {
        int iM2527b = C1476a.m2527b(this.f3685b, this.f3687d, j10);
        if (iM2527b >= 0) {
            Object[] objArr = this.f3686c;
            Object obj = objArr[iM2527b];
            Object obj2 = C1227v.f3688a;
            if (obj != obj2) {
                objArr[iM2527b] = obj2;
                this.f3684a = true;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m2131k() {
        if (this.f3684a) {
            int i10 = this.f3687d;
            long[] jArr = this.f3685b;
            Object[] objArr = this.f3686c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C1227v.f3688a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f3684a = false;
            this.f3687d = i11;
        }
        return this.f3687d;
    }

    /* JADX INFO: renamed from: l */
    public final E m2132l(int i10) {
        if (!(i10 >= 0 && i10 < this.f3687d)) {
            C0911a.m1579l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f3684a) {
            int i11 = this.f3687d;
            long[] jArr = this.f3685b;
            Object[] objArr = this.f3686c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != C1227v.f3688a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f3684a = false;
            this.f3687d = i12;
        }
        return (E) this.f3686c[i10];
    }

    public final String toString() {
        if (m2131k() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3687d * 28);
        sb2.append('{');
        int i10 = this.f3687d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m2128h(i11));
            sb2.append('=');
            E eM2132l = m2132l(i11);
            if (eM2132l != sb2) {
                sb2.append(eM2132l);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    public C1226u(int i10) {
        if (i10 == 0) {
            this.f3685b = C1476a.f4546b;
            this.f3686c = C1476a.f4547c;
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
        this.f3685b = new long[i14];
        this.f3686c = new Object[i14];
    }

    public /* synthetic */ C1226u(Object obj) {
        this(10);
    }
}
