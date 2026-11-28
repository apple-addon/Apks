package I3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends AbstractC1278a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f7170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f7171k;
    public final p509z3.M[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object[] f7172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap<Object, Integer> f7173n;

    public v0(p509z3.M[] mArr, Object[] objArr, R3.L l) {
        super(l);
        int length = mArr.length;
        this.l = mArr;
        this.f7170j = new int[length];
        this.f7171k = new int[length];
        this.f7172m = objArr;
        this.f7173n = new HashMap<>();
        int length2 = mArr.length;
        int i10 = 0;
        int iO = 0;
        int iH = 0;
        int i11 = 0;
        while (i10 < length2) {
            p509z3.M m10 = mArr[i10];
            this.l[i11] = m10;
            this.f7171k[i11] = iO;
            this.f7170j[i11] = iH;
            iO += m10.o();
            iH += this.l[i11].h();
            this.f7173n.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f7168h = iO;
        this.f7169i = iH;
    }

    @Override // p509z3.M
    public final int h() {
        return this.f7169i;
    }

    @Override // p509z3.M
    public final int o() {
        return this.f7168h;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v0(ArrayList arrayList, R3.L l) {
        p509z3.M[] mArr = new p509z3.M[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            mArr[i11] = ((g0) it.next()).a();
            i11++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i10] = ((g0) it2.next()).getUid();
            i10++;
        }
        this(mArr, objArr, l);
    }
}
