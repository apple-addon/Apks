package p398T0;

import java.util.Comparator;
import kotlin.jvm.internal.C19981l;
import p786o1.C20956E;
import p786o1.C21008k;

/* JADX INFO: renamed from: T0.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6231M implements Comparator<C6228J> {

    /* JADX INFO: renamed from: a */
    public static final C6231M f20961a = new C6231M();

    @Override // java.util.Comparator
    public final int compare(C6228J c6228j, C6228J c6228j2) {
        C6228J c6228j3 = c6228j;
        C6228J c6228j4 = c6228j2;
        int i10 = 0;
        if (C6230L.m8525d(c6228j3) && C6230L.m8525d(c6228j4)) {
            C20956E c20956eM27770g = C21008k.m27770g(c6228j3);
            C20956E c20956eM27770g2 = C21008k.m27770g(c6228j4);
            if (!C19981l.m26521c(c20956eM27770g, c20956eM27770g2)) {
                Object[] objArr = new C20956E[16];
                int i11 = 0;
                while (c20956eM27770g != null) {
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
                    objArr[0] = c20956eM27770g;
                    i11++;
                    c20956eM27770g = c20956eM27770g.m27563H();
                }
                Object[] objArr3 = new C20956E[16];
                int i13 = 0;
                while (c20956eM27770g2 != null) {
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
                    objArr3[0] = c20956eM27770g2;
                    i13++;
                    c20956eM27770g2 = c20956eM27770g2.m27563H();
                }
                int iMin = Math.min(i11 - 1, i13 - 1);
                if (iMin >= 0) {
                    while (C19981l.m26521c(objArr[i10], objArr3[i10])) {
                        if (i10 != iMin) {
                            i10++;
                        }
                    }
                    return C19981l.m26526h(((C20956E) objArr[i10]).m27564I(), ((C20956E) objArr3[i10]).m27564I());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (C6230L.m8525d(c6228j3)) {
                return -1;
            }
            if (C6230L.m8525d(c6228j4)) {
                return 1;
            }
        }
        return 0;
    }
}
