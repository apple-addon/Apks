package p378S0;

import bi.C10086y;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p111F2.C1236a;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p419U0.C6546f;
import p438V0.C7018z;
import p478X0.C7564a;
import p518Z0.AbstractC8041c;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20527k;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.C20962H;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC21022r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5669s extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC21022r {

    /* JADX INFO: renamed from: L */
    public AbstractC8041c f19188L;

    /* JADX INFO: renamed from: M */
    public boolean f19189M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC4274c f19190Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC20527k f19191T;

    /* JADX INFO: renamed from: U */
    public float f19192U;

    /* JADX INFO: renamed from: V */
    public C7018z f19193V;

    /* JADX INFO: renamed from: S0.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f19194a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f19194a = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a.m27088k(aVar, this.f19194a, 0, 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: s2 */
    public static boolean m8260s2(long j10) {
        return !C6546f.m8832a(j10, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L))) & Log.LOG_LEVEL_OFF) < 2139095040;
    }

    /* JADX INFO: renamed from: t2 */
    public static boolean m8261t2(long j10) {
        return !C6546f.m8832a(j10, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32))) & Log.LOG_LEVEL_OFF) < 2139095040;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (!m8262r2()) {
            return interfaceC20547u.mo27068v(i10);
        }
        long jM8263u2 = m8263u2(C4288b.m6460b(0, i10, 7));
        return Math.max(C4287a.m6455j(jM8263u2), interfaceC20547u.mo27068v(i10));
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        long jMo1185h = this.f19188L.mo1185h();
        boolean zM8261t2 = m8261t2(jMo1185h);
        C7564a c7564a = c20962h.f68192a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(zM8261t2 ? Float.intBitsToFloat((int) (jMo1185h >> 32)) : Float.intBitsToFloat((int) (c7564a.mo10050c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(m8260s2(jMo1185h) ? Float.intBitsToFloat((int) (jMo1185h & 4294967295L)) : Float.intBitsToFloat((int) (c7564a.mo10050c() & 4294967295L)))) & 4294967295L);
        long jM2163o = (Float.intBitsToFloat((int) (c7564a.mo10050c() >> 32)) == 0.0f || Float.intBitsToFloat((int) (c7564a.mo10050c() & 4294967295L)) == 0.0f) ? 0L : C1236a.m2163o(jFloatToRawIntBits, this.f19191T.mo27071a(jFloatToRawIntBits, c7564a.mo10050c()));
        long jMo6428a = this.f19190Q.mo6428a((((long) Math.round(Float.intBitsToFloat((int) (jM2163o >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jM2163o & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (c7564a.mo10050c() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (c7564a.mo10050c() & 4294967295L)))) & 4294967295L), c20962h.getLayoutDirection());
        float f10 = (int) (jMo6428a >> 32);
        float f11 = (int) (jMo6428a & 4294967295L);
        c7564a.f25710b.f25717a.mo10027a(f10, f11);
        try {
            this.f19188L.m10564g(c20962h, jM2163o, this.f19192U, this.f19193V);
            c7564a.f25710b.f25717a.mo10027a(-f10, -f11);
            c20962h.mo10035Z1();
        } catch (Throwable th2) {
            c7564a.f25710b.f25717a.mo10027a(-f10, -f11);
            throw th2;
        }
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (!m8262r2()) {
            return interfaceC20547u.mo27067o(i10);
        }
        long jM8263u2 = m8263u2(C4288b.m6460b(i10, 0, 13));
        return Math.max(C4287a.m6454i(jM8263u2), interfaceC20547u.mo27067o(i10));
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (!m8262r2()) {
            return interfaceC20547u.mo27066f(i10);
        }
        long jM8263u2 = m8263u2(C4288b.m6460b(i10, 0, 13));
        return Math.max(C4287a.m6454i(jM8263u2), interfaceC20547u.mo27066f(i10));
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(m8263u2(j10));
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new a(abstractC20556y0Mo27057z));
    }

    /* JADX INFO: renamed from: r2 */
    public final boolean m8262r2() {
        return this.f19189M && this.f19188L.mo1185h() != 9205357640488583168L;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (!m8262r2()) {
            return interfaceC20547u.mo27069x(i10);
        }
        long jM8263u2 = m8263u2(C4288b.m6460b(0, i10, 7));
        return Math.max(C4287a.m6455j(jM8263u2), interfaceC20547u.mo27069x(i10));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f19188L + ", sizeToIntrinsics=" + this.f19189M + ", alignment=" + this.f19190Q + ", alpha=" + this.f19192U + ", colorFilter=" + this.f19193V + ')';
    }

    /* JADX INFO: renamed from: u2 */
    public final long m8263u2(long j10) {
        boolean z10 = false;
        boolean z11 = C4287a.m6449d(j10) && C4287a.m6448c(j10);
        if (C4287a.m6451f(j10) && C4287a.m6450e(j10)) {
            z10 = true;
        }
        if ((!m8262r2() && z11) || z10) {
            return C4287a.m6446a(j10, C4287a.m6453h(j10), 0, C4287a.m6452g(j10), 0, 10);
        }
        long jMo1185h = this.f19188L.mo1185h();
        int iRound = m8261t2(jMo1185h) ? Math.round(Float.intBitsToFloat((int) (jMo1185h >> 32))) : C4287a.m6455j(j10);
        int iRound2 = m8260s2(jMo1185h) ? Math.round(Float.intBitsToFloat((int) (jMo1185h & 4294967295L))) : C4287a.m6454i(j10);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(C4288b.m6464f(iRound2, j10))) & 4294967295L) | (((long) Float.floatToRawIntBits(C4288b.m6465g(iRound, j10))) << 32);
        if (m8262r2()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!m8261t2(this.f19188L.mo1185h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.f19188L.mo1185h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!m8260s2(this.f19188L.mo1185h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.f19188L.mo1185h() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : C1236a.m2163o(jFloatToRawIntBits2, this.f19191T.mo27071a(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return C4287a.m6446a(j10, C4288b.m6465g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j10), 0, C4288b.m6464f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j10), 0, 10);
    }
}
