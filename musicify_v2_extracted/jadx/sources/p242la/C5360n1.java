package p242la;

import Ba.j0;
import Gj.A;
import H0.h;
import H0.i;
import I.C1231c;
import I.C1235e;
import I6.P;
import J3.C1366x;
import K.C1565w;
import Nj.K;
import O0.e;
import O1.c;
import O1.f;
import O1.q;
import Rb.C1872a;
import Rb.C1874c;
import Rb.I;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.S;
import S.T0;
import S.Y0;
import Sb.C2221j5;
import Sb.C2298v;
import U.C2403c;
import U.O;
import V0.C2551q;
import V0.C2554u;
import V0.L;
import V0.M;
import V0.a0;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.C;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p003a0.g;
import p025b1.d;
import p221k8.C5226t;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p425ui.j;
import p446w0.S5;
import p446w0.k6;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.Q;
import p506z0.S0;
import p506z0.V;
import p507z1.C7015c;

/* JADX INFO: renamed from: la.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5360n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f64087a = 520;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f64088b = 572;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f64089c = 48;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f64090d = 20;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f64091e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f64092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f64093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f64094h;

    /* JADX INFO: renamed from: la.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f64095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f64096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U0 f64097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f64098d;

        public a(boolean z10, boolean z11, U0 u9, p308oi.a<Unit> aVar) {
            this.f64095a = z10;
            this.f64096b = z11;
            this.f64097c = u9;
            this.f64098d = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            T0 t0B;
            T0 t0B2;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                long jA = C1872a.a(((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35658p, interfaceC6988n2, 0);
                interfaceC6988n2.P(-783908381);
                boolean z10 = this.f64095a;
                float f10 = z10 ? ((f) o.k(new f(C5360n1.f64088b), new f(((Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp - (C5360n1.f64089c * 2)))).f14397a : Float.POSITIVE_INFINITY;
                interfaceC6988n2.J();
                h hVarC = i.c(329745088, true, new C5357m1(f10), interfaceC6988n2);
                U0 u9 = this.f64097c;
                O0.i.a aVar = O0.i.a.f14365a;
                boolean z11 = this.f64096b;
                if (z10) {
                    interfaceC6988n2.P(1469753395);
                    g gVar = ((p036bc.f) interfaceC6988n2.y(n.f17011f)).f35676a;
                    float f11 = C5360n1.f64087a;
                    O0.i iVarF = C2062f1.f(C2062f1.s(aVar, f11), f10);
                    if (z11) {
                        float f12 = 0;
                        t0B2 = new T0(f12, f12, f12, f12);
                    } else {
                        t0B2 = O0.b(0.0f, k6.f79333a + C5360n1.f64091e, 0.0f, 0.0f, 13);
                    }
                    C5360n1.c(u9, jA, iVarF, gVar, f11, hVarC, p411u1.f.b(R.drawable.sf_xmark_monochrome_medium_medium, interfaceC6988n2, 54), this.f64098d, t0B2, interfaceC6988n2, 221184);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(1470961899);
                    O0.i iVarD = C2062f1.d(aVar, 1.0f);
                    float f13 = ((Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp;
                    if (z11) {
                        interfaceC6988n2.P(1471805564);
                        C2298v.f20504a.getClass();
                        t0B = C2298v.d(0.0f, interfaceC6988n2, 48, 1);
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(1471894162);
                        C2298v.f20504a.getClass();
                        t0B = O0.b(0.0f, C2298v.g(false, interfaceC6988n2, 48, 1).f18671c + C5360n1.f64091e, 0.0f, C2298v.d(0.0f, interfaceC6988n2, 48, 1).f18673e, 5);
                        interfaceC6988n2.J();
                    }
                    C5360n1.c(u9, jA, iVarD, null, f13, hVarC, null, this.f64098d, t0B, interfaceC6988n2, 1772928);
                    interfaceC6988n2.J();
                }
            }
            return Unit.f62964a;
        }
    }

    static {
        float f10 = D0.f63500a;
        f64092f = D0.f63508i - D0.f63507h;
        f64093g = 78;
        f64094h = 16;
    }

    public static final void a(final C5382v0 c5382v0, long j10, final D1 d10, final C1231c c1231c, final float f10, final boolean z10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        float f11;
        final long j11 = j10;
        C6994q c6994qI = interfaceC6988n.i(1175457050);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c5382v0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j11) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(d10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c6994qI.O(c1231c) : c6994qI.C(c1231c) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            final float density = ((c) c6994qI.y(C5675o0.f67966h)).getDensity();
            final boolean zE = I.e(c6994qI);
            if (z10) {
                f11 = 1.0f;
            } else {
                float fFloatValue = ((Number) c1231c.d()).floatValue() / density;
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                f11 = (fFloatValue * 0.002f) + 1.0f;
            }
            c6994qI.P(2038904754);
            int i12 = i11 & 896;
            boolean zD = c6994qI.d(density) | (i12 == 256);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zD || objA == c0912a) {
                objA = C4.f.f(new C2221j5(d10, density, 1));
                c6994qI.t(objA);
            }
            final D1 d11 = (D1) objA;
            c6994qI.Y(false);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar, 1.0f);
            e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i iVarE2 = C2062f1.e(aVar, 1.0f);
            c6994qI.P(-825083799);
            boolean zD2 = ((i11 & 7168) == 2048 || ((i11 & 4096) != 0 && c6994qI.C(c1231c))) | (i12 == 256) | c6994qI.d(density) | c6994qI.c(zE);
            Object objA2 = c6994qI.A();
            if (zD2 || objA2 == c0912a) {
                objA2 = new l() { // from class: la.V0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        M graphicsLayer = (M) obj;
                        kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                        float fFloatValue2 = ((Number) c1231c.d()).floatValue();
                        float fFloatValue3 = ((Number) d10.getValue()).floatValue();
                        boolean z11 = fFloatValue3 == Float.MAX_VALUE;
                        float f12 = z11 ? Float.MAX_VALUE : fFloatValue3 / density;
                        graphicsLayer.y0(C2551q.a(0.5f, 0.0f));
                        float fB = K.b(f12, 100.0f);
                        graphicsLayer.r(fB);
                        graphicsLayer.F((z11 || fFloatValue3 <= 0.0f) ? 0.0f : (-fFloatValue3) * 0.4f);
                        if (fFloatValue2 <= 0.0f && !z11) {
                            float fA = 1.0f;
                            if (f12 >= 100.0f) {
                                fA = P.a(f12, 100.0f, 2.5E-4f, 1.0f);
                                if (fA > 1.05f) {
                                    fA = 1.05f;
                                }
                            }
                            graphicsLayer.r0(fA);
                            graphicsLayer.f1(fA);
                        }
                        if (zE) {
                            float fA1 = graphicsLayer.A1((fB > 0.0f && f12 >= 100.0f) ? j.g((f12 - 100.0f) * 100.0f * 0.0016666667f, 0.0f, 100.0f) : 0.0f);
                            graphicsLayer.L(fA1 > 0.0f ? new C2554u(fA1, fA1, 0) : null);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(iVarE2, (l) objA2);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            int i13 = i11;
            int i14 = i13 & 112;
            j11 = j10;
            C5365p0.a(c5382v0, j11, C2062f1.e(aVar, 1.0f), true, f11, hVar, c6994qI, (i13 & 14) | 3456 | i14 | ((i13 >> 3) & 458752), 0);
            c6994qI.Y(true);
            O0.i iVarF = C2062f1.f(C2062f1.e(aVar, 1.0f), 3.0f * f10);
            c6994qI.P(-824944962);
            boolean zO = c6994qI.O(d11) | (i14 == 32);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = new l() { // from class: la.W0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e drawBehind = (X0.e) obj;
                        kotlin.jvm.internal.l.g(drawBehind, "$this$drawBehind");
                        float fFloatValue2 = ((Number) d11.getValue()).floatValue();
                        if (fFloatValue2 > 0.0f) {
                            X0.e.u1(drawBehind, j11, 0L, 0L, fFloatValue2, 0, BR.drawableResId);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.a(iVarF, (l) objA3), c6994qI, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final long j12 = j11;
            s0A0.f85921d = new p() { // from class: la.X0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    C5382v0 c5382v1 = c5382v0;
                    D1 d12 = d10;
                    C1231c c1231c2 = c1231c;
                    h hVar2 = hVar;
                    C5360n1.a(c5382v1, j12, d12, c1231c2, f10, z10, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final U0 u9, final C7015c c7015c, final long j10, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        O0.i.a aVar;
        boolean z11;
        boolean z12;
        C6994q c6994qI = interfaceC6988n.i(-329688271);
        int i11 = i10 | (c6994qI.O(u9) ? 4 : 2) | (c6994qI.O(c7015c) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.d(f10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            float f11 = p014ac.c.f28974a;
            O0.i iVarI = O0.i(aVar2, f11, f10, f11, f11);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar3 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarI, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            c6994qI.P(-682503237);
            p064ci.b bVarI = Bd.c.i();
            String str = u9.f63757f;
            if (str == null || A.Q(str)) {
                str = null;
            }
            c6994qI.P(-682501539);
            if (str != null) {
                bVarI.add(new Pair(q.s(c6994qI, R.string.from), str));
            }
            c6994qI.Y(false);
            String str2 = u9.f63755d;
            if (str2 == null || A.Q(str2)) {
                str2 = null;
            }
            c6994qI.P(-682496644);
            if (str2 != null) {
                bVarI.add(new Pair(q.s(c6994qI, kotlin.jvm.internal.l.c(u9.f63756e, Boolean.TRUE) ? R.string.formed : R.string.born), str2));
                Unit unit = Unit.f62964a;
            }
            c6994qI.Y(false);
            p064ci.b bVarD = Bd.c.d(bVarI);
            c6994qI.Y(false);
            c6994qI.P(-682487658);
            if (bVarD.isEmpty()) {
                z10 = false;
            } else {
                O0.i iVarE = C2062f1.e(aVar2, 1.0f);
                C2047a1 c2047a1A = Y0.a(C2057e.g(f64090d), O0.c.a.f14348j, c6994qI, 6);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarE, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC2, dVar, c6994qI);
                c6994qI.P(-1372811987);
                ListIterator listIterator = bVarD.listIterator(0);
                while (true) {
                    p064ci.b.C0454b c0454b = (p064ci.b.C0454b) listIterator;
                    if (!c0454b.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) c0454b.next();
                    String str3 = (String) pair.component1();
                    String str4 = (String) pair.component2();
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    g(0, new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), str3, str4, c6994qI);
                }
                boolean z13 = true;
                c6994qI.Y(false);
                c6994qI.P(-1372802005);
                if (bVarD.d() == 1) {
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    z13 = true;
                    E1.M.c(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c6994qI);
                }
                z10 = false;
                c6994qI.Y(false);
                c6994qI.Y(z13);
                E1.M.c(C2062f1.f(aVar2, 14), c6994qI);
            }
            c6994qI.Y(z10);
            c6994qI.P(-682463146);
            List<String> list = u9.f63758g;
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                aVar = aVar2;
                z11 = false;
                z12 = true;
            } else {
                O0.i iVarE2 = C2062f1.e(aVar2, 1.0f);
                C2103z c2103zA2 = C2099x.a(C2057e.f18733c, aVar3, c6994qI, 0);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                O0.i iVarC3 = O0.h.c(iVarE2, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar5 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA2, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                int i12 = list.size() > 1 ? R.string.genres : R.string.genre;
                z11 = false;
                aVar = aVar2;
                z12 = true;
                S5.b(q.s(c6994qI, i12), null, G1.f63552b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35695H.d(c6994qI), c6994qI, BR.showDescription, 0, 131066);
                c6994qI = c6994qI;
                float f12 = 5;
                E1.M.c(C2062f1.f(aVar, f12), c6994qI);
                S.b(null, C2057e.g(f12), C2057e.g(f12), null, 0, 0, i.c(1661193108, true, new C5339g1(u9), c6994qI), c6994qI, 1573296, 57);
                c6994qI.Y(true);
            }
            c6994qI.Y(z11);
            E1.M.c(C2062f1.f(aVar, 32), c6994qI);
            c6994qI.P(-682384987);
            if (c7015c != null) {
                String str5 = u9.f63759h;
                if (str5 == null) {
                    str5 = "";
                }
                f(str5, c7015c, j10, c6994qI, i11 & 896);
                Unit unit2 = Unit.f62964a;
            }
            c6994qI.Y(z11);
            E1.M.c(C2062f1.f(aVar, 16), c6994qI);
            c6994qI.Y(z12);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c7015c, j10, f10, i10) { // from class: la.d1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C7015c f63912b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f63913c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f63914d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    U0 u10 = this.f63911a;
                    long j11 = this.f63913c;
                    float f13 = this.f63914d;
                    C5360n1.b(u10, this.f63912b, j11, f13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0304  */
    /* JADX WARN: Code duplicated, block: B:116:0x030e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0312  */
    /* JADX WARN: Code duplicated, block: B:120:0x0336  */
    /* JADX WARN: Code duplicated, block: B:121:0x034b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0365  */
    /* JADX WARN: Code duplicated, block: B:128:0x037a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0386  */
    /* JADX WARN: Code duplicated, block: B:133:0x0393  */
    /* JADX WARN: Code duplicated, block: B:135:0x0397  */
    /* JADX WARN: Code duplicated, block: B:138:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(final U0 u9, final long j10, final O0.i iVar, final g gVar, final float f10, final h hVar, d dVar, p308oi.a aVar, T0 t9, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        U0 u10;
        String str;
        C5525w c5525w;
        boolean z11;
        C1231c c1231c;
        int i11;
        Object obj;
        String str2;
        boolean z12;
        final C7015c c7015c;
        boolean zC;
        Object objA;
        T0 t0B;
        boolean z13;
        boolean z14;
        boolean zO;
        Object objA2;
        boolean z15;
        final d dVar2;
        final p308oi.a aVar2;
        C6994q c6994q;
        T0 t10 = t9;
        C6994q c6994qI = interfaceC6988n.i(-151497522);
        int i12 = (c6994qI.O(u9) ? 4 : 2) | i10 | (c6994qI.f(j10) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(gVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c6994qI.O(dVar) ? 1048576 : 524288;
        }
        int i13 = i12 | (c6994qI.C(aVar) ? 8388608 : 4194304) | (c6994qI.O(t10) ? 67108864 : 33554432);
        if ((i13 & 38347923) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            dVar2 = dVar;
            aVar2 = aVar;
            c6994q = c6994qI;
        } else {
            U.L lA = O.a(0, c6994qI, 3);
            D1 d1H = K.h(lA, c6994qI);
            c6994qI.P(-640089591);
            Object objA3 = c6994qI.A();
            Object obj2 = InterfaceC6988n.a.f86081a;
            if (objA3 == obj2) {
                objA3 = C1235e.a(0.0f);
                c6994qI.t(objA3);
            }
            C1231c c1231c2 = (C1231c) objA3;
            c6994qI.Y(false);
            C5389x1 c5389x1I = K.i(lA, c1231c2, c6994qI);
            D1 d1J = K.j(d1H, C1872a.a(0L, c6994qI, 1), c6994qI, BR.showDescription, 0);
            C6994q c6994q2 = c6994qI;
            String str3 = u9.f63754c;
            boolean z16 = str3 == null || A.Q(str3);
            final boolean z17 = !z16;
            boolean zA = I.a(c6994q2);
            c6994q2.P(-640066556);
            if (zA) {
                z10 = false;
            } else {
                g0 g0VarA = p393t3.a.a(c6994q2);
                if (g0VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) p393t3.b.a(G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994q2);
                c6994q2.P(-640049578);
                boolean zO2 = c6994q2.O(d1J) | c6994q2.C(floatingElementsViewModel);
                Object objA4 = c6994q2.A();
                if (zO2 || objA4 == obj2) {
                    objA4 = new C5342h1(d1J, floatingElementsViewModel, null);
                    c6994q2.t(objA4);
                }
                c6994q2.Y(false);
                V.f(floatingElementsViewModel, d1J, (p) objA4, c6994q2);
                c6994q2.P(-640022538);
                boolean zC2 = c6994q2.C(floatingElementsViewModel);
                Object objA5 = c6994q2.A();
                if (zC2 || objA5 == obj2) {
                    objA5 = new K.P(floatingElementsViewModel, 9);
                    c6994q2.t(objA5);
                }
                c6994q2.Y(false);
                V.c(floatingElementsViewModel, (l) objA5, c6994q2);
                j0.f1143a.g(lA, c6994q2, BR.textColorOverride);
                z10 = false;
            }
            c6994q2.Y(z10);
            O0.i iVarA = p154h1.f.a(Kf.f.g(iVar), c5389x1I, null);
            e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, z10);
            int iHashCode = Long.hashCode(c6994q2.f86140T);
            J0 j0T = c6994q2.T();
            O0.i iVarC = O0.h.c(iVarA, c6994q2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar3);
            } else {
                c6994q2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994q2);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994q2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994q2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994q2, c0784a);
            boolean z18 = z16;
            InterfaceC5563g.a.d dVar3 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar3, c6994q2);
            C5525w c5525wM = Gj.f.m(c6994q2);
            O0.i iVarJ = O0.i.a.f14365a;
            O0.i iVarB = C1565w.b(Gj.f.k(C2062f1.d(iVarJ, 1.0f), c5525wM, 0.0f, 6).d1(gVar != null ? Kf.f.f(iVarJ, gVar) : iVarJ), j10, a0.f23213a);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode2 = Long.hashCode(c6994q2.f86140T);
            J0 j0T2 = c6994q2.T();
            O0.i iVarC2 = O0.h.c(iVarB, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar3);
            } else {
                c6994q2.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994q2);
            H1.c(j0T2, eVar2, c6994q2);
            C1366x.f(iHashCode2, c6994q2, bVar, c6994q2, c0784a);
            H1.c(iVarC2, dVar3, c6994q2);
            C2086q c2086q = C2086q.f18836a;
            if (z18) {
                c6994q2.P(446281654);
                u10 = u9;
                str = null;
                C5226t.a(0, 1, null, u10.f63761k, u10.l, c6994q2);
                c6994q2.Y(false);
                c5525w = c5525wM;
                z11 = zA;
                c1231c = c1231c2;
                i11 = 4;
            } else {
                u10 = u9;
                str = null;
                c6994q2.P(446495182);
                c5525w = c5525wM;
                z11 = zA;
                c1231c = c1231c2;
                i11 = 4;
                a(new C5382v0(null, u10.f63754c, null, null, null, u10.f63753b, null, null, null, false, false, false, null, null, 32669), j10, d1H, c1231c, f10, z11, hVar, c6994q2, (i13 & 112) | 4096 | (i13 & 57344) | 1572864);
                c6994q2.Y(false);
            }
            O0.i iVarB2 = c2086q.b();
            c6994q2.P(1815545741);
            boolean zO3 = c6994q2.O(r24);
            Object objA6 = c6994q2.A();
            if (zO3) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objA6 == obj) {
                }
                c6994q2.Y(false);
                E1.M.c(S0.l.a(iVarB2, (l) objA6), c6994q2);
                str2 = u10.f63760j;
                if (str2 != null || A.Q(str2)) {
                    str2 = str;
                }
                c6994q2.P(1815553321);
                if (str2 == null) {
                    c7015c = str;
                    z12 = false;
                } else {
                    c6994q2.P(1377483537);
                    C7015c c7015cB = p140g8.c.b(str2, ((p036bc.g) c6994q2.y(n.f17010e)).f35712p, c6994q2);
                    z12 = false;
                    c6994q2.Y(false);
                    c7015c = c7015cB;
                }
                c6994q2.Y(z12);
                O0.i iVarD = C2062f1.d(iVarJ, 1.0f);
                if (z11) {
                    t10 = t9;
                    iVarJ = O0.j(iVarJ, 0.0f, t10.f18671c, 0.0f, 0.0f, 13);
                } else {
                    t10 = t9;
                }
                O0.i iVarD1 = iVarD.d1(iVarJ);
                c6994q2.P(1815581941);
                zC = c6994q2.C(c1231c);
                objA = c6994q2.A();
                if (zC || objA == obj) {
                    objA = new C5387x(c1231c, 1);
                    c6994q2.t(objA);
                }
                c6994q2.Y(false);
                O0.i iVarA2 = L.a(iVarD1, (l) objA);
                if (z11) {
                    t0B = O0.b(0.0f, 0.0f, 0.0f, t10.f18673e, 7);
                } else {
                    t0B = t10;
                }
                c6994q2.P(1815596219);
                if ((i13 & 14) == i11) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zC3 = z13 | c6994q2.c(z17) | c6994q2.c(z11);
                if ((i13 & 57344) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zO = zC3 | z14 | c6994q2.O(c7015c);
                objA2 = c6994q2.A();
                if (!zO || objA2 == obj) {
                    z15 = true;
                    final boolean z19 = z11;
                    final U0 u11 = u10;
                    Object obj3 = new l() { // from class: la.b1
                        @Override // p308oi.l
                        public final Object invoke(Object obj4) {
                            U.E LazyColumn = (U.E) obj4;
                            kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                            U0 u12 = u11;
                            boolean z20 = z19;
                            float f11 = f10;
                            boolean z21 = z17;
                            U.E.f(LazyColumn, null, new h(2002210927, new C5345i1(u12, z21, z20, f11), true), 3);
                            U.E.f(LazyColumn, null, new h(678009190, new C5348j1(u12, c7015c, z21), true), 3);
                            return Unit.f62964a;
                        }
                    };
                    c6994q2.t(obj3);
                    objA2 = obj3;
                } else {
                    z15 = true;
                }
                c6994q2.Y(false);
                C2403c.a(iVarA2, lA, t0B, null, null, null, false, null, (l) objA2, c6994q2, 0, 504);
                c6994q2.Y(z15);
                dVar2 = dVar;
                aVar2 = aVar;
                F.a(n.f17007b.b(c5525w), i.c(-1947788268, z15, new C5351k1(dVar2, aVar2), c6994q2), c6994q2, 56);
                c6994q2.Y(z15);
                c6994q = c6994q2;
            }
            objA6 = new C5384w(d1J, 1);
            c6994q2.t(objA6);
            c6994q2.Y(false);
            E1.M.c(S0.l.a(iVarB2, (l) objA6), c6994q2);
            str2 = u10.f63760j;
            if (str2 != null) {
                str2 = str;
            } else {
                str2 = str;
            }
            c6994q2.P(1815553321);
            if (str2 == null) {
                c7015c = str;
                z12 = false;
            } else {
                c6994q2.P(1377483537);
                C7015c c7015cB2 = p140g8.c.b(str2, ((p036bc.g) c6994q2.y(n.f17010e)).f35712p, c6994q2);
                z12 = false;
                c6994q2.Y(false);
                c7015c = c7015cB2;
            }
            c6994q2.Y(z12);
            O0.i iVarD2 = C2062f1.d(iVarJ, 1.0f);
            if (z11) {
                t10 = t9;
                iVarJ = O0.j(iVarJ, 0.0f, t10.f18671c, 0.0f, 0.0f, 13);
            } else {
                t10 = t9;
            }
            O0.i iVarD3 = iVarD2.d1(iVarJ);
            c6994q2.P(1815581941);
            zC = c6994q2.C(c1231c);
            objA = c6994q2.A();
            if (zC) {
                objA = new C5387x(c1231c, 1);
                c6994q2.t(objA);
            } else {
                objA = new C5387x(c1231c, 1);
                c6994q2.t(objA);
            }
            c6994q2.Y(false);
            O0.i iVarA3 = L.a(iVarD3, (l) objA);
            if (z11) {
                t0B = O0.b(0.0f, 0.0f, 0.0f, t10.f18673e, 7);
            } else {
                t0B = t10;
            }
            c6994q2.P(1815596219);
            if ((i13 & 14) == i11) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zC4 = z13 | c6994q2.c(z17) | c6994q2.c(z11);
            if ((i13 & 57344) == 16384) {
                z14 = true;
            } else {
                z14 = false;
            }
            zO = zC4 | z14 | c6994q2.O(c7015c);
            objA2 = c6994q2.A();
            if (zO) {
                z15 = true;
                final boolean z110 = z11;
                final U0 u12 = u10;
                Object obj4 = new l() { // from class: la.b1
                    @Override // p308oi.l
                    public final Object invoke(Object obj5) {
                        U.E LazyColumn = (U.E) obj5;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        U0 u13 = u12;
                        boolean z20 = z110;
                        float f11 = f10;
                        boolean z21 = z17;
                        U.E.f(LazyColumn, null, new h(2002210927, new C5345i1(u13, z21, z20, f11), true), 3);
                        U.E.f(LazyColumn, null, new h(678009190, new C5348j1(u13, c7015c, z21), true), 3);
                        return Unit.f62964a;
                    }
                };
                c6994q2.t(obj4);
                objA2 = obj4;
            } else {
                z15 = true;
                final boolean z111 = z11;
                final U0 u13 = u10;
                Object obj5 = new l() { // from class: la.b1
                    @Override // p308oi.l
                    public final Object invoke(Object obj6) {
                        U.E LazyColumn = (U.E) obj6;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        U0 u14 = u13;
                        boolean z20 = z111;
                        float f11 = f10;
                        boolean z21 = z17;
                        U.E.f(LazyColumn, null, new h(2002210927, new C5345i1(u14, z21, z20, f11), true), 3);
                        U.E.f(LazyColumn, null, new h(678009190, new C5348j1(u14, c7015c, z21), true), 3);
                        return Unit.f62964a;
                    }
                };
                c6994q2.t(obj5);
                objA2 = obj5;
            }
            c6994q2.Y(false);
            C2403c.a(iVarA3, lA, t0B, null, null, null, false, null, (l) objA2, c6994q2, 0, 504);
            c6994q2.Y(z15);
            dVar2 = dVar;
            aVar2 = aVar;
            F.a(n.f17007b.b(c5525w), i.c(-1947788268, z15, new C5351k1(dVar2, aVar2), c6994q2), c6994q2, 56);
            c6994q2.Y(z15);
            c6994q = c6994q2;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final T0 t11 = t10;
            s0A0.f85921d = new p() { // from class: la.c1
                @Override // p308oi.p
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int iM = o.m(i10 | 1);
                    U0 u14 = u9;
                    h hVar2 = hVar;
                    T0 t12 = t11;
                    C5360n1.c(u14, j10, iVar, gVar, f10, hVar2, dVar2, aVar2, t12, (InterfaceC6988n) obj6, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final U0 u9, final C5319a c5319a, final boolean z10, final p308oi.a<Unit> onDismiss, final p308oi.a<Unit> onLogPageEvent, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        kotlin.jvm.internal.l.g(onLogPageEvent, "onLogPageEvent");
        C6994q c6994qI = interfaceC6988n.i(812871203);
        int i11 = (c6994qI.O(u9) ? 4 : 2) | i10 | (c6994qI.C(c5319a) ? 32 : 16) | (c6994qI.C(onDismiss) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onLogPageEvent) ? 16384 : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String str = u9.f63754c;
            boolean z11 = !(str == null || A.Q(str));
            c6994qI.P(-1173586639);
            boolean z12 = (i11 & 57344) == 16384;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                objA = new Xb.i(1, onLogPageEvent);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.c(u9.f63752a, (l) objA, c6994qI);
            F.a(n.l.b(C1874c.c(c5319a, c6994qI)), i.c(2102174051, true, new a(z10, z11, u9, onDismiss), c6994qI), c6994qI, 56);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c5319a, z10, onDismiss, onLogPageEvent, i10) { // from class: la.a1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C5319a f63848b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f63849c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f63850d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f63851e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(385);
                    U0 u10 = this.f63847a;
                    a aVar = this.f63850d;
                    a aVar2 = this.f63851e;
                    C5360n1.d(u10, this.f63848b, this.f63849c, aVar, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final String str, final boolean z10, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1685154577);
        if ((((c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.d(f10) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD1 = C2062f1.e(aVar, 1.0f).d1(z10 ? C2062f1.f(aVar, f10) : aVar);
            C2103z c2103zA = C2099x.a(C2057e.f18734d, O0.c.a.f14350m, c6994qI, 6);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD1, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            String str2 = null;
            if (str != null && !A.Q(str)) {
                str2 = str;
            }
            c6994qI.P(1679006755);
            if (str2 != null) {
                String str3 = str2;
                S5.b(str3, O0.h(C2062f1.e(aVar, 1.0f), p014ac.c.f28974a, 0.0f, 2), G1.f63551a, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 2, false, 4, 1, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994qI, BR.textColorOverride, 221568, 76792);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, z10, f10, i10) { // from class: la.e1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f63925a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f63926b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f63927c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z11 = this.f63926b;
                    float f11 = this.f63927c;
                    C5360n1.e(this.f63925a, z11, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final String str, final C7015c c7015c, final long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        String str2;
        int i11;
        C7015c c7015c2;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1235031183);
        if ((i10 & 6) == 0) {
            str2 = str;
            i11 = (c6994qI.O(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            c7015c2 = c7015c;
            i11 |= c6994qI.O(c7015c2) ? 32 : 16;
        } else {
            c7015c2 = c7015c;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            E1 e10 = n.f17010e;
            S5.b(str2, null, G1.f63551a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e10)).f35706i.d(c6994qI), c6994qI, (i11 & 14) | BR.showDescription, 0, 131066);
            c6994q = c6994qI;
            float f10 = 8;
            E1.M.c(C2062f1.f(aVar, f10), c6994q);
            S5.c(c7015c2, null, j10, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((p036bc.g) c6994q.y(e10)).f35712p.d(c6994q), c6994q, ((i11 >> 3) & 14) | (i11 & 896), 0, 262138);
            E1.M.c(C2062f1.f(aVar, f10), c6994q);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.Z0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C5360n1.f(str, c7015c, j10, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(final int i10, final O0.i iVar, String str, String str2, InterfaceC6988n interfaceC6988n) {
        final String str3;
        final String str4;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-134276994);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.O(iVar) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            str3 = str;
            str4 = str2;
            c6994q = c6994qI;
        } else {
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            E1 e10 = n.f17010e;
            S5.b(str, null, G1.f63552b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e10)).f35695H.d(c6994qI), c6994qI, (i11 & 14) | BR.showDescription, 0, 131066);
            str3 = str;
            str4 = str2;
            S5.b(str4, null, G1.f63551a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e10)).f35711o.d(c6994qI), c6994qI, ((i11 >> 3) & 14) | BR.showDescription, 0, 131066);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, iVar, str3, str4) { // from class: la.Y0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f63829a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f63830b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ O0.i f63831c;

                {
                    this.f63829a = str3;
                    this.f63830b = str4;
                    this.f63831c = iVar;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str5 = this.f63830b;
                    C5360n1.g(iM, this.f63831c, this.f63829a, str5, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: la.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
