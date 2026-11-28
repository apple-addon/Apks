package p985z1;

import p214K1.C3074f;
import p214K1.C3081m;
import p214K1.C3082n;
import p295O1.C4302p;
import p295O1.C4304r;

/* JADX INFO: renamed from: z1.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25695z {

    /* JADX INFO: renamed from: a */
    public static final long f88347a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f88348b = 0;

    static {
        C4304r[] c4304rArr = C4302p.f14591b;
        f88347a = C4302p.f14592c;
    }

    /* JADX INFO: renamed from: a */
    public static final C25694y m32053a(C25694y c25694y, int i10, int i11, long j10, C3081m c3081m, C25644B c25644b, C3074f c3074f, int i12, int i13, C3082n c3082n) {
        long j11;
        int i14 = i10;
        int i15 = i11;
        long j12 = j10;
        C3081m c3081m2 = c3081m;
        C25644B c25644b2 = c25644b;
        C3074f c3074f2 = c3074f;
        int i16 = i12;
        int i17 = i13;
        C3082n c3082n2 = c3082n;
        if (i14 == 0 || i14 == c25694y.f88338a) {
            C4304r[] c4304rArr = C4302p.f14591b;
            if ((j12 & 1095216660480L) == 0) {
                j11 = 0;
            } else {
                j11 = 0;
                if (C4302p.m6498a(j12, c25694y.f88340c)) {
                }
            }
            if ((c3081m2 == null || c3081m2.equals(c25694y.f88341d)) && ((i15 == 0 || i15 == c25694y.f88339b) && ((c25644b2 == null || c25644b2.equals(c25694y.f88342e)) && ((c3074f2 == null || c3074f2.equals(c25694y.f88343f)) && ((i16 == 0 || i16 == c25694y.f88344g) && ((i17 == 0 || i17 == c25694y.f88345h) && (c3082n2 == null || c3082n2.equals(c25694y.f88346i)))))))) {
                return c25694y;
            }
        } else {
            j11 = 0;
        }
        C4304r[] c4304rArr2 = C4302p.f14591b;
        if ((j12 & 1095216660480L) == j11) {
            j12 = c25694y.f88340c;
        }
        if (c3081m2 == null) {
            c3081m2 = c25694y.f88341d;
        }
        if (i14 == 0) {
            i14 = c25694y.f88338a;
        }
        if (i15 == 0) {
            i15 = c25694y.f88339b;
        }
        C25644B c25644b3 = c25694y.f88342e;
        if (c25644b3 != null && c25644b2 == null) {
            c25644b2 = c25644b3;
        }
        if (c3074f2 == null) {
            c3074f2 = c25694y.f88343f;
        }
        if (i16 == 0) {
            i16 = c25694y.f88344g;
        }
        if (i17 == 0) {
            i17 = c25694y.f88345h;
        }
        if (c3082n2 == null) {
            c3082n2 = c25694y.f88346i;
        }
        return new C25694y(i14, i15, j12, c3081m2, c25644b2, c3074f2, i16, i17, c3082n2);
    }
}
