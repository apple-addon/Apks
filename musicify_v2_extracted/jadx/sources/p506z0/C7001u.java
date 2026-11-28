package p506z0;

import O1.f;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7001u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6997s f86184a = new C6997s();

    public static final void a(ArrayList arrayList, int i10, int i11) {
        int iC = c(i10, arrayList);
        if (iC < 0) {
            iC = -(iC + 1);
        }
        while (iC < arrayList.size() && ((C6957b0) arrayList.get(iC)).f86000b < i11) {
        }
    }

    public static final void b(k1 k1Var, ArrayList arrayList, int i10) {
        if (k1Var.l(i10)) {
            arrayList.add(k1Var.n(i10));
            return;
        }
        int[] iArr = k1Var.f86050b;
        int i11 = iArr[(i10 * 5) + 3] + i10;
        for (int i12 = i10 + 1; i12 < i11; i12 += iArr[(i12 * 5) + 3]) {
            b(k1Var, arrayList, i12);
        }
    }

    public static final int c(int i10, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iH = l.h(((C6957b0) arrayList.get(i12)).f86000b, i10);
            if (iH < 0) {
                i11 = i12 + 1;
            } else {
                if (iH <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final Object d(Object obj, f fVar, f fVar2) {
        C6963d0 c6963d0 = obj instanceof C6963d0 ? (C6963d0) obj : null;
        if (c6963d0 == null) {
            return null;
        }
        Comparable comparable = c6963d0.f86005a;
        boolean zEquals = comparable.equals(fVar);
        Object obj2 = c6963d0.f86006b;
        if (zEquals && l.c(obj2, fVar2)) {
            return obj;
        }
        Object objD = d(comparable, fVar, fVar2);
        return objD == null ? d(obj2, fVar, fVar2) : objD;
    }

    public static final void e(o1 o1Var, int i10, Object obj) {
        int iH = o1Var.h(i10);
        Object[] objArr = o1Var.f86089c;
        Object obj2 = objArr[iH];
        objArr[iH] = InterfaceC6988n.a.f86081a;
        if (obj == obj2) {
            return;
        }
        C7003v.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }
}
