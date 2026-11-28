package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f4985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4986c;
    }

    public static int a(C3.I i10, int i11, int i12, int i13) {
        F3.m.n(Math.max(Math.max(i11, i12), i13) <= 31);
        int i14 = (1 << i11) - 1;
        int i15 = (1 << i12) - 1;
        Wf.b.a(Wf.b.a(i14, i15), 1 << i13);
        if (i10.b() < i11) {
            return -1;
        }
        int iG = i10.g(i11);
        if (iG == i14) {
            if (i10.b() < i12) {
                return -1;
            }
            int iG2 = i10.g(i12);
            iG += iG2;
            if (iG2 == i15) {
                if (i10.b() < i13) {
                    return -1;
                }
                return i10.g(i13) + iG;
            }
        }
        return iG;
    }

    public static void b(C3.I i10) {
        i10.o(3);
        i10.o(8);
        boolean zF = i10.f();
        boolean zF2 = i10.f();
        if (zF) {
            i10.o(5);
        }
        if (zF2) {
            i10.o(6);
        }
    }

    public static void c(C3.I i10) {
        int iG;
        int iG2 = i10.g(2);
        if (iG2 == 0) {
            i10.o(6);
            return;
        }
        int iA = a(i10, 5, 8, 16) + 1;
        if (iG2 == 1) {
            i10.o(iA * 7);
            return;
        }
        if (iG2 == 2) {
            boolean zF = i10.f();
            int i11 = zF ? 1 : 5;
            int i12 = zF ? 7 : 5;
            int i13 = zF ? 8 : 6;
            int i14 = 0;
            while (i14 < iA) {
                if (i10.f()) {
                    i10.o(7);
                    iG = 0;
                } else {
                    if (i10.g(2) == 3 && i10.g(i12) * i11 != 0) {
                        i10.n();
                    }
                    iG = i10.g(i13) * i11;
                    if (iG != 0 && iG != 180) {
                        i10.n();
                    }
                    i10.n();
                }
                if (iG != 0 && iG != 180 && i10.f()) {
                    i14++;
                }
                i14++;
            }
        }
    }
}
