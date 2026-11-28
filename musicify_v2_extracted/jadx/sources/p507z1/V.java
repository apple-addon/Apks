package p507z1;

import K1.i;
import K1.k;
import L0.a;
import U0.d;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.InterfaceC2557x;
import V0.e0;
import X0.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [V0.x] */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static void a(InterfaceC2557x interfaceC2557x, Q q2) throws Throwable {
        ?? r10;
        Throwable th2;
        ?? r11;
        InterfaceC2557x interfaceC2557x2;
        float alpha;
        boolean zD = q2.d();
        P p8 = q2.f86313a;
        boolean z10 = zD && p8.f86308f != 3;
        if (z10) {
            long j10 = q2.f86315c;
            r10 = 0;
            d dVarE = a.e(0L, (((long) Float.floatToRawIntBits((int) (j10 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L));
            interfaceC2557x.save();
            interfaceC2557x.r(dVarE);
        }
        L l = p8.f86304b.f86331a;
        i iVar = l.f86292m;
        k kVar = l.f86281a;
        if (iVar == null) {
            iVar = i.f9875b;
        }
        i iVar2 = iVar;
        e0 e0Var = l.f86293n;
        if (e0Var == null) {
            e0Var = e0.f23245d;
        }
        e0 e0Var2 = e0Var;
        f fVar = l.f86295p;
        if (fVar == null) {
            fVar = X0.i.f25382a;
        }
        f fVar2 = fVar;
        try {
            AbstractC2555v abstractC2555vD = kVar.d();
            k.a aVar = k.a.f9880a;
            C7030s c7030s = q2.f86314b;
            try {
                if (abstractC2555vD != null) {
                    if (kVar != aVar) {
                        try {
                            alpha = kVar.getAlpha();
                        } catch (Throwable th3) {
                            th2 = th3;
                            r11 = interfaceC2557x;
                            if (z10) {
                                throw th2;
                            }
                            r11.g();
                            throw th2;
                        }
                    } else {
                        alpha = 1.0f;
                    }
                    interfaceC2557x2 = interfaceC2557x;
                    C7030s.j(c7030s, interfaceC2557x2, abstractC2555vD, alpha, e0Var2, iVar2, fVar2);
                } else {
                    interfaceC2557x2 = interfaceC2557x;
                    C7030s.i(c7030s, interfaceC2557x2, kVar != aVar ? kVar.a() : C2558y.f23304b, e0Var2, iVar2, fVar2);
                }
                if (z10) {
                    interfaceC2557x2.g();
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                r11 = r10;
                if (z10) {
                    throw th2;
                }
                r11.g();
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            r10 = interfaceC2557x;
        }
    }
}
