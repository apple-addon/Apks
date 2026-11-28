package p057cb;

import Ba.O;
import Ba.P;
import D1.f;
import D1.o;
import D1.p;
import E0.x;
import E1.M;
import F9.k;
import G1.c;
import Gj.A;
import J3.C1366x;
import K.C1565w;
import K.U;
import K.i1;
import K1.i;
import O0.e;
import O0.h;
import O1.q;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.T0;
import S.Y0;
import S.w1;
import S.x1;
import Sb.C2293u1;
import V0.C2558y;
import V0.a0;
import V0.e0;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.WavUtil;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import p036bc.a;
import p036bc.g;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p446w0.C1;
import p446w0.C6483q5;
import p446w0.C6503t5;
import p446w0.C6522w3;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.L;
import p507z1.S;
import p507z1.X;

/* JADX INFO: renamed from: cb.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3194w0 {
    public static final void a(boolean z10, l<? super Boolean, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final boolean z11 = z10;
        final l<? super Boolean, Unit> lVar2 = lVar;
        C6994q c6994qI = interfaceC6988n.i(-49165184);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.c(z11) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(lVar2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35716t.d(c6994qI);
            String strS = q.s(c6994qI, R.string.amf_profile_privacy_find_by_apple_id_subtitle_compose);
            c6994qI.P(-452093525);
            C7015c.b bVar = new C7015c.b();
            int iO = A.O(strS, "Apple Account", 0, false, 6);
            c6994qI.P(-452089966);
            if (iO >= 0) {
                String strSubstring = strS.substring(0, iO);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                bVar.c(strSubstring);
                int iG = bVar.g(new AbstractC7027o.b("https://appleid.apple.com/account/manage", (S) null, 6));
                try {
                    int iH = bVar.h(new L(((a) c6994qI.y(n.f17009d)).f35623J, 0L, (p) null, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE));
                    try {
                        bVar.c("Apple Account");
                        Unit unit = Unit.f62964a;
                        bVar.f(iH);
                        bVar.f(iG);
                        String strSubstring2 = strS.substring(iO + 13);
                        kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
                        bVar.c(strSubstring2);
                    } catch (Throwable th2) {
                        bVar.f(iH);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    bVar.f(iG);
                    throw th3;
                }
            } else {
                bVar.c(strS);
            }
            c6994qI.Y(false);
            C7015c c7015cI = bVar.i();
            c6994qI.Y(false);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarH = O0.h(C2062f1.e(aVar, 1.0f), 0.0f, C3178o.f37093c, 1);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar2, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            String strS2 = q.s(c6994qI, R.string.amf_profile_privacy_find_by_apple_id_title);
            X xD2 = ((g) c6994qI.y(e10)).f35710n.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(strS2, null, ((a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, c6994qI, 0, 0, 131066);
            S5.c(c7015cI, O0.j(aVar, 0.0f, C3178o.f37094d, 0.0f, 0.0f, 13), ((a) c6994qI.y(e11)).f35614A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, xD, c6994qI, 48, 0, 262136);
            c6994qI.Y(true);
            z11 = z10;
            lVar2 = lVar;
            C6503t5.a(z11, lVar2, O0.j(aVar, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), false, C6483q5.a(C2558y.f23307e, ((a) c6994qI.y(e11)).f35623J, 0L, 0L, 0L, c6994qI, 65532), c6994qI, i11 & 126, 88);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: cb.s0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C3194w0.a(z11, lVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(String str, boolean z10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final boolean z11;
        final String str2 = str;
        C6994q c6994qI = interfaceC6988n.i(-1789239488);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            z11 = z10;
        } else {
            E1 e10 = n.f17009d;
            long j10 = ((a) c6994qI.y(e10)).f35623J;
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            c6994qI.P(499937259);
            boolean z12 = (i11 & 896) == 256;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3188t0(0, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            int i12 = i11;
            O0.i iVarH = O0.h(U.c(iVarE, false, null, null, (p308oi.a) objA, 15), 0.0f, C3178o.f37093c, 1);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            X xD = ((g) c6994qI.y(n.f17010e)).l.d(c6994qI);
            long j11 = ((a) c6994qI.y(e10)).f35667z;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            str2 = str;
            S5.b(str2, new C2100x0(1.0f, true), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, i12 & 14, 0, 131064);
            c6994qI = c6994qI;
            z11 = z10;
            O0.i iVarD1 = C2062f1.n(aVar2, C3178o.f37095e).d1(z11 ? C1565w.b(aVar2, j10, p003a0.h.f28635a) : K.E.a(C3178o.f37097g, j10, aVar2, p003a0.h.f28635a));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = h.c(iVarD1, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(802435964);
            if (z11) {
                R1.c(p371s0.a.a(), null, C2062f1.n(aVar2, C3178o.f37096f), C2558y.f23307e, c6994qI, 3504, 0);
            }
            k.g(c6994qI, false, true, true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: cb.u0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C3194w0.b(str2, z11, aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(int i10, O0.i iVar, p308oi.a aVar, InterfaceC6988n interfaceC6988n) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1902755369);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.C(aVar) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i iVarF = O0.f(C1565w.b(iVar, p411u1.a.a(c6994qI, R.color.background_color), a0.f23213a), M.f(c6994qI, R.dimen.larger_margin));
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarF, c6994qI);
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
            O0.i.a aVar3 = O0.i.a.f14365a;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994qI);
            String strS = q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_title);
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35703f.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(strS, null, ((a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131066);
            M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            S5.b(q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_body), null, ((a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 0, 0, 131066);
            M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            String strS2 = q.s(c6994qI, R.string.connection_loss_btn_text);
            X xD2 = ((g) c6994qI.y(e10)).f35716t.d(c6994qI);
            long jA = p411u1.a.a(c6994qI, R.color.color_primary);
            c6994qI.P(879084293);
            boolean z10 = (i12 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3192v0(0, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            S5.b(strS2, U.c(aVar3, false, null, null, (p308oi.a) objA, 15), jA, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, c6994qI, 0, 0, 131064);
            c6994q = c6994qI;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c6994q);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new D(aVar, iVar, i10);
        }
    }

    public static final void d(final String str, final String str2, final boolean z10, final l<? super Boolean, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        l<? super Boolean, Unit> lVar2;
        C6994q c6994qI = interfaceC6988n.i(-1682036921);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128);
        if ((i10 & 3072) == 0) {
            lVar2 = lVar;
            i11 |= c6994qI.C(lVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            lVar2 = lVar;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarH = O0.h(C2062f1.e(aVar, 1.0f), 0.0f, C3178o.f37093c, 1);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            int i12 = i11;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35710n.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(str, null, ((a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, i12 & 14, 0, 131066);
            S5.b(str2, O0.j(aVar, 0.0f, C3178o.f37094d, 0.0f, 0.0f, 13), ((a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, ((i12 >> 3) & 14) | 48, 0, 131064);
            c6994qI.Y(true);
            c6994qI = c6994qI;
            C6503t5.a(z10, lVar2, O0.j(aVar, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), false, C6483q5.a(C2558y.f23307e, ((a) c6994qI.y(e11)).f35623J, 0L, 0L, 0L, c6994qI, 65532), c6994qI, (i12 >> 6) & 126, 88);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: cb.r0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    boolean z11 = z10;
                    l lVar3 = lVar;
                    C3194w0.d(str, str2, z11, lVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final p308oi.a onBackClick, final l onIsPrivateChanged, final l onDiscoverableByContactChanged, final l onContactsCheckAllowedChanged, final p308oi.a onRetry, final p308oi.a onNextClick, InterfaceC6988n interfaceC6988n, final int i10) {
        E.a aVar;
        InterfaceC5563g.a.e eVar;
        InterfaceC5563g.a.d dVar;
        int i11;
        O0.i.a aVar2;
        E.a aVar3;
        int i12;
        C6994q c6994q;
        boolean z15;
        kotlin.jvm.internal.l.g(onBackClick, "onBackClick");
        kotlin.jvm.internal.l.g(onIsPrivateChanged, "onIsPrivateChanged");
        kotlin.jvm.internal.l.g(onDiscoverableByContactChanged, "onDiscoverableByContactChanged");
        kotlin.jvm.internal.l.g(onContactsCheckAllowedChanged, "onContactsCheckAllowedChanged");
        kotlin.jvm.internal.l.g(onRetry, "onRetry");
        kotlin.jvm.internal.l.g(onNextClick, "onNextClick");
        C6994q c6994qI = interfaceC6988n.i(-679949512);
        int i13 = i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.c(z11) ? 32 : 16) | (c6994qI.c(z12) ? 256 : 128) | (c6994qI.c(z13) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z14) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onBackClick) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onIsPrivateChanged) ? 1048576 : 524288) | (c6994qI.C(onDiscoverableByContactChanged) ? 8388608 : 4194304) | (c6994qI.C(onContactsCheckAllowedChanged) ? 67108864 : 33554432) | (c6994qI.C(onRetry) ? 536870912 : 268435456);
        int i14 = c6994qI.C(onNextClick) ? 4 : 2;
        if ((i13 & 306783379) == 306783378 && (i14 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar4 = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar4, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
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
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            O0.i iVarD2 = C2062f1.d(aVar4, 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            O0.i iVarJ = O0.j(iVarD2, 0.0f, 0.0f, 0.0f, x1.b(w1.a.c(c6994qI).f18873g, c6994qI).a(), 7);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar6 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar6, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar2, c6994qI);
            float f10 = 16;
            Ba.C.f988a.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(n.f17008c)).f35834t), new T0(f10, f10, f10, f10), q.s(c6994qI, R.string.navigate_up), p350r0.a.a(), null, onBackClick, c6994qI, (i13 & 458752) | 1572912, 16);
            C6994q c6994q2 = c6994qI;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z14) {
                c6994q2.P(1301807011);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                c((i13 >> 27) & 14, C2062f1.e(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), onRetry, c6994q2);
                c6994q2.Y(false);
                dVar = dVar2;
                aVar3 = aVar5;
                eVar = eVar2;
                i12 = 2;
                aVar2 = aVar4;
            } else {
                c6994q2.P(1302145190);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                O0.i iVarH = O0.h(i1.c(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), i1.b(c6994q2), true, true), M.f(c6994q2, R.dimen.margin_24), 0.0f, 2);
                C2103z c2103zA2 = C2099x.a(lVar, aVar6, c6994q2, 0);
                int iHashCode3 = Long.hashCode(c6994q2.f86140T);
                J0 j0T3 = c6994q2.T();
                O0.i iVarC3 = h.c(iVarH, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    aVar = aVar5;
                    c6994q2.H(aVar);
                } else {
                    aVar = aVar5;
                    c6994q2.r();
                }
                H1.c(c2103zA2, cVar, c6994q2);
                eVar = eVar2;
                H1.c(j0T3, eVar, c6994q2);
                C1366x.f(iHashCode3, c6994q2, bVar, c6994q2, c0784a);
                dVar = dVar2;
                H1.c(iVarC3, dVar, c6994q2);
                String strS = q.s(c6994q2, R.string.amf_profile_privacysetup_title);
                X xD = x.n(c6994q2).f35699b.d(c6994q2);
                long j10 = x.m(c6994q2).f35667z;
                int i15 = 2;
                S5.b(strS, O0.j(C2062f1.e(aVar4, 1.0f), 0.0f, 0.0f, 0.0f, C3178o.f37091a, 7), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994q2, 48, 0, 131064);
                C1.a(C2062f1.f(aVar4, M.f(c6994q2, R.dimen.line_divider_stroke)), 0.0f, x.m(c6994q2).f35620G, c6994q2, 0, 2);
                String strS2 = q.s(c6994q2, R.string.social_profile_privacy_everyone);
                boolean z16 = !z10;
                c6994q2.P(860098456);
                int i16 = 3670016 & i13;
                boolean z17 = i16 == 1048576;
                Object objA = c6994q2.A();
                if (z17 || objA == c0912a) {
                    objA = new O(onIsPrivateChanged, i15);
                    c6994q2.t(objA);
                }
                c6994q2.Y(false);
                b(strS2, z16, (p308oi.a) objA, c6994q2, 0);
                C1.a(C2062f1.f(aVar4, M.f(c6994q2, R.dimen.line_divider_stroke)), 0.0f, x.m(c6994q2).f35620G, c6994q2, 0, 2);
                c6994q2 = c6994q2;
                String strS3 = q.s(c6994q2, R.string.social_profile_privacy_selected_people);
                c6994q2.P(860114327);
                boolean z18 = i16 == 1048576;
                Object objA2 = c6994q2.A();
                if (z18 || objA2 == c0912a) {
                    i11 = 3;
                    objA2 = new P(onIsPrivateChanged, i11);
                    c6994q2.t(objA2);
                } else {
                    i11 = 3;
                }
                c6994q2.Y(false);
                b(strS3, z10, (p308oi.a) objA2, c6994q2, (i13 << 3) & 112);
                C1.a(C2062f1.f(aVar4, M.f(c6994q2, R.dimen.line_divider_stroke)), 0.0f, x.m(c6994q2).f35620G, c6994q2, 0, 2);
                String upperCase = q.s(c6994q2, R.string.amf_profile_privacy_friend_recommendation).toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                S5.b(upperCase, O0.j(C2062f1.e(aVar4, 1.0f), 0.0f, C3178o.f37092b, 0.0f, 0.0f, 13), x.m(c6994q2).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x.n(c6994q2).f35716t.d(c6994q2), c6994q2, 48, 0, 131064);
                aVar2 = aVar4;
                aVar3 = aVar;
                d(q.s(c6994q2, R.string.amf_profile_privacy_friend_recommendation_from_contact_title), q.s(c6994q2, R.string.amf_profile_privacy_friend_recommendation_from_contact_subtitle), z12, onContactsCheckAllowedChanged, c6994q2, (i13 & 896) | ((i13 >> 15) & 7168));
                i12 = 2;
                C1.a(C2062f1.f(aVar2, M.f(c6994q2, R.dimen.line_divider_stroke)), 0.0f, x.m(c6994q2).f35620G, c6994q2, 0, 2);
                a(z11, onDiscoverableByContactChanged, c6994q2, ((i13 >> 18) & 112) | ((i13 >> 3) & 14));
                C1.a(C2062f1.f(aVar2, M.f(c6994q2, R.dimen.line_divider_stroke)), 0.0f, x.m(c6994q2).f35620G, c6994q2, 0, 2);
                M.c(C2062f1.f(aVar2, M.f(c6994q2, R.dimen.default_padding)), c6994q2);
                c6994q2.Y(true);
                c6994q2.Y(false);
            }
            C6994q c6994q3 = c6994q2;
            InterfaceC5563g.a.d dVar3 = dVar;
            E.a aVar7 = aVar3;
            int i17 = i12;
            C2293u1.a(q.s(c6994q2, R.string.next), onNextClick, C2062f1.e(O0.f(aVar2, M.f(c6994q2, R.dimen.default_padding)), 1.0f), null, x.m(c6994q2).l, x.m(c6994q2).f35623J, x.n(c6994q2).l, false, c6994q3, (i14 << 3) & 112, BR.explanation);
            c6994q = c6994q3;
            c6994q.Y(true);
            c6994q.P(-954985440);
            if (z13) {
                O0.i iVarB = C1565w.b(C2062f1.d(aVar2, 1.0f), p411u1.a.a(c6994q, R.color.translucent_dark_30), a0.f23213a);
                c6994q.P(-954978497);
                Object objA3 = c6994q.A();
                if (objA3 == c0912a) {
                    objA3 = new L0.p(i17);
                    c6994q.t(objA3);
                }
                c6994q.Y(false);
                O0.i iVarC4 = U.c(iVarB, false, null, null, (p308oi.a) objA3, 14);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode4 = Long.hashCode(c6994q.f86140T);
                J0 j0T4 = c6994q.T();
                O0.i iVarC5 = h.c(iVarC4, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar7);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994q);
                H1.c(j0T4, eVar, c6994q);
                C1366x.f(iHashCode4, c6994q, bVar, c6994q, c0784a);
                H1.c(iVarC5, dVar3, c6994q);
                C6522w3.a(null, C2558y.f23307e, 0.0f, 0L, 0, 0.0f, c6994q, 48, 61);
                z15 = true;
                c6994q.Y(true);
            } else {
                z15 = true;
            }
            c6994q.Y(false);
            c6994q.Y(z15);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, z11, z12, z13, z14, onBackClick, onIsPrivateChanged, onDiscoverableByContactChanged, onContactsCheckAllowedChanged, onRetry, onNextClick, i10) { // from class: cb.q0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f37110a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f37111b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f37112c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f37113d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f37114e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f37115f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ l f37116g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ l f37117h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ l f37118j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f37119k;
                public final /* synthetic */ p308oi.a l;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar8 = this.f37119k;
                    p308oi.a aVar9 = this.l;
                    C3194w0.e(this.f37110a, this.f37111b, this.f37112c, this.f37113d, this.f37114e, this.f37115f, this.f37116g, this.f37117h, this.f37118j, aVar8, aVar9, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
