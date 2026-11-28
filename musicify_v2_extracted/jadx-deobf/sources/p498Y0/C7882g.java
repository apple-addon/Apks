package p498Y0;

import ai.C8537n;
import p419U0.C6544d;
import p419U0.C6545e;
import p438V0.AbstractC6974U;
import p438V0.C7000k;
import p478X0.InterfaceC7568e;

/* JADX INFO: renamed from: Y0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7882g {
    /* JADX INFO: renamed from: a */
    public static final void m10332a(InterfaceC7568e interfaceC7568e, C7880e c7880e) {
        c7880e.m10322c(interfaceC7568e.mo10004E1().m10019a(), interfaceC7568e.mo10004E1().f25718b);
    }

    /* JADX INFO: renamed from: b */
    public static final void m10333b(C7880e c7880e, AbstractC6974U abstractC6974U) {
        if (abstractC6974U instanceof AbstractC6974U.b) {
            AbstractC6974U.b bVar = (AbstractC6974U.b) abstractC6974U;
            C6544d c6544d = bVar.f23506a;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(c6544d.f22021a)) << 32) | (((long) Float.floatToRawIntBits(c6544d.f22022b)) & 4294967295L);
            C6544d c6544d2 = bVar.f23506a;
            c7880e.m10330k(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(c6544d2.f22023c - c6544d2.f22021a)) << 32) | (((long) Float.floatToRawIntBits(c6544d2.f22024d - c6544d2.f22022b)) & 4294967295L), 0.0f);
            return;
        }
        if (abstractC6974U instanceof AbstractC6974U.a) {
            C7000k c7000k = ((AbstractC6974U.a) abstractC6974U).f23505a;
            c7880e.f26906k = null;
            c7880e.f26904i = 9205357640488583168L;
            c7880e.f26903h = 0L;
            c7880e.f26905j = 0.0f;
            c7880e.f26902g = true;
            c7880e.f26909n = false;
            c7880e.f26907l = c7000k;
            c7880e.m10320a();
            return;
        }
        if (!(abstractC6974U instanceof AbstractC6974U.c)) {
            throw new C8537n();
        }
        AbstractC6974U.c cVar = (AbstractC6974U.c) abstractC6974U;
        C7000k c7000k2 = cVar.f23508b;
        if (c7000k2 != null) {
            c7880e.f26906k = null;
            c7880e.f26904i = 9205357640488583168L;
            c7880e.f26903h = 0L;
            c7880e.f26905j = 0.0f;
            c7880e.f26902g = true;
            c7880e.f26909n = false;
            c7880e.f26907l = c7000k2;
            c7880e.m10320a();
            return;
        }
        C6545e c6545e = cVar.f23507a;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(c6545e.f22025a)) << 32) | (((long) Float.floatToRawIntBits(c6545e.f22026b)) & 4294967295L);
        float fM8831b = c6545e.m8831b();
        c7880e.m10330k(jFloatToRawIntBits2, (4294967295L & ((long) Float.floatToRawIntBits(c6545e.m8830a()))) | (Float.floatToRawIntBits(fM8831b) << 32), Float.intBitsToFloat((int) (c6545e.f22032h >> 32)));
    }
}
