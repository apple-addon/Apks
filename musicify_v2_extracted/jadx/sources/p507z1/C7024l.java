package p507z1;

import Ei.N;
import L0.a;
import O1.c;
import O1.n;
import U0.f;
import V0.U;
import V0.f0;

/* JADX INFO: renamed from: z1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7024l implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C7024l f86380a = new C7024l();

    @Override // V0.f0
    public final U a(long j10, n nVar, c cVar) {
        float fC = f.c(j10) / 2.0f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L);
        return new U.c(N.a(a.e(0L, j10), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits));
    }
}
