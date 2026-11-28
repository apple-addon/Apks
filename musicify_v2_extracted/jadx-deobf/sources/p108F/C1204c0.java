package p108F;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p129G.C1476a;

/* JADX INFO: renamed from: F.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1204c0<E> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f3605a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ int[] f3606b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f3607c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f3608d;

    public C1204c0() {
        this(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m2101a(int i10, E e10) {
        int i11 = this.f3608d;
        if (i11 != 0 && i10 <= this.f3606b[i11 - 1]) {
            m2106g(i10, e10);
            return;
        }
        if (this.f3605a && i11 >= this.f3606b.length) {
            C1206d0.m2109a(this);
        }
        int i12 = this.f3608d;
        if (i12 >= this.f3606b.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f3606b, i16);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f3606b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3607c, i16);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            this.f3607c = objArrCopyOf;
        }
        this.f3606b[i12] = i10;
        this.f3607c[i12] = e10;
        this.f3608d = i12 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1204c0<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C19981l.m26523e(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C1204c0<E> c1204c0 = (C1204c0) objClone;
        c1204c0.f3606b = (int[]) this.f3606b.clone();
        c1204c0.f3607c = (Object[]) this.f3607c.clone();
        return c1204c0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2103c(int i10) {
        if (this.f3605a) {
            C1206d0.m2109a(this);
        }
        return C1476a.m2526a(this.f3608d, i10, this.f3606b) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public final E m2104e(int i10) {
        E e10;
        int iM2526a = C1476a.m2526a(this.f3608d, i10, this.f3606b);
        if (iM2526a < 0 || (e10 = (E) this.f3607c[iM2526a]) == C1206d0.f3620a) {
            return null;
        }
        return e10;
    }

    /* JADX INFO: renamed from: f */
    public final int m2105f(int i10) {
        if (this.f3605a) {
            C1206d0.m2109a(this);
        }
        return this.f3606b[i10];
    }

    /* JADX INFO: renamed from: g */
    public final void m2106g(int i10, E e10) {
        int iM2526a = C1476a.m2526a(this.f3608d, i10, this.f3606b);
        if (iM2526a >= 0) {
            this.f3607c[iM2526a] = e10;
            return;
        }
        int i11 = ~iM2526a;
        int i12 = this.f3608d;
        if (i11 < i12) {
            Object[] objArr = this.f3607c;
            if (objArr[i11] == C1206d0.f3620a) {
                this.f3606b[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (this.f3605a && i12 >= this.f3606b.length) {
            C1206d0.m2109a(this);
            i11 = ~C1476a.m2526a(this.f3608d, i10, this.f3606b);
        }
        int i13 = this.f3608d;
        if (i13 >= this.f3606b.length) {
            int i14 = (i13 + 1) * 4;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f3606b, i17);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f3606b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3607c, i17);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            this.f3607c = objArrCopyOf;
        }
        int i18 = this.f3608d;
        if (i18 - i11 != 0) {
            int[] iArr = this.f3606b;
            int i19 = i11 + 1;
            C20236f0.m26724f(i19, i11, i18, iArr, iArr);
            Object[] objArr2 = this.f3607c;
            C20236f0.m26725g(i19, i11, this.f3608d, objArr2, objArr2);
        }
        this.f3606b[i11] = i10;
        this.f3607c[i11] = e10;
        this.f3608d++;
    }

    /* JADX INFO: renamed from: h */
    public final int m2107h() {
        if (this.f3605a) {
            C1206d0.m2109a(this);
        }
        return this.f3608d;
    }

    /* JADX INFO: renamed from: i */
    public final E m2108i(int i10) {
        if (this.f3605a) {
            C1206d0.m2109a(this);
        }
        Object[] objArr = this.f3607c;
        if (i10 < objArr.length) {
            return (E) objArr[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (m2107h() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3608d * 28);
        sb2.append('{');
        int i10 = this.f3608d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m2105f(i11));
            sb2.append('=');
            E eM2108i = m2108i(i11);
            if (eM2108i != this) {
                sb2.append(eM2108i);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    public C1204c0(int i10) {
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
        this.f3606b = new int[i14];
        this.f3607c = new Object[i14];
    }
}
