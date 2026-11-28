package p057cb;

import E1.M;
import Gj.A;
import Gj.B;
import J3.C1366x;
import K.C1565w;
import K.i1;
import Kf.f;
import O0.c;
import O0.i;
import O1.q;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import Sb.C2293u1;
import Ta.b0;
import V0.AbstractC2555v;
import V0.C2558y;
import Y5.r;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.g;
import p003a0.h;
import p042bi.o;
import p042bi.x;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p411u1.a;
import p446w0.N1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: renamed from: cb.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3181p0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [bi.x] */
    public static final void a(String str, String str2, InterfaceC6988n interfaceC6988n, int i10) {
        ?? arrayList;
        String strValueOf;
        boolean z10;
        String string;
        C6994q c6994qI = interfaceC6988n.i(894198794);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarN = C2062f1.n(aVar, M.f(c6994qI, R.dimen.social_profile_page_header_image));
            g gVar = h.f28635a;
            i iVarA = C1565w.a(f.f(iVarN, gVar), AbstractC2555v.a.g(o.t(new C2558y(a.a(c6994qI, R.color.monogram_gradient_end)), new C2558y(a.a(c6994qI, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14), null, 6);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (str == null || str.length() == 0) {
                c6994qI.P(1881651405);
                if (str2 == null || (string = A.k0(str2).toString()) == null) {
                    arrayList = 0;
                } else {
                    List listA0 = A.a0(string, new String[]{" "}, 6);
                    arrayList = new ArrayList();
                    for (Object obj : listA0) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = x.f36258a;
                }
                if (arrayList.size() >= 2) {
                    char upperCase = Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)));
                    char upperCase2 = Character.toUpperCase(B.n0((CharSequence) arrayList.get(1)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upperCase);
                    sb2.append(upperCase2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = arrayList.size() == 1 ? String.valueOf(Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)))) : "";
                }
                String str3 = strValueOf;
                z10 = true;
                S5.b(str3, null, C2558y.f23307e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994qI, BR.showDescription, 0, 131066);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1881363694);
                r.b(str, null, f.f(C2062f1.d(aVar, 1.0f), gVar), InterfaceC5453k.a.f64979a, null, c6994qI, (i11 & 14) | 1572912, 4024);
                c6994qI.Y(false);
                z10 = true;
            }
            c6994qI.Y(z10);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b0(i10, 1, str, str2);
        }
    }

    public static final void b(String str, String str2, p308oi.a<Unit> onAllowClick, p308oi.a<Unit> onDismissClick, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(onAllowClick, "onAllowClick");
        l.g(onDismissClick, "onDismissClick");
        C6994q c6994qI = interfaceC6988n.i(-1973582017);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.C(onAllowClick) ? 256 : 128) | (c6994qI.C(onDismissClick) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarD, c6994qI);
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
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarD2 = C2062f1.d(aVar, 1.0f);
            C2057e.l lVar = C2057e.f18733c;
            C2103z c2103zA = C2099x.a(lVar, c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarD2, c6994qI);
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
            N1.b(onDismissClick, O0.j(aVar, M.f(c6994qI, R.dimen.default_padding), M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 12), false, null, null, C3160f.f36979a, c6994qI, ((i11 >> 9) & 14) | 1572864, 60);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarH = O0.h(i1.c(C2062f1.e(new C2100x0(1.0f, true), 1.0f), i1.b(c6994qI), true, true), M.f(c6994qI, R.dimen.margin_24), 0.0f, 2);
            C2103z c2103zA2 = C2099x.a(lVar, c.a.f14351n, c6994qI, 48);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            a(str, str2, c6994qI, i11 & 126);
            S5.b(q.s(c6994qI, R.string.social_profile_privacy_consent_title), O0.j(C2062f1.e(aVar, 1.0f), 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 13), E0.x.m(c6994qI).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, E0.x.n(c6994qI).f35699b.d(c6994qI), c6994qI, 0, 0, 130040);
            String strS = q.s(c6994qI, R.string.social_profile_privacy_consent_section_one_title);
            X xD = E0.x.n(c6994qI).f35707j.d(c6994qI);
            long j10 = E0.x.m(c6994qI).f35667z;
            i iVarE = C2062f1.e(aVar, 1.0f);
            float f10 = C3176n.f37078a;
            float f11 = C3176n.f37079b;
            S5.b(strS, O0.j(iVarE, 0.0f, f10, 0.0f, f11, 5), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 48, 0, 131064);
            S5.b(q.s(c6994qI, R.string.social_profile_privacy_consent_section_one_sub_title), O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, C3176n.f37080c, 7), E0.x.m(c6994qI).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E0.x.n(c6994qI).f35716t.d(c6994qI), c6994qI, 48, 0, 131064);
            S5.b(q.s(c6994qI, R.string.social_profile_privacy_consent_section_two_title), O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, f11, 7), E0.x.m(c6994qI).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E0.x.n(c6994qI).f35707j.d(c6994qI), c6994qI, 48, 0, 131064);
            S5.b(q.s(c6994qI, R.string.amf_profile_privacy_friend_recommendation_from_contact_subtitle), C2062f1.e(aVar, 1.0f), E0.x.m(c6994qI).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E0.x.n(c6994qI).f35716t.d(c6994qI), c6994qI, 48, 0, 131064);
            S5.b(q.s(c6994qI, R.string.social_profile_privacy_consent_disclaimer), O0.j(C2062f1.e(aVar, 1.0f), 0.0f, M.f(c6994qI, R.dimen.larger_margin), 0.0f, 0.0f, 13), a.a(c6994qI, R.color.system_gray), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E0.x.n(c6994qI).f35720y.d(c6994qI), c6994qI, 0, 0, 131064);
            M.c(C2062f1.f(aVar, M.f(c6994qI, R.dimen.default_padding)), c6994qI);
            c6994qI.Y(true);
            C2293u1.a(q.s(c6994qI, R.string.explicit_dialog_action_allow), onAllowClick, C2062f1.e(O0.f(aVar, M.f(c6994qI, R.dimen.default_padding)), 1.0f), null, E0.x.m(c6994qI).l, E0.x.m(c6994qI).f35623J, E0.x.n(c6994qI).l, false, c6994qI, (i11 >> 3) & 112, BR.explanation);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3179o0(str, str2, onAllowClick, onDismissClick, i10);
        }
    }
}
