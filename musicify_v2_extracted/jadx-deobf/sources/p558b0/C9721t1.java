package p558b0;

import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p089E1.C0963X;
import p089E1.InterfaceC0942B;
import p234L0.C3408a;
import p419U0.C6544d;
import p757m1.InterfaceC20458A;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9721t1 {
    /* JADX INFO: renamed from: a */
    public static void m14038a(C0952L c0952l, C9694k1 c9694k1, C25659Q c25659q, InterfaceC20458A interfaceC20458A, C0963X c0963x, boolean z10, InterfaceC0942B interfaceC0942B) {
        C6544d c6544d;
        if (z10) {
            int iMo1645b = interfaceC0942B.mo1645b(C25664W.m31990f(c0952l.f3075b));
            String str = C9724u1.f35229a;
            if (iMo1645b < c25659q.f88231a.f88221a.f88265b.length()) {
                c6544d = c25659q.m31971b(iMo1645b);
            } else if (iMo1645b != 0) {
                c6544d = c25659q.m31971b(iMo1645b - 1);
            } else {
                c6544d = new C6544d(0.0f, 0.0f, 1.0f, (int) (C9724u1.m14039a(c9694k1.f35097b, c9694k1.f35102g, c9694k1.f35103h, C9724u1.f35229a, 1) & 4294967295L));
            }
            float f10 = c6544d.f22021a;
            long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
            float f11 = c6544d.f22022b;
            long jMo26995I = interfaceC20458A.mo26995I((jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo26995I >> 32));
            C6544d c6544dM5300e = C3408a.m5300e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo26995I & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (((long) Float.floatToRawIntBits(c6544d.f22023c - f10)) << 32) | (((long) Float.floatToRawIntBits(c6544d.f22024d - f11)) & 4294967295L));
            if (C19981l.m26521c(c0963x.f3106a.f3079b.get(), c0963x)) {
                c0963x.f3107b.mo1655h(c6544dM5300e);
            }
        }
    }
}
