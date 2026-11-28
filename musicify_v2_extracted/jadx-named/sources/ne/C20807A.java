package ne;

import android.content.Context;
import android.util.SparseIntArray;
import je.C19515e;
import ke.C19920a;

/* JADX INFO: renamed from: ne.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20807A {

    /* JADX INFO: renamed from: a */
    public final SparseIntArray f67553a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    public final C19515e f67554b;

    public C20807A(C19515e c19515e) {
        C20856m.m27427h(c19515e);
        this.f67554b = c19515e;
    }

    /* JADX INFO: renamed from: a */
    public final int m27385a(Context context, C19920a.f fVar) {
        int i10;
        C20856m.m27427h(context);
        C20856m.m27427h(fVar);
        int iM25890b = 0;
        if (!fVar.mo26393e()) {
            return 0;
        }
        int iMo1504m = fVar.mo1504m();
        SparseIntArray sparseIntArray = this.f67553a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(iMo1504m, -1);
        }
        if (i10 != -1) {
            return i10;
        }
        SparseIntArray sparseIntArray2 = this.f67553a;
        synchronized (sparseIntArray2) {
            int i11 = 0;
            while (true) {
                try {
                    if (i11 >= sparseIntArray2.size()) {
                        iM25890b = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i11);
                    if (iKeyAt > iMo1504m && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (iM25890b == -1) {
                iM25890b = this.f67554b.m25890b(context, iMo1504m);
            }
            sparseIntArray2.put(iMo1504m, iM25890b);
        }
        return iM25890b;
    }
}
