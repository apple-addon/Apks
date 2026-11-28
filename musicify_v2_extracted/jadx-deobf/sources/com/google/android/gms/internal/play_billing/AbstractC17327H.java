package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p067D1.C0748c;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17327H extends AbstractC17520z implements Set {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f55402c = 0;

    /* JADX INFO: renamed from: b */
    public transient AbstractC17311D f55403b;

    /* JADX INFO: renamed from: s */
    public static int m21820s(int i10) {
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

    /* JADX INFO: renamed from: y */
    public static AbstractC17327H m21821y(int i10, Object... objArr) {
        if (i10 == 0) {
            return C17359P.f55447k;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C17363Q(obj);
        }
        int iM21820s = m21820s(i10);
        Object[] objArr2 = new Object[iM21820s];
        int i11 = iM21820s - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException(C1357c.m2282a(i14, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iM1384y = C0748c.m1384y(iHashCode);
            while (true) {
                int i15 = iM1384y & i11;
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
                iM1384y++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C17363Q(obj4);
        }
        if (m21820s(i13) < iM21820s / 2) {
            return m21821y(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C17359P(i12, i11, i13, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC17327H) && (this instanceof C17359P)) {
            AbstractC17327H abstractC17327H = (AbstractC17327H) obj;
            abstractC17327H.getClass();
            if ((abstractC17327H instanceof C17359P) && hashCode() != obj.hashCode()) {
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: g */
    public AbstractC17311D mo21804g() {
        AbstractC17311D abstractC17311D = this.f55403b;
        if (abstractC17311D != null) {
            return abstractC17311D;
        }
        AbstractC17311D abstractC17311DMo21822u = mo21822u();
        this.f55403b = abstractC17311DMo21822u;
        return abstractC17311DMo21822u;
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    /* JADX INFO: renamed from: u */
    public AbstractC17311D mo21822u() {
        Object[] array = toArray(AbstractC17520z.f55627a);
        C17299A c17299a = AbstractC17311D.f55388b;
        return AbstractC17311D.m21800u(array.length, array);
    }
}
