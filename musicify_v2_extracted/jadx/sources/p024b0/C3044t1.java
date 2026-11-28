package p024b0;

import E1.B;
import E1.L;
import E1.X;
import L0.a;
import U0.d;
import kotlin.jvm.internal.l;
import p252m1.A;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: b0.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3044t1 {
    public static void a(L l, C3018k1 c3018k1, Q q2, A a10, X x10, boolean z10, B b10) {
        d dVar;
        if (z10) {
            int iB = b10.b(W.f(l.f3072b));
            String str = C3047u1.f34695a;
            if (iB < q2.f86313a.f86303a.f86347b.length()) {
                dVar = q2.b(iB);
            } else if (iB != 0) {
                dVar = q2.b(iB - 1);
            } else {
                dVar = new d(0.0f, 0.0f, 1.0f, (int) (C3047u1.a(c3018k1.f34567b, c3018k1.f34572g, c3018k1.f34573h, C3047u1.f34695a, 1) & 4294967295L));
            }
            float f10 = dVar.f21745a;
            long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
            float f11 = dVar.f21746b;
            long jI = a10.I((jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
            d dVarE = a.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jI & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (((long) Float.floatToRawIntBits(dVar.f21747c - f10)) << 32) | (((long) Float.floatToRawIntBits(dVar.f21748d - f11)) & 4294967295L));
            if (l.c(x10.f3102a.f3076b.get(), x10)) {
                x10.f3103b.h(dVarE);
            }
        }
    }
}
