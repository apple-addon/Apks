package p573c2;

import p439V1.C7022d;

/* JADX INFO: renamed from: c2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10117k {

    /* JADX INFO: renamed from: a */
    public static final boolean[] f37113a = new boolean[3];

    /* JADX INFO: renamed from: a */
    public static void m14577a(C10112f c10112f, C7022d c7022d, C10111e c10111e) {
        c10111e.f37022p = -1;
        c10111e.f37024q = -1;
        C10111e.b bVar = c10112f.f36987V[0];
        C10111e.b bVar2 = C10111e.b.WRAP_CONTENT;
        if (bVar != bVar2 && c10111e.f36987V[0] == C10111e.b.MATCH_PARENT) {
            C10110d c10110d = c10111e.f36976K;
            int i10 = c10110d.f36963g;
            int iM14551v = c10112f.m14551v();
            C10110d c10110d2 = c10111e.f36978M;
            int i11 = iM14551v - c10110d2.f36963g;
            c10110d.f36965i = c7022d.m9510k(c10110d);
            c10110d2.f36965i = c7022d.m9510k(c10110d2);
            c7022d.m9503d(c10110d.f36965i, i10);
            c7022d.m9503d(c10110d2.f36965i, i11);
            c10111e.f37022p = 2;
            c10111e.f36995b0 = i10;
            int i12 = i11 - i10;
            c10111e.f36989X = i12;
            int i13 = c10111e.f37001e0;
            if (i12 < i13) {
                c10111e.f36989X = i13;
            }
        }
        if (c10112f.f36987V[1] == bVar2 || c10111e.f36987V[1] != C10111e.b.MATCH_PARENT) {
            return;
        }
        C10110d c10110d3 = c10111e.f36977L;
        int i14 = c10110d3.f36963g;
        int iM14547p = c10112f.m14547p();
        C10110d c10110d4 = c10111e.f36979N;
        int i15 = iM14547p - c10110d4.f36963g;
        c10110d3.f36965i = c7022d.m9510k(c10110d3);
        c10110d4.f36965i = c7022d.m9510k(c10110d4);
        c7022d.m9503d(c10110d3.f36965i, i14);
        c7022d.m9503d(c10110d4.f36965i, i15);
        if (c10111e.f36999d0 > 0 || c10111e.f37011j0 == 8) {
            C10110d c10110d5 = c10111e.f36980O;
            c10110d5.f36965i = c7022d.m9510k(c10110d5);
            c7022d.m9503d(c10110d5.f36965i, c10111e.f36999d0 + i14);
        }
        c10111e.f37024q = 2;
        c10111e.f36997c0 = i14;
        int i16 = i15 - i14;
        c10111e.f36990Y = i16;
        int i17 = c10111e.f37003f0;
        if (i16 < i17) {
            c10111e.f36990Y = i17;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m14578b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
