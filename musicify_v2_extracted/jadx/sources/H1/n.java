package H1;

import E1.M;
import Gj.A;
import K.N;
import Nj.C1727u0;
import Re.Q;
import X2.u;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.gms.internal.measurement.D5;
import com.google.android.gms.internal.measurement.E5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p233l0.C5294n;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Q, p158h6.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Pb.f f6005b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6006a;

    public /* synthetic */ n(int i10) {
        this.f6006a = i10;
    }

    public static final void c(O0.i iVar, p308oi.l lVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-932836462);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(lVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            M.c(S0.l.a(iVar, lVar), c6994qI);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N(iVar, lVar, i10, 0);
        }
    }

    public static final void d(p114f3.a aVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1991437157);
        if ((((c6994qI.O(aVar) ? 4 : 2) | i10) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            F.a(X2.j.f25520e.b(aVar), hVar, c6994qI, 48);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new u(i10, 0, aVar, hVar);
        }
    }

    public static final Pb.f e() {
        synchronized (G.f62970a.b(Pb.f.class)) {
            try {
                if (f6005b == null) {
                    f6005b = new Pb.f();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Pb.f fVar = f6005b;
        if (fVar != null) {
            return fVar;
        }
        kotlin.jvm.internal.l.m("storeApiUtilInstance");
        throw null;
    }

    public static final boolean f(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[9];
        float f20 = fArr[10];
        float f21 = fArr[11];
        float f22 = fArr[12];
        float f23 = fArr[13];
        float f24 = fArr[14];
        float f25 = fArr[15];
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f10 * f17) - (f13 * f14);
        float f29 = (f11 * f16) - (f12 * f15);
        float f30 = (f11 * f17) - (f13 * f15);
        float f31 = (f12 * f17) - (f13 * f16);
        float f32 = (f18 * f23) - (f19 * f22);
        float f33 = (f18 * f24) - (f20 * f22);
        float f34 = (f18 * f25) - (f21 * f22);
        float f35 = (f19 * f24) - (f20 * f23);
        float f36 = (f19 * f25) - (f21 * f23);
        float f37 = (f20 * f25) - (f21 * f24);
        float f38 = (f31 * f32) + (((f29 * f34) + ((f28 * f35) + ((f26 * f37) - (f27 * f36)))) - (f30 * f33));
        if (f38 != 0.0f) {
            float f39 = 1.0f / f38;
            fArr2[0] = ((f17 * f35) + ((f15 * f37) - (f16 * f36))) * f39;
            fArr2[1] = (((f12 * f36) + ((-f11) * f37)) - (f13 * f35)) * f39;
            fArr2[2] = ((f25 * f29) + ((f23 * f31) - (f24 * f30))) * f39;
            fArr2[3] = (((f20 * f30) + ((-f19) * f31)) - (f21 * f29)) * f39;
            float f40 = -f14;
            fArr2[4] = (((f16 * f34) + (f40 * f37)) - (f17 * f33)) * f39;
            fArr2[5] = ((f13 * f33) + ((f37 * f10) - (f12 * f34))) * f39;
            float f41 = -f22;
            fArr2[6] = (((f24 * f28) + (f41 * f31)) - (f25 * f27)) * f39;
            fArr2[7] = ((f21 * f27) + ((f31 * f18) - (f20 * f28))) * f39;
            fArr2[8] = ((f17 * f32) + ((f14 * f36) - (f15 * f34))) * f39;
            fArr2[9] = (((f34 * f11) + ((-f10) * f36)) - (f13 * f32)) * f39;
            fArr2[10] = ((f25 * f26) + ((f22 * f30) - (f23 * f28))) * f39;
            fArr2[11] = (((f28 * f19) + ((-f18) * f30)) - (f21 * f26)) * f39;
            fArr2[12] = (((f15 * f33) + (f40 * f35)) - (f16 * f32)) * f39;
            fArr2[13] = ((f12 * f32) + ((f10 * f35) - (f11 * f33))) * f39;
            fArr2[14] = (((f23 * f27) + (f41 * f29)) - (f24 * f26)) * f39;
            fArr2[15] = ((f20 * f26) + ((f18 * f29) - (f19 * f27))) * f39;
        }
        return !(f38 == 0.0f);
    }

    public static final void g(p213k0.h hVar, p213k0.b bVar, p213k0.b bVar2, C5294n c5294n, boolean z10) {
        B0.c<C5294n.a> cVar = c5294n.f63333a;
        int i10 = cVar.f757c;
        if (i10 > 1) {
            hVar.b(new p270n0.d(0, bVar.f61738c.toString(), bVar2.f61738c.toString(), bVar.f61739d, bVar2.f61739d, 0L, false, 32));
            return;
        }
        if (i10 == 1) {
            C5294n.a aVar = cVar.f755a[0];
            long jD = C1727u0.d(aVar.f63337c, aVar.f63338d);
            long jC = c5294n.c();
            if (W.d(jD) && W.d(jC)) {
                return;
            }
            hVar.b(new p270n0.d(W.g(jD), C1727u0.o(jD, bVar), C1727u0.o(jC, bVar2), bVar.f61739d, bVar2.f61739d, 0L, z10, 32));
        }
    }

    public static final void h(Response response) {
        kotlin.jvm.internal.l.g(response, "<this>");
        int statusCode = response.getStatusCode();
        if (200 > statusCode || statusCode >= 300) {
            throw new p400tb.g(response.getStatusCode(), null, null, null, 14);
        }
    }

    public static final void i(p400tb.f fVar) {
        kotlin.jvm.internal.l.g(fVar, "<this>");
        B b10 = fVar.f76211b;
        int statusCode = b10.getStatusCode();
        if (200 > statusCode || statusCode >= 300) {
            String strContentType = b10.contentType();
            throw new p400tb.g(b10.getStatusCode(), null, (strContentType == null || !(A.F(strContentType, "json", false) || A.F(strContentType, "xml", false))) ? null : b10.bodyAsString(), strContentType, 2);
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f6006a) {
            case 4:
                return Boolean.valueOf(((D5) E5.f53430b.get()).b());
            default:
                return ((L4) I4.f53457b.get()).s0();
        }
    }

    @Override // p158h6.f
    public boolean b() {
        return true;
    }

    @Override // p158h6.f
    public void shutdown() {
    }
}
