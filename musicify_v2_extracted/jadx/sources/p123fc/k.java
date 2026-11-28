package p123fc;

import Ba.W;
import Ba.c0;
import Ck.H;
import F2.a;
import H1.n;
import K.A0;
import K.C1552p;
import K.C1565w;
import K.D;
import Kf.f;
import O.C1744d;
import O0.c;
import O0.h;
import O0.i;
import R6.b;
import S.C2062f1;
import S.C2076l;
import Sb.A2;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.L;
import V0.N;
import V0.a0;
import Va.x;
import W.C2655n;
import Y0.e;
import android.os.Build;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.o;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static final void a(final List incomingColors, final boolean z10, final l onGenerateBitmap, InterfaceC6988n interfaceC6988n, final int i10) {
        InterfaceC6995q0 interfaceC6995q0;
        final InterfaceC6995q0 interfaceC6995q1;
        long j10;
        int i11;
        InterfaceC6995q0 interfaceC6995q2;
        kotlin.jvm.internal.l.g(incomingColors, "incomingColors");
        kotlin.jvm.internal.l.g(onGenerateBitmap, "onGenerateBitmap");
        C6994q c6994qI = interfaceC6988n.i(50609262);
        int i12 = i10 | (c6994qI.C(incomingColors) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(onGenerateBitmap) ? 256 : 128);
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(575922877);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C7012z0(1890.0f);
                c6994qI.t(objA);
            }
            InterfaceC6995q0 interfaceC6995q3 = (InterfaceC6995q0) objA;
            c6994qI.Y(false);
            double dA = interfaceC6995q3.a();
            long jY = ExtensionsKt.y((String) incomingColors.get(0));
            final long jY2 = ExtensionsKt.y((String) incomingColors.get(1));
            final long jY3 = ExtensionsKt.y((String) incomingColors.get(2));
            long jY4 = ExtensionsKt.y((String) incomingColors.get(3));
            e eVarA = N.a(c6994qI);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(575937179);
            boolean zC = ((i12 & 112) == 32) | c6994qI.C(eVarA) | ((i12 & 896) == 256);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new j(z10, eVarA, onGenerateBitmap, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.g(boolValueOf, (p) objA2, c6994qI);
            i.a aVar = i.a.f14365a;
            i iVarD = C2062f1.d(aVar, 1.0f);
            long j11 = C2558y.f23307e;
            a0.a aVar2 = a0.f23213a;
            i iVarB = C1565w.b(iVarD, j11, aVar2);
            c6994qI.P(575963309);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                interfaceC6995q0 = interfaceC6995q3;
                objA3 = new W(interfaceC6995q0, 10);
                c6994qI.t(objA3);
            } else {
                interfaceC6995q0 = interfaceC6995q3;
            }
            c6994qI.Y(false);
            i iVarF = f.f(C5460n0.a(iVarB, (l) objA3), aVar2);
            c6994qI.P(575967888);
            boolean zC2 = c6994qI.C(eVarA);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new C2655n(eVarA, 10);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            i iVarC = S0.l.c(iVarF, (l) objA4);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            InterfaceC6995q0 interfaceC6995q4 = interfaceC6995q0;
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            final Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new C2558y(jY4)), new Pair(Float.valueOf(0.52f), new C2558y(jY4)), new Pair(Float.valueOf(1.0f), new C2558y(jY))};
            final float fHypot = (float) Math.hypot(dA, dA);
            i iVarD2 = C2062f1.d(aVar, 1.0f);
            c6994qI.P(2143852233);
            boolean zC3 = c6994qI.C(pairArr) | c6994qI.d(fHypot);
            Object objA5 = c6994qI.A();
            if (zC3 || objA5 == c0912a) {
                objA5 = new l() { // from class: fc.e
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e Canvas = (X0.e) obj;
                        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                        X0.e.J1(Canvas, AbstractC2555v.a.f((Pair[]) Arrays.copyOf(pairArr, 3), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), fHypot, 8), 0L, 0L, 0.0f, null, null, 0, 126);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            n.c(iVarD2, (l) objA5, c6994qI, 6);
            final Pair[] pairArr2 = {new Pair(Float.valueOf(0.0f), new C2558y(jY)), new Pair(Float.valueOf(0.751f), new C2558y(jY4)), new Pair(Float.valueOf(1.0f), new C2558y(jY4))};
            final float fA = interfaceC6995q4.a();
            float f10 = 40;
            i iVarB2 = a.b(C2062f1.d(aVar, 1.0f), f10, f10, aVar2);
            c6994qI.P(2143878146);
            boolean zC4 = c6994qI.C(pairArr2) | c6994qI.d(fA);
            Object objA6 = c6994qI.A();
            if (zC4 || objA6 == c0912a) {
                interfaceC6995q1 = interfaceC6995q4;
                objA6 = new l() { // from class: fc.f
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e Canvas = (X0.e) obj;
                        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                        InterfaceC6995q0 interfaceC6995q5 = interfaceC6995q1;
                        X0.e.M1(Canvas, AbstractC2555v.a.f((Pair[]) Arrays.copyOf(pairArr2, 3), (((long) Float.floatToRawIntBits(interfaceC6995q5.a())) << 32) | (((long) Float.floatToRawIntBits(interfaceC6995q5.a())) & 4294967295L), fA, 8), interfaceC6995q5.a() / 2, 0L, null, 0, 124);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA6);
            } else {
                interfaceC6995q1 = interfaceC6995q4;
            }
            c6994qI.Y(false);
            n.c(iVarB2, (l) objA6, c6994qI, 0);
            final float fA2 = interfaceC6995q1.a() / 2;
            i iVarB3 = a.b(C2062f1.d(aVar, 1.0f), f10, f10, aVar2);
            c6994qI.P(2143902264);
            boolean zD = c6994qI.d(fA2) | c6994qI.f(jY3);
            Object objA7 = c6994qI.A();
            if (zD || objA7 == c0912a) {
                objA7 = new l() { // from class: fc.g
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e Canvas = (X0.e) obj;
                        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                        long jFloatToRawIntBits = Float.floatToRawIntBits(interfaceC6995q1.a());
                        float f11 = fA2;
                        X0.e.J1(Canvas, AbstractC2555v.a.e(f11, 8, (jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), o.t(new C2558y(jY3), new C2558y(C2558y.f23310h))), 0L, 0L, 0.0f, null, null, 0, 126);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA7);
            }
            c6994qI.Y(false);
            n.c(iVarB3, (l) objA7, c6994qI, 0);
            int i13 = Build.VERSION.SDK_INT;
            InterfaceC5453k.a.e eVar = InterfaceC5453k.a.f64980b;
            if (i13 >= 31) {
                c6994qI.P(2036962140);
                c6994qI.P(2143919444);
                Object objA8 = c6994qI.A();
                if (objA8 == c0912a) {
                    objA8 = new C1552p(3);
                    c6994qI.t(objA8);
                }
                c6994qI.Y(false);
                float f11 = 15;
                i iVarB4 = a.b(L.a(aVar, (l) objA8), f11, f11, aVar2);
                interfaceC6995q2 = interfaceC6995q1;
                j10 = jY4;
                i11 = 50;
                A0.a(p411u1.c.a(R.drawable.burst_layer_1, c6994qI, 6), "", iVarB4, null, eVar, 0.0f, null, c6994qI, 24632, 104);
                float f12 = 50;
                i iVarD3 = b.d(a.b(C2062f1.d(aVar, 1.0f), f12, f12, null), 0.5f);
                c6994qI.P(2143945490);
                Object objA9 = c6994qI.A();
                if (objA9 == c0912a) {
                    objA9 = new H(interfaceC6995q2, 7);
                    c6994qI.t(objA9);
                }
                c6994qI.Y(false);
                n.c(iVarD3, (l) objA9, c6994qI, 48);
                i iVarD4 = b.d(a.b(C2062f1.d(aVar, 1.0f), f12, f12, null), 0.5f);
                c6994qI.P(2143969134);
                Object objA10 = c6994qI.A();
                if (objA10 == c0912a) {
                    objA10 = new c0(interfaceC6995q2, 8);
                    c6994qI.t(objA10);
                }
                c6994qI.Y(false);
                n.c(iVarD4, (l) objA10, c6994qI, 48);
                i iVarD5 = b.d(a.b(C2062f1.d(aVar, 1.0f), f12, f12, null), 0.2f);
                c6994qI.P(2143995604);
                Object objA11 = c6994qI.A();
                if (objA11 == c0912a) {
                    objA11 = new x(interfaceC6995q2, 1);
                    c6994qI.t(objA11);
                }
                c6994qI.Y(false);
                n.c(iVarD5, (l) objA11, c6994qI, 48);
                c6994qI.Y(false);
            } else {
                j10 = jY4;
                i11 = 50;
                interfaceC6995q2 = interfaceC6995q1;
                c6994qI.P(2039803011);
                c6994qI.P(2144012790);
                Object objA12 = c6994qI.A();
                if (objA12 == c0912a) {
                    objA12 = new A2(7);
                    c6994qI.t(objA12);
                }
                c6994qI.Y(false);
                A0.a(p411u1.c.a(R.drawable.expression9_burst_layer1_1x1, c6994qI, 6), "", b.d(L.a(aVar, (l) objA12), 0.37f), null, eVar, 0.0f, null, c6994qI, 25016, 104);
                c6994qI.P(2144025782);
                Object objA13 = c6994qI.A();
                if (objA13 == c0912a) {
                    objA13 = new C1744d(6);
                    c6994qI.t(objA13);
                }
                c6994qI.Y(false);
                A0.a(p411u1.c.a(R.drawable.expression9_burst_layer2_1x1, c6994qI, 6), "", L.a(aVar, (l) objA13), null, eVar, 0.0f, null, c6994qI, 25016, 104);
                c6994qI.P(2144038548);
                Object objA14 = c6994qI.A();
                if (objA14 == c0912a) {
                    objA14 = new D(6);
                    c6994qI.t(objA14);
                }
                c6994qI.Y(false);
                A0.a(p411u1.c.a(R.drawable.expression9_burst_layer3_1x1, c6994qI, 6), "", L.a(aVar, (l) objA14), null, eVar, 0.0f, null, c6994qI, 25016, 104);
                c6994qI.Y(false);
            }
            final float fA3 = (interfaceC6995q2.a() / 540.0f) * 393.0f;
            float f13 = 25;
            i iVarB5 = a.b(C2062f1.d(aVar, 1.0f), f13, f13, aVar2);
            c6994qI.P(2144060637);
            boolean zF = c6994qI.f(jY2) | c6994qI.d(fA3);
            Object objA15 = c6994qI.A();
            if (zF || objA15 == c0912a) {
                objA15 = new l() { // from class: fc.h
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e Canvas = (X0.e) obj;
                        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                        List listT = o.t(new C2558y(jY2), new C2558y(C2558y.f23310h));
                        long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                        float f14 = fA3;
                        X0.e.M1(Canvas, AbstractC2555v.a.e(f14, 8, (jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), listT), f14, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), X0.i.f25382a, 0, 104);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA15);
            }
            c6994qI.Y(false);
            n.c(iVarB5, (l) objA15, c6994qI, 0);
            if (i13 >= 31) {
                c6994qI.P(2041829853);
                float f14 = i11;
                i iVarD6 = b.d(a.b(C2062f1.d(aVar, 1.0f), f14, f14, aVar2), 0.25f);
                c6994qI.P(2144086690);
                Object objA16 = c6994qI.A();
                if (objA16 == c0912a) {
                    objA16 = new E8.a(interfaceC6995q2, 6);
                    c6994qI.t(objA16);
                }
                c6994qI.Y(false);
                n.c(iVarD6, (l) objA16, c6994qI, 48);
                c6994qI.Y(false);
            } else {
                c6994qI.P(2042644874);
                c6994qI.P(2144104404);
                Object objA17 = c6994qI.A();
                if (objA17 == c0912a) {
                    objA17 = new Bc.a(7);
                    c6994qI.t(objA17);
                }
                c6994qI.Y(false);
                A0.a(p411u1.c.a(R.drawable.expression9_top_ring_1x1, c6994qI, 6), "", L.a(aVar, (l) objA17), null, eVar, 0.0f, null, c6994qI, 25016, 104);
                c6994qI.Y(false);
            }
            Pair pair = new Pair(Float.valueOf(0.0f), new C2558y(j10));
            Float fValueOf = Float.valueOf(0.551f);
            long j12 = C2558y.f23310h;
            Pair[] pairArr3 = {pair, new Pair(fValueOf, new C2558y(j12)), new Pair(Float.valueOf(1.0f), new C2558y(j12))};
            float f15 = i11;
            i iVarB6 = a.b(C2062f1.d(aVar, 1.0f), f15, f15, aVar2);
            c6994qI.P(2144127840);
            Object objA18 = c6994qI.A();
            if (objA18 == c0912a) {
                objA18 = new Bc.b(7);
                c6994qI.t(objA18);
            }
            c6994qI.Y(false);
            i iVarA = L.a(iVarB6, (l) objA18);
            c6994qI.P(2144133479);
            boolean zC5 = c6994qI.C(pairArr3);
            Object objA19 = c6994qI.A();
            if (zC5 || objA19 == c0912a) {
                objA19 = new Y9.i(pairArr3, 8);
                c6994qI.t(objA19);
            }
            c6994qI.Y(false);
            n.c(iVarA, (l) objA19, c6994qI, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(incomingColors, z10, onGenerateBitmap, i10) { // from class: fc.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f58101a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f58102b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ l f58103c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z11 = this.f58102b;
                    l lVar = this.f58103c;
                    k.a(this.f58101a, z11, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
