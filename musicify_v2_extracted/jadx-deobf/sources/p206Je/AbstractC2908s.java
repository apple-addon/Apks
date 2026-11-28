package p206Je;

import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p118F9.C1357c;

/* JADX INFO: renamed from: Je.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2908s extends AbstractC2903n implements Set {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f9478c = 0;

    /* JADX INFO: renamed from: b */
    public transient AbstractC2907r f9479b;

    /* JADX INFO: renamed from: q */
    public static AbstractC2908s m4744q(int i10, Object... objArr) {
        if (i10 == 0) {
            return C2911v.f9486k;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C2912w(obj);
        }
        int iM4745r = m4745r(i10);
        Object[] objArr2 = new Object[iM4745r];
        int i11 = iM4745r - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException(C1357c.m2282a(i14, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) iHashCode) * (-862048943)), 15)) * 461845907);
            while (true) {
                int i15 = iRotateLeft & i11;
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
                iRotateLeft++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C2912w(obj4);
        }
        if (m4745r(i13) < iM4745r / 2) {
            return m4744q(i13, objArr);
        }
        if (i13 <= 0) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C2911v(i12, i11, i13, objArr, objArr2);
    }

    /* JADX INFO: renamed from: r */
    public static int m4745r(int i10) {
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

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC2908s) && (this instanceof C2911v)) {
            AbstractC2908s abstractC2908s = (AbstractC2908s) obj;
            abstractC2908s.getClass();
            if ((abstractC2908s instanceof C2911v) && hashCode() != obj.hashCode()) {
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
}
