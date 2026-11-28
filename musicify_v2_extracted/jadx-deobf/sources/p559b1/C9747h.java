package p559b1;

import ai.C8537n;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p438V0.InterfaceC6977X;

/* JADX INFO: renamed from: b1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9747h {
    /* JADX INFO: renamed from: a */
    public static final void m14061a(InterfaceC6977X interfaceC6977X, double d10, double d11, double d12, double d13, double d14, double d15, double d16, boolean z10, boolean z11) {
        double d17;
        double d18;
        double d19 = d14;
        double d20 = (d16 / ((double) C13449BR.horizontalMargin)) * 3.141592653589793d;
        double dCos = Math.cos(d20);
        double dSin = Math.sin(d20);
        double d21 = ((d11 * dSin) + (d10 * dCos)) / d19;
        double d22 = ((d11 * dCos) + ((-d10) * dSin)) / d15;
        double d23 = ((d13 * dSin) + (d12 * dCos)) / d19;
        double d24 = ((d13 * dCos) + ((-d12) * dSin)) / d15;
        double d25 = d21 - d23;
        double d26 = d22 - d24;
        double d27 = 2;
        double d28 = (d21 + d23) / d27;
        double d29 = (d22 + d24) / d27;
        double d30 = (d26 * d26) + (d25 * d25);
        if (d30 == 0.0d) {
            return;
        }
        double d31 = (1.0d / d30) - 0.25d;
        if (d31 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d30) / 1.99999d);
            m14061a(interfaceC6977X, d10, d11, d12, d13, d19 * dSqrt, d15 * dSqrt, d16, z10, z11);
            return;
        }
        double dSqrt2 = Math.sqrt(d31);
        double d32 = d25 * dSqrt2;
        double d33 = dSqrt2 * d26;
        if (z10 == z11) {
            d17 = d28 - d33;
            d18 = d29 + d32;
        } else {
            d17 = d28 + d33;
            d18 = d29 - d32;
        }
        double dAtan2 = Math.atan2(d22 - d18, d21 - d17);
        double dAtan3 = Math.atan2(d24 - d18, d23 - d17) - dAtan2;
        if (z11 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d34 = d17 * d19;
        double d35 = d18 * d15;
        double d36 = (d34 * dCos) - (d35 * dSin);
        double d37 = (d35 * dCos) + (d34 * dSin);
        double d38 = 4;
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * d38) / 3.141592653589793d));
        double dCos2 = Math.cos(d20);
        double dSin2 = Math.sin(d20);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d39 = dAtan3;
        double d40 = -d19;
        double d41 = d40 * dCos2;
        double d42 = d15 * dSin2;
        double d43 = (d41 * dSin3) - (d42 * dCos3);
        double d44 = d40 * dSin2;
        double d45 = d15 * dCos2;
        double d46 = (dCos3 * d45) + (dSin3 * d44);
        double d47 = d39 / ((double) iCeil);
        double d48 = dAtan2;
        double d49 = d43;
        int i10 = 0;
        double d50 = d10;
        double d51 = d46;
        double d52 = d11;
        while (i10 < iCeil) {
            double d53 = d48 + d47;
            double dSin4 = Math.sin(d53);
            double dCos4 = Math.cos(d53);
            int i11 = i10;
            double d54 = (((d19 * dCos2) * dCos4) + d36) - (d42 * dSin4);
            int i12 = iCeil;
            double d55 = (d45 * dSin4) + (d19 * dSin2 * dCos4) + d37;
            double d56 = (d41 * dSin4) - (d42 * dCos4);
            double d57 = (dCos4 * d45) + (dSin4 * d44);
            double d58 = d53 - d48;
            double dTan = Math.tan(d58 / d27);
            double dSqrt3 = ((Math.sqrt(((3.0d * dTan) * dTan) + d38) - ((double) 1)) * Math.sin(d58)) / ((double) 3);
            interfaceC6977X.mo9393K((float) ((d49 * dSqrt3) + d50), (float) ((d51 * dSqrt3) + d52), (float) (d54 - (dSqrt3 * d56)), (float) (d55 - (dSqrt3 * d57)), (float) d54, (float) d55);
            d50 = d54;
            i10 = i11 + 1;
            d36 = d36;
            dSin2 = dSin2;
            d38 = d38;
            d48 = d53;
            d51 = d57;
            d49 = d56;
            d52 = d55;
            d19 = d14;
            iCeil = i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14062b(List list, InterfaceC6977X interfaceC6977X) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        List list2 = list;
        InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
        int iMo9391I = interfaceC6977X2.mo9391I();
        interfaceC6977X2.mo9396t();
        interfaceC6977X2.mo9401y(iMo9391I);
        AbstractC9746g abstractC9746g = list2.isEmpty() ? AbstractC9746g.b.f35423c : (AbstractC9746g) list2.get(0);
        int size = list2.size();
        float f19 = 0.0f;
        int i10 = 0;
        float f20 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        float f23 = 0.0f;
        float f24 = 0.0f;
        float f25 = 0.0f;
        while (i10 < size) {
            AbstractC9746g abstractC9746g2 = (AbstractC9746g) list2.get(i10);
            if (abstractC9746g2 instanceof AbstractC9746g.b) {
                interfaceC6977X2.close();
                abstractC9746g2 = abstractC9746g2;
                f20 = f24;
                f22 = f20;
                f21 = f25;
            } else {
                if (abstractC9746g2 instanceof AbstractC9746g.n) {
                    AbstractC9746g.n nVar = (AbstractC9746g.n) abstractC9746g2;
                    float f26 = nVar.f35461c;
                    f22 += f26;
                    float f27 = nVar.f35462d;
                    f23 += f27;
                    interfaceC6977X2.mo9397u(f26, f27);
                    f24 = f22;
                    f25 = f23;
                } else if (abstractC9746g2 instanceof AbstractC9746g.f) {
                    AbstractC9746g.f fVar = (AbstractC9746g.f) abstractC9746g2;
                    float f28 = fVar.f35433c;
                    float f29 = fVar.f35434d;
                    interfaceC6977X2.mo9392J(f28, f29);
                    f23 = f29;
                    f25 = f23;
                    f22 = f28;
                    f24 = f22;
                } else if (abstractC9746g2 instanceof AbstractC9746g.m) {
                    AbstractC9746g.m mVar = (AbstractC9746g.m) abstractC9746g2;
                    float f30 = mVar.f35459c;
                    float f31 = mVar.f35460d;
                    interfaceC6977X2.mo9394L(f30, f31);
                    f22 += mVar.f35459c;
                    f23 += f31;
                } else {
                    if (abstractC9746g2 instanceof AbstractC9746g.e) {
                        AbstractC9746g.e eVar = (AbstractC9746g.e) abstractC9746g2;
                        float f32 = eVar.f35431c;
                        f13 = eVar.f35432d;
                        interfaceC6977X2.mo9395M(f32, f13);
                        f22 = eVar.f35431c;
                    } else if (abstractC9746g2 instanceof AbstractC9746g.l) {
                        AbstractC9746g.l lVar = (AbstractC9746g.l) abstractC9746g2;
                        interfaceC6977X2.mo9394L(lVar.f35458c, f19);
                        f22 += lVar.f35458c;
                    } else if (abstractC9746g2 instanceof AbstractC9746g.d) {
                        AbstractC9746g.d dVar = (AbstractC9746g.d) abstractC9746g2;
                        interfaceC6977X2.mo9395M(dVar.f35430c, f23);
                        f22 = dVar.f35430c;
                    } else if (abstractC9746g2 instanceof AbstractC9746g.r) {
                        AbstractC9746g.r rVar = (AbstractC9746g.r) abstractC9746g2;
                        interfaceC6977X2.mo9394L(f19, rVar.f35473c);
                        f23 += rVar.f35473c;
                    } else if (abstractC9746g2 instanceof AbstractC9746g.s) {
                        AbstractC9746g.s sVar = (AbstractC9746g.s) abstractC9746g2;
                        interfaceC6977X2.mo9395M(f22, sVar.f35474c);
                        f23 = sVar.f35474c;
                    } else {
                        if (abstractC9746g2 instanceof AbstractC9746g.k) {
                            AbstractC9746g.k kVar = (AbstractC9746g.k) abstractC9746g2;
                            interfaceC6977X2.mo9398v(kVar.f35452c, kVar.f35453d, kVar.f35454e, kVar.f35455f, kVar.f35456g, kVar.f35457h);
                            f16 = kVar.f35454e + f22;
                            f17 = kVar.f35455f + f23;
                            f22 += kVar.f35456g;
                            f18 = kVar.f35457h;
                        } else {
                            if (abstractC9746g2 instanceof AbstractC9746g.c) {
                                AbstractC9746g.c cVar = (AbstractC9746g.c) abstractC9746g2;
                                interfaceC6977X.mo9393K(cVar.f35424c, cVar.f35425d, cVar.f35426e, cVar.f35427f, cVar.f35428g, cVar.f35429h);
                                float f33 = cVar.f35426e;
                                float f34 = cVar.f35427f;
                                float f35 = cVar.f35428g;
                                float f36 = cVar.f35429h;
                                f22 = f35;
                                f23 = f36;
                                size = size;
                                f19 = f19;
                                i10 = i10;
                                abstractC9746g2 = abstractC9746g2;
                                f20 = f33;
                                f21 = f34;
                            } else if (abstractC9746g2 instanceof AbstractC9746g.p) {
                                if (abstractC9746g.f35414a) {
                                    float f37 = f22 - f20;
                                    f15 = f23 - f21;
                                    f14 = f37;
                                } else {
                                    f14 = f19;
                                    f15 = f14;
                                }
                                AbstractC9746g.p pVar = (AbstractC9746g.p) abstractC9746g2;
                                interfaceC6977X.mo9398v(f14, f15, pVar.f35467c, pVar.f35468d, pVar.f35469e, pVar.f35470f);
                                f16 = pVar.f35467c + f22;
                                f17 = pVar.f35468d + f23;
                                f22 += pVar.f35469e;
                                f18 = pVar.f35470f;
                            } else {
                                if (abstractC9746g2 instanceof AbstractC9746g.h) {
                                    if (abstractC9746g.f35414a) {
                                        float f38 = 2;
                                        f22 = (f22 * f38) - f20;
                                        f23 = (f38 * f23) - f21;
                                    }
                                    AbstractC9746g.h hVar = (AbstractC9746g.h) abstractC9746g2;
                                    interfaceC6977X.mo9393K(f22, f23, hVar.f35439c, hVar.f35440d, hVar.f35441e, hVar.f35442f);
                                    f12 = hVar.f35439c;
                                    float f39 = hVar.f35440d;
                                    float f40 = hVar.f35441e;
                                    float f41 = hVar.f35442f;
                                    f22 = f40;
                                    f23 = f41;
                                    f21 = f39;
                                } else if (abstractC9746g2 instanceof AbstractC9746g.o) {
                                    AbstractC9746g.o oVar = (AbstractC9746g.o) abstractC9746g2;
                                    float f42 = oVar.f35463c;
                                    float f43 = oVar.f35464d;
                                    float f44 = oVar.f35465e;
                                    float f45 = oVar.f35466f;
                                    interfaceC6977X.mo9388D(f42, f43, f44, f45);
                                    float f46 = oVar.f35463c + f22;
                                    f21 = f43 + f23;
                                    f22 += f44;
                                    f23 += f45;
                                    f20 = f46;
                                } else if (abstractC9746g2 instanceof AbstractC9746g.g) {
                                    AbstractC9746g.g gVar = (AbstractC9746g.g) abstractC9746g2;
                                    float f47 = gVar.f35435c;
                                    f21 = gVar.f35436d;
                                    float f48 = gVar.f35437e;
                                    f13 = gVar.f35438f;
                                    interfaceC6977X.mo9402z(f47, f21, f48, f13);
                                    f20 = gVar.f35435c;
                                    f22 = f48;
                                } else if (abstractC9746g2 instanceof AbstractC9746g.q) {
                                    if (abstractC9746g.f35415b) {
                                        f10 = f22 - f20;
                                        f11 = f23 - f21;
                                    } else {
                                        f10 = f19;
                                        f11 = f10;
                                    }
                                    AbstractC9746g.q qVar = (AbstractC9746g.q) abstractC9746g2;
                                    float f49 = qVar.f35471c;
                                    float f50 = qVar.f35472d;
                                    interfaceC6977X.mo9388D(f10, f11, f49, f50);
                                    f12 = f10 + f22;
                                    float f51 = f11 + f23;
                                    f22 += qVar.f35471c;
                                    f23 += f50;
                                    f21 = f51;
                                } else if (abstractC9746g2 instanceof AbstractC9746g.i) {
                                    if (abstractC9746g.f35415b) {
                                        float f52 = 2;
                                        f22 = (f22 * f52) - f20;
                                        f23 = (f52 * f23) - f21;
                                    }
                                    AbstractC9746g.i iVar = (AbstractC9746g.i) abstractC9746g2;
                                    float f53 = iVar.f35443c;
                                    float f54 = iVar.f35444d;
                                    interfaceC6977X.mo9402z(f22, f23, f53, f54);
                                    float f55 = f23;
                                    f23 = f54;
                                    f21 = f55;
                                    size = size;
                                    f19 = f19;
                                    i10 = i10;
                                    f20 = f22;
                                    abstractC9746g2 = abstractC9746g2;
                                    f22 = iVar.f35443c;
                                } else if (abstractC9746g2 instanceof AbstractC9746g.j) {
                                    AbstractC9746g.j jVar = (AbstractC9746g.j) abstractC9746g2;
                                    float f56 = jVar.f35450h + f22;
                                    float f57 = jVar.f35451i + f23;
                                    size = size;
                                    i10 = i10;
                                    f19 = f19;
                                    m14061a(interfaceC6977X, f22, f23, f56, f57, jVar.f35445c, jVar.f35446d, jVar.f35447e, jVar.f35448f, jVar.f35449g);
                                    f20 = f56;
                                    f22 = f20;
                                    f21 = f57;
                                    f23 = f21;
                                    abstractC9746g2 = abstractC9746g2;
                                } else {
                                    if (!(abstractC9746g2 instanceof AbstractC9746g.a)) {
                                        throw new C8537n();
                                    }
                                    AbstractC9746g.a aVar = (AbstractC9746g.a) abstractC9746g2;
                                    double d10 = aVar.f35421h;
                                    float f58 = aVar.f35422i;
                                    abstractC9746g2 = abstractC9746g2;
                                    m14061a(interfaceC6977X, f22, f23, d10, f58, aVar.f35416c, aVar.f35417d, aVar.f35418e, aVar.f35419f, aVar.f35420g);
                                    f20 = aVar.f35421h;
                                    f22 = f20;
                                    f21 = f58;
                                }
                                f20 = f12;
                            }
                            i10++;
                            list2 = list;
                            interfaceC6977X2 = interfaceC6977X;
                            f19 = f19;
                            size = size;
                            abstractC9746g = abstractC9746g2;
                        }
                        f23 += f18;
                        f20 = f16;
                        f21 = f17;
                    }
                    f23 = f13;
                }
                abstractC9746g2 = abstractC9746g2;
                i10++;
                list2 = list;
                interfaceC6977X2 = interfaceC6977X;
                f19 = f19;
                size = size;
                abstractC9746g = abstractC9746g2;
            }
            f23 = f21;
            i10++;
            list2 = list;
            interfaceC6977X2 = interfaceC6977X;
            f19 = f19;
            size = size;
            abstractC9746g = abstractC9746g2;
        }
    }
}
