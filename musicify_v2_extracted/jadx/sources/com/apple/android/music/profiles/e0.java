package com.apple.android.music.profiles;

import J3.C1366x;
import K.C1565w;
import Qj.C1840o;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.F0;
import Sb.W0;
import V0.C2558y;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.Z0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Unit;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 {
    public static final void a(O0.i.a aVar, d0 headerData, C7015c c7015c, p308oi.a onEditorialNotesClick, InterfaceC6988n interfaceC6988n, int i10) {
        O0.i.a aVar2;
        kotlin.jvm.internal.l.g(headerData, "headerData");
        kotlin.jvm.internal.l.g(onEditorialNotesClick, "onEditorialNotesClick");
        C6994q c6994qI = interfaceC6988n.i(69013861);
        int i11 = i10 | 6 | (c6994qI.O(headerData) ? 32 : 16) | (c6994qI.O(c7015c) ? 256 : 128) | (c6994qI.C(onEditorialNotesClick) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            aVar2 = O0.i.a.f14365a;
            O0.i iVarH = O0.h(aVar2, 0.0f, f0.f47728a, 1);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-415708640);
            String str = headerData.f47713b;
            if (str != null) {
                S5.b(str, O0.h(C2062f1.e(aVar2, 1.0f), ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 2), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI), c6994qI, 0, 0, 131064);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            c6994qI.P(-415694658);
            if (c7015c != null) {
                E1.M.c(C2062f1.f(aVar2, f0.f47729b), c6994qI);
                W0.a(O0.h(aVar2, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 2), c7015c, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, 0L, 0, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), onEditorialNotesClick, c6994qI, (i11 << 12) & 29360128, 56);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new X6.f(aVar2, headerData, c7015c, onEditorialNotesClick, i10, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final void b(d0 headerData, InterfaceC6988n interfaceC6988n, int i10) {
        long jC;
        C6994q c6994q;
        O0.i.a aVar;
        O0.e eVar;
        ?? r10;
        boolean z10;
        kotlin.jvm.internal.l.g(headerData, "headerData");
        C6994q c6994qI = interfaceC6988n.i(1049228243);
        if (((i10 | (c6994qI.O(headerData) ? 4 : 2)) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i iVarE2 = C2062f1.e(aVar2, 1.0f);
            List<String> list = Rb.I.f16989a;
            O0.i iVarA = S.J0.a(iVarE2, ((Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c)).getFloat(R.dimen.header_page_b_aspect_ratio), false);
            O0.e eVar3 = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar3, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            String str = headerData.f47716e;
            if (str != null) {
                try {
                    jC = F3.m.c(Color.parseColor(str));
                } catch (Exception unused) {
                    jC = C2558y.f23306d;
                }
            } else {
                jC = C2558y.f23306d;
            }
            InterfaceC5453k.a.C0769a c0769a = InterfaceC5453k.a.f64979a;
            if (headerData.f47715d != null) {
                c6994qI.P(1797227197);
                O0.i drawTopGradient = C2062f1.d(aVar2, 1.0f);
                long j10 = f0.f47734g;
                C5461o c5461o = ExtensionsKt.f51081a;
                kotlin.jvm.internal.l.g(drawTopGradient, "$this$drawTopGradient");
                aVar = aVar2;
                r10 = 0;
                eVar = eVar3;
                F0.a(S0.l.c(drawTopGradient, new C1840o(j10, 1)), ((Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c)).getFloat(R.dimen.header_page_b_aspect_ratio), headerData.f47715d, null, com.apple.android.music.common.coil.a.JPG.a(), c0769a, new ColorDrawable(F3.m.L(jC)), null, 0, null, null, null, null, c6994qI, 221184, 0, 8072);
                c6994q = c6994qI;
                c6994q.Y(false);
            } else {
                c6994q = c6994qI;
                aVar = aVar2;
                eVar = eVar3;
                r10 = 0;
                c6994q.P(1797871253);
                C2076l.a(C1565w.b(C2062f1.d(aVar, 1.0f), jC, V0.a0.f23213a), c6994q, 0);
                c6994q.Y(false);
            }
            c6994q.P(-1881656227);
            String str2 = headerData.f47718g;
            if (str2 == null) {
                z10 = true;
            } else {
                O0.i iVarA2 = c2086q.a(aVar, O0.c.a.f14345g);
                float f10 = f0.f47730c;
                O0.i iVarN = C2062f1.n(O0.j(iVarA2, f10, 0.0f, 0.0f, f10, 6), f0.f47731d);
                float f11 = f0.f47732e;
                p003a0.g gVar = p003a0.h.f28635a;
                long j11 = C2558y.f23304b;
                long jB = C2558y.b(j11, 0.3f);
                long jB2 = C2558y.b(j11, 0.3f);
                if (O1.f.a(f11, (float) r10) > 0) {
                    iVarN = iVarN.d1(new S0.v(f11, gVar, false, jB, jB2));
                }
                O0.i iVarA3 = K.E.a(E1.M.f(c6994q, R.dimen.image_border_stroke_width), ((p036bc.a) c6994q.y(Rb.n.f17009d)).f35629P, Kf.f.f(iVarN, gVar), gVar);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, r10);
                int iHashCode3 = Long.hashCode(c6994q.f86140T);
                J0 j0T3 = c6994q.T();
                O0.i iVarC3 = O0.h.c(iVarA3, c6994q);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar4);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994q);
                C6994q c6994q2 = c6994q;
                F0.a(C2062f1.d(aVar, 1.0f), 1.0f, str2, null, com.apple.android.music.common.coil.a.JPG.a(), c0769a, new ColorDrawable(F3.m.L(C2558y.f23305c)), null, 0, null, null, null, null, c6994q2, 221238, 0, 8072);
                c6994q = c6994q2;
                z10 = true;
                c6994q.Y(true);
                Unit unit = Unit.f62964a;
            }
            F9.k.g(c6994q, r10, z10, z10);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Z0(headerData, i10);
        }
    }
}
