package p283ne;

import android.content.Context;
import android.util.SparseIntArray;
import p206je.C5158e;
import p227ke.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f65897a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5158e f65898b;

    public A(C5158e c5158e) {
        C5538m.h(c5158e);
        this.f65898b = c5158e;
    }

    public final int a(Context context, a.f fVar) {
        int i10;
        C5538m.h(context);
        C5538m.h(fVar);
        int iB = 0;
        if (!fVar.e()) {
            return 0;
        }
        int iM = fVar.m();
        SparseIntArray sparseIntArray = this.f65897a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(iM, -1);
        }
        if (i10 != -1) {
            return i10;
        }
        SparseIntArray sparseIntArray2 = this.f65897a;
        synchronized (sparseIntArray2) {
            int i11 = 0;
            while (true) {
                try {
                    if (i11 >= sparseIntArray2.size()) {
                        iB = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i11);
                    if (iKeyAt > iM && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (iB == -1) {
                iB = this.f65898b.b(context, iM);
            }
            sparseIntArray2.put(iM, iB);
        }
        return iB;
    }
}
