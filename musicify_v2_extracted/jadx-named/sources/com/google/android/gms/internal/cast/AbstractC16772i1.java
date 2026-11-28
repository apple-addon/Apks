package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16772i1 extends AbstractC16718c1 implements Set {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f54600c = 0;

    /* JADX INFO: renamed from: b */
    public transient AbstractC16745f1 f54601b;

    /* JADX INFO: renamed from: q */
    public static int m20568q(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return C16311C.BUFFER_FLAG_ENCRYPTED;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC16772i1 m20569r(int i10, Object... objArr) {
        if (i10 == 0) {
            return C16862s1.f54719k;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C16871t1(obj);
        }
        int iM20568q = m20568q(i10);
        Object[] objArr2 = new Object[iM20568q];
        int i11 = iM20568q - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            C16799l1.m20595a(i14, obj2);
            int iHashCode = obj2.hashCode();
            int iM20378a = C16518D2.m20378a(iHashCode);
            while (true) {
                int i15 = iM20378a & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM20378a++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C16871t1(obj4);
        }
        if (m20568q(i13) < iM20568q / 2) {
            return m20569r(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C16862s1(i12, i11, i13, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC16772i1) && (this instanceof C16862s1)) {
            AbstractC16772i1 abstractC16772i1 = (AbstractC16772i1) obj;
            abstractC16772i1.getClass();
            if ((abstractC16772i1 instanceof C16862s1) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC16880u1 iterator();
}
