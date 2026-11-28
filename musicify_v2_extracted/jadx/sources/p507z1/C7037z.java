package p507z1;

import K1.f;
import K1.m;
import K1.n;
import O1.p;
import O1.r;

/* JADX INFO: renamed from: z1.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7037z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f86429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f86430b = 0;

    static {
        r[] rVarArr = p.f14408b;
        f86429a = p.f14409c;
    }

    public static final C7036y a(C7036y c7036y, int i10, int i11, long j10, m mVar, B b10, f fVar, int i12, int i13, n nVar) {
        long j11;
        int i14 = i10;
        int i15 = i11;
        long j12 = j10;
        m mVar2 = mVar;
        B b11 = b10;
        f fVar2 = fVar;
        int i16 = i12;
        int i17 = i13;
        n nVar2 = nVar;
        if (i14 == 0 || i14 == c7036y.f86420a) {
            r[] rVarArr = p.f14408b;
            if ((j12 & 1095216660480L) == 0) {
                j11 = 0;
            } else {
                j11 = 0;
                if (p.a(j12, c7036y.f86422c)) {
                }
            }
            if ((mVar2 == null || mVar2.equals(c7036y.f86423d)) && ((i15 == 0 || i15 == c7036y.f86421b) && ((b11 == null || b11.equals(c7036y.f86424e)) && ((fVar2 == null || fVar2.equals(c7036y.f86425f)) && ((i16 == 0 || i16 == c7036y.f86426g) && ((i17 == 0 || i17 == c7036y.f86427h) && (nVar2 == null || nVar2.equals(c7036y.f86428i)))))))) {
                return c7036y;
            }
        } else {
            j11 = 0;
        }
        r[] rVarArr2 = p.f14408b;
        if ((j12 & 1095216660480L) == j11) {
            j12 = c7036y.f86422c;
        }
        if (mVar2 == null) {
            mVar2 = c7036y.f86423d;
        }
        if (i14 == 0) {
            i14 = c7036y.f86420a;
        }
        if (i15 == 0) {
            i15 = c7036y.f86421b;
        }
        B b12 = c7036y.f86424e;
        if (b12 != null && b11 == null) {
            b11 = b12;
        }
        if (fVar2 == null) {
            fVar2 = c7036y.f86425f;
        }
        if (i16 == 0) {
            i16 = c7036y.f86426g;
        }
        if (i17 == 0) {
            i17 = c7036y.f86427h;
        }
        if (nVar2 == null) {
            nVar2 = c7036y.f86428i;
        }
        return new C7036y(i14, i15, j12, mVar2, b11, fVar2, i16, i17, nVar2);
    }
}
