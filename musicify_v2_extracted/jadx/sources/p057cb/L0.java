package p057cb;

import E1.M;
import Gj.A;
import Gj.B;
import J3.C1366x;
import K.C1565w;
import K.U;
import Kf.f;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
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
import S.Y0;
import S.w1;
import S.y1;
import Sb.C2288t3;
import Sb.EnumC2295u3;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.S;
import V0.a0;
import Y5.r;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import p036bc.g;
import p042bi.o;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L0 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36751a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_SELF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36751a = iArr;
        }
    }

    public static final void a(p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        p308oi.a<Unit> aVar2;
        C6994q c6994qI = interfaceC6988n.i(-920593921);
        int i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            i iVarI = O0.i(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.default_padding), A.f36654k, M.f(c6994qI, R.dimen.default_padding), M.f(c6994qI, R.dimen.larger_margin));
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarI, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            aVar2 = aVar;
            C2288t3.a(q.s(c6994qI, R.string.find_more_friends), aVar2, C2062f1.f(aVar3, A.l), false, ((p036bc.a) c6994qI.y(n.f17009d)).f35623J, null, c6994qI, ((i11 << 3) & 112) | BR.showDescription, 40);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0(i10, 0, aVar2);
        }
    }

    public static final void b(p308oi.a aVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        C6994q c6994qI = interfaceC6988n.i(1529274853);
        int i12 = (c6994qI.e(i10) ? 4 : 2) | i11 | (c6994qI.C(aVar) ? 32 : 16);
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            i iVarB = C1565w.b(C2062f1.f(C2062f1.e(aVar2, 1.0f), A.f36652i), p411u1.a.a(c6994qI, R.color.secondary_background_color), a0.f23213a);
            c6994qI.P(1504242157);
            boolean z10 = (i12 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new B0(0, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarH = O0.h(U.c(iVarB, false, null, null, (p308oi.a) objA, 15), M.f(c6994qI, R.dimen.endMargin), 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            String strS = q.s(c6994qI, R.string.social_profile_follow_request_count);
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35707j.d(c6994qI);
            E1 e11 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e11)).f35667z;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            S5.b(strS, new C2100x0(1.0f, true), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            S5.b(String.valueOf(i10), null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35713q.d(c6994qI), c6994qI, 0, 0, 131066);
            c6994qI = c6994qI;
            M.c(C2062f1.s(aVar2, A.f36655m), c6994qI);
            R1.b(p411u1.c.a(R.drawable.ic_asset_chevron_profile_requests, c6994qI, 6), null, O0.f(C2062f1.n(aVar2, A.f36653j), A.f36656n), ((p036bc.a) c6994qI.y(e11)).f35642b, c6994qI, BR.timeCaption, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Sb.Y0(i10, i11, aVar);
        }
    }

    public static final void c(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(538974655);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            String strS = q.s(c6994qI, R.string.social_profile_private_notice);
            X xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
            c6994q = c6994qI;
            S5.b(strS, O0.g(C2062f1.e(i.a.f14365a, 1.0f), M.f(c6994qI, R.dimen.larger_margin), A.f36658p), ((p036bc.a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, c6994q, 0, 0, 130040);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new A0(i10);
        }
    }

    public static final void d(final p013ab.c cVar, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        int i11;
        String strValueOf;
        i.a aVar3;
        int i12;
        final p308oi.a<Unit> aVar4;
        final p308oi.a<Unit> aVar5;
        C6994q c6994qI = interfaceC6988n.i(-1386704965);
        int i13 = i10 | (c6994qI.O(cVar) ? 4 : 2) | (c6994qI.C(aVar) ? 32 : 16) | (c6994qI.C(aVar2) ? 256 : 128);
        if ((i13 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar4 = aVar;
            aVar5 = aVar2;
        } else {
            i.a aVar6 = i.a.f14365a;
            i iVarE = C2062f1.e(aVar6, 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            i iVarJ = O0.j(y1.c(iVarE, w1.a.c(c6994qI).f18872f), 0.0f, A.f36644a, 0.0f, A.f36651h, 5);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar7 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            M.c(C2062f1.f(aVar6, A.f36648e), c6994qI);
            i iVarN = C2062f1.n(aVar6, A.f36645b);
            e eVar2 = c.a.f14343e;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarN, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar2, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            S sG = AbstractC2555v.a.g(o.t(new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_end)), new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14);
            i iVarD = C2062f1.d(aVar6, 1.0f);
            p003a0.g gVar = p003a0.h.f28635a;
            i iVarA = C1565w.a(f.f(iVarD, gVar), sG, null, 6);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar2, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            String str = cVar.f28946d;
            String str2 = cVar.f28944b;
            if (str != null) {
                c6994qI.P(89506755);
                z10 = false;
                r.b(cVar.f28946d, null, f.f(C2062f1.d(aVar6, 1.0f), gVar), InterfaceC5453k.a.f64979a, null, c6994qI, 1572912, 4024);
                c6994qI.Y(false);
                i11 = 2;
            } else {
                z10 = false;
                c6994qI.P(89869517);
                List listA0 = A.a0(A.k0(str2).toString(), new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                i11 = 2;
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
                S5.b(strValueOf, null, C2558y.f23307e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994qI, BR.showDescription, 0, 131066);
                c6994qI.Y(false);
            }
            c6994qI.Y(true);
            c6994qI.P(-331253608);
            if (cVar.f28949g) {
                i iVarB = C1565w.b(f.f(c2086q.a(C2062f1.n(aVar6, A.f36646c), c.a.f14347i), p003a0.h.f28635a), ((p036bc.a) c6994qI.y(n.f17009d)).f35642b, a0.f23213a);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar2, z10);
                int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                J0 j0T4 = c6994qI.T();
                i iVarC4 = h.c(iVarB, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar8 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar8);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
                i12 = i11;
                aVar3 = aVar6;
                R1.b(p411u1.c.a(R.drawable.lock, c6994qI, 6), null, C2062f1.n(aVar6, A.f36647d), C2558y.f23307e, c6994qI, 3512, 0);
                c6994qI.Y(true);
            } else {
                aVar3 = aVar6;
                i12 = i11;
            }
            c6994qI.Y(z10);
            c6994qI.Y(true);
            M.c(C2062f1.f(aVar3, A.f36649f), c6994qI);
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35699b.d(c6994qI);
            E1 e11 = n.f17009d;
            i.a aVar9 = aVar3;
            S5.b(str2, O0.h(aVar3, M.f(c6994qI, R.dimen.margin_24), 0.0f, i12), ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, xD, c6994qI, 0, 24960, 110584);
            c6994qI.P(-1264294164);
            String str3 = cVar.f28945c;
            if (str3 != null && str3.length() != 0) {
                S5.b("@".concat(str3), O0.h(aVar9, M.f(c6994qI, R.dimen.margin_24), 0.0f, i12), ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((g) c6994qI.y(e10)).l.d(c6994qI), c6994qI, 0, 24960, 110584);
            }
            c6994qI.Y(z10);
            M.c(C2062f1.f(aVar9, A.f36650g), c6994qI);
            int[] iArr = a.f36751a;
            SocialProfileStatus socialProfileStatus = cVar.f28947e;
            if (iArr[socialProfileStatus.ordinal()] == 3) {
                c6994qI.P(-1264275029);
                C2288t3.a(q.s(c6994qI, R.string.social_profile_edit_button), aVar, null, false, ((p036bc.a) c6994qI.y(e11)).f35623J, EnumC2295u3.Filled, c6994qI, (i13 & 112) | 196608, 12);
                aVar4 = aVar;
                c6994qI.Y(z10);
                aVar5 = aVar2;
            } else {
                aVar4 = aVar;
                boolean z11 = z10;
                c6994qI.P(-1264265287);
                int i14 = iArr[socialProfileStatus.ordinal()];
                String strS = q.s(c6994qI, i14 != 1 ? i14 != i12 ? R.string.social_profile_state_not_following : R.string.social_profile_state_follow_requested : R.string.social_profile_state_following);
                int i15 = iArr[socialProfileStatus.ordinal()];
                aVar5 = aVar2;
                C2288t3.a(strS, aVar5, null, false, 0L, i15 != 1 ? i15 != i12 ? EnumC2295u3.Filled : EnumC2295u3.OutlinedSecondary : EnumC2295u3.OutlinedKey, c6994qI, (i13 >> 3) & 112, 28);
                c6994qI.Y(z11);
            }
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(aVar4, aVar5, i10) { // from class: cb.z0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f37196b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f37197c;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    a aVar10 = this.f37196b;
                    a aVar11 = this.f37197c;
                    L0.d(this.f37195a, aVar10, aVar11, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void e(p013ab.g r45, p308oi.a r46, p308oi.a r47, p308oi.a r48, p308oi.a r49, p308oi.l r50, p308oi.q r51, p308oi.p r52, p308oi.l r53, p308oi.a r54, p308oi.l r55, p506z0.InterfaceC6988n r56, int r57) {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p057cb.L0.e(ab.g, oi.a, oi.a, oi.a, oi.a, oi.l, oi.q, oi.p, oi.l, oi.a, oi.l, z0.n, int):void");
    }
}
