package p048c2;

import V1.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f36545a = new boolean[3];

    public static void a(f fVar, d dVar, e eVar) {
        eVar.f36456p = -1;
        eVar.f36458q = -1;
        e.b bVar = fVar.f36422V[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f36422V[0] == e.b.MATCH_PARENT) {
            d dVar2 = eVar.f36411K;
            int i10 = dVar2.f36398g;
            int iV = fVar.v();
            d dVar3 = eVar.f36413M;
            int i11 = iV - dVar3.f36398g;
            dVar2.f36400i = dVar.k(dVar2);
            dVar3.f36400i = dVar.k(dVar3);
            dVar.d(dVar2.f36400i, i10);
            dVar.d(dVar3.f36400i, i11);
            eVar.f36456p = 2;
            eVar.f36430b0 = i10;
            int i12 = i11 - i10;
            eVar.f36424X = i12;
            int i13 = eVar.f36436e0;
            if (i12 < i13) {
                eVar.f36424X = i13;
            }
        }
        if (fVar.f36422V[1] == bVar2 || eVar.f36422V[1] != e.b.MATCH_PARENT) {
            return;
        }
        d dVar4 = eVar.f36412L;
        int i14 = dVar4.f36398g;
        int iP = fVar.p();
        d dVar5 = eVar.f36414N;
        int i15 = iP - dVar5.f36398g;
        dVar4.f36400i = dVar.k(dVar4);
        dVar5.f36400i = dVar.k(dVar5);
        dVar.d(dVar4.f36400i, i14);
        dVar.d(dVar5.f36400i, i15);
        if (eVar.f36434d0 > 0 || eVar.f36446j0 == 8) {
            d dVar6 = eVar.f36415O;
            dVar6.f36400i = dVar.k(dVar6);
            dVar.d(dVar6.f36400i, eVar.f36434d0 + i14);
        }
        eVar.f36458q = 2;
        eVar.f36432c0 = i14;
        int i16 = i15 - i14;
        eVar.f36425Y = i16;
        int i17 = eVar.f36438f0;
        if (i16 < i17) {
            eVar.f36425Y = i17;
        }
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
