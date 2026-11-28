package p438V0;

import ai.C8537n;
import p419U0.C6544d;
import p419U0.C6545e;
import p478X0.C7572i;
import p478X0.InterfaceC7568e;

/* JADX INFO: renamed from: V0.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6975V {
    /* JADX INFO: renamed from: a */
    public static final void m9370a(C7000k c7000k, AbstractC6974U abstractC6974U) {
        if (abstractC6974U instanceof AbstractC6974U.b) {
            c7000k.mo9389E(((AbstractC6974U.b) abstractC6974U).f23506a, InterfaceC6977X.a.CounterClockwise);
        } else if (abstractC6974U instanceof AbstractC6974U.c) {
            c7000k.mo9386A(((AbstractC6974U.c) abstractC6974U).f23507a, InterfaceC6977X.a.CounterClockwise);
        } else {
            if (!(abstractC6974U instanceof AbstractC6974U.a)) {
                throw new C8537n();
            }
            InterfaceC6977X.m9383B(c7000k, ((AbstractC6974U.a) abstractC6974U).f23505a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m9371b(InterfaceC7568e interfaceC7568e, AbstractC6974U abstractC6974U, long j10) {
        C7572i c7572i = C7572i.f25725a;
        if (abstractC6974U instanceof AbstractC6974U.b) {
            C6544d c6544d = ((AbstractC6974U.b) abstractC6974U).f23506a;
            interfaceC7568e.mo10017i0(j10, (((long) Float.floatToRawIntBits(c6544d.f22021a)) << 32) | (((long) Float.floatToRawIntBits(c6544d.f22022b)) & 4294967295L), m9372c(c6544d), 1.0f, c7572i, 3);
            return;
        }
        if (!(abstractC6974U instanceof AbstractC6974U.c)) {
            if (!(abstractC6974U instanceof AbstractC6974U.a)) {
                throw new C8537n();
            }
            interfaceC7568e.mo10007R(((AbstractC6974U.a) abstractC6974U).f23505a, j10, 1.0f, c7572i);
            return;
        }
        AbstractC6974U.c cVar = (AbstractC6974U.c) abstractC6974U;
        C7000k c7000k = cVar.f23508b;
        if (c7000k != null) {
            interfaceC7568e.mo10007R(c7000k, j10, 1.0f, c7572i);
            return;
        }
        C6545e c6545e = cVar.f23507a;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c6545e.f22032h >> 32));
        interfaceC7568e.mo10009a0(j10, (((long) Float.floatToRawIntBits(c6545e.f22026b)) & 4294967295L) | (Float.floatToRawIntBits(c6545e.f22025a) << 32), (((long) Float.floatToRawIntBits(c6545e.m8831b())) << 32) | (((long) Float.floatToRawIntBits(c6545e.m8830a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), c7572i, null);
    }

    /* JADX INFO: renamed from: c */
    public static final long m9372c(C6544d c6544d) {
        float f10 = c6544d.f22023c - c6544d.f22021a;
        return (((long) Float.floatToRawIntBits(c6544d.f22024d - c6544d.f22022b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }
}
