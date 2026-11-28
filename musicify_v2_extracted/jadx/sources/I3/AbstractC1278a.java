package I3;

import android.util.Pair;

/* JADX INFO: renamed from: I3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1278a extends p509z3.M {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f7012g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final R3.L f7014f;

    public AbstractC1278a(R3.L l) {
        this.f7014f = l;
        this.f7013e = l.getLength();
    }

    @Override // p509z3.M
    public final int a(boolean z10) {
        if (this.f7013e != 0) {
            int firstIndex = z10 ? this.f7014f.getFirstIndex() : 0;
            do {
                v0 v0Var = (v0) this;
                p509z3.M[] mArr = v0Var.l;
                if (!mArr[firstIndex].p()) {
                    return mArr[firstIndex].a(z10) + v0Var.f7171k[firstIndex];
                }
                firstIndex = q(firstIndex, z10);
            } while (firstIndex != -1);
        }
        return -1;
    }

    @Override // p509z3.M
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            v0 v0Var = (v0) this;
            Integer num = v0Var.f7173n.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = v0Var.l[iIntValue].b(obj3)) != -1) {
                return v0Var.f7170j[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // p509z3.M
    public final int c(boolean z10) {
        int i10 = this.f7013e;
        if (i10 != 0) {
            R3.L l = this.f7014f;
            int lastIndex = z10 ? l.getLastIndex() : i10 - 1;
            do {
                v0 v0Var = (v0) this;
                p509z3.M[] mArr = v0Var.l;
                if (!mArr[lastIndex].p()) {
                    return mArr[lastIndex].c(z10) + v0Var.f7171k[lastIndex];
                }
                if (z10) {
                    lastIndex = l.getPreviousIndex(lastIndex);
                } else {
                    lastIndex = lastIndex > 0 ? lastIndex - 1 : -1;
                }
            } while (lastIndex != -1);
        }
        return -1;
    }

    @Override // p509z3.M
    public final int e(int i10, int i11, boolean z10) {
        v0 v0Var = (v0) this;
        int[] iArr = v0Var.f7171k;
        int iE = C3.d0.e(iArr, i10 + 1, false, false);
        int i12 = iArr[iE];
        p509z3.M[] mArr = v0Var.l;
        int iE2 = mArr[iE].e(i10 - i12, i11 != 2 ? i11 : 0, z10);
        if (iE2 != -1) {
            return i12 + iE2;
        }
        int iQ = q(iE, z10);
        while (iQ != -1 && mArr[iQ].p()) {
            iQ = q(iQ, z10);
        }
        if (iQ != -1) {
            return mArr[iQ].a(z10) + iArr[iQ];
        }
        if (i11 == 2) {
            return a(z10);
        }
        return -1;
    }

    @Override // p509z3.M
    public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
        v0 v0Var = (v0) this;
        int[] iArr = v0Var.f7170j;
        int iE = C3.d0.e(iArr, i10 + 1, false, false);
        int i11 = v0Var.f7171k[iE];
        v0Var.l[iE].f(i10 - iArr[iE], bVar, z10);
        bVar.f86506c += i11;
        if (z10) {
            Object obj = v0Var.f7172m[iE];
            Object obj2 = bVar.f86505b;
            obj2.getClass();
            bVar.f86505b = Pair.create(obj, obj2);
        }
        return bVar;
    }

    @Override // p509z3.M
    public final z3.M.b g(Object obj, z3.M.b bVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        v0 v0Var = (v0) this;
        Integer num = v0Var.f7173n.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i10 = v0Var.f7171k[iIntValue];
        v0Var.l[iIntValue].g(obj3, bVar);
        bVar.f86506c += i10;
        bVar.f86505b = obj;
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0030, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0030, code lost:
    
        r1 = r1 - 1;
     */
    @Override // p509z3.M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int k(int r8, int r9, boolean r10) {
        /*
            r7 = this;
            r0 = r7
            I3.v0 r0 = (I3.v0) r0
            int r1 = r8 + 1
            int[] r2 = r0.f7171k
            r3 = 0
            int r1 = C3.d0.e(r2, r1, r3, r3)
            r4 = r2[r1]
            z3.M[] r0 = r0.l
            r5 = r0[r1]
            int r8 = r8 - r4
            r6 = 2
            if (r9 != r6) goto L17
            goto L18
        L17:
            r3 = r9
        L18:
            int r8 = r5.k(r8, r3, r10)
            r3 = -1
            if (r8 == r3) goto L21
            int r4 = r4 + r8
            return r4
        L21:
            R3.L r8 = r7.f7014f
            if (r10 == 0) goto L2a
            int r1 = r8.getPreviousIndex(r1)
            goto L30
        L2a:
            if (r1 <= 0) goto L2f
        L2c:
            int r1 = r1 + (-1)
            goto L30
        L2f:
            r1 = r3
        L30:
            if (r1 == r3) goto L44
            r4 = r0[r1]
            boolean r4 = r4.p()
            if (r4 == 0) goto L44
            if (r10 == 0) goto L41
            int r1 = r8.getPreviousIndex(r1)
            goto L30
        L41:
            if (r1 <= 0) goto L2f
            goto L2c
        L44:
            if (r1 == r3) goto L50
            r7 = r2[r1]
            r8 = r0[r1]
            int r8 = r8.c(r10)
            int r8 = r8 + r7
            return r8
        L50:
            if (r9 != r6) goto L57
            int r7 = r7.c(r10)
            return r7
        L57:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: I3.AbstractC1278a.k(int, int, boolean):int");
    }

    @Override // p509z3.M
    public final Object l(int i10) {
        v0 v0Var = (v0) this;
        int[] iArr = v0Var.f7170j;
        int iE = C3.d0.e(iArr, i10 + 1, false, false);
        return Pair.create(v0Var.f7172m[iE], v0Var.l[iE].l(i10 - iArr[iE]));
    }

    @Override // p509z3.M
    public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
        v0 v0Var = (v0) this;
        int[] iArr = v0Var.f7171k;
        int iE = C3.d0.e(iArr, i10 + 1, false, false);
        int i11 = iArr[iE];
        int i12 = v0Var.f7170j[iE];
        v0Var.l[iE].m(i10 - i11, dVar, j10);
        Object objCreate = v0Var.f7172m[iE];
        if (!z3.M.d.f86524r.equals(dVar.f86532a)) {
            objCreate = Pair.create(objCreate, dVar.f86532a);
        }
        dVar.f86532a = objCreate;
        dVar.f86545o += i12;
        dVar.f86546p += i12;
        return dVar;
    }

    public final int q(int i10, boolean z10) {
        if (z10) {
            return this.f7014f.getNextIndex(i10);
        }
        if (i10 < this.f7013e - 1) {
            return i10 + 1;
        }
        return -1;
    }
}
