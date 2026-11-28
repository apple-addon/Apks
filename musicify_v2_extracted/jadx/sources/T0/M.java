package T0;

import java.util.Comparator;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements Comparator<J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f20699a = new M();

    @Override // java.util.Comparator
    public final int compare(J j10, J j11) {
        J j12 = j10;
        J j13 = j11;
        int i10 = 0;
        if (L.d(j12) && L.d(j13)) {
            p291o1.E eG = C5571k.g(j12);
            p291o1.E eG2 = C5571k.g(j13);
            if (!kotlin.jvm.internal.l.c(eG, eG2)) {
                Object[] objArr = new p291o1.E[16];
                int i11 = 0;
                while (eG != null) {
                    int i12 = i11 + 1;
                    if (objArr.length < i12) {
                        int length = objArr.length;
                        Object[] objArr2 = new Object[Math.max(i12, length * 2)];
                        System.arraycopy(objArr, 0, objArr2, 0, length);
                        objArr = objArr2;
                    }
                    if (i11 != 0) {
                        System.arraycopy(objArr, 0, objArr, 0 + 1, i11 + 0);
                    }
                    objArr[0] = eG;
                    i11++;
                    eG = eG.H();
                }
                Object[] objArr3 = new p291o1.E[16];
                int i13 = 0;
                while (eG2 != null) {
                    int i14 = i13 + 1;
                    if (objArr3.length < i14) {
                        int length2 = objArr3.length;
                        Object[] objArr4 = new Object[Math.max(i14, length2 * 2)];
                        System.arraycopy(objArr3, 0, objArr4, 0, length2);
                        objArr3 = objArr4;
                    }
                    if (i13 != 0) {
                        System.arraycopy(objArr3, 0, objArr3, 0 + 1, i13 + 0);
                    }
                    objArr3[0] = eG2;
                    i13++;
                    eG2 = eG2.H();
                }
                int iMin = Math.min(i11 - 1, i13 - 1);
                if (iMin >= 0) {
                    while (kotlin.jvm.internal.l.c(objArr[i10], objArr3[i10])) {
                        if (i10 != iMin) {
                            i10++;
                        }
                    }
                    return kotlin.jvm.internal.l.h(((p291o1.E) objArr[i10]).I(), ((p291o1.E) objArr3[i10]).I());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (L.d(j12)) {
                return -1;
            }
            if (L.d(j13)) {
                return 1;
            }
        }
        return 0;
    }
}
