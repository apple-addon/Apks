package p478X0;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p194J2.C2443a;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6546f;
import p438V0.AbstractC7014v;
import p438V0.C6956B;
import p438V0.C6997i0;
import p438V0.C6999j0;
import p438V0.C7018z;
import p438V0.InterfaceC6969O;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC7016x;
import p498Y0.C7880e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: X0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7568e extends InterfaceC4289c {

    /* JADX INFO: renamed from: X0.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC7568e, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<InterfaceC7568e, Unit> f25723b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super InterfaceC7568e, Unit> interfaceC21233l) {
            super(1);
            this.f25723b = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC7568e interfaceC7568e) {
            C7564a.b bVarMo10004E1;
            InterfaceC7568e interfaceC7568e2 = interfaceC7568e;
            InterfaceC4289c interfaceC4289cM10020b = interfaceC7568e2.mo10004E1().m10020b();
            EnumC4300n enumC4300nM10021c = interfaceC7568e2.mo10004E1().m10021c();
            InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e2.mo10004E1().m10019a();
            long jM10022d = interfaceC7568e2.mo10004E1().m10022d();
            C7880e c7880e = interfaceC7568e2.mo10004E1().f25718b;
            InterfaceC21233l<InterfaceC7568e, Unit> interfaceC21233l = this.f25723b;
            InterfaceC7568e interfaceC7568e3 = InterfaceC7568e.this;
            InterfaceC4289c interfaceC4289cM10020b2 = interfaceC7568e3.mo10004E1().m10020b();
            EnumC4300n enumC4300nM10021c2 = interfaceC7568e3.mo10004E1().m10021c();
            InterfaceC7016x interfaceC7016xM10019a2 = interfaceC7568e3.mo10004E1().m10019a();
            long jM10022d2 = interfaceC7568e3.mo10004E1().m10022d();
            C7880e c7880e2 = interfaceC7568e3.mo10004E1().f25718b;
            C7564a.b bVarMo10004E2 = interfaceC7568e3.mo10004E1();
            bVarMo10004E2.m10024f(interfaceC4289cM10020b);
            bVarMo10004E2.m10025g(enumC4300nM10021c);
            bVarMo10004E2.m10023e(interfaceC7016xM10019a);
            bVarMo10004E2.m10026h(jM10022d);
            bVarMo10004E2.f25718b = c7880e;
            interfaceC7016xM10019a.save();
            try {
                interfaceC21233l.invoke(interfaceC7568e3);
                return Unit.f64582a;
            } finally {
                interfaceC7016xM10019a.mo9412g();
                bVarMo10004E1 = interfaceC7568e3.mo10004E1();
                bVarMo10004E1.m10024f(interfaceC4289cM10020b2);
                bVarMo10004E1.m10025g(enumC4300nM10021c2);
                bVarMo10004E1.m10023e(interfaceC7016xM10019a2);
                bVarMo10004E1.m10026h(jM10022d2);
                bVarMo10004E1.f25718b = c7880e2;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    static /* synthetic */ void m10036A(InterfaceC7568e interfaceC7568e, InterfaceC6977X interfaceC6977X, AbstractC7014v abstractC7014v, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10, int i11) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            abstractC7569f = C7572i.f25725a;
        }
        AbstractC7569f abstractC7569f2 = abstractC7569f;
        if ((i11 & 16) != 0) {
            c7018z = null;
        }
        C7018z c7018z2 = c7018z;
        if ((i11 & 32) != 0) {
            i10 = 3;
        }
        interfaceC7568e.mo10011b2(interfaceC6977X, abstractC7014v, f11, abstractC7569f2, c7018z2, i10);
    }

    /* JADX INFO: renamed from: J1 */
    static /* synthetic */ void m10037J1(InterfaceC7568e interfaceC7568e, AbstractC7014v abstractC7014v, long j10, long j11, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10, int i11) {
        if ((i11 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        interfaceC7568e.mo10006P0(abstractC7014v, j12, (i11 & 4) != 0 ? m10048v1(interfaceC7568e.mo10050c(), j12) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? C7572i.f25725a : abstractC7569f, (i11 & 32) != 0 ? null : c7018z, (i11 & 64) != 0 ? 3 : i10);
    }

    /* JADX INFO: renamed from: M1 */
    static /* synthetic */ void m10038M1(InterfaceC7568e interfaceC7568e, AbstractC7014v abstractC7014v, float f10, long j10, C7572i c7572i, int i10, int i11) {
        if ((i11 & 2) != 0) {
            f10 = C6546f.m8834c(interfaceC7568e.mo10050c()) / 2.0f;
        }
        float f11 = f10;
        if ((i11 & 4) != 0) {
            j10 = interfaceC7568e.mo10052t();
        }
        long j11 = j10;
        if ((i11 & 16) != 0) {
            c7572i = C7572i.f25725a;
        }
        C7572i c7572i2 = c7572i;
        if ((i11 & 64) != 0) {
            i10 = 3;
        }
        interfaceC7568e.mo10016h0(abstractC7014v, f11, j11, c7572i2, i10);
    }

    /* JADX INFO: renamed from: O1 */
    static /* synthetic */ void m10039O1(InterfaceC7568e interfaceC7568e, AbstractC7014v abstractC7014v, long j10, long j11, long j12, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10, int i11) {
        long j13 = (i11 & 2) != 0 ? 0L : j10;
        interfaceC7568e.mo10001D(abstractC7014v, j13, (i11 & 4) != 0 ? m10048v1(interfaceC7568e.mo10050c(), j13) : j11, j12, (i11 & 16) != 0 ? 1.0f : f10, (i11 & 32) != 0 ? C7572i.f25725a : abstractC7569f, (i11 & 64) != 0 ? null : c7018z, (i11 & 128) != 0 ? 3 : i10);
    }

    /* JADX INFO: renamed from: U0 */
    static /* synthetic */ void m10041U0(InterfaceC7568e interfaceC7568e, InterfaceC6969O interfaceC6969O, long j10, float f10, C7018z c7018z, int i10, int i11) {
        if ((i11 & 2) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        C7572i c7572i = C7572i.f25725a;
        if ((i11 & 16) != 0) {
            c7018z = null;
        }
        C7018z c7018z2 = c7018z;
        if ((i11 & 32) != 0) {
            i10 = 3;
        }
        interfaceC7568e.mo10010b0(interfaceC6969O, j11, f11, c7572i, c7018z2, i10);
    }

    /* JADX INFO: renamed from: b1 */
    static void m10042b1(InterfaceC7568e interfaceC7568e, InterfaceC6969O interfaceC6969O, long j10, long j11, long j12, long j13, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10, int i11, int i12) {
        interfaceC7568e.mo10008V1(interfaceC6969O, (i12 & 2) != 0 ? 0L : j10, j11, (i12 & 8) != 0 ? 0L : j12, (i12 & 16) != 0 ? j11 : j13, (i12 & 32) != 0 ? 1.0f : f10, (i12 & 64) != 0 ? C7572i.f25725a : abstractC7569f, c7018z, (i12 & 256) != 0 ? 3 : i10, (i12 & 512) != 0 ? 1 : i11);
    }

    /* JADX INFO: renamed from: f0 */
    static /* synthetic */ void m10043f0(InterfaceC7568e interfaceC7568e, long j10, long j11, long j12, long j13, AbstractC7569f abstractC7569f, C6956B c6956b, int i10) {
        long j14 = (i10 & 2) != 0 ? 0L : j11;
        interfaceC7568e.mo10009a0(j10, j14, (i10 & 4) != 0 ? m10048v1(interfaceC7568e.mo10050c(), j14) : j12, j13, (i10 & 16) != 0 ? C7572i.f25725a : abstractC7569f, (i10 & 64) != 0 ? null : c6956b);
    }

    /* JADX INFO: renamed from: g0 */
    static /* synthetic */ void m10044g0(InterfaceC7568e interfaceC7568e, InterfaceC6977X interfaceC6977X, long j10, float f10, AbstractC7569f abstractC7569f, int i10) {
        if ((i10 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            abstractC7569f = C7572i.f25725a;
        }
        interfaceC7568e.mo10007R(interfaceC6977X, j10, f11, abstractC7569f);
    }

    /* JADX INFO: renamed from: k1 */
    static /* synthetic */ void m10045k1(InterfaceC7568e interfaceC7568e, long j10, float f10, long j11, AbstractC7569f abstractC7569f, C6956B c6956b, int i10, int i11) {
        if ((i11 & 2) != 0) {
            f10 = C6546f.m8834c(interfaceC7568e.mo10050c()) / 2.0f;
        }
        float f11 = f10;
        if ((i11 & 4) != 0) {
            j11 = interfaceC7568e.mo10052t();
        }
        interfaceC7568e.mo10012c2(j10, f11, j11, (i11 & 16) != 0 ? C7572i.f25725a : abstractC7569f, (i11 & 32) != 0 ? null : c6956b, (i11 & 64) != 0 ? 3 : i10);
    }

    /* JADX INFO: renamed from: u1 */
    static /* synthetic */ void m10047u1(InterfaceC7568e interfaceC7568e, long j10, long j11, long j12, float f10, int i10, int i11) {
        long j13 = (i11 & 2) != 0 ? 0L : j11;
        interfaceC7568e.mo10017i0(j10, j13, (i11 & 4) != 0 ? m10048v1(interfaceC7568e.mo10050c(), j13) : j12, (i11 & 8) != 0 ? 1.0f : f10, C7572i.f25725a, (i11 & 64) != 0 ? 3 : i10);
    }

    /* JADX INFO: renamed from: v1 */
    static long m10048v1(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: w1 */
    static /* synthetic */ void m10049w1(InterfaceC7568e interfaceC7568e, long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, AbstractC7569f abstractC7569f, int i10, int i11) {
        long j13;
        long jM10048v1;
        if ((i11 & 32) != 0) {
            j13 = j11;
            jM10048v1 = m10048v1(interfaceC7568e.mo10050c(), j13);
        } else {
            j13 = j11;
            jM10048v1 = j12;
        }
        interfaceC7568e.mo10014d0(j10, f10, f11, z10, j13, jM10048v1, (i11 & 64) != 0 ? 1.0f : f12, (i11 & 128) != 0 ? C7572i.f25725a : abstractC7569f, null, (i11 & 512) != 0 ? 3 : i10);
    }

    /* JADX INFO: renamed from: D */
    void mo10001D(AbstractC7014v abstractC7014v, long j10, long j11, long j12, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10);

    /* JADX INFO: renamed from: D0 */
    void mo10002D0(AbstractC7014v abstractC7014v, long j10, long j11, AbstractC7569f abstractC7569f);

    /* JADX INFO: renamed from: E0 */
    void mo10003E0(C6999j0 c6999j0, long j10, long j11, AbstractC7569f abstractC7569f);

    /* JADX INFO: renamed from: E1 */
    C7564a.b mo10004E1();

    /* JADX INFO: renamed from: M */
    void mo10005M(long j10, long j11, long j12, float f10, int i10);

    /* JADX INFO: renamed from: P0 */
    void mo10006P0(AbstractC7014v abstractC7014v, long j10, long j11, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10);

    /* JADX INFO: renamed from: R */
    void mo10007R(InterfaceC6977X interfaceC6977X, long j10, float f10, AbstractC7569f abstractC7569f);

    /* JADX INFO: renamed from: V1 */
    default void mo10008V1(InterfaceC6969O interfaceC6969O, long j10, long j11, long j12, long j13, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10, int i11) {
        m10042b1(this, interfaceC6969O, j10, j11, j12, j13, f10, abstractC7569f, c7018z, i10, 0, 512);
    }

    /* JADX INFO: renamed from: a0 */
    void mo10009a0(long j10, long j11, long j12, long j13, AbstractC7569f abstractC7569f, C7018z c7018z);

    /* JADX INFO: renamed from: b0 */
    void mo10010b0(InterfaceC6969O interfaceC6969O, long j10, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10);

    /* JADX INFO: renamed from: b2 */
    void mo10011b2(InterfaceC6977X interfaceC6977X, AbstractC7014v abstractC7014v, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10);

    /* JADX INFO: renamed from: c */
    default long mo10050c() {
        return mo10004E1().m10022d();
    }

    /* JADX INFO: renamed from: c2 */
    void mo10012c2(long j10, float f10, long j11, AbstractC7569f abstractC7569f, C7018z c7018z, int i10);

    /* JADX INFO: renamed from: d0 */
    void mo10014d0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, AbstractC7569f abstractC7569f, C7018z c7018z, int i10);

    EnumC4300n getLayoutDirection();

    /* JADX INFO: renamed from: h0 */
    void mo10016h0(AbstractC7014v abstractC7014v, float f10, long j10, AbstractC7569f abstractC7569f, int i10);

    /* JADX INFO: renamed from: h1 */
    default void mo10051h1(long j10, C7880e c7880e, InterfaceC21233l interfaceC21233l) {
        c7880e.m10326g(this, getLayoutDirection(), j10, new a(interfaceC21233l));
    }

    /* JADX INFO: renamed from: i0 */
    void mo10017i0(long j10, long j11, long j12, float f10, AbstractC7569f abstractC7569f, int i10);

    /* JADX INFO: renamed from: j0 */
    void mo10018j0(C6997i0 c6997i0, long j10, long j11, float f10, float f11);

    /* JADX INFO: renamed from: t */
    default long mo10052t() {
        return C2443a.m3844g(mo10004E1().m10022d());
    }
}
