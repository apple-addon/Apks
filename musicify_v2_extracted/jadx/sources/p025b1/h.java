package p025b1;

import V0.X;
import com.apple.android.music.playback.BR;
import java.util.List;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final void a(X x10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, boolean z10, boolean z11) {
        double d17;
        double d18;
        double d19 = d14;
        double d20 = (d16 / ((double) BR.horizontalMargin)) * 3.141592653589793d;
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
            a(x10, d10, d11, d12, d13, d19 * dSqrt, d15 * dSqrt, d16, z10, z11);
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
            x10.K((float) ((d49 * dSqrt3) + d50), (float) ((d51 * dSqrt3) + d52), (float) (d54 - (dSqrt3 * d56)), (float) (d55 - (dSqrt3 * d57)), (float) d54, (float) d55);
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

    public static final void b(List list, X x10) {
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
        X x11 = x10;
        int I10 = x11.I();
        x11.t();
        x11.y(I10);
        g gVar = list2.isEmpty() ? g.b.f34882c : (g) list2.get(0);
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
            g gVar2 = (g) list2.get(i10);
            if (gVar2 instanceof g.b) {
                x11.close();
                gVar2 = gVar2;
                f20 = f24;
                f22 = f20;
                f21 = f25;
            } else {
                if (gVar2 instanceof g.n) {
                    g.n nVar = (g.n) gVar2;
                    float f26 = nVar.f34920c;
                    f22 += f26;
                    float f27 = nVar.f34921d;
                    f23 += f27;
                    x11.u(f26, f27);
                    f24 = f22;
                    f25 = f23;
                } else if (gVar2 instanceof g.f) {
                    g.f fVar = (g.f) gVar2;
                    float f28 = fVar.f34892c;
                    float f29 = fVar.f34893d;
                    x11.J(f28, f29);
                    f23 = f29;
                    f25 = f23;
                    f22 = f28;
                    f24 = f22;
                } else if (gVar2 instanceof g.m) {
                    g.m mVar = (g.m) gVar2;
                    float f30 = mVar.f34918c;
                    float f31 = mVar.f34919d;
                    x11.L(f30, f31);
                    f22 += mVar.f34918c;
                    f23 += f31;
                } else {
                    if (gVar2 instanceof g.e) {
                        g.e eVar = (g.e) gVar2;
                        float f32 = eVar.f34890c;
                        f13 = eVar.f34891d;
                        x11.M(f32, f13);
                        f22 = eVar.f34890c;
                    } else if (gVar2 instanceof g.l) {
                        g.l lVar = (g.l) gVar2;
                        x11.L(lVar.f34917c, f19);
                        f22 += lVar.f34917c;
                    } else if (gVar2 instanceof g.d) {
                        g.d dVar = (g.d) gVar2;
                        x11.M(dVar.f34889c, f23);
                        f22 = dVar.f34889c;
                    } else if (gVar2 instanceof g.r) {
                        g.r rVar = (g.r) gVar2;
                        x11.L(f19, rVar.f34932c);
                        f23 += rVar.f34932c;
                    } else if (gVar2 instanceof g.s) {
                        g.s sVar = (g.s) gVar2;
                        x11.M(f22, sVar.f34933c);
                        f23 = sVar.f34933c;
                    } else {
                        if (gVar2 instanceof g.k) {
                            g.k kVar = (g.k) gVar2;
                            x11.v(kVar.f34911c, kVar.f34912d, kVar.f34913e, kVar.f34914f, kVar.f34915g, kVar.f34916h);
                            f16 = kVar.f34913e + f22;
                            f17 = kVar.f34914f + f23;
                            f22 += kVar.f34915g;
                            f18 = kVar.f34916h;
                        } else {
                            if (gVar2 instanceof g.c) {
                                g.c cVar = (g.c) gVar2;
                                x10.K(cVar.f34883c, cVar.f34884d, cVar.f34885e, cVar.f34886f, cVar.f34887g, cVar.f34888h);
                                float f33 = cVar.f34885e;
                                float f34 = cVar.f34886f;
                                float f35 = cVar.f34887g;
                                float f36 = cVar.f34888h;
                                f22 = f35;
                                f23 = f36;
                                size = size;
                                f19 = f19;
                                i10 = i10;
                                gVar2 = gVar2;
                                f20 = f33;
                                f21 = f34;
                            } else if (gVar2 instanceof g.p) {
                                if (gVar.f34873a) {
                                    float f37 = f22 - f20;
                                    f15 = f23 - f21;
                                    f14 = f37;
                                } else {
                                    f14 = f19;
                                    f15 = f14;
                                }
                                g.p pVar = (g.p) gVar2;
                                x10.v(f14, f15, pVar.f34926c, pVar.f34927d, pVar.f34928e, pVar.f34929f);
                                f16 = pVar.f34926c + f22;
                                f17 = pVar.f34927d + f23;
                                f22 += pVar.f34928e;
                                f18 = pVar.f34929f;
                            } else {
                                if (gVar2 instanceof g.h) {
                                    if (gVar.f34873a) {
                                        float f38 = 2;
                                        f22 = (f22 * f38) - f20;
                                        f23 = (f38 * f23) - f21;
                                    }
                                    g.h hVar = (g.h) gVar2;
                                    x10.K(f22, f23, hVar.f34898c, hVar.f34899d, hVar.f34900e, hVar.f34901f);
                                    f12 = hVar.f34898c;
                                    float f39 = hVar.f34899d;
                                    float f40 = hVar.f34900e;
                                    float f41 = hVar.f34901f;
                                    f22 = f40;
                                    f23 = f41;
                                    f21 = f39;
                                } else if (gVar2 instanceof g.o) {
                                    g.o oVar = (g.o) gVar2;
                                    float f42 = oVar.f34922c;
                                    float f43 = oVar.f34923d;
                                    float f44 = oVar.f34924e;
                                    float f45 = oVar.f34925f;
                                    x10.D(f42, f43, f44, f45);
                                    float f46 = oVar.f34922c + f22;
                                    f21 = f43 + f23;
                                    f22 += f44;
                                    f23 += f45;
                                    f20 = f46;
                                } else if (gVar2 instanceof g.C0416g) {
                                    g.C0416g c0416g = (g.C0416g) gVar2;
                                    float f47 = c0416g.f34894c;
                                    f21 = c0416g.f34895d;
                                    float f48 = c0416g.f34896e;
                                    f13 = c0416g.f34897f;
                                    x10.z(f47, f21, f48, f13);
                                    f20 = c0416g.f34894c;
                                    f22 = f48;
                                } else if (gVar2 instanceof g.q) {
                                    if (gVar.f34874b) {
                                        f10 = f22 - f20;
                                        f11 = f23 - f21;
                                    } else {
                                        f10 = f19;
                                        f11 = f10;
                                    }
                                    g.q qVar = (g.q) gVar2;
                                    float f49 = qVar.f34930c;
                                    float f50 = qVar.f34931d;
                                    x10.D(f10, f11, f49, f50);
                                    f12 = f10 + f22;
                                    float f51 = f11 + f23;
                                    f22 += qVar.f34930c;
                                    f23 += f50;
                                    f21 = f51;
                                } else if (gVar2 instanceof g.i) {
                                    if (gVar.f34874b) {
                                        float f52 = 2;
                                        f22 = (f22 * f52) - f20;
                                        f23 = (f52 * f23) - f21;
                                    }
                                    g.i iVar = (g.i) gVar2;
                                    float f53 = iVar.f34902c;
                                    float f54 = iVar.f34903d;
                                    x10.z(f22, f23, f53, f54);
                                    float f55 = f23;
                                    f23 = f54;
                                    f21 = f55;
                                    size = size;
                                    f19 = f19;
                                    i10 = i10;
                                    f20 = f22;
                                    gVar2 = gVar2;
                                    f22 = iVar.f34902c;
                                } else if (gVar2 instanceof g.j) {
                                    g.j jVar = (g.j) gVar2;
                                    float f56 = jVar.f34909h + f22;
                                    float f57 = jVar.f34910i + f23;
                                    size = size;
                                    i10 = i10;
                                    f19 = f19;
                                    a(x10, f22, f23, f56, f57, jVar.f34904c, jVar.f34905d, jVar.f34906e, jVar.f34907f, jVar.f34908g);
                                    f20 = f56;
                                    f22 = f20;
                                    f21 = f57;
                                    f23 = f21;
                                    gVar2 = gVar2;
                                } else {
                                    if (!(gVar2 instanceof g.a)) {
                                        throw new n();
                                    }
                                    g.a aVar = (g.a) gVar2;
                                    double d10 = aVar.f34880h;
                                    float f58 = aVar.f34881i;
                                    gVar2 = gVar2;
                                    a(x10, f22, f23, d10, f58, aVar.f34875c, aVar.f34876d, aVar.f34877e, aVar.f34878f, aVar.f34879g);
                                    f20 = aVar.f34880h;
                                    f22 = f20;
                                    f21 = f58;
                                }
                                f20 = f12;
                            }
                            i10++;
                            list2 = list;
                            x11 = x10;
                            f19 = f19;
                            size = size;
                            gVar = gVar2;
                        }
                        f23 += f18;
                        f20 = f16;
                        f21 = f17;
                    }
                    f23 = f13;
                }
                gVar2 = gVar2;
                i10++;
                list2 = list;
                x11 = x10;
                f19 = f19;
                size = size;
                gVar = gVar2;
            }
            f23 = f21;
            i10++;
            list2 = list;
            x11 = x10;
            f19 = f19;
            size = size;
            gVar = gVar2;
        }
    }
}
