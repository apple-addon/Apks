package p985z1;

import p214K1.C3077i;
import p214K1.InterfaceC3079k;
import p234L0.C3408a;
import p419U0.C6544d;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.C7017y;
import p438V0.InterfaceC7016x;
import p478X0.AbstractC7569f;
import p478X0.C7572i;

/* JADX INFO: renamed from: z1.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25663V {
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [V0.x] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: a */
    public static void m31984a(InterfaceC7016x interfaceC7016x, C25659Q c25659q) throws Throwable {
        ?? r10;
        Throwable th2;
        ?? r11;
        InterfaceC7016x interfaceC7016x2;
        float alpha;
        boolean zM31973d = c25659q.m31973d();
        C25658P c25658p = c25659q.f88231a;
        boolean z10 = zM31973d && c25658p.f88226f != 3;
        if (z10) {
            long j10 = c25659q.f88233c;
            r10 = 0;
            C6544d c6544dM5300e = C3408a.m5300e(0L, (((long) Float.floatToRawIntBits((int) (j10 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L));
            interfaceC7016x.save();
            interfaceC7016x.m9466r(c6544dM5300e);
        }
        C25654L c25654l = c25658p.f88222b.f88249a;
        C3077i c3077i = c25654l.f88210m;
        InterfaceC3079k interfaceC3079k = c25654l.f88198a;
        if (c3077i == null) {
            c3077i = C3077i.f9987b;
        }
        C3077i c3077i2 = c3077i;
        C6989e0 c6989e0 = c25654l.f88211n;
        if (c6989e0 == null) {
            c6989e0 = C6989e0.f23546d;
        }
        C6989e0 c6989e1 = c6989e0;
        AbstractC7569f abstractC7569f = c25654l.f88213p;
        if (abstractC7569f == null) {
            abstractC7569f = C7572i.f25725a;
        }
        AbstractC7569f abstractC7569f2 = abstractC7569f;
        try {
            AbstractC7014v abstractC7014vMo4890d = interfaceC3079k.mo4890d();
            InterfaceC3079k.a aVar = InterfaceC3079k.a.f9992a;
            C25688s c25688s = c25659q.f88232b;
            try {
                if (abstractC7014vMo4890d != null) {
                    if (interfaceC3079k != aVar) {
                        try {
                            alpha = interfaceC3079k.getAlpha();
                        } catch (Throwable th3) {
                            th2 = th3;
                            r11 = interfaceC7016x;
                            if (z10) {
                                throw th2;
                            }
                            r11.mo9412g();
                            throw th2;
                        }
                    } else {
                        alpha = 1.0f;
                    }
                    interfaceC7016x2 = interfaceC7016x;
                    C25688s.m32035j(c25688s, interfaceC7016x2, abstractC7014vMo4890d, alpha, c6989e1, c3077i2, abstractC7569f2);
                } else {
                    interfaceC7016x2 = interfaceC7016x;
                    C25688s.m32034i(c25688s, interfaceC7016x2, interfaceC3079k != aVar ? interfaceC3079k.mo4889a() : C7017y.f23605b, c6989e1, c3077i2, abstractC7569f2);
                }
                if (z10) {
                    interfaceC7016x2.mo9412g();
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                r11 = r10;
                if (z10) {
                    throw th2;
                }
                r11.mo9412g();
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            r10 = interfaceC7016x;
        }
    }
}
