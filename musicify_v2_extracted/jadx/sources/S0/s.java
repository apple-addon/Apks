package S0;

import V0.C2559z;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5453k;
import p252m1.InterfaceC5472u;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p291o1.H;
import p291o1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends O0.i.c implements B, p291o1.r {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Z0.c f18945L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18946M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O0.c f18947Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public InterfaceC5453k f18948T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f18949U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C2559z f18950V;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f18951a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y0 y0Var) {
            super(1);
            this.f18951a = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a.k(aVar, this.f18951a, 0, 0);
            return Unit.f62964a;
        }
    }

    public static boolean s2(long j10) {
        return !U0.f.a(j10, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L))) & Log.LOG_LEVEL_OFF) < 2139095040;
    }

    public static boolean t2(long j10) {
        return !U0.f.a(j10, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32))) & Log.LOG_LEVEL_OFF) < 2139095040;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.B
    public final int h(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (!r2()) {
            return interfaceC5472u.v(i10);
        }
        long jU2 = u2(O1.b.b(0, i10, 7));
        return Math.max(O1.a.j(jU2), interfaceC5472u.v(i10));
    }

    @Override // p291o1.r
    public final void i(H h3) {
        long jH = this.f18945L.h();
        boolean zT2 = t2(jH);
        X0.a aVar = h3.f66522a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(zT2 ? Float.intBitsToFloat((int) (jH >> 32)) : Float.intBitsToFloat((int) (aVar.c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(s2(jH) ? Float.intBitsToFloat((int) (jH & 4294967295L)) : Float.intBitsToFloat((int) (aVar.c() & 4294967295L)))) & 4294967295L);
        long jO = (Float.intBitsToFloat((int) (aVar.c() >> 32)) == 0.0f || Float.intBitsToFloat((int) (aVar.c() & 4294967295L)) == 0.0f) ? 0L : F2.a.o(jFloatToRawIntBits, this.f18948T.a(jFloatToRawIntBits, aVar.c()));
        long jA = this.f18947Q.a((((long) Math.round(Float.intBitsToFloat((int) (jO >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jO & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (aVar.c() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (aVar.c() & 4294967295L)))) & 4294967295L), h3.getLayoutDirection());
        float f10 = (int) (jA >> 32);
        float f11 = (int) (jA & 4294967295L);
        aVar.f25367b.f25374a.a(f10, f11);
        try {
            this.f18945L.g(h3, jO, this.f18949U, this.f18950V);
            aVar.f25367b.f25374a.a(-f10, -f11);
            h3.Z1();
        } catch (Throwable th2) {
            aVar.f25367b.f25374a.a(-f10, -f11);
            throw th2;
        }
    }

    @Override // p291o1.B
    public final int k(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (!r2()) {
            return interfaceC5472u.o(i10);
        }
        long jU2 = u2(O1.b.b(i10, 0, 13));
        return Math.max(O1.a.i(jU2), interfaceC5472u.o(i10));
    }

    @Override // p291o1.B
    public final int n(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (!r2()) {
            return interfaceC5472u.f(i10);
        }
        long jU2 = u2(O1.b.b(i10, 0, 13));
        return Math.max(O1.a.i(jU2), interfaceC5472u.f(i10));
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        y0 y0VarZ = z10.z(u2(j10));
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new a(y0VarZ));
    }

    public final boolean r2() {
        return this.f18946M && this.f18945L.h() != 9205357640488583168L;
    }

    @Override // p291o1.B
    public final int s(L l, InterfaceC5472u interfaceC5472u, int i10) {
        if (!r2()) {
            return interfaceC5472u.x(i10);
        }
        long jU2 = u2(O1.b.b(0, i10, 7));
        return Math.max(O1.a.j(jU2), interfaceC5472u.x(i10));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f18945L + ", sizeToIntrinsics=" + this.f18946M + ", alignment=" + this.f18947Q + ", alpha=" + this.f18949U + ", colorFilter=" + this.f18950V + ')';
    }

    public final long u2(long j10) {
        boolean z10 = false;
        boolean z11 = O1.a.d(j10) && O1.a.c(j10);
        if (O1.a.f(j10) && O1.a.e(j10)) {
            z10 = true;
        }
        if ((!r2() && z11) || z10) {
            return O1.a.a(j10, O1.a.h(j10), 0, O1.a.g(j10), 0, 10);
        }
        long jH = this.f18945L.h();
        int iRound = t2(jH) ? Math.round(Float.intBitsToFloat((int) (jH >> 32))) : O1.a.j(j10);
        int iRound2 = s2(jH) ? Math.round(Float.intBitsToFloat((int) (jH & 4294967295L))) : O1.a.i(j10);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(O1.b.f(iRound2, j10))) & 4294967295L) | (((long) Float.floatToRawIntBits(O1.b.g(iRound, j10))) << 32);
        if (r2()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!t2(this.f18945L.h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.f18945L.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!s2(this.f18945L.h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.f18945L.h() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : F2.a.o(jFloatToRawIntBits2, this.f18948T.a(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return O1.a.a(j10, O1.b.g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j10), 0, O1.b.f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j10), 0, 10);
    }
}
