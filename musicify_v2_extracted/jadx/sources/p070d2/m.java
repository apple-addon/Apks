package p070d2;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f56549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<p> f56550b;

    public static long a(f fVar, long j10) {
        p pVar = fVar.f56537d;
        if (pVar instanceof k) {
            return j10;
        }
        ArrayList arrayList = fVar.f56544k;
        int size = arrayList.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f56537d != pVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f56539f) + j10));
                }
            }
        }
        if (fVar != pVar.f56567i) {
            return jMin;
        }
        long j11 = pVar.j();
        f fVar3 = pVar.f56566h;
        long j12 = j10 - j11;
        return Math.min(Math.min(jMin, a(fVar3, j12)), j12 - ((long) fVar3.f56539f));
    }

    public static long b(f fVar, long j10) {
        p pVar = fVar.f56537d;
        if (pVar instanceof k) {
            return j10;
        }
        ArrayList arrayList = fVar.f56544k;
        int size = arrayList.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f56537d != pVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f56539f) + j10));
                }
            }
        }
        if (fVar != pVar.f56566h) {
            return jMax;
        }
        long j11 = pVar.j();
        f fVar3 = pVar.f56567i;
        long j12 = j10 + j11;
        return Math.max(Math.max(jMax, b(fVar3, j12)), j12 - ((long) fVar3.f56539f));
    }
}
