package p984z0;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z0.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25606n1 {
    /* JADX INFO: renamed from: a */
    public static final int m31837a(int i10, int[] iArr) {
        return iArr[(i10 * 5) + 3];
    }

    /* JADX INFO: renamed from: b */
    public static final int m31838b(ArrayList arrayList, int i10, int i11) {
        int iM31841e = m31841e(arrayList, i10, i11);
        return iM31841e >= 0 ? iM31841e : -(iM31841e + 1);
    }

    /* JADX INFO: renamed from: c */
    public static final int m31839c(int i10, int[] iArr) {
        int i11 = i10 * 5;
        return Integer.bitCount(iArr[i11 + 1] >> 28) + iArr[i11 + 4];
    }

    /* JADX INFO: renamed from: d */
    public static final void m31840d(int i10, int i11, int[] iArr) {
        if (i11 >= 0) {
        }
        int i12 = (i10 * 5) + 1;
        iArr[i12] = i11 | (iArr[i12] & (-67108864));
    }

    /* JADX INFO: renamed from: e */
    public static final int m31841e(ArrayList<C25565a> arrayList, int i10, int i11) {
        int size = arrayList.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            int i14 = arrayList.get(i13).f87904a;
            if (i14 < 0) {
                i14 += i11;
            }
            int iM26526h = C19981l.m26526h(i14, i10);
            if (iM26526h < 0) {
                i12 = i13 + 1;
            } else {
                if (iM26526h <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX INFO: renamed from: f */
    public static final void m31842f() {
        throw new ConcurrentModificationException();
    }
}
